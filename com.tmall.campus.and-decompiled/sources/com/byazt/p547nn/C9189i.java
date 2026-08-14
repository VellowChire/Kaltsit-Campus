package com.byazt.p547nn;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10810y;

/* JADX INFO: renamed from: com.byazt.nn.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1129, 73})
public class C9189i implements InterfaceC10810y {

    /* JADX INFO: renamed from: a */
    public long f40868a;

    /* JADX INFO: renamed from: t */
    public long f40869t;

    /* JADX INFO: renamed from: vf */
    public long f40870vf;

    @Override // com.byazt.p772xn.InterfaceC10810y
    public long getStartRequestTime() {
        return this.f40870vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m43261vf(long j) {
        this.f40870vf = j;
    }

    @Override // com.byazt.p772xn.InterfaceC10810y
    public long getFirstFrameTime() {
        return this.f40868a;
    }

    /* JADX INFO: renamed from: a */
    public void m43259a(long j) {
        this.f40868a = j;
    }

    @Override // com.byazt.p772xn.InterfaceC10810y
    public long getEndRequestTime() {
        return this.f40869t;
    }

    /* JADX INFO: renamed from: t */
    public void m43260t(long j) {
        this.f40869t = j;
    }
}
