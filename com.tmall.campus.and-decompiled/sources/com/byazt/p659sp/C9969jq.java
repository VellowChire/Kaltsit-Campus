package com.byazt.p659sp;

import android.content.Context;
import android.os.Build;
import com.byazt.p554nw.C9254vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.jq */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 181})
public final class C9969jq {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC9962cz m48123vf(Context context) {
        if (C9254vf.m43658jq()) {
            return new C9961cp(new C9982ww());
        }
        if (C9254vf.m43669tn() && C9982ww.m48163vf()) {
            return new C9982ww();
        }
        if (C9974ot.m48134vf()) {
            return new C9974ot(context);
        }
        if (C9254vf.m43660l() && C9254vf.m43659ju()) {
            return new C9966g();
        }
        if (C9254vf.m43660l() && !C9254vf.m43659ju()) {
            return new C9971l();
        }
        if (C9254vf.m43672vf(context) || C9254vf.m43660l()) {
            return new C9966g();
        }
        if (C9254vf.m43650cp()) {
            return new C9961cp();
        }
        if (C9254vf.m43663ot()) {
            return new C9967h();
        }
        if (Build.VERSION.SDK_INT > 28) {
            if (C9254vf.m43664p()) {
                return new C9964e();
            }
            if (C9254vf.m43665pw()) {
                return new C9972lg();
            }
            if (C9254vf.m43653e()) {
                return new C9970ju();
            }
            if (C9254vf.m43674ww()) {
                return new C9980vf();
            }
            C9981w c9981w = new C9981w(context);
            return c9981w.mo48100a(context) ? c9981w : new C9968i();
        }
        if (C9254vf.m43656h() || !C9966g.m48114vf(context)) {
            return null;
        }
        return new C9966g();
    }
}
