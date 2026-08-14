package com.smartdigimkt.p1316e1;

import android.hardware.SensorEvent;
import com.smartdigimkt.p1444z0.C19291a;

/* JADX INFO: renamed from: com.smartdigimkt.e1.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17784b implements InterfaceC17786d {

    /* JADX INFO: renamed from: a */
    public float f65855a = 0.0f;

    /* JADX INFO: renamed from: b */
    public float f65856b = 0.0f;

    /* JADX INFO: renamed from: c */
    public float f65857c = 0.0f;

    /* JADX INFO: renamed from: a */
    public final void m76768a() {
        float[] fArr;
        C19291a c19291aM78395a = C19291a.m78395a();
        try {
            fArr = new float[]{this.f65855a, this.f65856b, this.f65857c};
        } catch (Throwable unused) {
            fArr = null;
        }
        synchronized (c19291aM78395a) {
            c19291aM78395a.f71112c = fArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76769b(SensorEvent sensorEvent) {
        try {
            float[] fArr = sensorEvent.values;
            if (Math.abs(fArr[0]) > this.f65855a) {
                this.f65855a = Math.abs(fArr[0]);
            }
            if (Math.abs(fArr[1]) > this.f65856b) {
                this.f65856b = Math.abs(fArr[1]);
            }
            if (Math.abs(fArr[2]) > this.f65857c) {
                this.f65857c = Math.abs(fArr[2]);
            }
        } catch (Throwable unused) {
        }
    }
}
