package com.byazt.p592pr;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;
import com.byazt.p675tg.InterfaceC10114vf;
import com.ubixnow.ooooo.o0O0o;

/* JADX INFO: renamed from: com.byazt.pr.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, 88})
public class C9511fo {

    /* JADX INFO: renamed from: vf */
    public static AbstractC9516vf f42540vf;

    /* JADX INFO: renamed from: w */
    public static SensorManager f42541w;

    /* JADX INFO: renamed from: a */
    public static final float[] f42536a = new float[3];

    /* JADX INFO: renamed from: t */
    public static final float[] f42539t = new float[3];

    /* JADX INFO: renamed from: dt */
    public static final float[] f42537dt = new float[9];

    /* JADX INFO: renamed from: i */
    public static final float[] f42538i = new float[3];

    /* JADX INFO: renamed from: vf */
    private static int m45482vf(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 2;
    }

    /* JADX INFO: renamed from: vf */
    public static void m45487vf(AbstractC9516vf abstractC9516vf) {
        f42540vf = abstractC9516vf;
    }

    /* JADX INFO: renamed from: vf */
    private static SensorManager m45483vf(Context context) {
        if (f42541w == null) {
            synchronized (C9511fo.class) {
                try {
                    if (f42541w == null) {
                        f42541w = (SensorManager) context.getSystemService(o0O0o.o00OoO0o);
                    }
                } finally {
                }
            }
        }
        return f42541w;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m45488vf() {
        AbstractC9516vf abstractC9516vf = f42540vf;
        return abstractC9516vf == null || !abstractC9516vf.mo29911a();
    }

    /* JADX INFO: renamed from: vf */
    public static void m45486vf(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (m45488vf()) {
                return;
            }
            AbstractC9516vf abstractC9516vf = f42540vf;
            if (abstractC9516vf != null && abstractC9516vf.mo29913t()) {
                return;
            }
            SensorManager sensorManagerM45483vf = m45483vf(context);
            sensorManagerM45483vf.registerListener(sensorEventListener, sensorManagerM45483vf.getDefaultSensor(1), m45482vf(i));
        } catch (Throwable th) {
            C9514mj.m45500vf("SensorHub", "startListenAccelerometer error", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45479a(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (m45488vf()) {
                return;
            }
            AbstractC9516vf abstractC9516vf = f42540vf;
            if (abstractC9516vf != null && abstractC9516vf.mo29913t()) {
                return;
            }
            SensorManager sensorManagerM45483vf = m45483vf(context);
            sensorManagerM45483vf.registerListener(sensorEventListener, sensorManagerM45483vf.getDefaultSensor(4), m45482vf(i));
        } catch (Throwable th) {
            C9514mj.m45500vf("SensorHub", "startListenGyroscope error", th);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m45481t(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (m45488vf()) {
                return;
            }
            AbstractC9516vf abstractC9516vf = f42540vf;
            if (abstractC9516vf != null && abstractC9516vf.mo29913t()) {
                return;
            }
            SensorManager sensorManagerM45483vf = m45483vf(context);
            sensorManagerM45483vf.registerListener(sensorEventListener, sensorManagerM45483vf.getDefaultSensor(10), m45482vf(i));
        } catch (Throwable th) {
            C9514mj.m45500vf("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m45480dt(Context context, SensorEventListener sensorEventListener, int i) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            if (m45488vf()) {
                return;
            }
            AbstractC9516vf abstractC9516vf = f42540vf;
            if (abstractC9516vf != null && abstractC9516vf.mo29913t()) {
                return;
            }
            SensorManager sensorManagerM45483vf = m45483vf(context);
            sensorManagerM45483vf.registerListener(sensorEventListener, sensorManagerM45483vf.getDefaultSensor(1), m45482vf(i));
            sensorManagerM45483vf.registerListener(sensorEventListener, sensorManagerM45483vf.getDefaultSensor(2), m45482vf(i));
        } catch (Throwable th) {
            C9514mj.m45500vf("SensorHub", "startListenRotationVector err", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45485vf(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            m45483vf(context).unregisterListener(sensorEventListener);
        } catch (Throwable th) {
            C9514mj.m45500vf("SensorHub", "stopListen error", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45484vf(Context context, long j) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j);
    }
}
