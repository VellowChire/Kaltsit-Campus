package com.byazt.p817zn;

import android.annotation.SuppressLint;
import com.byazt.p505ln.C8806c;
import com.byazt.p575oy.C9390c;
import com.byazt.p613qr.C9652dt;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;

/* JADX INFO: renamed from: com.byazt.zn.n */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 48})
public final class C11133n {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f51049vf = false;

    /* JADX INFO: renamed from: com.byazt.zn.n$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 105})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        @SuppressLint({"StaticFieldLeak"})
        public static final C9652dt.vf f51050vf = C11133n.m54443dt();
    }

    /* JADX INFO: renamed from: a */
    public static int m54441a() {
        return 3;
    }

    /* JADX INFO: renamed from: a */
    private static String m54442a(String str) {
        if (f51049vf || C8806c.m40980vf(C9390c.getContext())) {
            return str;
        }
        return str + C8806c.m40977a(C9390c.getContext());
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceSharedPreferencesC9951i m54445vf(String str) {
        return vf.f51050vf.m46171vf(m54442a(str)).m46173vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m54446vf() {
        f51049vf = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static C9652dt.vf m54443dt() {
        C10674z c10674zM44357a = C9390c.m44357a();
        c10674zM44357a.m52363qw();
        return new C9652dt.vf().m46170vf(C9390c.getContext()).m46169vf(1).m46168a(c10674zM44357a.m52433yu()).m46172vf(f51049vf);
    }
}
