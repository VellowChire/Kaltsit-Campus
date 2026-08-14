package com.p1450ta.audid.store;

import android.text.TextUtils;
import com.p1450ta.audid.utils.RC4;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.android.utils.Base64;

/* JADX INFO: loaded from: classes6.dex */
public class UtdidContentUtil {
    public static String getEncodedContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(Base64.encode(RC4.rc4(str.getBytes()), 2), "UTF-8");
        } catch (Exception e) {
            UtdidLogger.m78450e("", e, new Object[0]);
            return "";
        }
    }
}
