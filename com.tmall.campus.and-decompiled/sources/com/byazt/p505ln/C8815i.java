package com.byazt.p505ln;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.byazt.p675tg.InterfaceC10114vf;
import com.ubixnow.ooooo.o0O0o;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.ln.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 73})
public final class C8815i implements InterfaceC8836z {

    /* JADX INFO: renamed from: vf */
    public static volatile C8815i f39089vf;

    /* JADX INFO: renamed from: a */
    public final SensorManager f39090a;

    /* JADX INFO: renamed from: dt */
    public volatile Sensor f39091dt;

    /* JADX INFO: renamed from: i */
    public volatile Sensor f39092i;

    /* JADX INFO: renamed from: t */
    public volatile Sensor f39094t;

    /* JADX INFO: renamed from: w */
    public volatile Sensor f39095w;

    /* JADX INFO: renamed from: mj */
    public final ConcurrentHashMap<Sensor, CopyOnWriteArraySet<SensorEventListener>> f39093mj = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y */
    public final SensorEventListener f39096y = new SensorEventListener() { // from class: com.byazt.ln.i.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet;
            if (sensorEvent == null || sensorEvent.sensor == null || (copyOnWriteArraySet = (CopyOnWriteArraySet) C8815i.this.f39093mj.get(sensorEvent.sensor)) == null) {
                return;
            }
            for (SensorEventListener sensorEventListener : copyOnWriteArraySet) {
                if (sensorEventListener != null) {
                    sensorEventListener.onSensorChanged(sensorEvent);
                }
            }
        }
    };

    private C8815i(Context context) {
        this.f39090a = (SensorManager) context.getSystemService(o0O0o.o00OoO0o);
    }

    /* JADX INFO: renamed from: vf */
    public static C8815i m41010vf(Context context) {
        if (f39089vf == null) {
            synchronized (C8815i.class) {
                try {
                    if (f39089vf == null) {
                        f39089vf = new C8815i(context);
                    }
                } finally {
                }
            }
        }
        return f39089vf;
    }

    /* JADX INFO: renamed from: a */
    private Sensor m41006a() {
        if (this.f39094t == null) {
            synchronized (C8815i.class) {
                try {
                    if (this.f39094t == null) {
                        this.f39094t = this.f39090a.getDefaultSensor(1);
                    }
                } finally {
                }
            }
        }
        return this.f39094t;
    }

    /* JADX INFO: renamed from: t */
    private Sensor m41009t() {
        if (this.f39091dt == null) {
            synchronized (C8815i.class) {
                try {
                    if (this.f39091dt == null) {
                        this.f39091dt = this.f39090a.getDefaultSensor(15);
                    }
                } finally {
                }
            }
        }
        return this.f39091dt;
    }

    /* JADX INFO: renamed from: dt */
    private Sensor m41007dt() {
        if (this.f39092i == null) {
            synchronized (C8815i.class) {
                try {
                    if (this.f39092i == null) {
                        this.f39092i = this.f39090a.getDefaultSensor(4);
                    }
                } finally {
                }
            }
        }
        return this.f39092i;
    }

    /* JADX INFO: renamed from: i */
    private Sensor m41008i() {
        if (this.f39095w == null) {
            synchronized (C8815i.class) {
                try {
                    if (this.f39095w == null) {
                        this.f39095w = this.f39090a.getDefaultSensor(10);
                    }
                } finally {
                }
            }
        }
        return this.f39095w;
    }

    @Override // com.byazt.p505ln.InterfaceC8836z
    /* JADX INFO: renamed from: vf */
    public Sensor mo41013vf(int i) {
        if (i == 1) {
            return m41006a();
        }
        if (i == 4) {
            return m41007dt();
        }
        if (i == 10) {
            return m41008i();
        }
        if (i != 15) {
            return null;
        }
        return m41009t();
    }

    @Override // com.byazt.p505ln.InterfaceC8836z
    /* JADX INFO: renamed from: vf */
    public boolean mo41015vf(SensorEventListener sensorEventListener, Sensor sensor, int i) {
        boolean zRegisterListener;
        if (sensorEventListener == null || sensor == null) {
            return false;
        }
        CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet = this.f39093mj.get(sensor);
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            zRegisterListener = this.f39090a.registerListener(this.f39096y, sensor, i);
            C8826qa.m41136vf("TMe", "--==--- new reg sys: " + zRegisterListener + ", " + sensor.getName() + ", " + sensorEventListener.hashCode());
        } else {
            zRegisterListener = true;
        }
        if (zRegisterListener) {
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                this.f39093mj.put(sensor, copyOnWriteArraySet);
            }
            copyOnWriteArraySet.add(sensorEventListener);
            C8826qa.m41136vf("TMe", "--==--- new reg: " + sensor.getName() + ", " + sensorEventListener.hashCode());
        }
        return zRegisterListener;
    }

    @Override // com.byazt.p505ln.InterfaceC8836z
    /* JADX INFO: renamed from: vf */
    public void mo41014vf(SensorEventListener sensorEventListener) {
        if (sensorEventListener == null) {
            return;
        }
        for (Map.Entry<Sensor, CopyOnWriteArraySet<SensorEventListener>> entry : this.f39093mj.entrySet()) {
            if (entry != null) {
                Sensor key = entry.getKey();
                CopyOnWriteArraySet<SensorEventListener> value = entry.getValue();
                if (value != null && value.contains(sensorEventListener)) {
                    value.remove(sensorEventListener);
                    StringBuilder sb = new StringBuilder("--==---- new unreg sensor: ");
                    sb.append(key != null ? key.getName() : "sensorNull");
                    sb.append(", ");
                    sb.append(sensorEventListener.hashCode());
                    C8826qa.m41136vf("TMe", sb.toString());
                    if (value.isEmpty() && key != null) {
                        try {
                            this.f39090a.unregisterListener(this.f39096y, key);
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                        C8826qa.m41136vf("TMe", "--==---- new unreg sys sensor: " + key.getName());
                    }
                }
            }
        }
        C8826qa.m41136vf("TMe", "--==---- new unreg shake size: " + m41012vf());
    }

    /* JADX INFO: renamed from: vf */
    public int m41012vf() {
        CopyOnWriteArraySet<SensorEventListener> value;
        int size = 0;
        for (Map.Entry<Sensor, CopyOnWriteArraySet<SensorEventListener>> entry : this.f39093mj.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                size += value.size();
            }
        }
        return size;
    }
}
