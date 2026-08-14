package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.br */
/* JADX INFO: loaded from: classes5.dex */
public class C12941br {

    /* JADX INFO: renamed from: a */
    private static String f54313a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: a */
    public static synchronized String m58347a(Context context) {
        if (!TextUtils.isEmpty(f54313a)) {
            return f54313a;
        }
        C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
        boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
        boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
        String strM58349a = C12942bs.m58349a(context, C12981dd.m58492a(context));
        if (!TextUtils.isEmpty(strM58349a)) {
            f54313a = strM58349a;
            return strM58349a;
        }
        String strM58222c = "";
        String strM58228f = "";
        if (zM58613e || zM58613e2) {
            strM58222c = C12929bf.m58222c(context);
            strM58228f = C12929bf.m58228f(context);
        }
        String str = (TextUtils.isEmpty(strM58222c) || strM58222c.startsWith("RISK")) ? "0" : strM58222c;
        String strM58323a = new C12935bl(context).m58323a(m58348a(context, strM58222c, strM58228f).toUpperCase() + "|" + new StringBuffer(str).reverse().toString().toUpperCase(), C12930bg.f54281u);
        if (!TextUtils.isEmpty(strM58323a)) {
            C12942bs.m58350a(strM58323a, context, C12981dd.m58492a(context));
            f54313a = strM58323a;
            return strM58323a;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m58348a(Context context, String str, String str2) {
        String packageName;
        try {
            String string = UUID.randomUUID().toString();
            if (context == null) {
                packageName = "";
            } else {
                packageName = context.getPackageName();
            }
            String strM58583a = C12994f.m58583a(str + str2 + packageName + string);
            return TextUtils.isEmpty(strM58583a) ? "" : strM58583a;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m58346a(int i) {
        StringBuilder sb = new StringBuilder();
        if (i < 3) {
            i = 3;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            int iNextInt = secureRandom.nextInt(3);
            if (iNextInt == 0) {
                sb.append(secureRandom.nextInt(10));
            } else if (iNextInt == 1) {
                sb.append((char) (secureRandom.nextInt(25) + 65));
            } else if (iNextInt == 2) {
                sb.append((char) (secureRandom.nextInt(25) + 97));
            }
        }
        return sb.toString();
    }
}
