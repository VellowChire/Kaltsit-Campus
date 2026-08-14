package com.anythink.core.common.p202v;

import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.UUID;

/* JADX INFO: renamed from: com.anythink.core.common.v.af */
/* JADX INFO: loaded from: classes2.dex */
public final class C5175af {
    /* JADX INFO: renamed from: a */
    private static String m14325a(String str, String str2) {
        int length = str.length();
        int length2 = str2.length();
        if (length == length2) {
            return str;
        }
        int iAbs = Math.abs(length2 - length);
        StringBuilder sb = new StringBuilder(str);
        for (int i = 0; i < iAbs; i++) {
            sb.append(TextNode.PADDING_TEXT);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14326a(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m14328c(String str) {
        return str.matches("[\\u4e00-\\u9fa5]+");
    }

    /* JADX INFO: renamed from: a */
    public static String m14324a(String str) {
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] + 4);
        }
        return new String(bytes);
    }

    /* JADX INFO: renamed from: b */
    public static String m14327b(String str) {
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] - 3);
        }
        return new String(bytes);
    }

    /* JADX INFO: renamed from: a */
    private static String m14323a() {
        String string = UUID.randomUUID().toString();
        try {
            return C5200n.m14597a(string);
        } catch (Exception e) {
            e.printStackTrace();
            return string;
        }
    }
}
