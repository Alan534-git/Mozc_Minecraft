package com.apersico.mozcchatbridge.client;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RomajiKanaConverter {
    private static final Map<String, String> ROMAJI_TO_HIRAGANA = new LinkedHashMap<>();
    
    public int lastMatchLength = 0;

    static {
        // Initialize romaji to hiragana conversion table
        // Longer patterns first (greedy matching)
        
        // Palatalized syllables (3+ chars)
        ROMAJI_TO_HIRAGANA.put("kya", "きゃ");
        ROMAJI_TO_HIRAGANA.put("kyu", "きゅ");
        ROMAJI_TO_HIRAGANA.put("kyo", "きょ");
        ROMAJI_TO_HIRAGANA.put("sha", "しゃ");
        ROMAJI_TO_HIRAGANA.put("shu", "しゅ");
        ROMAJI_TO_HIRAGANA.put("sho", "しょ");
        ROMAJI_TO_HIRAGANA.put("cha", "ちゃ");
        ROMAJI_TO_HIRAGANA.put("chu", "ちゅ");
        ROMAJI_TO_HIRAGANA.put("cho", "ちょ");
        ROMAJI_TO_HIRAGANA.put("nya", "にゃ");
        ROMAJI_TO_HIRAGANA.put("nyu", "にゅ");
        ROMAJI_TO_HIRAGANA.put("nyo", "にょ");
        ROMAJI_TO_HIRAGANA.put("hya", "ひゃ");
        ROMAJI_TO_HIRAGANA.put("hyu", "ひゅ");
        ROMAJI_TO_HIRAGANA.put("hyo", "ひょ");
        ROMAJI_TO_HIRAGANA.put("mya", "みゃ");
        ROMAJI_TO_HIRAGANA.put("myu", "みゅ");
        ROMAJI_TO_HIRAGANA.put("myo", "みょ");
        ROMAJI_TO_HIRAGANA.put("rya", "りゃ");
        ROMAJI_TO_HIRAGANA.put("ryu", "りゅ");
        ROMAJI_TO_HIRAGANA.put("ryo", "りょ");
        ROMAJI_TO_HIRAGANA.put("gya", "ぎゃ");
        ROMAJI_TO_HIRAGANA.put("gyu", "ぎゅ");
        ROMAJI_TO_HIRAGANA.put("gyo", "ぎょ");
        ROMAJI_TO_HIRAGANA.put("ja", "じゃ");
        ROMAJI_TO_HIRAGANA.put("ju", "じゅ");
        ROMAJI_TO_HIRAGANA.put("jo", "じょ");
        ROMAJI_TO_HIRAGANA.put("zya", "じゃ");
        ROMAJI_TO_HIRAGANA.put("zyu", "じゅ");
        ROMAJI_TO_HIRAGANA.put("zyo", "じょ");
        ROMAJI_TO_HIRAGANA.put("dya", "ぢゃ");
        ROMAJI_TO_HIRAGANA.put("dyu", "ぢゅ");
        ROMAJI_TO_HIRAGANA.put("dyo", "ぢょ");

        // Basic 2-char combinations
        ROMAJI_TO_HIRAGANA.put("ka", "か");
        ROMAJI_TO_HIRAGANA.put("ki", "き");
        ROMAJI_TO_HIRAGANA.put("ku", "く");
        ROMAJI_TO_HIRAGANA.put("ke", "け");
        ROMAJI_TO_HIRAGANA.put("ko", "こ");
        ROMAJI_TO_HIRAGANA.put("sa", "さ");
        ROMAJI_TO_HIRAGANA.put("su", "す");
        ROMAJI_TO_HIRAGANA.put("se", "せ");
        ROMAJI_TO_HIRAGANA.put("so", "そ");
        ROMAJI_TO_HIRAGANA.put("ta", "た");
        ROMAJI_TO_HIRAGANA.put("ti", "ち");
        ROMAJI_TO_HIRAGANA.put("tu", "つ");
        ROMAJI_TO_HIRAGANA.put("te", "て");
        ROMAJI_TO_HIRAGANA.put("to", "と");
        ROMAJI_TO_HIRAGANA.put("na", "な");
        ROMAJI_TO_HIRAGANA.put("ni", "に");
        ROMAJI_TO_HIRAGANA.put("nu", "ぬ");
        ROMAJI_TO_HIRAGANA.put("ne", "ね");
        ROMAJI_TO_HIRAGANA.put("no", "の");
        ROMAJI_TO_HIRAGANA.put("ha", "は");
        ROMAJI_TO_HIRAGANA.put("hi", "ひ");
        ROMAJI_TO_HIRAGANA.put("hu", "ふ");
        ROMAJI_TO_HIRAGANA.put("he", "へ");
        ROMAJI_TO_HIRAGANA.put("ho", "ほ");
        ROMAJI_TO_HIRAGANA.put("fa", "ふぁ");
        ROMAJI_TO_HIRAGANA.put("fi", "ふぃ");
        ROMAJI_TO_HIRAGANA.put("fe", "ふぇ");
        ROMAJI_TO_HIRAGANA.put("fo", "ふぉ");
        ROMAJI_TO_HIRAGANA.put("ma", "ま");
        ROMAJI_TO_HIRAGANA.put("mi", "み");
        ROMAJI_TO_HIRAGANA.put("mu", "む");
        ROMAJI_TO_HIRAGANA.put("me", "め");
        ROMAJI_TO_HIRAGANA.put("mo", "も");
        ROMAJI_TO_HIRAGANA.put("ya", "や");
        ROMAJI_TO_HIRAGANA.put("yu", "ゆ");
        ROMAJI_TO_HIRAGANA.put("yo", "よ");
        ROMAJI_TO_HIRAGANA.put("ra", "ら");
        ROMAJI_TO_HIRAGANA.put("ri", "り");
        ROMAJI_TO_HIRAGANA.put("ru", "る");
        ROMAJI_TO_HIRAGANA.put("re", "れ");
        ROMAJI_TO_HIRAGANA.put("ro", "ろ");
        ROMAJI_TO_HIRAGANA.put("wa", "わ");
        ROMAJI_TO_HIRAGANA.put("wi", "ゐ");
        ROMAJI_TO_HIRAGANA.put("we", "ゑ");
        ROMAJI_TO_HIRAGANA.put("wo", "を");
        ROMAJI_TO_HIRAGANA.put("ga", "が");
        ROMAJI_TO_HIRAGANA.put("gi", "ぎ");
        ROMAJI_TO_HIRAGANA.put("gu", "ぐ");
        ROMAJI_TO_HIRAGANA.put("ge", "げ");
        ROMAJI_TO_HIRAGANA.put("go", "ご");
        ROMAJI_TO_HIRAGANA.put("za", "ざ");
        ROMAJI_TO_HIRAGANA.put("zi", "じ");
        ROMAJI_TO_HIRAGANA.put("zu", "ず");
        ROMAJI_TO_HIRAGANA.put("ze", "ぜ");
        ROMAJI_TO_HIRAGANA.put("zo", "ぞ");
        ROMAJI_TO_HIRAGANA.put("da", "だ");
        ROMAJI_TO_HIRAGANA.put("di", "ぢ");
        ROMAJI_TO_HIRAGANA.put("du", "づ");
        ROMAJI_TO_HIRAGANA.put("de", "で");
        ROMAJI_TO_HIRAGANA.put("do", "ど");
        ROMAJI_TO_HIRAGANA.put("ba", "ば");
        ROMAJI_TO_HIRAGANA.put("bi", "び");
        ROMAJI_TO_HIRAGANA.put("bu", "ぶ");
        ROMAJI_TO_HIRAGANA.put("be", "べ");
        ROMAJI_TO_HIRAGANA.put("bo", "ぼ");
        ROMAJI_TO_HIRAGANA.put("pa", "ぱ");
        ROMAJI_TO_HIRAGANA.put("pi", "ぴ");
        ROMAJI_TO_HIRAGANA.put("pu", "ぷ");
        ROMAJI_TO_HIRAGANA.put("pe", "ぺ");
        ROMAJI_TO_HIRAGANA.put("po", "ぽ");
        ROMAJI_TO_HIRAGANA.put("va", "ゔぁ");
        ROMAJI_TO_HIRAGANA.put("vi", "ゔぃ");
        ROMAJI_TO_HIRAGANA.put("vu", "ゔ");
        ROMAJI_TO_HIRAGANA.put("ve", "ゔぇ");
        ROMAJI_TO_HIRAGANA.put("vo", "ゔぉ");

        // Single vowels
        ROMAJI_TO_HIRAGANA.put("a", "あ");
        ROMAJI_TO_HIRAGANA.put("i", "い");
        ROMAJI_TO_HIRAGANA.put("u", "う");
        ROMAJI_TO_HIRAGANA.put("e", "え");
        ROMAJI_TO_HIRAGANA.put("o", "お");
    }

    public String matchLongestPrefix(String text, boolean allowTrailingN) {
        lastMatchLength = 0;
        
        if (text == null || text.isEmpty()) {
            return "";
        }

        // Try longest matches first
        for (int len = Math.min(text.length(), 3); len >= 1; len--) {
            String prefix = text.substring(0, len);
            String result = ROMAJI_TO_HIRAGANA.get(prefix);
            if (result != null) {
                lastMatchLength = len;
                return result;
            }
        }

        return "";
    }

    public boolean canResolvePrefix(String text) {
        if (text == null || text.isEmpty()) {
            return true;
        }

        // Check if prefix has any valid romaji match path
        for (int len = Math.min(text.length(), 3); len >= 1; len--) {
            String prefix = text.substring(0, len);
            if (ROMAJI_TO_HIRAGANA.containsKey(prefix)) {
                return true;
            }
        }

        return false;
    }
    
    public int lastMatchLength() {
        return lastMatchLength;
    }
}
