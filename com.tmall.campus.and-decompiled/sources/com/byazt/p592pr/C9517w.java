package com.byazt.p592pr;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.alibaba.p035ha.bizerrorreporter.BizErrorBuilder;
import com.byazt.p428i.C8209z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pr.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, 80})
public class C9517w {

    /* JADX INFO: renamed from: a */
    public WeakReference<C9518y> f42555a;

    /* JADX INFO: renamed from: vf */
    public Context f42560vf;

    /* JADX INFO: renamed from: t */
    public Map<String, vf> f42559t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public SensorEventListener f42556dt = new SensorEventListener() { // from class: com.byazt.pr.w.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            C9518y c9518yM45508dt;
            if (sensorEvent.sensor.getType() != 1 || (c9518yM45508dt = C9517w.this.m45508dt()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put(C8209z.f35854vf, f3);
                c9518yM45508dt.m45608vf("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: i */
    public SensorEventListener f42557i = new SensorEventListener() { // from class: com.byazt.pr.w.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            C9518y c9518yM45508dt;
            if (sensorEvent.sensor.getType() != 4 || (c9518yM45508dt = C9517w.this.m45508dt()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put(C8209z.f35854vf, degrees3);
                c9518yM45508dt.m45608vf("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: w */
    public SensorEventListener f42561w = new SensorEventListener() { // from class: com.byazt.pr.w.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            C9518y c9518yM45508dt;
            if (sensorEvent.sensor.getType() != 10 || (c9518yM45508dt = C9517w.this.m45508dt()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put(C8209z.f35854vf, f3);
                c9518yM45508dt.m45608vf("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: mj */
    public SensorEventListener f42558mj = new SensorEventListener() { // from class: com.byazt.pr.w.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = C9511fo.f42536a;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = C9511fo.f42539t;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = C9511fo.f42537dt;
            SensorManager.getRotationMatrix(fArr5, null, C9511fo.f42536a, C9511fo.f42539t);
            float[] fArr6 = C9511fo.f42538i;
            SensorManager.getOrientation(fArr5, fArr6);
            C9518y c9518yM45508dt = C9517w.this.m45508dt();
            if (c9518yM45508dt == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put(BizErrorBuilder._TARGET, f2);
                jSONObject.put("gamma", f3);
                c9518yM45508dt.m45608vf("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: com.byazt.pr.w$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        JSONObject mo45519vf(JSONObject jSONObject) throws Throwable;
    }

    public C9517w(C9518y c9518y) {
        this.f42560vf = c9518y.getContext();
        this.f42555a = new WeakReference<>(c9518y);
        m45513t();
    }

    /* JADX INFO: renamed from: vf */
    public Set<String> m45517vf() {
        return this.f42559t.keySet();
    }

    /* JADX INFO: renamed from: t */
    private void m45513t() {
        this.f42559t.put("adInfo", new vf() { // from class: com.byazt.pr.w.45
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                if (c9518yM45508dt != null) {
                    JSONObject jSONObjectM45598tn = c9518yM45508dt.m45598tn();
                    if (jSONObjectM45598tn != null) {
                        jSONObjectM45598tn.put("code", 1);
                        return jSONObjectM45598tn;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.f42559t.put("appInfo", new vf() { // from class: com.byazt.pr.w.56
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.5.1");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = C9517w.this.m45517vf().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                if (c9518yM45508dt != null) {
                    jSONObject2.put("deviceId", c9518yM45508dt.m45611w());
                    jSONObject2.put(XStateConstants.KEY_NETTYPE, c9518yM45508dt.m45588qa());
                    jSONObject2.put("innerAppName", c9518yM45508dt.m45593t());
                    jSONObject2.put("appName", c9518yM45508dt.m45562dt());
                    jSONObject2.put("appVersion", c9518yM45508dt.m45575i());
                    Map<String, String> mapM45604vf = c9518yM45508dt.m45604vf();
                    for (String str : mapM45604vf.keySet()) {
                        jSONObject2.put(str, mapM45604vf.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.f42559t.put("playableSDKInfo", new vf() { // from class: com.byazt.pr.w.61
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.5.1");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.f42559t.put("subscribe_app_ad", new vf() { // from class: com.byazt.pr.w.62
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("download_app_ad", new vf() { // from class: com.byazt.pr.w.63
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("isViewable", new vf() { // from class: com.byazt.pr.w.2
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                if (c9518yM45508dt == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", c9518yM45508dt.m45618y());
                return jSONObject3;
            }
        });
        this.f42559t.put("getVolume", new vf() { // from class: com.byazt.pr.w.3
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                if (c9518yM45508dt == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", c9518yM45508dt.m45583mj());
                return jSONObject3;
            }
        });
        this.f42559t.put("getScreenSize", new vf() { // from class: com.byazt.pr.w.4
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                if (c9518yM45508dt == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45576jq = c9518yM45508dt.m45576jq();
                jSONObjectM45576jq.put("code", 1);
                return jSONObjectM45576jq;
            }
        });
        this.f42559t.put("start_accelerometer_observer", new vf() { // from class: com.byazt.pr.w.5
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C9514mj.m45500vf("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C9511fo.m45486vf(C9517w.this.f42560vf, C9517w.this.f42556dt, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("close_accelerometer_observer", new vf() { // from class: com.byazt.pr.w.6
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C9511fo.m45485vf(C9517w.this.f42560vf, C9517w.this.f42556dt);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f42559t.put("start_gyro_observer", new vf() { // from class: com.byazt.pr.w.7
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C9514mj.m45500vf("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C9511fo.m45479a(C9517w.this.f42560vf, C9517w.this.f42557i, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("close_gyro_observer", new vf() { // from class: com.byazt.pr.w.8
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C9511fo.m45485vf(C9517w.this.f42560vf, C9517w.this.f42557i);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f42559t.put("start_accelerometer_grativityless_observer", new vf() { // from class: com.byazt.pr.w.9
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C9514mj.m45500vf("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C9511fo.m45481t(C9517w.this.f42560vf, C9517w.this.f42561w, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("close_accelerometer_grativityless_observer", new vf() { // from class: com.byazt.pr.w.10
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C9511fo.m45485vf(C9517w.this.f42560vf, C9517w.this.f42561w);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f42559t.put("start_rotation_vector_observer", new vf() { // from class: com.byazt.pr.w.11
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C9514mj.m45500vf("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C9511fo.m45480dt(C9517w.this.f42560vf, C9517w.this.f42558mj, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("close_rotation_vector_observer", new vf() { // from class: com.byazt.pr.w.13
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C9511fo.m45485vf(C9517w.this.f42560vf, C9517w.this.f42558mj);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f42559t.put("device_shake", new vf() { // from class: com.byazt.pr.w.14
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C9511fo.m45484vf(C9517w.this.f42560vf, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f42559t.put("device_shake_short", new vf() { // from class: com.byazt.pr.w.15
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C9511fo.m45484vf(C9517w.this.f42560vf, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f42559t.put("playable_style", new vf() { // from class: com.byazt.pr.w.16
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt != null) {
                    JSONObject jSONObjectM45552a = c9518yM45508dt.m45552a();
                    jSONObjectM45552a.put("code", 1);
                    return jSONObjectM45552a;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.f42559t.put("sendReward", new vf() { // from class: com.byazt.pr.w.17
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt != null) {
                    c9518yM45508dt.m45585ot();
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.f42559t.put("webview_time_track", new vf() { // from class: com.byazt.pr.w.18
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.f42559t.put("playable_event", new vf() { // from class: com.byazt.pr.w.19
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45555a(jSONObject.optString("event", null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("reportAd", new vf() { // from class: com.byazt.pr.w.20
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("close", new vf() { // from class: com.byazt.pr.w.21
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("openAdLandPageLinks", new vf() { // from class: com.byazt.pr.w.22
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("get_viewport", new vf() { // from class: com.byazt.pr.w.24
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45557c = c9518yM45508dt.m45557c();
                jSONObjectM45557c.put("code", 1);
                return jSONObjectM45557c;
            }
        });
        this.f42559t.put("jssdk_load_finish", new vf() { // from class: com.byazt.pr.w.25
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45580mg();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_material_render_result", new vf() { // from class: com.byazt.pr.w.26
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45621z(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("detect_change_playable_click", new vf() { // from class: com.byazt.pr.w.27
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45568g = c9518yM45508dt.m45568g();
                jSONObjectM45568g.put("code", 1);
                return jSONObjectM45568g;
            }
        });
        this.f42559t.put("check_camera_permission", new vf() { // from class: com.byazt.pr.w.28
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45578l = c9518yM45508dt.m45578l();
                jSONObjectM45578l.put("code", 1);
                return jSONObjectM45578l;
            }
        });
        this.f42559t.put("check_external_storage", new vf() { // from class: com.byazt.pr.w.29
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45577ju = c9518yM45508dt.m45577ju();
                if (jSONObjectM45577ju.isNull("result")) {
                    jSONObjectM45577ju.put("code", -1);
                } else {
                    jSONObjectM45577ju.put("code", 1);
                }
                return jSONObjectM45577ju;
            }
        });
        this.f42559t.put("playable_open_camera", new vf() { // from class: com.byazt.pr.w.30
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45609vf(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_pick_photo", new vf() { // from class: com.byazt.pr.w.31
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45556a(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_download_media_in_photos", new vf() { // from class: com.byazt.pr.w.32
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45596t(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_preventTouchEvent", new vf() { // from class: com.byazt.pr.w.33
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45564dt(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_settings_info", new vf() { // from class: com.byazt.pr.w.35
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45572h = c9518yM45508dt.m45572h();
                jSONObjectM45572h.put("code", 1);
                return jSONObjectM45572h;
            }
        });
        this.f42559t.put("playable_load_main_scene", new vf() { // from class: com.byazt.pr.w.36
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45558cp();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_enter_section", new vf() { // from class: com.byazt.pr.w.37
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45613w(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_end", new vf() { // from class: com.byazt.pr.w.38
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45586p();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_finish_play_playable", new vf() { // from class: com.byazt.pr.w.39
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45565e();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_transfrom_module_show", new vf() { // from class: com.byazt.pr.w.40
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45587pw();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_transfrom_module_change_color", new vf() { // from class: com.byazt.pr.w.41
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45614ww();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_set_scroll_rect", new vf() { // from class: com.byazt.pr.w.42
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_click_area", new vf() { // from class: com.byazt.pr.w.43
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45582mj(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_real_play_start", new vf() { // from class: com.byazt.pr.w.44
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_material_first_frame_show", new vf() { // from class: com.byazt.pr.w.46
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45597td();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_stuck_check_pong", new vf() { // from class: com.byazt.pr.w.47
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45619yz();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_material_adnormal_mask", new vf() { // from class: com.byazt.pr.w.48
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                c9518yM45508dt.m45617y(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_long_press_panel", new vf() { // from class: com.byazt.pr.w.49
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_alpha_player_play", new vf() { // from class: com.byazt.pr.w.50
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_transfrom_module_highlight", new vf() { // from class: com.byazt.pr.w.51
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_send_click_event", new vf() { // from class: com.byazt.pr.w.52
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_query_media_permission_declare", new vf() { // from class: com.byazt.pr.w.53
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45569g = c9518yM45508dt.m45569g(jSONObject);
                jSONObjectM45569g.put("code", 1);
                return jSONObjectM45569g;
            }
        });
        this.f42559t.put("playable_query_media_permission_enable", new vf() { // from class: com.byazt.pr.w.54
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                C9518y c9518yM45508dt = C9517w.this.m45508dt();
                JSONObject jSONObject2 = new JSONObject();
                if (c9518yM45508dt == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectM45567fo = c9518yM45508dt.m45567fo(jSONObject);
                jSONObjectM45567fo.put("code", 1);
                return jSONObjectM45567fo;
            }
        });
        this.f42559t.put("playable_apply_media_permission", new vf() { // from class: com.byazt.pr.w.55
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_start_kws", new vf() { // from class: com.byazt.pr.w.57
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_close_kws", new vf() { // from class: com.byazt.pr.w.58
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_video_preload_task_add", new vf() { // from class: com.byazt.pr.w.59
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f42559t.put("playable_video_preload_task_cancel", new vf() { // from class: com.byazt.pr.w.60
            @Override // com.byazt.p592pr.C9517w.vf
            /* JADX INFO: renamed from: vf */
            public JSONObject mo45519vf(JSONObject jSONObject) throws Throwable {
                AbstractC9516vf abstractC9516vfM45510i = C9517w.this.m45510i();
                JSONObject jSONObject2 = new JSONObject();
                if (abstractC9516vfM45510i == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public C9518y m45508dt() {
        WeakReference<C9518y> weakReference = this.f42555a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public AbstractC9516vf m45510i() {
        C9518y c9518yM45508dt = m45508dt();
        if (c9518yM45508dt == null) {
            return null;
        }
        return c9518yM45508dt.m45559cz();
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m45518vf(String str, JSONObject jSONObject) {
        try {
            vf vfVar = this.f42559t.get(str);
            if (vfVar == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return vfVar.mo45519vf(jSONObject);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45516a() {
        C9511fo.m45485vf(this.f42560vf, this.f42556dt);
        C9511fo.m45485vf(this.f42560vf, this.f42557i);
        C9511fo.m45485vf(this.f42560vf, this.f42561w);
        C9511fo.m45485vf(this.f42560vf, this.f42558mj);
    }
}
