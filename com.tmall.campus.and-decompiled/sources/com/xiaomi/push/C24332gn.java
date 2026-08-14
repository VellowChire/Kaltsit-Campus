package com.xiaomi.push;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.Random;

/* JADX INFO: renamed from: com.xiaomi.push.gn */
/* JADX INFO: loaded from: classes8.dex */
public class C24332gn {

    /* JADX INFO: renamed from: a */
    public static final char[] f76824a = "&quot;".toCharArray();

    /* JADX INFO: renamed from: b */
    public static final char[] f76825b = "&apos;".toCharArray();

    /* JADX INFO: renamed from: c */
    public static final char[] f76826c = "&amp;".toCharArray();

    /* JADX INFO: renamed from: d */
    public static final char[] f76827d = "&lt;".toCharArray();

    /* JADX INFO: renamed from: e */
    public static final char[] f76828e = "&gt;".toCharArray();

    /* JADX INFO: renamed from: a */
    public static Random f76823a = new Random();

    /* JADX INFO: renamed from: f */
    public static char[] f76829f = "0123456789abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* JADX INFO: renamed from: a */
    public static String m85049a(int i) {
        if (i < 1) {
            return null;
        }
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = f76829f[f76823a.nextInt(71)];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static String m85050a(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        StringBuilder sb = new StringBuilder((int) (((double) length) * 1.3d));
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char c = charArray[i];
            if (c <= '>') {
                if (c == '<') {
                    if (i > i2) {
                        sb.append(charArray, i2, i - i2);
                    }
                    i2 = i + 1;
                    sb.append(f76827d);
                } else if (c == '>') {
                    if (i > i2) {
                        sb.append(charArray, i2, i - i2);
                    }
                    i2 = i + 1;
                    sb.append(f76828e);
                } else if (c == '&') {
                    if (i > i2) {
                        sb.append(charArray, i2, i - i2);
                    }
                    int i3 = i + 5;
                    if (length <= i3 || charArray[i + 1] != '#' || !Character.isDigit(charArray[i + 2]) || !Character.isDigit(charArray[i + 3]) || !Character.isDigit(charArray[i + 4]) || charArray[i3] != ';') {
                        i2 = i + 1;
                        sb.append(f76826c);
                    }
                } else if (c == '\"') {
                    if (i > i2) {
                        sb.append(charArray, i2, i - i2);
                    }
                    i2 = i + 1;
                    sb.append(f76824a);
                } else if (c == '\'') {
                    if (i > i2) {
                        sb.append(charArray, i2, i - i2);
                    }
                    i2 = i + 1;
                    sb.append(f76825b);
                }
            }
            i++;
        }
        if (i2 == 0) {
            return str;
        }
        if (i > i2) {
            sb.append(charArray, i2, i - i2);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final String m85051a(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(str2, 0);
        if (iIndexOf < 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        char[] charArray2 = str3.toCharArray();
        int length = str2.length();
        StringBuilder sb = new StringBuilder(charArray.length);
        sb.append(charArray, 0, iIndexOf);
        sb.append(charArray2);
        int i = iIndexOf + length;
        while (true) {
            int iIndexOf2 = str.indexOf(str2, i);
            if (iIndexOf2 <= 0) {
                sb.append(charArray, i, charArray.length - i);
                return sb.toString();
            }
            sb.append(charArray, i, iIndexOf2 - i);
            sb.append(charArray2);
            i = iIndexOf2 + length;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m85052a(byte[] bArr) {
        return String.valueOf(C24201bk.m84186a(bArr));
    }

    /* JADX INFO: renamed from: b */
    public static final String m85053b(String str) {
        return m85051a(m85051a(m85051a(m85051a(m85051a(str, "&lt;", "<"), "&gt;", ">"), "&quot;", "\""), "&apos;", DXBindingXConstant.SINGLE_QUOTE), "&amp;", "&");
    }
}
