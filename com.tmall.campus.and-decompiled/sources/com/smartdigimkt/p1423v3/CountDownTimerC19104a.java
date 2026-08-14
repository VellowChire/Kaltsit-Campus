package com.smartdigimkt.p1423v3;

import android.os.CountDownTimer;

/* JADX INFO: renamed from: com.smartdigimkt.v3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class CountDownTimerC19104a extends CountDownTimer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC19105b f70377a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC19104a(AbstractC19105b abstractC19105b, long j, long j2) {
        super(j, j2);
        this.f70377a = abstractC19105b;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.f70377a.mo76620a();
        this.f70377a.m78047b();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        AbstractC19105b abstractC19105b = this.f70377a;
        abstractC19105b.f70382e = j;
        abstractC19105b.mo76621a(j);
    }
}
