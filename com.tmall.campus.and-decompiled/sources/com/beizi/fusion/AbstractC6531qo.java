package com.beizi.fusion;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.beizi.fusion.qo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6531qo {

    /* JADX INFO: renamed from: com.beizi.fusion.qo$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class a extends ClickableSpan {

        /* JADX INFO: renamed from: a */
        private final String f25960a;

        /* JADX INFO: renamed from: b */
        private final String f25961b;

        public a(String str, String str2) {
            this.f25960a = str;
            this.f25961b = str2;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor(this.f25961b));
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m24030a(String str, double d) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException unused) {
            }
        }
        return d;
    }

    /* JADX INFO: renamed from: b */
    public static String m24038b(String str) {
        try {
            String path = new URL(str).getPath();
            return path.substring(path.lastIndexOf("/") + 1);
        } catch (MalformedURLException unused) {
            if (!str.contains("?")) {
                return str.substring(str.lastIndexOf("/") + 1);
            }
            String strSubstring = str.substring(0, str.indexOf("?"));
            return strSubstring.substring(strSubstring.lastIndexOf("/") + 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m24039c(String str) {
        String strM24038b = m24038b(str);
        return strM24038b.contains(".") ? strM24038b.substring(strM24038b.lastIndexOf(".") + 1) : strM24038b;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m24040d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return AbstractC6639ul.m24779a(str, "#[a-fA-F\\d]{6}") || AbstractC6639ul.m24779a(str, "#[a-fA-F\\d]{8}");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m24041e(String str) {
        try {
            new URL(str);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m24042f(String str) {
        return !TextUtils.isEmpty(str) && str.contains("%");
    }

    /* JADX INFO: renamed from: g */
    public static double m24043g(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: h */
    public static float m24044h(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m24045i(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public static long m24046j(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: k */
    public static float m24047k(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("%")) {
            return 0.0f;
        }
        return m24044h(str.substring(0, str.indexOf("%")).trim()) / 100.0f;
    }

    /* JADX INFO: renamed from: a */
    public static String m24033a(long j, String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date(j));
    }

    /* JADX INFO: renamed from: a */
    public static String m24032a(long j) {
        return m24033a(j, "yyyy-MM-dd HH:MM:SS");
    }

    /* JADX INFO: renamed from: a */
    public static String m24036a(List list, String str) {
        if (list == null || list.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(((InterfaceC6253hd) it.next()).toJsonString());
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        if (sb.length() > 1) {
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static Set m24037a(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((InterfaceC6253hd) it.next()).toJsonString());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public static String m24034a(String str) {
        if (str.isEmpty()) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static SpannableString m24031a(String str, a... aVarArr) {
        SpannableString spannableString = new SpannableString(str);
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                int iIndexOf = str.indexOf(aVar.f25960a);
                spannableString.setSpan(aVar, iIndexOf, aVar.f25960a.length() + iIndexOf, 33);
            }
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: a */
    public static String m24035a(String str, boolean z) {
        return (z && str.startsWith("http://")) ? str.replace("http://", "https://") : str;
    }
}
