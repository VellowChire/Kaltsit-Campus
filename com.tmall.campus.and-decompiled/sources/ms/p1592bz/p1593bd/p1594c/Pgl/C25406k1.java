package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.TelephonyManager;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.k1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25406k1 {

    /* JADX INFO: renamed from: a */
    static String f78331a;

    /* JADX INFO: renamed from: vf */
    static String f78332vf;

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static synchronized String m86489a(Context context) {
        TelephonyManager telephonyManager;
        String str = f78332vf;
        if (str != null) {
            return C25439v1.m86599vf(str);
        }
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
        if (telephonyManager == null) {
            throw new NullPointerException("null TM");
        }
        Method declaredMethod = telephonyManager.getClass().getDeclaredMethod(new String(pblr.m86547vf("676574537562736372696265724964")), new Class[0]);
        declaredMethod.setAccessible(true);
        f78331a = (String) declaredMethod.invoke(telephonyManager, new Object[0]);
        return C25439v1.m86599vf(f78331a);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: vf */
    public static synchronized String m86490vf(Context context) {
        TelephonyManager telephonyManager;
        String str = f78332vf;
        if (str != null) {
            return C25439v1.m86599vf(str);
        }
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
        if (telephonyManager == null) {
            throw new NullPointerException("null TM");
        }
        Method declaredMethod = telephonyManager.getClass().getDeclaredMethod(new String(pblr.m86547vf("6765744465766963654964")), new Class[0]);
        declaredMethod.setAccessible(true);
        f78332vf = (String) declaredMethod.invoke(telephonyManager, new Object[0]);
        return C25439v1.m86599vf(f78332vf);
    }
}
