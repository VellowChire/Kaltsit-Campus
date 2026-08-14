package com.byazt.p551nt;

import android.text.TextUtils;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nt.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 15})
public class C9243t {

    /* JADX INFO: renamed from: vf */
    public static final Random f41049vf = new SecureRandom();

    /* JADX INFO: renamed from: vf */
    public static JSONObject m43601vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strM43599vf = m43599vf(jSONObject.toString());
                if (!TextUtils.isEmpty(strM43599vf)) {
                    jSONObject2.put("message", strM43599vf);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable th) {
                C8651a.m40008vf(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m43599vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM43597vf = m43597vf();
        String strM43600vf = m43600vf(strM43597vf, 32);
        String strM43596a = m43596a();
        return 3 + strM43597vf + strM43596a + ((strM43600vf == null || strM43596a == null) ? null : C9246vf.m43610vf(str, strM43596a, strM43600vf));
    }

    /* JADX INFO: renamed from: vf */
    public static String m43597vf() {
        String strM43598vf = m43598vf(16);
        if (strM43598vf == null || strM43598vf.length() != 32) {
            return null;
        }
        return strM43598vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m43600vf(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    /* JADX INFO: renamed from: a */
    public static String m43596a() {
        String strM43598vf = m43598vf(8);
        if (strM43598vf == null || strM43598vf.length() != 16) {
            return null;
        }
        return strM43598vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m43598vf(int i) {
        try {
            byte[] bArr = new byte[i];
            f41049vf.nextBytes(bArr);
            return C9251z.m43642vf(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
