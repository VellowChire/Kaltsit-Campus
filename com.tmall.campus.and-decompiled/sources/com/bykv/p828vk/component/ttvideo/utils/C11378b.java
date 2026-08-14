package com.bykv.p828vk.component.ttvideo.utils;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Random;

/* JADX INFO: renamed from: com.bykv.vk.component.ttvideo.utils.b */
/* JADX INFO: loaded from: classes4.dex */
public class C11378b {
    /* JADX INFO: renamed from: a */
    public static String m55299a(String str) {
        String str2 = new String();
        if (str != null) {
            str2 = str2 + str;
        }
        return Base64.encodeToString(((str2 + new Random().nextInt()) + System.currentTimeMillis()).getBytes(), 2);
    }

    /* JADX INFO: renamed from: b */
    public static String m55300b(String str) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append("T");
        }
        sb.append(Long.toString(System.currentTimeMillis()));
        sb.append("T");
        sb.append(Integer.toString((int) (Math.random() * 65535.0d)));
        return sb.toString();
    }
}
