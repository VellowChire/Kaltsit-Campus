package com.xiaomi.push;

import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.co */
/* JADX INFO: loaded from: classes8.dex */
public class C24229co {

    /* JADX INFO: renamed from: a */
    public int f76226a;

    /* JADX INFO: renamed from: a */
    public long f76227a;

    /* JADX INFO: renamed from: a */
    public String f76228a;

    /* JADX INFO: renamed from: b */
    public long f76229b;

    /* JADX INFO: renamed from: c */
    public long f76230c;

    public C24229co() {
        this(0, 0L, 0L, null);
    }

    public C24229co(int i, long j, long j2, Exception exc) {
        this.f76226a = i;
        this.f76227a = j;
        this.f76230c = j2;
        this.f76229b = System.currentTimeMillis();
        if (exc != null) {
            this.f76228a = exc.getClass().getSimpleName();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m84307a() {
        return this.f76226a;
    }

    /* JADX INFO: renamed from: a */
    public C24229co m84308a(JSONObject jSONObject) {
        this.f76227a = jSONObject.getLong("cost");
        this.f76230c = jSONObject.getLong("size");
        this.f76229b = jSONObject.getLong(TimeDisplaySetting.TIME_DISPLAY_SETTING);
        this.f76226a = jSONObject.getInt("wt");
        this.f76228a = jSONObject.optString("expt");
        return this;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m84309a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f76227a);
        jSONObject.put("size", this.f76230c);
        jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, this.f76229b);
        jSONObject.put("wt", this.f76226a);
        jSONObject.put("expt", this.f76228a);
        return jSONObject;
    }
}
