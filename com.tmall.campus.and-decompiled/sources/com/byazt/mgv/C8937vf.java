package com.byazt.mgv;

import com.byazt.p383ga.C7951a;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10259t;
import com.byazt.p826zx.AbstractC11218vf;

/* JADX INFO: renamed from: com.byazt.mgv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 250, 16})
public class C8937vf {

    /* JADX INFO: renamed from: a */
    public C10259t f39640a;

    /* JADX INFO: renamed from: dt */
    public AbstractC9895a f39641dt;

    /* JADX INFO: renamed from: t */
    public InterfaceC8934dt<C10256g, C10258mj> f39642t;

    /* JADX INFO: renamed from: vf */
    public C7951a f39643vf;

    public C8937vf(C10259t c10259t, InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt, AbstractC11218vf abstractC11218vf) {
        if (c10259t == null || interfaceC8934dt == null) {
            return;
        }
        this.f39640a = c10259t;
        this.f39642t = interfaceC8934dt;
        C7951a c7951a = new C7951a(c10259t.getContext(), c10259t.m50207mj(), c10259t.m50208w(), this.f39640a.m50209y(), c10259t, interfaceC8934dt, abstractC11218vf);
        this.f39643vf = c7951a;
        this.f39641dt = c7951a;
    }

    /* JADX INFO: renamed from: vf */
    public void m41780vf(int i) {
        C7951a c7951a = this.f39643vf;
        if (c7951a != null) {
            c7951a.setExpressTimeOut(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41781vf(C8938w c8938w) {
        C10259t c10259t = this.f39640a;
        if (c10259t == null || c10259t.f46520dt == null || c8938w == null) {
            return;
        }
        boolean zM41785vf = c8938w.m41785vf();
        this.f39640a.f46520dt.m50246vf(zM41785vf);
        C7951a c7951a = this.f39643vf;
        if (c7951a != null) {
            c7951a.updateSplashVideoFlag(zM41785vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC9895a m41779vf() {
        return this.f39641dt;
    }

    /* JADX INFO: renamed from: a */
    public void m41778a() {
        C7951a c7951a = this.f39643vf;
        if (c7951a != null) {
            c7951a.renderSplash(this.f39640a, this.f39642t);
        }
    }
}
