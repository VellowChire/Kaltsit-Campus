package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Locale;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes5.dex */
public class EncodeUtil {
    private static final String TAG = "EncodeUtil";

    /* JADX INFO: renamed from: f */
    private static final char[] f53928f = {DinamicTokenizer.TokenCMA, '.', '-'};

    /* JADX INFO: renamed from: g */
    private static final String[] f53929g = new String[256];

    static {
        for (char c = 0; c < 255; c = (char) (c + 1)) {
            if ((c < '0' || c > '9') && ((c < 'A' || c > 'Z') && (c < 'a' || c > 'z'))) {
                f53929g[c] = m57562b(c).intern();
            } else {
                f53929g[c] = null;
            }
        }
    }

    public static String encodeForJavaScript(String str) {
        return encodeForJavaScript(str, f53928f);
    }

    public static String encodeForJavaScript(String str, char[] cArr) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return m57560a(cArr, str);
        } catch (Exception e) {
            Log.e(TAG, "encode js: " + e.getMessage());
            return "";
        }
    }

    public static String decodeForJavaScript(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            C12783a c12783a = new C12783a(str);
            while (c12783a.hasNext()) {
                Character chM57557a = m57557a(c12783a);
                if (chM57557a != null) {
                    sb.append(chM57557a);
                } else {
                    sb.append(c12783a.m57615b());
                }
            }
            return sb.toString();
        } catch (Exception e) {
            Log.e(TAG, "decode js: " + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m57560a(char[] cArr, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(m57559a(cArr, Character.valueOf(str.charAt(i))));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m57559a(char[] cArr, Character ch) {
        if (m57561a(ch.charValue(), cArr)) {
            return "" + ch;
        }
        if (m57558a(ch.charValue()) == null) {
            return "" + ch;
        }
        String hexString = Integer.toHexString(ch.charValue());
        if (ch.charValue() < 256) {
            return "\\x" + "00".substring(hexString.length()) + hexString.toUpperCase(Locale.ENGLISH);
        }
        return "\\u" + "0000".substring(hexString.length()) + hexString.toUpperCase(Locale.ENGLISH);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57561a(char c, char[] cArr) {
        for (char c2 : cArr) {
            if (c == c2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static String m57558a(char c) {
        if (c < 255) {
            return f53929g[c];
        }
        return m57562b(c);
    }

    /* JADX INFO: renamed from: b */
    private static String m57562b(char c) {
        return Integer.toHexString(c);
    }

    /* JADX INFO: renamed from: a */
    private static Character m57557a(C12783a c12783a) {
        c12783a.m57620f();
        Character chM57615b = c12783a.m57615b();
        if (chM57615b == null) {
            c12783a.reset();
            return null;
        }
        if (chM57615b.charValue() != '\\') {
            c12783a.reset();
            return null;
        }
        Character chM57615b2 = c12783a.m57615b();
        if (chM57615b2 == null) {
            c12783a.reset();
            return null;
        }
        if (chM57615b2.charValue() == 'b') {
            return '\b';
        }
        if (chM57615b2.charValue() == 't') {
            return '\t';
        }
        if (chM57615b2.charValue() == 'n') {
            return '\n';
        }
        if (chM57615b2.charValue() == 'v') {
            return (char) 11;
        }
        if (chM57615b2.charValue() == 'f') {
            return '\f';
        }
        if (chM57615b2.charValue() == 'r') {
            return '\r';
        }
        if (chM57615b2.charValue() == '\"') {
            return Character.valueOf(Typography.quote);
        }
        if (chM57615b2.charValue() == '\'') {
            return Character.valueOf(DinamicTokenizer.TokenSQ);
        }
        if (chM57615b2.charValue() == '\\') {
            return Character.valueOf(DinamicTokenizer.TokenESC);
        }
        int i = 0;
        if (Character.toLowerCase(chM57615b2.charValue()) == 'x') {
            StringBuilder sb = new StringBuilder();
            while (i < 2) {
                Character chM57616c = c12783a.m57616c();
                if (chM57616c != null) {
                    sb.append(chM57616c);
                    i++;
                } else {
                    c12783a.reset();
                    return null;
                }
            }
            try {
                int i2 = Integer.parseInt(sb.toString(), 16);
                if (Character.isValidCodePoint(i2)) {
                    return Character.valueOf((char) i2);
                }
            } catch (NumberFormatException unused) {
                c12783a.reset();
                return null;
            }
        } else if (Character.toLowerCase(chM57615b2.charValue()) == 'u') {
            StringBuilder sb2 = new StringBuilder();
            while (i < 4) {
                Character chM57616c2 = c12783a.m57616c();
                if (chM57616c2 != null) {
                    sb2.append(chM57616c2);
                    i++;
                } else {
                    c12783a.reset();
                    return null;
                }
            }
            try {
                int i3 = Integer.parseInt(sb2.toString(), 16);
                if (Character.isValidCodePoint(i3)) {
                    return Character.valueOf((char) i3);
                }
            } catch (NumberFormatException unused2) {
                c12783a.reset();
                return null;
            }
        } else if (C12783a.m57612c(chM57615b2)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(chM57615b2);
            Character chM57615b3 = c12783a.m57615b();
            if (!C12783a.m57612c(chM57615b3)) {
                c12783a.m57614a(chM57615b3);
            } else {
                sb3.append(chM57615b3);
                Character chM57615b4 = c12783a.m57615b();
                if (!C12783a.m57612c(chM57615b4)) {
                    c12783a.m57614a(chM57615b4);
                } else {
                    sb3.append(chM57615b4);
                }
            }
            try {
                int i4 = Integer.parseInt(sb3.toString(), 8);
                if (Character.isValidCodePoint(i4)) {
                    return Character.valueOf((char) i4);
                }
            } catch (NumberFormatException unused3) {
                c12783a.reset();
                return null;
            }
        }
        return chM57615b2;
    }
}
