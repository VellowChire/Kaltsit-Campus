package io.noties.markwon.html.jsoup.helper;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class Normalizer {
    public static String lowerCase(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static String normalize(String str) {
        return lowerCase(str).trim();
    }
}
