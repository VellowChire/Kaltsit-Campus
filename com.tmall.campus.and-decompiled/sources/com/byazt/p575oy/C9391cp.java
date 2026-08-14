package com.byazt.p575oy;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 193})
public class C9391cp {

    /* JADX INFO: renamed from: a */
    public long f41624a;

    /* JADX INFO: renamed from: dt */
    public Map<String, Long> f41625dt = new HashMap();

    /* JADX INFO: renamed from: t */
    public long f41626t;

    /* JADX INFO: renamed from: vf */
    public String f41627vf;

    private C9391cp(String str, long j) {
        this.f41627vf = str;
        this.f41624a = j;
        this.f41626t = j;
    }

    /* JADX INFO: renamed from: vf */
    public static C9391cp m44363vf(String str) {
        return new C9391cp(str, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: vf */
    public long m44366vf() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f41624a;
        this.f41625dt.put(this.f41627vf, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: a */
    public long m44365a(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f41626t;
        this.f41626t = jElapsedRealtime;
        this.f41625dt.put(str, Long.valueOf(j));
        return j;
    }

    /* JADX INFO: renamed from: vf */
    public void m44368vf(String str, long j) {
        this.f41625dt.put(str, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public long m44364a() {
        return SystemClock.elapsedRealtime() - this.f41624a;
    }

    /* JADX INFO: renamed from: vf */
    public void m44369vf(JSONObject jSONObject, long j) {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, Long> entry : this.f41625dt.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (!TextUtils.isEmpty(key) && (value.longValue() > j || key.equals("armor_load_cost"))) {
                try {
                    jSONObject.put(key, value);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m44367vf(long j) {
        JSONObject jSONObject = new JSONObject();
        m44369vf(jSONObject, j);
        return jSONObject;
    }
}
