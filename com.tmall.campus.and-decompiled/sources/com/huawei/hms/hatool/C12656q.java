package com.huawei.hms.hatool;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.q */
/* JADX INFO: loaded from: classes5.dex */
public class C12656q implements InterfaceC12660s {

    /* JADX INFO: renamed from: a */
    public String f53402a;

    /* JADX INFO: renamed from: b */
    public String f53403b;

    /* JADX INFO: renamed from: c */
    public String f53404c;

    /* JADX INFO: renamed from: d */
    public String f53405d;

    /* JADX INFO: renamed from: e */
    public String f53406e;

    /* JADX INFO: renamed from: f */
    public String f53407f;

    @Override // com.huawei.hms.hatool.InterfaceC12660s
    /* JADX INFO: renamed from: a */
    public JSONObject mo56739a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f53402a);
        jSONObject.put("eventtime", this.f53405d);
        jSONObject.put("event", this.f53403b);
        jSONObject.put("event_session_name", this.f53406e);
        jSONObject.put("first_session_event", this.f53407f);
        if (TextUtils.isEmpty(this.f53404c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f53404c));
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m56962a(String str) {
        this.f53404c = str;
    }

    /* JADX INFO: renamed from: a */
    public void m56963a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f53403b = jSONObject.optString("event");
        this.f53404c = jSONObject.optString("properties");
        this.f53404c = C12620d.m56747a(this.f53404c, C12621d0.m56749f().m56751a());
        this.f53402a = jSONObject.optString("type");
        this.f53405d = jSONObject.optString("eventtime");
        this.f53406e = jSONObject.optString("event_session_name");
        this.f53407f = jSONObject.optString("first_session_event");
    }

    /* JADX INFO: renamed from: b */
    public String m56964b() {
        return this.f53405d;
    }

    /* JADX INFO: renamed from: b */
    public void m56965b(String str) {
        this.f53403b = str;
    }

    /* JADX INFO: renamed from: c */
    public String m56966c() {
        return this.f53402a;
    }

    /* JADX INFO: renamed from: c */
    public void m56967c(String str) {
        this.f53405d = str;
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m56968d() {
        JSONObject jSONObjectMo56739a = mo56739a();
        jSONObjectMo56739a.put("properties", C12620d.m56748b(this.f53404c, C12621d0.m56749f().m56751a()));
        return jSONObjectMo56739a;
    }

    /* JADX INFO: renamed from: d */
    public void m56969d(String str) {
        this.f53402a = str;
    }

    /* JADX INFO: renamed from: e */
    public void m56970e(String str) {
        this.f53407f = str;
    }

    /* JADX INFO: renamed from: f */
    public void m56971f(String str) {
        this.f53406e = str;
    }
}
