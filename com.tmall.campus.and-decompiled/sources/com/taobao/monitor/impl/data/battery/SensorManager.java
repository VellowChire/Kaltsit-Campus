package com.taobao.monitor.impl.data.battery;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.os.Handler;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class SensorManager {
    private static final String TAG = "SensorManager";
    private static BatteryDispatcher sBatteryDispatcher;
    private static final Map<String, Integer> sSensorInfoCache = new ConcurrentHashMap();

    private static int getDelay(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 20000;
        }
        if (i == 2) {
            return 66667;
        }
        if (i != 3) {
            return i;
        }
        return 200000;
    }

    public static void setBatteryDispatcher(BatteryDispatcher batteryDispatcher) {
        sBatteryDispatcher = batteryDispatcher;
    }

    @NonNull
    public static Map<String, Integer> getCurrSensorInfo() {
        return new HashMap(sSensorInfoCache);
    }

    public static boolean registerListener(android.hardware.SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        recordRegister(sensorEventListener, i);
        return sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public static boolean registerListener(android.hardware.SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
        recordRegister(sensorEventListener, i);
        return sensorManager.registerListener(sensorEventListener, sensor, i, handler);
    }

    @RequiresApi(api = 19)
    public static boolean registerListener(android.hardware.SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2) {
        recordRegister(sensorEventListener, i);
        return sensorManager.registerListener(sensorEventListener, sensor, i, i2);
    }

    @RequiresApi(api = 19)
    public static boolean registerListener(android.hardware.SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, int i2, Handler handler) {
        recordRegister(sensorEventListener, i);
        return sensorManager.registerListener(sensorEventListener, sensor, i, i2, handler);
    }

    public static boolean registerListener(android.hardware.SensorManager sensorManager, SensorListener sensorListener, int i) {
        recordRegister(sensorListener, 3);
        return sensorManager.registerListener(sensorListener, i);
    }

    public static boolean registerListener(android.hardware.SensorManager sensorManager, SensorListener sensorListener, int i, int i2) {
        recordRegister(sensorListener, i2);
        return sensorManager.registerListener(sensorListener, i, i2);
    }

    private static void recordRegister(Object obj, int i) {
        if (obj == null) {
            return;
        }
        String name = obj.getClass().getName();
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        int delay = getDelay(i);
        sSensorInfoCache.put(name, Integer.valueOf(delay));
        BatteryDispatcher batteryDispatcher = sBatteryDispatcher;
        if (batteryDispatcher != null) {
            batteryDispatcher.sensorRegister(name, delay, jCurrentTimeMillis);
        }
        if (i <= 66667) {
            DataLoggerUtils.log(TAG, "high speed sensor register: " + name + "(" + delay + "us)");
        }
        DataLoggerUtils.log(TAG, "registerListener", name, Integer.valueOf(delay));
    }

    public static void unregisterListener(android.hardware.SensorManager sensorManager, SensorEventListener sensorEventListener) {
        sensorManager.unregisterListener(sensorEventListener);
        recordUnregister(sensorEventListener);
    }

    public static void unregisterListener(android.hardware.SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor) {
        sensorManager.unregisterListener(sensorEventListener, sensor);
        recordUnregister(sensorEventListener);
    }

    public static void unregisterListener(android.hardware.SensorManager sensorManager, SensorListener sensorListener) {
        sensorManager.unregisterListener(sensorListener);
        recordUnregister(sensorListener);
    }

    public static void unregisterListener(android.hardware.SensorManager sensorManager, SensorListener sensorListener, int i) {
        sensorManager.unregisterListener(sensorListener, i);
        recordUnregister(sensorListener);
    }

    private static void recordUnregister(Object obj) {
        if (obj == null) {
            return;
        }
        String name = obj.getClass().getName();
        sSensorInfoCache.remove(name);
        BatteryDispatcher batteryDispatcher = sBatteryDispatcher;
        if (batteryDispatcher != null) {
            batteryDispatcher.sensorUnRegister(name);
        }
        DataLoggerUtils.log(TAG, "unregisterListener", name);
    }
}
