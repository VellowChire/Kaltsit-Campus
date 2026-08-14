package p007cj.mobile.adsdk.lib.helper.imp;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import java.lang.reflect.Array;
import java.util.LinkedList;
import java.util.Locale;
import p007cj.mobile._mz;
import p007cj.mobile._n8;

/* JADX INFO: loaded from: classes.dex */
public class SensorListener implements _mz {

    /* JADX INFO: renamed from: _a */
    public boolean f2543_a;

    /* JADX INFO: renamed from: _b */
    public _n8.InterfaceC1672_b f2544_b;

    /* JADX INFO: renamed from: _c */
    public long f2545_c;

    /* JADX INFO: renamed from: _g */
    public long f2549_g;
    private double defaultSpeed = 1500.0d;
    private float mainDegree = 35.0f;
    private float minorDegree = 3.0f;

    /* JADX INFO: renamed from: _d */
    public float f2546_d = 0.0f;

    /* JADX INFO: renamed from: _e */
    public float f2547_e = 0.0f;

    /* JADX INFO: renamed from: _f */
    public float f2548_f = 0.0f;

    /* JADX INFO: renamed from: _h */
    public final LinkedList f2550_h = new LinkedList();

    /* JADX INFO: renamed from: _i */
    public final float[] f2551_i = new float[3];

    /* JADX INFO: renamed from: _j */
    public boolean f2552_j = false;

    /* JADX INFO: renamed from: _k */
    public float f2553_k = 0.0f;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.helper.imp.SensorListener$_a */
    public static class C1944_a {

        /* JADX INFO: renamed from: _a */
        public long f2554_a;

        /* JADX INFO: renamed from: _b */
        public float[] f2555_b;

        public C1944_a(long j, float[] fArr) {
            this.f2554_a = j;
            float[] fArr2 = new float[3];
            this.f2555_b = fArr2;
            System.arraycopy(fArr, 0, fArr2, 0, 3);
        }
    }

    @Override // p007cj.mobile._mz
    /* JADX INFO: renamed from: _a */
    public final void mo986_a() {
        this.f2544_b = null;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        float[] fArr;
        Long lValueOf;
        _n8.InterfaceC1672_b interfaceC1672_b;
        Long lValueOf2;
        C1944_a c1944_a;
        if (sensorEvent == null || (sensor = sensorEvent.sensor) == null || (fArr = sensorEvent.values) == null || fArr.length < 3) {
            return;
        }
        if (sensor.getType() == 4 && this.f2543_a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.f2549_g;
            if (j < 100) {
                lValueOf2 = null;
            } else {
                this.f2549_g = jCurrentTimeMillis;
                lValueOf2 = Long.valueOf(j);
            }
            if (lValueOf2 != null) {
                long jNanoTime = System.nanoTime();
                float[] fArr2 = new float[3];
                for (int i = 0; i < 3; i++) {
                    float[] fArr3 = this.f2551_i;
                    float f = (sensorEvent.values[i] * 0.7f) + (fArr3[i] * 0.3f);
                    fArr2[i] = f;
                    fArr3[i] = f;
                }
                this.f2550_h.add(new C1944_a(jNanoTime, fArr2));
                while (!this.f2550_h.isEmpty() && (c1944_a = (C1944_a) this.f2550_h.peek()) != null && jNanoTime - c1944_a.f2554_a > 2000000000) {
                    this.f2550_h.poll();
                }
                if (this.f2550_h.size() >= 2) {
                    float[][] fArr4 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 3, 2);
                    C1944_a c1944_a2 = null;
                    for (C1944_a c1944_a3 : this.f2550_h) {
                        if (c1944_a2 != null) {
                            float f2 = (c1944_a3.f2554_a - c1944_a2.f2554_a) / 1.0E9f;
                            for (int i2 = 0; i2 < 3; i2++) {
                                if (Math.abs(c1944_a3.f2555_b[i2]) > 0.3f) {
                                    float degrees = (float) Math.toDegrees(r8 * f2);
                                    if (degrees > 0.0f) {
                                        float[] fArr5 = fArr4[i2];
                                        fArr5[0] = fArr5[0] + degrees;
                                    } else {
                                        float[] fArr6 = fArr4[i2];
                                        fArr6[1] = Math.abs(degrees) + fArr6[1];
                                    }
                                }
                            }
                        }
                        c1944_a2 = c1944_a3;
                    }
                    for (int i3 = 0; i3 < 3; i3++) {
                        float[] fArr7 = fArr4[i3];
                        float f3 = fArr7[0];
                        float f4 = fArr7[1];
                        float f5 = this.minorDegree;
                        boolean z = f3 >= f5 && f4 >= this.mainDegree;
                        boolean z2 = f4 >= f5 && f3 >= this.mainDegree;
                        if ((z || z2) && !this.f2552_j) {
                            this.f2552_j = true;
                            float f6 = z ? f4 : f3;
                            if (!z) {
                                f3 = f4;
                            }
                            this.f2553_k = Float.parseFloat(String.format(Locale.CHINA, "%.2f", Float.valueOf(f6 + f3)));
                        }
                    }
                    if (!this.f2552_j) {
                        this.f2552_j = false;
                    }
                }
            }
        }
        if (sensorEvent.sensor.getType() == 1) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis2 - this.f2545_c;
            if (j2 < 100) {
                lValueOf = null;
            } else {
                this.f2545_c = jCurrentTimeMillis2;
                lValueOf = Long.valueOf(j2);
            }
            if (lValueOf == null) {
                return;
            }
            float[] fArr8 = sensorEvent.values;
            float f7 = fArr8[0];
            float f8 = fArr8[1];
            float f9 = fArr8[2];
            float f10 = f7 - this.f2546_d;
            float f11 = f8 - this.f2547_e;
            float f12 = f9 - this.f2548_f;
            this.f2546_d = f7;
            this.f2547_e = f8;
            this.f2548_f = f9;
            double d = Double.parseDouble(String.format(Locale.CHINA, "%.2f", Double.valueOf((Math.sqrt((f12 * f12) + ((f11 * f11) + (f10 * f10))) / lValueOf.longValue()) * 10000.0d)));
            if (d >= this.defaultSpeed) {
                if (!this.f2543_a) {
                    interfaceC1672_b = this.f2544_b;
                    if (interfaceC1672_b == null) {
                        return;
                    }
                } else if (!this.f2552_j || (interfaceC1672_b = this.f2544_b) == null) {
                    return;
                }
                interfaceC1672_b.mo713_a(f7, f8, f9, d, this.f2553_k);
            }
        }
    }
}
