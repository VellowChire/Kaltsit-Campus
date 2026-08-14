package com.byazt.p704uq;

import android.text.TextUtils;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uq.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1308, 120})
public class C10258mj extends C10260vf {

    /* JADX INFO: renamed from: dt */
    public int f46512dt;

    /* JADX INFO: renamed from: fo */
    public long f46513fo;

    /* JADX INFO: renamed from: g */
    public AbstractC9895a f46514g;

    /* JADX INFO: renamed from: i */
    public String f46515i;

    /* JADX INFO: renamed from: mj */
    public int f46516mj;

    /* JADX INFO: renamed from: w */
    public boolean f46517w;

    /* JADX INFO: renamed from: y */
    public boolean f46518y;

    /* JADX INFO: renamed from: z */
    public int f46519z;

    public C10258mj() {
        this.f46512dt = -1;
        this.f46515i = "unknown";
        this.f46517w = false;
        this.f46518y = false;
        this.f46519z = -1;
    }

    public C10258mj(int i, String str, boolean z) {
        this.f46517w = false;
        this.f46519z = -1;
        this.f46512dt = i;
        this.f46515i = str;
        this.f46518y = z;
    }

    /* JADX INFO: renamed from: dt */
    public int m50190dt() {
        return this.f46512dt;
    }

    /* JADX INFO: renamed from: a */
    public void m50188a(int i) {
        this.f46512dt = i;
    }

    /* JADX INFO: renamed from: t */
    public void m50196t(int i) {
        this.f46519z = i;
    }

    /* JADX INFO: renamed from: i */
    public String m50193i() {
        if (TextUtils.isEmpty(this.f46515i)) {
            return "unknown";
        }
        return this.f46515i;
    }

    /* JADX INFO: renamed from: vf */
    public void m50199vf(String str) {
        this.f46515i = str;
    }

    /* JADX INFO: renamed from: w */
    public boolean m50201w() {
        return this.f46517w;
    }

    /* JADX INFO: renamed from: vf */
    public void m50200vf(boolean z) {
        this.f46517w = z;
    }

    /* JADX INFO: renamed from: mj */
    public int m50194mj() {
        return this.f46516mj;
    }

    /* JADX INFO: renamed from: dt */
    public void m50191dt(int i) {
        this.f46516mj = i;
    }

    /* JADX INFO: renamed from: y */
    public boolean m50202y() {
        return this.f46518y;
    }

    /* JADX INFO: renamed from: a */
    public void m50189a(boolean z) {
        this.f46518y = z;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC9895a m50192g() {
        return this.f46514g;
    }

    /* JADX INFO: renamed from: vf */
    public void m50198vf(AbstractC9895a abstractC9895a) {
        this.f46514g = abstractC9895a;
    }

    @Override // com.byazt.p704uq.C10260vf
    /* JADX INFO: renamed from: t */
    public long mo50195t() {
        return this.f46513fo;
    }

    @Override // com.byazt.p704uq.C10260vf
    /* JADX INFO: renamed from: vf */
    public void mo50197vf(long j) {
        this.f46513fo = j;
    }
}
