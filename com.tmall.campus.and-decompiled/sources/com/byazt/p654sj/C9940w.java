package com.byazt.p654sj;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sj.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 482, 80})
public class C9940w {

    /* JADX INFO: renamed from: a */
    public List<C9939vf> f44763a;

    /* JADX INFO: renamed from: dt */
    public AbstractViewOnTouchListenerC8137t f44764dt;

    /* JADX INFO: renamed from: t */
    public Context f44765t;

    /* JADX INFO: renamed from: vf */
    public List<C9938t> f44766vf;

    public C9940w(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, List<C9938t> list) {
        this.f44764dt = abstractViewOnTouchListenerC8137t;
        this.f44765t = context;
        this.f44766vf = list;
        m47968dt();
    }

    /* JADX INFO: renamed from: dt */
    private void m47968dt() {
        this.f44763a = new ArrayList();
        List<C9938t> list = this.f44766vf;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.f44766vf.size(); i++) {
            C9938t c9938t = this.f44766vf.get(i);
            if (c9938t != null) {
                this.f44763a.add(new C9939vf(this.f44765t, this.f44764dt, c9938t));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47973vf() {
        List<C9939vf> list = this.f44763a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C9939vf c9939vf : this.f44763a) {
            if (c9939vf != null) {
                c9939vf.m47961dt();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47969a() {
        List<C9939vf> list = this.f44763a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C9939vf c9939vf : this.f44763a) {
            if (c9939vf != null) {
                c9939vf.m47964vf();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m47971t() {
        List<C9939vf> list = this.f44763a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C9939vf c9939vf : this.f44763a) {
            if (c9939vf != null) {
                c9939vf.m47963t();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47975vf(Canvas canvas) {
        List<C9939vf> list = this.f44763a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C9939vf c9939vf : this.f44763a) {
            if (c9939vf != null) {
                c9939vf.m47966vf(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47970a(Canvas canvas) {
        List<C9939vf> list = this.f44763a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C9939vf c9939vf : this.f44763a) {
            if (c9939vf != null) {
                c9939vf.m47960a(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47974vf(int i, int i2) {
        List<C9939vf> list = this.f44763a;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C9939vf c9939vf : this.f44763a) {
            if (c9939vf != null) {
                c9939vf.m47965vf(i, i2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C9939vf m47972vf(String str) {
        List<C9939vf> list = this.f44763a;
        if (list != null && !list.isEmpty()) {
            for (C9939vf c9939vf : this.f44763a) {
                if (c9939vf != null && TextUtils.equals(c9939vf.m47962i(), str)) {
                    return c9939vf;
                }
            }
        }
        return null;
    }
}
