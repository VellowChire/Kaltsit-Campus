package com.byazt.p480kh;

import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.p271az.C7063c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.FORBID_BACKGROUND_EXCEPTION, 63})
public class C8610a extends AbstractC8614vf {

    /* JADX INFO: renamed from: w */
    public boolean f38200w = false;

    /* JADX INFO: renamed from: mj */
    public int f38199mj = 0;

    /* JADX INFO: renamed from: y */
    public int f38201y = -1;

    /* JADX INFO: renamed from: t */
    public void m39898t(boolean z) {
        this.f38200w = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m39900vf(int i) {
        this.f38199mj = i;
    }

    @Override // com.byazt.p480kh.AbstractC8614vf
    /* JADX INFO: renamed from: t */
    public boolean mo39899t() {
        this.f38223dt = 1;
        boolean z = C8615w.f38228dt;
        int iM27639vf = C7063c.m27639vf(this.f38222a.mo28414u_());
        if (z) {
            iM27639vf = 0;
            C8615w.f38228dt = false;
        }
        if (this.f38224i) {
            return m39897i();
        }
        if (this.f38200w) {
            int i = this.f38199mj;
            if (i == 2) {
                return m39897i();
            }
            if (iM27639vf == 2 && i == 1) {
                return m39897i();
            }
        }
        if (iM27639vf == 0) {
            return m39897i();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m39897i() {
        int iM39935dt = m39935dt();
        this.f38223dt = iM39935dt;
        return iM39935dt != -1;
    }
}
