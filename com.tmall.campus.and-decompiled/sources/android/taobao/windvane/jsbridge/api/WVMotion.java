package android.taobao.windvane.jsbridge.api;

import android.annotation.TargetApi;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Vibrator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVDeniedRunnable;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.ShakeListener;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.ubixnow.ooooo.o0O0o;
import java.net.URLDecoder;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVMotion extends WVApiPlugin implements Handler.Callback {
    public BlowSensor blowSensor;
    public Vibrator vibrator;
    public ShakeListener mShakeListener = null;

    /* JADX INFO: renamed from: sm */
    public SensorManager f13sm = null;
    public long currentTime = 0;
    public long currentTime2 = 0;
    public long frequency = 0;
    public long frequency2 = 0;
    public WVCallBackContext mCallback = null;
    public SensorEventListener mSensorListener = new SensorEventListener() { // from class: android.taobao.windvane.jsbridge.api.WVMotion.2
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (9 == sensorEvent.sensor.getType() && WVMotion.this.frequency <= System.currentTimeMillis() - WVMotion.this.currentTime) {
                float[] fArr = sensorEvent.values;
                String str = "{\"x\":\"" + ((-fArr[0]) / 10.0f) + "\",\"y\":\"" + ((-fArr[1]) / 10.0f) + "\",\"z\":\"" + ((-fArr[2]) / 10.0f) + "\"}";
                if (WVMotion.this.mCallback != null) {
                    WVMotion.this.mCallback.fireEvent("motion.gyro", str);
                } else {
                    WVMotion.this.stopListenGyro();
                }
                WVMotion.this.currentTime = System.currentTimeMillis();
            }
        }
    };
    public SensorEventListener mSensorListener2 = new SensorEventListener() { // from class: android.taobao.windvane.jsbridge.api.WVMotion.3
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (4 == sensorEvent.sensor.getType() && WVMotion.this.frequency2 <= System.currentTimeMillis() - WVMotion.this.currentTime2) {
                float[] fArr = sensorEvent.values;
                String str = "{\"alpha\":\"" + fArr[0] + "\",\"beta\":\"" + fArr[1] + "\",\"gama\":\"" + fArr[2] + "\"}";
                if (WVMotion.this.mCallback != null) {
                    WVMotion.this.mCallback.fireEvent("WV.Event.Motion.RotationRate", str);
                } else {
                    WVMotion.this.stopListenRota();
                }
                WVMotion.this.currentTime2 = System.currentTimeMillis();
            }
        }
    };
    public Handler handler = new Handler(Looper.getMainLooper(), this);

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) {
        if ("listeningShake".equals(str)) {
            listeningShake(wVCallBackContext, str2);
        } else if ("vibrate".equals(str)) {
            vibrate(wVCallBackContext, str2);
        } else if ("listenBlow".equals(str)) {
            try {
                PermissionProposer.buildPermissionTask(this.mContext, new String[]{"android.permission.RECORD_AUDIO"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVMotion.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WVMotion.this.listenBlow(wVCallBackContext, str2);
                    }
                }).setTaskOnPermissionDenied(new WVDeniedRunnable(wVCallBackContext, "NO_PERMISSION")).execute();
            } catch (Exception unused) {
            }
        } else if ("stopListenBlow".equals(str)) {
            stopListenBlow(wVCallBackContext, str2);
        } else if ("listenGyro".equals(str)) {
            listenGyro(wVCallBackContext, str2);
        } else {
            if (!"listenRotationRate".equals(str)) {
                return false;
            }
            listenRotationRate(wVCallBackContext, str2);
        }
        return true;
    }

    public synchronized void listeningShake(WVCallBackContext wVCallBackContext, String str) {
        boolean z;
        WVResult wVResult = new WVResult();
        boolean z2 = false;
        long jOptLong = 500;
        long jOptLong2 = 1000;
        if (TextUtils.isEmpty(str)) {
            z = false;
        } else {
            try {
                str = URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
            } catch (Exception unused) {
                TaoLog.m19e("WVMotion", "listeningShake: param decode error, param=" + str);
                z2 = true;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                z = jSONObject.getBoolean(DAttrConstant.VIEW_EVENT_FLAG);
                jOptLong = jSONObject.optLong("frequency", 500L);
                jOptLong2 = jSONObject.optLong("checkFrequency", 1000L);
            } catch (JSONException unused2) {
                TaoLog.m19e("WVMotion", "listeningShake: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        if (z2) {
            if (TaoLog.getLogStatus()) {
                TaoLog.m25w("WVMotion", "listeningShake: isFail");
            }
            wVCallBackContext.error(wVResult);
            return;
        }
        if (z) {
            TaoLog.m19e("WVMotion", "listeningShake: start ...");
            ShakeListener shakeListener = this.mShakeListener;
            if (shakeListener != null) {
                shakeListener.stop();
            }
            ShakeListener shakeListener2 = new ShakeListener(this.mContext, jOptLong2);
            this.mShakeListener = shakeListener2;
            shakeListener2.setOnShakeListener(new MyShakeListener(wVCallBackContext, jOptLong));
            wVCallBackContext.success(wVResult);
        } else {
            TaoLog.m19e("WVMotion", "listeningShake: stop.");
            Message message = new Message();
            message.what = 1;
            message.obj = wVCallBackContext;
            Handler handler = this.handler;
            if (handler != null) {
                handler.sendMessage(message);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            stopShake();
            Object obj = message.obj;
            if (obj instanceof WVCallBackContext) {
                ((WVCallBackContext) obj).success(new WVResult());
            }
            return true;
        }
        if (i != 4101) {
            if (i != 4102) {
                return false;
            }
            WVCallBackContext wVCallBackContext = this.mCallback;
            if (wVCallBackContext != null) {
                wVCallBackContext.error(new WVResult());
            }
            return true;
        }
        if (!this.isAlive) {
            return true;
        }
        WVResult wVResult = new WVResult();
        wVResult.setSuccess();
        wVResult.addData("pass", "1");
        WVCallBackContext wVCallBackContext2 = this.mCallback;
        if (wVCallBackContext2 != null) {
            wVCallBackContext2.fireEvent("motion.blow", wVResult.toJsonString());
        }
        return true;
    }

    public class MyShakeListener implements ShakeListener.OnShakeListener {
        public long frequency;
        public long mLastUpdateTime = 0;
        public WVCallBackContext wvCallback;

        public MyShakeListener(WVCallBackContext wVCallBackContext, long j) {
            this.wvCallback = wVCallBackContext;
            this.frequency = j;
        }

        @Override // android.taobao.windvane.jsbridge.api.ShakeListener.OnShakeListener
        public void onShake() {
            if (((WVApiPlugin) WVMotion.this).isAlive) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.mLastUpdateTime < this.frequency) {
                    return;
                }
                WVResult wVResult = new WVResult();
                wVResult.setSuccess();
                WVCallBackContext wVCallBackContext = this.wvCallback;
                if (wVCallBackContext != null) {
                    wVCallBackContext.fireEvent("motion.shake", wVResult.toJsonString());
                }
                this.mLastUpdateTime = jCurrentTimeMillis;
            }
        }
    }

    public final void stopListenGyro() {
        SensorManager sensorManager = this.f13sm;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.mSensorListener;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
            }
            this.f13sm = null;
        }
    }

    public final void stopListenRota() {
        SensorManager sensorManager = this.f13sm;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.mSensorListener2;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
            }
            this.f13sm = null;
        }
    }

    public final void stopShake() {
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.stop();
            this.mShakeListener = null;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        stopShake();
        stopListenGyro();
        stopListenRota();
        Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.cancel();
            this.vibrator = null;
        }
        this.mCallback = null;
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.stop();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    @TargetApi(9)
    public void onResume() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.f13sm;
        if (sensorManager != null && (sensorEventListener = this.mSensorListener) != null) {
            sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(9), 3);
        }
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.resume();
        }
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.start();
        }
        super.onResume();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onPause() {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.f13sm;
        if (sensorManager != null && (sensorEventListener = this.mSensorListener) != null) {
            sensorManager.unregisterListener(sensorEventListener);
        }
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.pause();
        }
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.stop();
        }
        super.onPause();
    }

    public synchronized void vibrate(WVCallBackContext wVCallBackContext, String str) {
        try {
            WVResult wVResult = new WVResult();
            try {
                int iOptInt = new JSONObject(str).optInt("duration", 350);
                int i = iOptInt >= 0 ? iOptInt : 350;
                if (this.vibrator == null) {
                    this.vibrator = (Vibrator) this.mContext.getSystemService("vibrator");
                }
                this.vibrator.vibrate(i);
                TaoLog.m17d("WVMotion", "vibrate: start ...");
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                TaoLog.m19e("WVMotion", "vibrate: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void stopListenBlow(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("WVMotion", "stopListenBlow: stopped. " + str);
            }
            BlowSensor blowSensor = this.blowSensor;
            if (blowSensor != null) {
                blowSensor.stop();
                this.blowSensor = null;
            }
            wVCallBackContext.success(new WVResult());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void listenBlow(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("WVMotion", "listenBlow: start. " + str);
            }
            this.mCallback = wVCallBackContext;
            BlowSensor blowSensor = this.blowSensor;
            if (blowSensor != null) {
                blowSensor.stop();
            }
            BlowSensor blowSensor2 = new BlowSensor(this.handler);
            this.blowSensor = blowSensor2;
            blowSensor2.start();
            wVCallBackContext.success(new WVResult());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void listenRotationRate(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("WVMotion", "listenRotationRate:  " + str);
            }
            WVResult wVResult = new WVResult();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.frequency2 = jSONObject.optInt("frequency", 100);
                boolean zOptBoolean = jSONObject.optBoolean(DAttrConstant.VIEW_EVENT_FLAG);
                this.mCallback = wVCallBackContext;
                if (this.f13sm == null) {
                    this.f13sm = (SensorManager) this.mContext.getSystemService(o0O0o.o00OoO0o);
                }
                if (zOptBoolean) {
                    SensorManager sensorManager = this.f13sm;
                    sensorManager.registerListener(this.mSensorListener2, sensorManager.getDefaultSensor(4), 3);
                    this.currentTime = System.currentTimeMillis();
                } else {
                    stopListenRota();
                }
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                TaoLog.m19e("WVMotion", "vibrate: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void listenGyro(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("WVMotion", "listenGyro:  " + str);
            }
            WVResult wVResult = new WVResult();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.frequency = jSONObject.optInt("frequency", 100);
                boolean zOptBoolean = jSONObject.optBoolean(DAttrConstant.VIEW_EVENT_FLAG);
                this.mCallback = wVCallBackContext;
                if (this.f13sm == null) {
                    this.f13sm = (SensorManager) this.mContext.getSystemService(o0O0o.o00OoO0o);
                }
                if (zOptBoolean) {
                    SensorManager sensorManager = this.f13sm;
                    sensorManager.registerListener(this.mSensorListener, sensorManager.getDefaultSensor(9), 3);
                    this.currentTime = System.currentTimeMillis();
                } else {
                    stopListenGyro();
                }
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                TaoLog.m19e("WVMotion", "vibrate: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
