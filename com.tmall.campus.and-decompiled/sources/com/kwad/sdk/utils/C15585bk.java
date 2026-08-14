package com.kwad.sdk.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bk */
/* JADX INFO: loaded from: classes5.dex */
public class C15585bk {
    private static volatile C15585bk bqi;
    private final Map<String, a> bqj = new ConcurrentHashMap();
    private final Map<String, CopyOnWriteArraySet<SensorEventListener>> bqk = new ConcurrentHashMap();
    private boolean bql = false;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.bk$b */
    public interface b {
        void onFailed();
    }

    /* JADX INFO: renamed from: gd */
    private static int m71165gd(int i) {
        if (i == -3) {
            return 2;
        }
        if (i != -2) {
            return i != -1 ? 3 : 0;
        }
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Sensor m71158a(C15585bk c15585bk, int i) {
        return m71164gc(i);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m71163b(C15585bk c15585bk, int i) {
        return m71165gd(i);
    }

    private C15585bk() {
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.utils.bk.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                super.onBackToForeground();
                C14994c.m68247d("SensorDataManager", "onBackToForeground ");
                SensorManager sensorManagerCheckAndObtainSensorManager = C15587bm.m71181Wt().checkAndObtainSensorManager(ServiceProvider.getContext());
                for (String str : C15585bk.this.bqj.keySet()) {
                    a aVar = (a) C15585bk.this.bqj.get(str);
                    if (aVar != null) {
                        sensorManagerCheckAndObtainSensorManager.registerListener(aVar, C15585bk.m71158a(C15585bk.this, Integer.parseInt(str.split("_")[0])), C15585bk.m71163b(C15585bk.this, Integer.parseInt(str.split("_")[1])));
                        C14994c.m68247d("SensorDataManager", "register successfully: " + str);
                    }
                }
            }

            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToBackground() {
                super.onBackToBackground();
                C14994c.m68247d("SensorDataManager", "onBackToBackground");
                SensorManager sensorManagerCheckAndObtainSensorManager = C15587bm.m71181Wt().checkAndObtainSensorManager(ServiceProvider.getContext());
                for (String str : C15585bk.this.bqj.keySet()) {
                    try {
                        sensorManagerCheckAndObtainSensorManager.unregisterListener((a) C15585bk.this.bqj.get(str));
                        C14994c.m68247d("SensorDataManager", "unregister successfully: " + str);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    @NonNull
    /* JADX INFO: renamed from: Wo */
    public static C15585bk m71157Wo() {
        if (bqi == null) {
            synchronized (C15585bk.class) {
                try {
                    if (bqi == null) {
                        bqi = new C15585bk();
                    }
                } finally {
                }
            }
        }
        return bqi;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m71168a(int i, int i2, SensorEventListener sensorEventListener, b bVar) {
        Sensor sensorM71164gc = m71164gc(i);
        if (sensorM71164gc == null) {
            if (bVar != null) {
                bVar.onFailed();
            }
            return;
        }
        String strM71156I = m71156I(i, i2);
        CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet = this.bqk.get(strM71156I);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        }
        copyOnWriteArraySet.add(sensorEventListener);
        if (copyOnWriteArraySet.size() == 1) {
            this.bqk.put(strM71156I, copyOnWriteArraySet);
            m71161a(strM71156I, i2, sensorM71164gc);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m71169a(SensorEventListener sensorEventListener) {
        try {
            for (Map.Entry<String, CopyOnWriteArraySet<SensorEventListener>> entry : this.bqk.entrySet()) {
                CopyOnWriteArraySet<SensorEventListener> value = entry.getValue();
                Iterator<SensorEventListener> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SensorEventListener next = it.next();
                    if (next.equals(sensorEventListener)) {
                        value.remove(next);
                        break;
                    }
                }
                if (value.size() == 0) {
                    m71166id(entry.getKey());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: id */
    private void m71166id(String str) {
        a aVar = this.bqj.get(str);
        if (aVar != null) {
            this.bqj.remove(str);
            try {
                C15587bm.m71181Wt().unregisterListener(aVar);
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m71161a(String str, int i, Sensor sensor) {
        boolean zUseSensorManagerDisable = C15579be.useSensorManagerDisable();
        this.bql = zUseSensorManagerDisable;
        if (zUseSensorManagerDisable) {
            return;
        }
        C15587bm.m71181Wt().registerListener(ServiceProvider.getContext(), m71167ie(str), sensor, m71165gd(i));
    }

    @Nullable
    /* JADX INFO: renamed from: gc */
    private static Sensor m71164gc(int i) {
        C15587bm c15587bmM71181Wt = C15587bm.m71181Wt();
        Context context = ServiceProvider.getContext();
        if (i == 1) {
            return c15587bmM71181Wt.getDefaultSensor(context, 10);
        }
        if (i == 2) {
            return c15587bmM71181Wt.getDefaultSensor(context, 4);
        }
        if (i == 3) {
            return c15587bmM71181Wt.getDefaultSensor(context, 1);
        }
        if (i != 4) {
            return null;
        }
        return c15587bmM71181Wt.getDefaultSensor(context, 9);
    }

    /* JADX INFO: renamed from: ie */
    private a m71167ie(String str) {
        a aVar = this.bqj.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str, this);
        this.bqj.put(str, aVar2);
        return aVar2;
    }

    /* JADX INFO: renamed from: I */
    private static String m71156I(int i, int i2) {
        return i + "_" + i2;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.bk$a */
    public static class a implements SensorEventListener {
        private final WeakReference<C15585bk> arz;
        private final String key;

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        public a(String str, C15585bk c15585bk) {
            this.key = str;
            this.arz = new WeakReference<>(c15585bk);
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            C15585bk c15585bk = this.arz.get();
            if (c15585bk != null) {
                c15585bk.m71162a(this.key, sensorEvent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m71162a(String str, SensorEvent sensorEvent) {
        CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet = this.bqk.get(str);
        if (copyOnWriteArraySet != null) {
            Iterator<SensorEventListener> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().onSensorChanged(sensorEvent);
            }
        }
    }
}
