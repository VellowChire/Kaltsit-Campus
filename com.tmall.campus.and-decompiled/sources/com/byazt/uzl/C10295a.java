package com.byazt.uzl;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.security.SecureRandom;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uzl.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 870, 63})
public class C10295a {
    /* JADX INFO: renamed from: vf */
    public static String m50349vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM50347vf = m50347vf();
        String strM50350vf = m50350vf(strM50347vf, 32);
        String strM50344a = m50344a();
        return 3 + strM50347vf + strM50344a + ((strM50350vf == null || strM50344a == null) ? null : C10299vf.m50362vf(str, strM50344a, strM50350vf));
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m50351vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strM50349vf = m50349vf(jSONObject.toString());
                if (!TextUtils.isEmpty(strM50349vf)) {
                    jSONObject2.put("message", strM50349vf);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public static String m50345a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strM50350vf = m50350vf(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strM50350vf == null) ? str : C10299vf.m50361a(str.substring(49), strSubstring, strM50350vf);
    }

    /* JADX INFO: renamed from: vf */
    public static String m50347vf() {
        String strM50348vf = m50348vf(16);
        if (strM50348vf == null || strM50348vf.length() != 32) {
            return null;
        }
        return strM50348vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m50350vf(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    /* JADX INFO: renamed from: a */
    public static String m50344a() {
        String strM50348vf = m50348vf(8);
        if (strM50348vf == null || strM50348vf.length() != 16) {
            return null;
        }
        return strM50348vf;
    }

    /* JADX INFO: renamed from: vf */
    public static String m50348vf(int i) {
        try {
            byte[] bArr = new byte[i];
            m50346t().nextBytes(bArr);
            return C10296dt.m50353vf(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static SecureRandom m50346t() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }
}
