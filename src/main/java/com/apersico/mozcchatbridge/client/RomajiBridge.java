package com.apersico.mozcchatbridge.client;

import com.apersico.mozcchatbridge.config.ClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;

import java.lang.reflect.Field;

public final class RomajiBridge {
    private static final String SMALL_TSU = "っ";
    private static final String N_MORA = "ん";

    private static final RomajiKanaConverter CONVERTER = new RomajiKanaConverter();
    private static volatile Field chatInputField;

    private boolean enabled = true;
    private String pendingRomaji = "";

    public void ensureInitialized() {
        // No native initialization required.
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean toggleEnabled() {
        enabled = !enabled;
        pendingRomaji = "";
        return enabled;
    }

    public void tick(Minecraft minecraft) {
        if (!enabled || !ClientConfig.ENABLED.get()) {
            pendingRomaji = "";
            return;
        }

        if (!(minecraft.screen instanceof ChatScreen chatScreen)) {
            pendingRomaji = "";
            return;
        }

        focusChatInput(chatScreen);
    }

    public HandleResult handleTypedChar(ChatScreen chatScreen, int codePoint) {
        if (!enabled) {
            return HandleResult.ofNotConsumed();
        }

        if (Character.isWhitespace(codePoint)) {
            if (!pendingRomaji.isEmpty()) {
                finishPending(chatScreen);
            }
            return HandleResult.ofNotConsumed();
        }

        if (codePoint == '\'' || codePoint == '-') {
            pendingRomaji += (char) codePoint;
            return convertPending(chatScreen, true);
        }

        if (Character.isLetter(codePoint)) {
            pendingRomaji += Character.toLowerCase((char) codePoint);
            return convertPending(chatScreen, false);
        }

        if (!pendingRomaji.isEmpty()) {
            finishPending(chatScreen);
        }
        return HandleResult.ofNotConsumed();
    }

    public boolean handleKey(ChatScreen chatScreen, int keyCode, int scanCode, int modifiers) {
        if (!enabled) {
            return false;
        }

        if (keyCode == 259 && !pendingRomaji.isEmpty()) {
            pendingRomaji = pendingRomaji.substring(0, pendingRomaji.length() - 1);
            return true;
        }

        if ((keyCode == 257 || keyCode == 335 || keyCode == 256) && !pendingRomaji.isEmpty()) {
            finishPending(chatScreen);
            return false;
        }

        return false;
    }

    private HandleResult convertPending(ChatScreen chatScreen, boolean allowTrailingN) {
        EditBox input = resolveInput(chatScreen);
        if (input == null) {
            return HandleResult.ofNotConsumed();
        }

        if (!CONVERTER.canResolvePrefix(pendingRomaji)) {
            flushPendingAsRaw(chatScreen);
            return HandleResult.ofConsumed();
        }

        StringBuilder committed = new StringBuilder();
        boolean progress;
        do {
            progress = false;
            if (pendingRomaji.startsWith("nn")) {
                committed.append(N_MORA);
                pendingRomaji = pendingRomaji.substring(1);
                progress = true;
                continue;
            }

            if (pendingRomaji.length() >= 2) {
                char first = pendingRomaji.charAt(0);
                char second = pendingRomaji.charAt(1);
                if (isGeminateCandidate(first, second)) {
                    committed.append(SMALL_TSU);
                    pendingRomaji = pendingRomaji.substring(1);
                    progress = true;
                    continue;
                }
            }

            String syllable = CONVERTER.matchLongestPrefix(pendingRomaji, allowTrailingN);
            if (!syllable.isEmpty()) {
                committed.append(syllable);
                pendingRomaji = pendingRomaji.substring(CONVERTER.lastMatchLength());
                progress = true;
            } else if (pendingRomaji.startsWith("n") && pendingRomaji.length() >= 2) {
                char next = pendingRomaji.charAt(1);
                if (next != 'a' && next != 'i' && next != 'u' && next != 'e' && next != 'o' && next != 'y' && next != '\'') {
                    committed.append(N_MORA);
                    pendingRomaji = pendingRomaji.substring(1);
                    progress = true;
                }
            }
        } while (progress && !pendingRomaji.isEmpty());

        if (committed.length() > 0) {
            input.insertText(committed.toString());
        }

        return HandleResult.ofConsumed();
    }

    private void flushPendingAsRaw(ChatScreen chatScreen) {
        EditBox input = resolveInput(chatScreen);
        if (input != null && !pendingRomaji.isEmpty()) {
            input.insertText(pendingRomaji);
        }
        pendingRomaji = "";
    }

    private void finishPending(ChatScreen chatScreen) {
        String before = pendingRomaji;
        convertPending(chatScreen, true);
        if (!pendingRomaji.isEmpty() && pendingRomaji.equals(before)) {
            flushPendingAsRaw(chatScreen);
        }
    }

    private void focusChatInput(ChatScreen chatScreen) {
        EditBox input = resolveInput(chatScreen);
        if (input != null && !input.isFocused()) {
            input.setFocused(true);
        }
    }

    private EditBox resolveInput(ChatScreen chatScreen) {
        try {
            Field field = chatInputField;
            if (field == null) {
                synchronized (RomajiBridge.class) {
                    field = chatInputField;
                    if (field == null) {
                        for (Field candidate : ChatScreen.class.getDeclaredFields()) {
                            if (EditBox.class.isAssignableFrom(candidate.getType())) {
                                candidate.setAccessible(true);
                                chatInputField = candidate;
                                field = candidate;
                                break;
                            }
                        }
                    }
                }
            }

            if (field == null) {
                return null;
            }

            return (EditBox) field.get(chatScreen);
        } catch (IllegalAccessException exception) {
            return null;
        }
    }

    private boolean isGeminateCandidate(char first, char second) {
        if (first != second) {
            return false;
        }
        return first != 'n' && first != 'a' && first != 'i' && first != 'u' && first != 'e' && first != 'o' && first != 'y';
    }

    public record HandleResult(boolean consumed) {
        public static HandleResult ofConsumed() {
            return new HandleResult(true);
        }

        public static HandleResult ofNotConsumed() {
            return new HandleResult(false);
        }
    }
}
