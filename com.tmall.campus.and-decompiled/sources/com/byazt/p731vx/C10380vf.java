package com.byazt.p731vx;

import com.byazt.p350em.InterfaceC7653vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.vx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1192, 16})
public class C10380vf implements InterfaceC7653vf {

    /* JADX INFO: renamed from: a */
    public final float f47124a;

    /* JADX INFO: renamed from: t */
    public final long f47125t;

    /* JADX INFO: renamed from: vf */
    public final float f47126vf;

    public C10380vf(float f, float f2, long j) {
        this.f47126vf = f;
        this.f47124a = f2;
        this.f47125t = j;
    }

    @Override // com.byazt.p350em.InterfaceC7653vf
    public float getLatitude() {
        return this.f47126vf;
    }

    @Override // com.byazt.p350em.InterfaceC7653vf
    public float getLongitude() {
        return this.f47124a;
    }

    @Override // com.byazt.p350em.InterfaceC7653vf
    public long getLastTime() {
        return this.f47125t;
    }
}
