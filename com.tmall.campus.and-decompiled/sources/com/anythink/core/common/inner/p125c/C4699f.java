package com.anythink.core.common.inner.p125c;

import android.hardware.SensorEvent;

/* JADX INFO: renamed from: com.anythink.core.common.inner.c.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4699f extends AbstractC4695b {

    /* JADX INFO: renamed from: h */
    InterfaceC4694a f13916h;

    /* JADX INFO: renamed from: d */
    public float f13912d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f13913e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f13914f = 0.0f;

    /* JADX INFO: renamed from: g */
    public long f13915g = 0;

    /* JADX INFO: renamed from: i */
    private int f13917i = 10;

    /* JADX INFO: renamed from: j */
    private long f13918j = 5000;

    @Override // com.anythink.core.common.inner.p125c.InterfaceC4697d
    /* JADX INFO: renamed from: a */
    public final void mo10877a(C4698e c4698e) {
        this.f13917i = c4698e.m10881b();
        this.f13918j = c4698e.m10883d();
    }

    @Override // com.anythink.core.common.inner.p125c.InterfaceC4697d
    /* JADX INFO: renamed from: a */
    public final void mo10876a(InterfaceC4694a interfaceC4694a) {
        this.f13916h = interfaceC4694a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    @Override // com.anythink.core.common.inner.p125c.InterfaceC4697d
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo10878b(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.f13916h != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            float f = -fArr[0];
            float f2 = -fArr[1];
            float f3 = -fArr[2];
            m10869a(sensorEvent);
            float f4 = this.f13912d;
            if (f4 == 0.0f || Math.abs(f - f4) <= this.f13917i) {
                float f5 = this.f13913e;
                if (f5 == 0.0f || Math.abs(f2 - f5) <= this.f13917i) {
                    float f6 = this.f13914f;
                    if (f6 != 0.0f && Math.abs(f3 - f6) > this.f13917i) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - this.f13915g > this.f13918j) {
                            m10870b();
                            if (this.f13916h.mo10866a()) {
                                this.f13915g = jCurrentTimeMillis;
                                mo10868a();
                                return true;
                            }
                        }
                    }
                    this.f13912d = f;
                    this.f13913e = f2;
                    this.f13914f = f3;
                }
            }
        }
        return false;
    }

    @Override // com.anythink.core.common.inner.p125c.AbstractC4695b
    /* JADX INFO: renamed from: a */
    public final void mo10868a() {
        super.mo10868a();
        this.f13912d = 0.0f;
        this.f13913e = 0.0f;
        this.f13914f = 0.0f;
    }
}
