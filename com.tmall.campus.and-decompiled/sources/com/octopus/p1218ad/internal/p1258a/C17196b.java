package com.octopus.p1218ad.internal.p1258a;

import android.content.Context;
import android.widget.ViewAnimator;

/* JADX INFO: renamed from: com.octopus.ad.internal.a.b */
/* JADX INFO: compiled from: Animator.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17196b extends ViewAnimator {

    /* JADX INFO: renamed from: a */
    private InterfaceC17201g f63183a;

    /* JADX INFO: renamed from: b */
    private EnumC17203i f63184b;

    /* JADX INFO: renamed from: c */
    private EnumC17202h f63185c;

    /* JADX INFO: renamed from: d */
    private long f63186d;

    public C17196b(Context context, EnumC17203i enumC17203i, EnumC17202h enumC17202h, long j) {
        super(context);
        this.f63183a = null;
        this.f63184b = enumC17203i;
        this.f63185c = enumC17202h;
        this.f63186d = j;
        this.f63183a = C17195a.m74628a(enumC17203i, j, enumC17202h);
        m74629a();
    }

    /* JADX INFO: renamed from: a */
    public void m74629a() {
        InterfaceC17201g interfaceC17201g = this.f63183a;
        if (interfaceC17201g != null) {
            setInAnimation(interfaceC17201g.mo74632a());
            setOutAnimation(this.f63183a.mo74633b());
        }
    }

    @Override // android.view.View
    public void clearAnimation() {
        setInAnimation(null);
        setOutAnimation(null);
    }

    public void setTransitionType(EnumC17203i enumC17203i) {
        if (this.f63184b != enumC17203i) {
            this.f63184b = enumC17203i;
            this.f63183a = C17195a.m74628a(enumC17203i, this.f63186d, this.f63185c);
            m74629a();
        }
    }

    public EnumC17203i getTransitionType() {
        return this.f63184b;
    }

    public void setTransitionDirection(EnumC17202h enumC17202h) {
        if (this.f63185c != enumC17202h) {
            this.f63185c = enumC17202h;
            this.f63183a = C17195a.m74628a(this.f63184b, this.f63186d, enumC17202h);
            m74629a();
        }
    }

    public EnumC17202h getTransitionDirection() {
        return this.f63185c;
    }

    public void setTransitionDuration(long j) {
        if (this.f63186d != j) {
            this.f63186d = j;
            this.f63183a = C17195a.m74628a(this.f63184b, j, this.f63185c);
            m74629a();
        }
    }

    public long getTransitionDuration() {
        return this.f63186d;
    }
}
