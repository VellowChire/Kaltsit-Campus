package com.autonavi.aps.amapapi.restruct;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.restruct.b */
/* JADX INFO: compiled from: AmapSensorManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5609b implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    SensorManager f20597a;

    /* JADX INFO: renamed from: b */
    Sensor f20598b;

    /* JADX INFO: renamed from: c */
    Sensor f20599c;

    /* JADX INFO: renamed from: d */
    Sensor f20600d;

    /* JADX INFO: renamed from: s */
    private Context f20615s;

    /* JADX INFO: renamed from: e */
    public boolean f20601e = false;

    /* JADX INFO: renamed from: f */
    public double f20602f = 0.0d;

    /* JADX INFO: renamed from: g */
    public float f20603g = 0.0f;

    /* JADX INFO: renamed from: t */
    private float f20616t = 1013.25f;

    /* JADX INFO: renamed from: u */
    private float f20617u = 0.0f;

    /* JADX INFO: renamed from: h */
    Handler f20604h = new Handler();

    /* JADX INFO: renamed from: i */
    double f20605i = 0.0d;

    /* JADX INFO: renamed from: j */
    double f20606j = 0.0d;

    /* JADX INFO: renamed from: k */
    double f20607k = 0.0d;

    /* JADX INFO: renamed from: l */
    double f20608l = 0.0d;

    /* JADX INFO: renamed from: m */
    double[] f20609m = new double[3];

    /* JADX INFO: renamed from: n */
    volatile double f20610n = 0.0d;

    /* JADX INFO: renamed from: o */
    long f20611o = 0;

    /* JADX INFO: renamed from: p */
    long f20612p = 0;

    /* JADX INFO: renamed from: q */
    final int f20613q = 100;

    /* JADX INFO: renamed from: r */
    final int f20614r = 30;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C5609b(Context context) {
        this.f20615s = null;
        this.f20597a = null;
        this.f20598b = null;
        this.f20599c = null;
        this.f20600d = null;
        try {
            this.f20615s = context;
            if (this.f20597a == null) {
                this.f20597a = (SensorManager) context.getSystemService(o0O0o.o00OoO0o);
            }
            try {
                this.f20598b = this.f20597a.getDefaultSensor(6);
            } catch (Throwable unused) {
            }
            try {
                this.f20599c = this.f20597a.getDefaultSensor(11);
            } catch (Throwable unused2) {
            }
            try {
                this.f20600d = this.f20597a.getDefaultSensor(1);
            } catch (Throwable unused3) {
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapSensorManager", "<init>");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17383a() {
        SensorManager sensorManager = this.f20597a;
        if (sensorManager == null || this.f20601e) {
            return;
        }
        this.f20601e = true;
        try {
            Sensor sensor = this.f20598b;
            if (sensor != null) {
                sensorManager.registerListener(this, sensor, 3, this.f20604h);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapSensorManager", "registerListener mPressure");
        }
        try {
            Sensor sensor2 = this.f20599c;
            if (sensor2 != null) {
                this.f20597a.registerListener(this, sensor2, 3, this.f20604h);
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "AMapSensorManager", "registerListener mRotationVector");
        }
        try {
            Sensor sensor3 = this.f20600d;
            if (sensor3 != null) {
                this.f20597a.registerListener(this, sensor3, 3, this.f20604h);
            }
        } catch (Throwable th3) {
            C5628b.m17647a(th3, "AMapSensorManager", "registerListener mAcceleroMeterVector");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17384b() {
        SensorManager sensorManager = this.f20597a;
        if (sensorManager == null || !this.f20601e) {
            return;
        }
        this.f20601e = false;
        try {
            Sensor sensor = this.f20598b;
            if (sensor != null) {
                sensorManager.unregisterListener(this, sensor);
            }
        } catch (Throwable unused) {
        }
        try {
            Sensor sensor2 = this.f20599c;
            if (sensor2 != null) {
                this.f20597a.unregisterListener(this, sensor2);
            }
        } catch (Throwable unused2) {
        }
        try {
            Sensor sensor3 = this.f20600d;
            if (sensor3 != null) {
                this.f20597a.unregisterListener(this, sensor3);
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final double m17385c() {
        return this.f20602f;
    }

    /* JADX INFO: renamed from: d */
    public final float m17386d() {
        return this.f20617u;
    }

    /* JADX INFO: renamed from: e */
    public final double m17387e() {
        return this.f20608l;
    }

    /* JADX INFO: renamed from: f */
    public final void m17388f() {
        try {
            m17384b();
            this.f20598b = null;
            this.f20599c = null;
            this.f20597a = null;
            this.f20600d = null;
            this.f20601e = false;
        } catch (Throwable th) {
            C5628b.m17647a(th, "AMapSensorManager", "destroy");
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent == null) {
            return;
        }
        try {
            int type = sensorEvent.sensor.getType();
            if (type == 1) {
                if (this.f20600d != null) {
                    m17380a((float[]) sensorEvent.values.clone());
                }
            } else {
                if (type != 6) {
                    if (type != 11) {
                        return;
                    }
                    try {
                        if (this.f20599c != null) {
                            m17382c((float[]) sensorEvent.values.clone());
                            return;
                        }
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                try {
                    if (this.f20598b != null) {
                        float[] fArr = (float[]) sensorEvent.values.clone();
                        this.f20603g = fArr[0];
                        m17381b(fArr);
                    }
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17380a(float[] fArr) {
        double[] dArr = this.f20609m;
        double d = dArr[0] * 0.800000011920929d;
        float f = fArr[0];
        double d2 = d + ((double) (f * 0.19999999f));
        dArr[0] = d2;
        double d3 = dArr[1] * 0.800000011920929d;
        float f2 = fArr[1];
        double d4 = d3 + ((double) (f2 * 0.19999999f));
        dArr[1] = d4;
        double d5 = dArr[2] * 0.800000011920929d;
        float f3 = fArr[2];
        double d6 = d5 + ((double) (0.19999999f * f3));
        dArr[2] = d6;
        this.f20605i = ((double) f) - d2;
        this.f20606j = ((double) f2) - d4;
        this.f20607k = ((double) f3) - d6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f20611o < 100) {
            return;
        }
        double d7 = this.f20605i;
        double d8 = this.f20606j;
        double d9 = (d7 * d7) + (d8 * d8);
        double d10 = this.f20607k;
        double dSqrt = Math.sqrt(d9 + (d10 * d10));
        this.f20612p++;
        this.f20611o = jCurrentTimeMillis;
        this.f20610n += dSqrt;
        if (this.f20612p >= 30) {
            this.f20608l = this.f20610n / this.f20612p;
            this.f20610n = 0.0d;
            this.f20612p = 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m17381b(float[] fArr) {
        if (fArr != null) {
            this.f20602f = C5635i.m17736a(SensorManager.getAltitude(this.f20616t, fArr[0]));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m17382c(float[] fArr) {
        if (fArr != null) {
            float[] fArr2 = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            SensorManager.getOrientation(fArr2, new float[3]);
            float degrees = (float) Math.toDegrees(r3[0]);
            this.f20617u = degrees;
            if (degrees <= 0.0f) {
                degrees += 360.0f;
            }
            this.f20617u = (float) Math.floor(degrees);
        }
    }
}
