package com.anythink.core.p103b;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: renamed from: com.anythink.core.b.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4462b implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public static final int f10377a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f10378b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f10379c = 2;

    /* JADX INFO: renamed from: d */
    public float f10380d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f10381e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f10382f = 0.0f;

    /* JADX INFO: renamed from: g */
    public long f10383g = 0;

    /* JADX INFO: renamed from: h */
    private int f10384h;

    /* JADX INFO: renamed from: i */
    private int f10385i;

    /* JADX INFO: renamed from: a */
    public abstract void m7403a();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    private AbstractC4462b(int i, int i2) {
        this.f10384h = i;
        this.f10385i = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = -fArr[0];
        float f2 = -fArr[1];
        float f3 = -fArr[2];
        float f4 = this.f10380d;
        if (f4 == 0.0f || Math.abs(f - f4) <= this.f10384h) {
            float f5 = this.f10381e;
            if (f5 == 0.0f || Math.abs(f2 - f5) <= this.f10384h) {
                float f6 = this.f10382f;
                if (f6 != 0.0f && Math.abs(f3 - f6) > this.f10384h) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.f10383g > this.f10385i) {
                        this.f10383g = jCurrentTimeMillis;
                    }
                }
            }
        }
        this.f10380d = f;
        this.f10381e = f2;
        this.f10382f = f3;
    }
}
