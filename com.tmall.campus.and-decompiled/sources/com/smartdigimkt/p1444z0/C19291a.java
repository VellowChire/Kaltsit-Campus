package com.smartdigimkt.p1444z0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.smartdigimkt.p1440y2.C19229g;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.smartdigimkt.z0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19291a {

    /* JADX INFO: renamed from: d */
    public static volatile C19291a f71109d;

    /* JADX INFO: renamed from: a */
    public final SensorManager f71110a;

    /* JADX INFO: renamed from: b */
    public final Sensor f71111b;

    /* JADX INFO: renamed from: c */
    public float[] f71112c;

    public C19291a() {
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d != null) {
            try {
                if (this.f71110a == null) {
                    this.f71110a = (SensorManager) contextM78225d.getSystemService(o0O0o.o00OoO0o);
                }
                if (this.f71111b == null) {
                    this.f71111b = this.f71110a.getDefaultSensor(1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C19291a m78395a() {
        if (f71109d == null) {
            synchronized (C19291a.class) {
                try {
                    if (f71109d == null) {
                        f71109d = new C19291a();
                    }
                } finally {
                }
            }
        }
        return f71109d;
    }

    /* JADX INFO: renamed from: b */
    public final void m78397b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.f71110a;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
                sensorEventListener.hashCode();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78396a(SensorEventListener sensorEventListener) {
        try {
            this.f71110a.registerListener(sensorEventListener, this.f71111b, 2);
            sensorEventListener.hashCode();
        } catch (Throwable unused) {
        }
    }
}
