package com.smartdigimkt.p1316e1;

import android.hardware.SensorEvent;

/* JADX INFO: renamed from: com.smartdigimkt.e1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17789g extends AbstractC17784b {

    /* JADX INFO: renamed from: d */
    public float f65880d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f65881e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f65882f = 0.0f;

    /* JADX INFO: renamed from: g */
    public long f65883g = 0;

    /* JADX INFO: renamed from: h */
    public int f65884h = 10;

    /* JADX INFO: renamed from: i */
    public long f65885i = 5000;

    /* JADX INFO: renamed from: j */
    public InterfaceC17783a f65886j;

    @Override // com.smartdigimkt.p1316e1.InterfaceC17786d
    /* JADX INFO: renamed from: a */
    public final void mo76773a(C17788f c17788f) {
        this.f65884h = c17788f.f65876b;
        this.f65885i = c17788f.f65879e;
    }

    @Override // com.smartdigimkt.p1316e1.InterfaceC17786d
    /* JADX INFO: renamed from: a */
    public final void mo76772a(InterfaceC17783a interfaceC17783a) {
        this.f65886j = interfaceC17783a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    @Override // com.smartdigimkt.p1316e1.InterfaceC17786d
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo76774a(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.f65886j != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            float f = -fArr[0];
            float f2 = -fArr[1];
            float f3 = -fArr[2];
            m76769b(sensorEvent);
            float f4 = this.f65880d;
            if (f4 == 0.0f || Math.abs(f - f4) <= this.f65884h) {
                float f5 = this.f65881e;
                if (f5 == 0.0f || Math.abs(f2 - f5) <= this.f65884h) {
                    float f6 = this.f65882f;
                    if (f6 != 0.0f && Math.abs(f3 - f6) > this.f65884h) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - this.f65883g > this.f65885i) {
                            m76768a();
                            if (this.f65886j.mo76610a()) {
                                this.f65883g = jCurrentTimeMillis;
                                this.f65855a = 0.0f;
                                this.f65856b = 0.0f;
                                this.f65857c = 0.0f;
                                this.f65880d = 0.0f;
                                this.f65881e = 0.0f;
                                this.f65882f = 0.0f;
                                return true;
                            }
                        }
                    }
                    this.f65880d = f;
                    this.f65881e = f2;
                    this.f65882f = f3;
                }
            }
        }
        return false;
    }
}
