package com.byazt.p480kh;

import android.content.Context;
import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7083i;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8820mg;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.uwb.InterfaceC10281mj;

/* JADX INFO: renamed from: com.byazt.kh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.FORBID_BACKGROUND_EXCEPTION, 16})
public abstract class AbstractC8614vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC10281mj f38222a;

    /* JADX INFO: renamed from: vf */
    public Context f38226vf;

    /* JADX INFO: renamed from: t */
    public boolean f38225t = true;

    /* JADX INFO: renamed from: dt */
    public int f38223dt = 0;

    /* JADX INFO: renamed from: i */
    public boolean f38224i = false;

    /* JADX INFO: renamed from: t */
    public abstract boolean mo39899t();

    /* JADX INFO: renamed from: vf */
    public void m39936vf(Context context) {
        this.f38226vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m39937vf(InterfaceC10281mj interfaceC10281mj) {
        this.f38222a = interfaceC10281mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m39938vf(boolean z) {
        this.f38225t = z;
    }

    /* JADX INFO: renamed from: a */
    public void m39934a(boolean z) {
        this.f38224i = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m39939vf() {
        Context context;
        if (this.f38222a == null || (context = this.f38226vf) == null) {
            this.f38223dt = 10;
            return true;
        }
        if (!this.f38225t) {
            return false;
        }
        if (C8816jq.m41020t(context) == 0) {
            try {
                C8820mg.m41054vf(this.f38226vf, "\"无网络，请稍后再试\"", 0);
            } catch (Throwable unused) {
            }
        }
        boolean zMo39899t = mo39899t();
        if (zMo39899t) {
            C8615w.f38230vf = true;
            C8615w.f38229t = true;
        }
        return zMo39899t;
    }

    /* JADX INFO: renamed from: a */
    public int m39933a() {
        return this.f38223dt;
    }

    /* JADX INFO: renamed from: dt */
    public int m39935dt() {
        int iM41020t = C8816jq.m41020t(this.f38226vf);
        InterfaceC10281mj interfaceC10281mj = this.f38222a;
        if (interfaceC10281mj == null) {
            return -1;
        }
        int iM27623dt = C7063c.m27623dt(interfaceC10281mj.mo28414u_());
        if (iM27623dt == -1) {
            return !C9420y.m44864qa().m44935t(iM41020t) ? 11 : -1;
        }
        if (iM27623dt == 0) {
            return -1;
        }
        if (iM27623dt == 2) {
            return iM41020t != 4 ? 12 : -1;
        }
        if (iM27623dt == 3) {
            return 13;
        }
        if (C9420y.m44864qa().m44935t(iM41020t)) {
            return -1;
        }
        C7083i c7083iMo28284lg = this.f38222a.mo28284lg();
        return ((c7083iMo28284lg == null || c7083iMo28284lg.m28040mj() <= 0) ? 104857600 : c7083iMo28284lg.m28040mj()) > C7063c.m27628i(this.f38222a.mo28414u_()) ? 14 : -1;
    }
}
