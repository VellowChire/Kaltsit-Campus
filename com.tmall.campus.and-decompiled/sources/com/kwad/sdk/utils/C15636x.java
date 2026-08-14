package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.liteapi.encrypt.LiteEncryptUtils;
import com.kwad.sdk.pngencrypt.C15516o;
import com.kwad.sdk.service.ServiceProvider;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.sdk.utils.x */
/* JADX INFO: loaded from: classes5.dex */
public class C15636x {
    private static String sAESKey = "";
    private static String sRSEPrivateKey = "";
    private static String sRSEPublicKey = "";

    /* JADX INFO: renamed from: fU */
    public static String m71441fU(int i) {
        InputStream inputStreamOpen;
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        String str = sAESKey;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (TextUtils.isEmpty(LiteEncryptUtils.KEY_AES)) {
            Log.e(LiteEncryptUtils.TAG, "EncryptUtils getKey get id is error ");
        }
        try {
            try {
                inputStreamOpen = contextM70651Ud.getResources().getAssets().open("ksad_common_encrypt_image.png");
            } catch (Throwable th) {
                Log.e(LiteEncryptUtils.TAG, "EncryptUtils getKey get InputStream from loader is null,  e: " + th);
                inputStreamOpen = null;
            }
            if (inputStreamOpen == null) {
                inputStreamOpen = contextM70651Ud.getAssets().open("ksad_common_encrypt_image.png");
            }
            String key = readKey(LiteEncryptUtils.KEY_AES, inputStreamOpen);
            if (TextUtils.isEmpty(key)) {
                Log.e(LiteEncryptUtils.TAG, "EncryptUtils getKey get encryptedKey is invalid ");
            }
            sAESKey = key;
            return key;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String readKey(String str, InputStream inputStream) {
        String strM70562hu;
        synchronized (C15636x.class) {
            C15516o c15516o = new C15516o(inputStream, true);
            c15516o.m70602Tk();
            strM70562hu = c15516o.m70601Tj().m70562hu(str);
            c15516o.end();
        }
        return strM70562hu;
    }
}
