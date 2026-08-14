package com.amap.api.col.p0933l;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import com.amap.api.maps.model.Marker;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.amap.api.col.3l.ae */
/* JADX INFO: compiled from: SensorEventHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3810ae implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public SensorManager f5807a;

    /* JADX INFO: renamed from: b */
    public Sensor f5808b;

    /* JADX INFO: renamed from: c */
    public Sensor f5809c;

    /* JADX INFO: renamed from: d */
    public Sensor f5810d;

    /* JADX INFO: renamed from: e */
    public Context f5811e;

    /* JADX INFO: renamed from: f */
    public IAMapDelegate f5812f;

    /* JADX INFO: renamed from: g */
    public Marker f5813g;

    /* JADX INFO: renamed from: h */
    public float f5814h;

    /* JADX INFO: renamed from: i */
    public float[] f5815i = new float[3];

    /* JADX INFO: renamed from: j */
    public float[] f5816j = new float[3];

    /* JADX INFO: renamed from: k */
    public float[] f5817k = new float[3];

    /* JADX INFO: renamed from: l */
    public float[] f5818l = new float[9];

    /* JADX INFO: renamed from: m */
    public boolean f5819m = true;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C3810ae(Context context, IAMapDelegate iAMapDelegate) {
        this.f5811e = context.getApplicationContext();
        this.f5812f = iAMapDelegate;
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService(o0O0o.o00OoO0o);
            this.f5807a = sensorManager;
            if (sensorManager != null && m3237c()) {
                this.f5808b = this.f5807a.getDefaultSensor(3);
            } else {
                this.f5809c = this.f5807a.getDefaultSensor(1);
                this.f5810d = this.f5807a.getDefaultSensor(2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3237c() {
        SensorManager sensorManager = this.f5807a;
        if (sensorManager == null) {
            return false;
        }
        for (Sensor sensor : sensorManager.getSensorList(-1)) {
            int type = sensor.getType();
            sensor.getStringType();
            if (type == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m3231a() {
        Sensor sensor;
        Sensor sensor2;
        SensorManager sensorManager = this.f5807a;
        if (sensorManager != null && (sensor2 = this.f5808b) != null) {
            sensorManager.registerListener(this, sensor2, 3);
        }
        SensorManager sensorManager2 = this.f5807a;
        if (sensorManager2 == null || (sensor = this.f5809c) == null || this.f5810d == null) {
            return;
        }
        sensorManager2.registerListener(this, sensor, 3);
        this.f5807a.registerListener(this, this.f5810d, 3);
    }

    /* JADX INFO: renamed from: b */
    public final void m3235b() {
        Sensor sensor;
        Sensor sensor2;
        SensorManager sensorManager = this.f5807a;
        if (sensorManager != null && (sensor2 = this.f5808b) != null) {
            sensorManager.unregisterListener(this, sensor2);
        }
        SensorManager sensorManager2 = this.f5807a;
        if (sensorManager2 == null || (sensor = this.f5809c) == null || this.f5810d == null) {
            return;
        }
        sensorManager2.unregisterListener(this, sensor);
        this.f5807a.unregisterListener(this, this.f5810d);
    }

    /* JADX INFO: renamed from: a */
    public final void m3232a(Marker marker) {
        this.f5813g = marker;
    }

    /* JADX INFO: renamed from: a */
    public final void m3233a(boolean z) {
        this.f5819m = z;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        try {
            if (this.f5812f.getGLMapEngine() == null || this.f5812f.getGLMapEngine().getAnimateionsCount() <= 0) {
                int type = sensorEvent.sensor.getType();
                if (type == 3) {
                    float f = sensorEvent.values[0];
                    float fM3229a = m3229a(f);
                    if (Math.abs(this.f5814h - f) < 3.0f) {
                        return;
                    }
                    this.f5814h = fM3229a;
                    m3236c(fM3229a);
                    return;
                }
                if (type == 1) {
                    this.f5815i = (float[]) sensorEvent.values.clone();
                } else if (type == 2) {
                    this.f5816j = (float[]) sensorEvent.values.clone();
                }
                float fM3230a = m3230a(this.f5815i, this.f5816j);
                if (Math.abs(this.f5814h - fM3230a) < 3.0f) {
                    return;
                }
                this.f5814h = fM3230a;
                m3236c(fM3230a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final float m3229a(float f) {
        return m3234b(f);
    }

    /* JADX INFO: renamed from: a */
    public final float m3230a(float[] fArr, float[] fArr2) {
        if (!SensorManager.getRotationMatrix(this.f5818l, null, fArr, fArr2)) {
            return 0.0f;
        }
        SensorManager.getOrientation(this.f5818l, this.f5817k);
        this.f5817k[0] = (float) Math.toDegrees(r3[0]);
        return this.f5817k[0];
    }

    /* JADX INFO: renamed from: b */
    public final float m3234b(float f) {
        float fM3228a = (f + m3228a(this.f5811e)) % 360.0f;
        if (fM3228a > 180.0f) {
            fM3228a -= 360.0f;
        } else if (fM3228a < -180.0f) {
            fM3228a += 360.0f;
        }
        if (Float.isNaN(fM3228a)) {
            return 0.0f;
        }
        return fM3228a;
    }

    /* JADX INFO: renamed from: c */
    public final void m3236c(float f) {
        Marker marker = this.f5813g;
        if (marker != null) {
            try {
                if (this.f5819m) {
                    this.f5812f.moveCamera(C3817al.m3264d(f));
                    this.f5813g.setRotateAngle(-f);
                } else {
                    marker.setRotateAngle(360.0f - f);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m3228a(Context context) {
        WindowManager windowManager;
        if (context == null || (windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)) == null) {
            return 0;
        }
        try {
            int rotation = windowManager.getDefaultDisplay().getRotation();
            if (rotation == 1) {
                return 90;
            }
            if (rotation != 2) {
                return rotation != 3 ? 0 : -90;
            }
            return 180;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
