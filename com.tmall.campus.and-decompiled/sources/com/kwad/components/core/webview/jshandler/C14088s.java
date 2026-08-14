package com.kwad.components.core.webview.jshandler;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15585bk;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C14088s implements SensorEventListener, InterfaceC15240a {
    private Map<Integer, InterfaceC15242c> apM = new ConcurrentHashMap();

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerSensorListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (!TextUtils.isEmpty(str)) {
            a aVar = new a();
            try {
                aVar.parseJson(new JSONObject(str));
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.apM.put(Integer.valueOf(aVar.type), interfaceC15242c);
            m65134a(aVar.type, aVar.apO, interfaceC15242c);
            return;
        }
        interfaceC15242c.onError(-1, "data is empty");
    }

    /* JADX INFO: renamed from: a */
    private void m65134a(int i, int i2, final InterfaceC15242c interfaceC15242c) {
        C15585bk.m71157Wo().m71168a(i, i2, this, new C15585bk.b() { // from class: com.kwad.components.core.webview.jshandler.s.1
            @Override // com.kwad.sdk.utils.C15585bk.b
            public final void onFailed() {
                interfaceC15242c.onError(-1, "sensor is not support");
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        C15585bk.m71157Wo().m71169a(this);
    }

    /* JADX INFO: renamed from: a */
    private void m65135a(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 4) {
            type = 2;
        } else if (type == 10) {
            type = 1;
        }
        InterfaceC15242c interfaceC15242c = this.apM.get(Integer.valueOf(type));
        if (interfaceC15242c == null) {
            return;
        }
        ArrayList<Float> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            float[] fArr = sensorEvent.values;
            if (i < fArr.length) {
                arrayList.add(Float.valueOf(fArr[i]));
                i++;
            } else {
                a aVar = new a();
                aVar.apP = arrayList;
                aVar.timestamp = sensorEvent.timestamp;
                aVar.accuracy = sensorEvent.accuracy;
                interfaceC15242c.mo64925b(aVar);
                return;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        m65135a(sensorEvent);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.s$a */
    public static class a extends C15131a {
        public int accuracy;
        public int apO;
        public ArrayList<Float> apP;
        public long timestamp;
        public int type;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            int i = this.type;
            if (i != 0) {
                C15548ac.putValue(jSONObject, "type", i);
            }
            int i2 = this.apO;
            if (i2 != 0) {
                C15548ac.putValue(jSONObject, "interval", i2);
            }
            long j = this.timestamp;
            if (j != 0) {
                C15548ac.putValue(jSONObject, "timestamp", j);
            }
            int i3 = this.accuracy;
            if (i3 != 0) {
                C15548ac.putValue(jSONObject, "accuracy", i3);
            }
            if (!this.apP.isEmpty()) {
                C15548ac.putValue(jSONObject, AtomString.ATOM_values, this.apP);
            }
            return jSONObject;
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.type = jSONObject.optInt("type");
            this.apO = jSONObject.optInt("interval");
            this.timestamp = jSONObject.optLong("timestamp");
            this.accuracy = jSONObject.optInt("accuracy");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AtomString.ATOM_values);
            ArrayList<Float> arrayList = new ArrayList<>();
            if (jSONArrayOptJSONArray == null) {
                this.apP = arrayList;
                return;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    Object obj = jSONArrayOptJSONArray.get(i);
                    if (obj != null) {
                        arrayList.add((Float) obj);
                    }
                } catch (Throwable unused) {
                }
            }
            this.apP = arrayList;
        }
    }
}
