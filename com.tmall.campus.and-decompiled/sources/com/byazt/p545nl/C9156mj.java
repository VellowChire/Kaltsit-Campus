package com.byazt.p545nl;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nl.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 120})
public class C9156mj {

    /* JADX INFO: renamed from: a */
    public long f40616a;

    /* JADX INFO: renamed from: dt */
    public Map<String, Long> f40617dt = new HashMap();

    /* JADX INFO: renamed from: t */
    public long f40618t;

    /* JADX INFO: renamed from: vf */
    public String f40619vf;

    private C9156mj(String str, long j) {
        this.f40619vf = str;
        this.f40616a = j;
        this.f40618t = j;
    }

    /* JADX INFO: renamed from: vf */
    public static C9156mj m43028vf(String str) {
        return new C9156mj(str, SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: vf */
    public long m43030vf() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f40616a;
        this.f40617dt.put(this.f40619vf, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: a */
    public long m43029a(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f40618t;
        this.f40618t = SystemClock.elapsedRealtime();
        this.f40617dt.put(str, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }

    /* JADX INFO: renamed from: vf */
    public void m43031vf(JSONObject jSONObject) {
        m43032vf(jSONObject, 0L);
    }

    /* JADX INFO: renamed from: vf */
    public void m43032vf(JSONObject jSONObject, long j) {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, Long> entry : this.f40617dt.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value.longValue() > j) {
                try {
                    jSONObject.put(key, value);
                } catch (JSONException unused) {
                }
            }
        }
    }
}
