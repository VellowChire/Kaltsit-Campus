package com.taobao.monitor.impl.trace;

import androidx.annotation.NonNull;
import com.taobao.monitor.impl.trace.AbsDispatcher;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class BatteryDispatcher extends AbsDispatcher<BatteryListener> {

    public interface BatteryListener {
        void batteryChanged(float f, int i, int i2);

        void screenChanged(@NonNull String str);

        void sensorRegister(String str, int i, long j);

        void sensorUnRegister(String str);
    }

    public void batteryChanged(float f, int i, int i2) {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((BatteryListener) it.next()).batteryChanged(f, i, i2);
        }
    }

    public void screenChanged(@NonNull String str) {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((BatteryListener) it.next()).screenChanged(str);
        }
    }

    public void sensorRegister(final String str, final int i, final long j) {
        foreach(new AbsDispatcher.ListenerCaller<BatteryListener>() { // from class: com.taobao.monitor.impl.trace.BatteryDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(BatteryListener batteryListener) {
                batteryListener.sensorRegister(str, i, j);
            }
        });
    }

    public void sensorUnRegister(final String str) {
        foreach(new AbsDispatcher.ListenerCaller<BatteryListener>() { // from class: com.taobao.monitor.impl.trace.BatteryDispatcher.2
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(BatteryListener batteryListener) {
                batteryListener.sensorUnRegister(str);
            }
        });
    }
}
