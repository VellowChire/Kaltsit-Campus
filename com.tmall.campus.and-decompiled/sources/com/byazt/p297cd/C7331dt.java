package com.byazt.p297cd;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.cd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1348, 71})
public class C7331dt {

    /* JADX INFO: renamed from: a */
    public float f30986a;

    /* JADX INFO: renamed from: vf */
    public float f30987vf;

    public C7331dt(float f, float f2) {
        this.f30987vf = f;
        this.f30986a = f2;
    }

    public C7331dt() {
        this(1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: vf */
    public float m30948vf() {
        return this.f30987vf;
    }

    /* JADX INFO: renamed from: a */
    public float m30946a() {
        return this.f30986a;
    }

    /* JADX INFO: renamed from: vf */
    public void m30949vf(float f, float f2) {
        this.f30987vf = f;
        this.f30986a = f2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m30947a(float f, float f2) {
        return this.f30987vf == f && this.f30986a == f2;
    }

    public String toString() {
        return m30948vf() + "x" + m30946a();
    }
}
