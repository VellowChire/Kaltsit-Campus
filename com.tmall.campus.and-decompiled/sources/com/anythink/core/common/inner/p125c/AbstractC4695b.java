package com.anythink.core.common.inner.p125c;

import android.hardware.SensorEvent;
import com.anythink.core.p103b.C4461a;

/* JADX INFO: renamed from: com.anythink.core.common.inner.c.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4695b implements InterfaceC4697d {

    /* JADX INFO: renamed from: a */
    protected final int f13884a = 0;

    /* JADX INFO: renamed from: b */
    protected final int f13885b = 1;

    /* JADX INFO: renamed from: c */
    protected final int f13886c = 2;

    /* JADX INFO: renamed from: d */
    private float f13887d = 0.0f;

    /* JADX INFO: renamed from: e */
    private float f13888e = 0.0f;

    /* JADX INFO: renamed from: f */
    private float f13889f = 0.0f;

    /* JADX INFO: renamed from: a */
    public final void m10869a(SensorEvent sensorEvent) {
        try {
            float[] fArr = sensorEvent.values;
            if (Math.abs(fArr[0]) > this.f13887d) {
                this.f13887d = Math.abs(fArr[0]);
            }
            if (Math.abs(fArr[1]) > this.f13888e) {
                this.f13888e = Math.abs(fArr[1]);
            }
            if (Math.abs(fArr[2]) > this.f13889f) {
                this.f13889f = Math.abs(fArr[2]);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo10868a() {
        this.f13887d = 0.0f;
        this.f13888e = 0.0f;
        this.f13889f = 0.0f;
    }

    /* JADX INFO: renamed from: b */
    public final void m10870b() {
        C4461a.m7397a().m7401a(m10867c());
    }

    /* JADX INFO: renamed from: c */
    private float[] m10867c() {
        try {
            return new float[]{this.f13887d, this.f13888e, this.f13889f};
        } catch (Throwable unused) {
            return null;
        }
    }
}
