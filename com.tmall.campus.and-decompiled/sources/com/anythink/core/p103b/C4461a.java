package com.anythink.core.p103b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.anythink.core.common.p117d.C4569s;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.anythink.core.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4461a {

    /* JADX INFO: renamed from: d */
    private static volatile C4461a f10372d;

    /* JADX INFO: renamed from: a */
    Sensor f10373a;

    /* JADX INFO: renamed from: b */
    private final String f10374b = C4461a.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private SensorManager f10375c;

    /* JADX INFO: renamed from: e */
    private float[] f10376e;

    private C4461a() {
        Context contextM8317g = C4569s.m8182b().m8317g();
        if (contextM8317g != null) {
            try {
                if (this.f10375c == null) {
                    this.f10375c = (SensorManager) contextM8317g.getSystemService(o0O0o.o00OoO0o);
                }
                if (this.f10373a == null) {
                    this.f10373a = this.f10375c.getDefaultSensor(1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4461a m7397a() {
        if (f10372d == null) {
            synchronized (C4461a.class) {
                try {
                    if (f10372d == null) {
                        f10372d = new C4461a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10372d;
    }

    /* JADX INFO: renamed from: b */
    private boolean m7398b() {
        return this.f10373a != null;
    }

    /* JADX INFO: renamed from: a */
    public final void m7400a(SensorEventListener sensorEventListener) {
        try {
            this.f10375c.registerListener(sensorEventListener, this.f10373a, 2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7402b(SensorEventListener sensorEventListener) {
        SensorManager sensorManager = this.f10375c;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized float[] m7399c() {
        return this.f10376e;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7401a(float[] fArr) {
        this.f10376e = fArr;
    }
}
