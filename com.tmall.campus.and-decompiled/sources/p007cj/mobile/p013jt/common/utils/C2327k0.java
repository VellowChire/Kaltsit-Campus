package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import p007cj.mobile.p013jt.common.cryptor.AbstractC2146b;
import p007cj.mobile.p013jt.common.cryptor.C2147c;
import p007cj.mobile.p013jt.common.cryptor.C2148d;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2327k0 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1525a(Context context, Intent intent) {
        char c;
        String str;
        String strM1314a;
        if (context == null) {
            return false;
        }
        try {
            str = (String) Class.forName(C2329l.m1527a("UQwGFlYMBhYKEEhyFF4PVg==")).getField(C2329l.m1527a("cjAjKn0=")).get(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                byte[] bArrM1528a = C2329l.m1528a(str.toLowerCase().getBytes("UTF-8"), C2329l.m1526a().getBytes("UTF-8"));
                byte[] bArr = C2148d.f3011a;
                strM1314a = new C2147c(false, true).m1314a(bArrM1528a);
            } catch (Exception e2) {
                e2.printStackTrace();
                strM1314a = "";
            }
            c = "SAsDC1QM".equals(strM1314a) ? (char) 2 : (char) 1;
        }
        try {
            Method method = Intent.class.getMethod(m1524a("UlQBdQlWXkI="), Integer.TYPE);
            Object[] objArr = {805339136};
            if (c == 2) {
                method.invoke(intent, objArr);
                Method method2 = Context.class.getMethod(m1524a("QEQEQRF2WkVaRF0QUAAW"), Intent[].class);
                Object objNewInstance = Array.newInstance((Class<?>) Intent.class, 1);
                Array.set(objNewInstance, 0, intent);
                method2.invoke(context, objNewInstance);
            } else {
                Intent intent2 = (Intent) Intent.class.getMethod(m1524a("UEIAUhFSellcXUcBSw=="), Intent.class, CharSequence.class).invoke(null, intent, "");
                method.invoke(intent2, objArr);
                Context.class.getMethod(m1524a("QEQEQRF2WkVaRF0QQA=="), Intent.class).invoke(context, intent2);
            }
            return true;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m1524a(String str) {
        try {
            String strM1529b = C2329l.m1529b();
            byte[] bArr = C2148d.f3011a;
            byte[] bArrM1313a = AbstractC2146b.m1313a(str);
            return bArrM1313a == null ? "" : new String(C2329l.m1528a(bArrM1313a, strM1529b.getBytes("UTF-8")), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
