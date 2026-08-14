package com.byazt.p659sp;

import android.content.Context;
import com.byazt.p600qa.C9549fo;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.sp.ww */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 30})
public final class C9982ww implements InterfaceC9962cz {

    /* JADX INFO: renamed from: a */
    public static Class<?> f44901a;

    /* JADX INFO: renamed from: t */
    public static Method f44902t;

    /* JADX INFO: renamed from: vf */
    public static Object f44903vf;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f44901a = cls;
            f44903vf = cls.newInstance();
            f44902t = f44901a.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            C9549fo.m45786vf("Api#static reflect exception! " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48163vf() {
        return (f44901a == null || f44903vf == null || f44902t == null) ? false : true;
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public boolean mo48100a(Context context) {
        return m48163vf();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(Context context) {
        try {
            InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
            vfVar.f44846a = m48162vf(context, f44902t);
            return vfVar;
        } catch (Exception e) {
            C9549fo.m45788vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m48162vf(Context context, Method method) {
        Object obj = f44903vf;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
