package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.kwad.components.offline.api.core.api.ISensorManagerProxy;
import com.kwad.sdk.utils.C15587bm;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C13806s implements ISensorManagerProxy {
    @Override // com.kwad.components.offline.api.core.api.ISensorManagerProxy
    public final SensorManager checkAndObtainSensorManager(Context context) {
        return C15587bm.m71181Wt().checkAndObtainSensorManager(context);
    }

    @Override // com.kwad.components.offline.api.core.api.ISensorManagerProxy
    public final Sensor getDefaultSensor(Context context, int i) {
        return C15587bm.m71181Wt().getDefaultSensor(context, i);
    }

    @Override // com.kwad.components.offline.api.core.api.ISensorManagerProxy
    public final boolean registerListener(Context context, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        return C15587bm.m71181Wt().registerListener(context, sensorEventListener, sensor, i);
    }

    @Override // com.kwad.components.offline.api.core.api.ISensorManagerProxy
    public final void unregisterListener(SensorEventListener sensorEventListener) {
        C15587bm.m71181Wt().unregisterListener(sensorEventListener);
    }
}
