package com.kwad.sdk.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.SparseArray;
import com.kwad.sdk.core.p1107d.C14994c;
import com.ubixnow.ooooo.o0O0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bm */
/* JADX INFO: loaded from: classes5.dex */
public class C15587bm {
    private static C15587bm bqv;
    private SensorManager bqw;
    private final List<Integer> bqx;
    private final SparseArray<Sensor> bqy;

    /* JADX INFO: renamed from: Wt */
    public static C15587bm m71181Wt() {
        if (bqv == null) {
            synchronized (C15587bm.class) {
                try {
                    if (bqv == null) {
                        bqv = new C15587bm();
                    }
                } finally {
                }
            }
        }
        return bqv;
    }

    private C15587bm() {
        ArrayList arrayList = new ArrayList();
        this.bqx = arrayList;
        this.bqy = new SparseArray<>();
        arrayList.addAll(Arrays.asList(1, 9, 10, 2, 4));
    }

    public final SensorManager checkAndObtainSensorManager(Context context) {
        if (m71183Wv()) {
            return m71184em(context);
        }
        return null;
    }

    public final Sensor getDefaultSensor(Context context, int i) {
        C14994c.m68247d("SensorManagerWrapper", "getDefaultSensor type:" + i);
        if (!m71183Wv()) {
            C14994c.m68256w("SensorManagerWrapper", "getDefaultSensor checkEnableSensor not enable sensor");
            return null;
        }
        if (this.bqy.get(i) == null) {
            if (!this.bqx.contains(Integer.valueOf(i))) {
                this.bqx.add(Integer.valueOf(i));
            }
            m71185en(context);
        }
        Sensor sensor = this.bqy.get(i);
        C14994c.m68256w("SensorManagerWrapper", "getDefaultSensor result:" + sensor);
        return sensor;
    }

    public final boolean registerListener(Context context, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        C14994c.m68247d("SensorManagerWrapper", "registerListener sensor:" + sensor + ", listener: " + sensorEventListener);
        if (!m71183Wv()) {
            return false;
        }
        try {
            return m71184em(context).registerListener(sensorEventListener, sensor, i);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void unregisterListener(SensorEventListener sensorEventListener) {
        SensorManager sensorManager;
        C14994c.m68247d("SensorManagerWrapper", "unregisterListener listener:" + sensorEventListener);
        if (m71183Wv() && (sensorManager = this.bqw) != null) {
            try {
                sensorManager.unregisterListener(sensorEventListener);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: Wu */
    private static boolean m71182Wu() {
        return !C15579be.useSensorManagerDisable();
    }

    /* JADX INFO: renamed from: em */
    private SensorManager m71184em(Context context) {
        if (this.bqw == null) {
            this.bqw = (SensorManager) context.getSystemService(o0O0o.o00OoO0o);
        }
        return this.bqw;
    }

    /* JADX INFO: renamed from: en */
    private void m71185en(Context context) {
        SensorManager sensorManagerM71184em = m71184em(context);
        C14994c.m68256w("SensorManagerWrapper", "fetchMultiSensors SensorManager.getSensorList call ");
        List<Sensor> sensorList = sensorManagerM71184em.getSensorList(-1);
        if (sensorList != null) {
            Iterator<Integer> it = this.bqx.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                Iterator<Sensor> it2 = sensorList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Sensor next = it2.next();
                        if (iIntValue == next.getType()) {
                            this.bqy.put(iIntValue, next);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Wv */
    private boolean m71183Wv() {
        boolean zM71182Wu = m71182Wu();
        C14994c.m68247d("SensorManagerWrapper", "checkEnableSensor enable:" + zM71182Wu);
        if (zM71182Wu) {
            return true;
        }
        this.bqw = null;
        return false;
    }
}
