package com.byazt.p505ln;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tzw.C10188vf;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ln.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 16})
public class C8831vf {

    /* JADX INFO: renamed from: com.byazt.ln.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 236, 303})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final Random f39201vf = C8831vf.m41162t();
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m41167vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return m41166vf(jSONObject.toString());
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m41166vf(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String strM41160a = m41160a(str);
                if (!TextUtils.isEmpty(strM41160a)) {
                    jSONObject.put("message", strM41160a);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static String m41160a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM41163vf = m41163vf();
        String strM41165vf = m41165vf(strM41163vf, 32);
        String strM41159a = m41159a();
        return 3 + strM41163vf + strM41159a + ((strM41165vf == null || strM41159a == null) ? null : C10188vf.m49748vf(str, strM41159a, strM41165vf));
    }

    /* JADX INFO: renamed from: t */
    public static String m41161t(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strM41165vf = m41165vf(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strM41165vf == null) ? str : C10188vf.m49747a(str.substring(49), strSubstring, strM41165vf);
    }

    /* JADX INFO: renamed from: vf */
    public static String m41163vf() {
        String strM41164vf = m41164vf(16);
        if (strM41164vf == null || strM41164vf.length() != 32) {
            return null;
        }
        return strM41164vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m41165vf(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    /* JADX INFO: renamed from: a */
    public static String m41159a() {
        String strM41164vf = m41164vf(8);
        if (strM41164vf == null || strM41164vf.length() != 16) {
            return null;
        }
        return strM41164vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m41164vf(int i) {
        try {
            byte[] bArr = new byte[i];
            vf.f39201vf.nextBytes(bArr);
            return C8832w.m41170vf(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static Random m41162t() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }
}
