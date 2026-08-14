package com.smartdigimkt.p1308d0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.smartdigimkt.p1316e1.AbstractC17784b;

/* JADX INFO: renamed from: com.smartdigimkt.d0.k */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17638k implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public AbstractC17784b f65411a;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        AbstractC17784b abstractC17784b = this.f65411a;
        if (abstractC17784b != null) {
            abstractC17784b.mo76774a(sensorEvent);
        }
    }
}
