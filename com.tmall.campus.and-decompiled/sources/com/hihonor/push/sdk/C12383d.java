package com.hihonor.push.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.android.weex_framework.util.AtomString;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.hihonor.push.sdk.d */
/* JADX INFO: loaded from: classes4.dex */
public class C12383d {

    /* JADX INFO: renamed from: a */
    public static volatile C12397h1 f52656a;

    /* JADX INFO: renamed from: b */
    public static final C12383d f52657b = new C12383d();

    /* JADX INFO: renamed from: a */
    public final void m56049a(Context context) {
        if (f52656a == null) {
            f52656a = new C12397h1(context, AtomString.ATOM_EXT_push);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m56051b(Context context) {
        String str;
        try {
            m56049a(context);
            str = "";
            SharedPreferences sharedPreferences = f52656a.f52687a;
            if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
                SharedPreferences sharedPreferences2 = f52656a.f52687a;
                if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                    f52656a.m56058a("key_push_token");
                } else {
                    SharedPreferences sharedPreferences3 = f52656a.f52687a;
                    String string = sharedPreferences3 != null ? sharedPreferences3.getString("key_push_token", "") : "";
                    SharedPreferences sharedPreferences4 = f52656a.f52687a;
                    byte[] bArrDecode = Base64.decode(sharedPreferences4 != null ? sharedPreferences4.getString("key_aes_gcm", "") : "", 0);
                    String str2 = "";
                    if (!TextUtils.isEmpty(string) && bArrDecode != null && bArrDecode.length >= 16) {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            String strSubstring = string.substring(0, 24);
                            String strSubstring2 = string.substring(24);
                            if (!TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strSubstring2)) {
                                cipher.init(2, secretKeySpec, new GCMParameterSpec(128, C12376b.m56035a(strSubstring)));
                                str2 = new String(cipher.doFinal(C12376b.m56035a(strSubstring2)), StandardCharsets.UTF_8);
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                    if (TextUtils.isEmpty(str2)) {
                        f52656a.m56058a("key_aes_gcm");
                        f52656a.m56058a("key_push_token");
                    } else {
                        str = str2;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m56050a(Context context, String str) {
        byte[] bArr;
        byte[] bArr2;
        try {
            m56049a(context);
            if (TextUtils.isEmpty(str)) {
                f52656a.m56058a("key_push_token");
            } else {
                String strM56031a = C12376b.m56031a(context, context.getPackageName());
                byte[] bArrM56035a = C12376b.m56035a("EA23F5B8C7577CDC744ABD1C6D7E143D5123F8F282BF4E7853C1EC86BD2EDD22");
                byte[] bArrM56035a2 = C12376b.m56035a(strM56031a);
                try {
                    bArr = new byte[32];
                    new SecureRandom().nextBytes(bArr);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                String strEncodeToString = Base64.encodeToString(C12376b.m56037a(C12376b.m56036a(C12376b.m56037a(C12376b.m56036a(bArrM56035a, -4), bArrM56035a2), 6), bArr), 0);
                boolean zM56059a = f52656a.m56059a("key_aes_gcm", strEncodeToString);
                byte[] bArrDecode = Base64.decode(strEncodeToString, 0);
                String str2 = "";
                if (!TextUtils.isEmpty(str) && bArrDecode != null && bArrDecode.length >= 16) {
                    try {
                        try {
                            bArr2 = new byte[12];
                            new SecureRandom().nextBytes(bArr2);
                        } catch (Exception unused2) {
                            bArr2 = new byte[0];
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, "AES");
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr2));
                        byte[] bArrDoFinal = cipher.doFinal(bytes);
                        if (bArrDoFinal != null && bArrDoFinal.length != 0) {
                            str2 = C12376b.m56032a(bArr2) + C12376b.m56032a(bArrDoFinal);
                        }
                    } catch (GeneralSecurityException e) {
                        e.getMessage();
                    }
                }
                if (zM56059a && !TextUtils.isEmpty(str2)) {
                    f52656a.m56059a("key_push_token", str2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
