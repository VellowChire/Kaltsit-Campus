package com.byazt.aka;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.p575oy.C9404mg;
import com.byazt.p575oy.C9413t;
import com.byazt.p575oy.C9421yz;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9826tn;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 524, 2147})
public class DispatchAdSdkInitializerHolder implements InterfaceC9826tn, Function {

    /* JADX INFO: renamed from: a */
    public static C9413t f28409a;

    /* JADX INFO: renamed from: vf */
    public static volatile Object f28410vf;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return getDispatchAdSdkInitializer((Bundle) sparseArray.get(1), sparseArray.get(2));
    }

    @Override // com.byazt.p634rp.InterfaceC9826tn
    public Object getDispatchAdSdkInitializer(Bundle bundle, Object obj) {
        C9413t c9413t = (C9413t) obj;
        f28409a = c9413t;
        if (f28410vf == null) {
            synchronized (DispatchAdSdkInitializerHolder.class) {
                try {
                    if (f28410vf == null) {
                        f28410vf = new C7002l(bundle, c9413t);
                    }
                } finally {
                }
            }
        }
        return f28410vf;
    }

    public static C9421yz getCsjManger() {
        C9413t c9413t = f28409a;
        if (c9413t != null) {
            return c9413t.getManager();
        }
        return null;
    }

    public static boolean isInitSuccess() {
        C9413t c9413t = f28409a;
        return c9413t != null && c9413t.isInitSuccess();
    }

    public static C9404mg getCsjLoader(Context context) {
        if (getCsjManger() != null) {
            return getCsjManger().createLoader(context);
        }
        return null;
    }
}
