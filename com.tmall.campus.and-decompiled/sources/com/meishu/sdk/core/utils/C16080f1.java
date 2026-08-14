package com.meishu.sdk.core.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.meishu.sdk.core.AdSdk;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.f1 */
/* JADX INFO: compiled from: SPEncryptUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16080f1 {

    /* JADX INFO: renamed from: a */
    public static final Charset f60195a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static String m71888a(String str, String str2) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            string = AdSdk.getSharedPreferences().getString(str, null);
            try {
                if (!TextUtils.isEmpty(string)) {
                    string = new String(Base64.decode(string, 0), f60195a);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static void m71889b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            AdSdk.getSharedPreferences().edit().putString(str, Base64.encodeToString(str2.getBytes(f60195a), 0)).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
