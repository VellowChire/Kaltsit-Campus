package com.byazt.aka;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9421yz;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.aka.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 63})
public class C6997a {
    /* JADX INFO: renamed from: vf */
    public static int m26889vf() {
        return C9414td.f41929dt;
    }

    /* JADX INFO: renamed from: a */
    public static C9421yz m26885a() {
        return DispatchAdSdkInitializerHolder.getCsjManger();
    }

    /* JADX INFO: renamed from: t */
    public static String m26888t() {
        return C9414td.f41932i;
    }

    /* JADX INFO: renamed from: dt */
    public static String m26886dt() {
        return "7.6.1.1";
    }

    /* JADX INFO: renamed from: i */
    public static boolean m26887i() {
        return DispatchAdSdkInitializerHolder.isInitSuccess();
    }

    /* JADX INFO: renamed from: vf */
    public static void m26890vf(int i) {
        C9421yz c9421yzM26885a = m26885a();
        if (c9421yzM26885a != null) {
            c9421yzM26885a.setThemeStatus(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26891vf(boolean z) {
        C9421yz c9421yzM26885a = m26885a();
        if (c9421yzM26885a == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_paid", z);
        if (bundle.keySet().isEmpty()) {
            return;
        }
        c9421yzM26885a.getExtra(SparseArray.class, bundle);
    }
}
