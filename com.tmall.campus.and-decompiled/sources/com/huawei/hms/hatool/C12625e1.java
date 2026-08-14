package com.huawei.hms.hatool;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.e1 */
/* JADX INFO: loaded from: classes5.dex */
public class C12625e1 extends AbstractC12654p {

    /* JADX INFO: renamed from: f */
    public String f53288f;

    /* JADX INFO: renamed from: g */
    public String f53289g;

    /* JADX INFO: renamed from: h */
    public String f53290h;

    @Override // com.huawei.hms.hatool.InterfaceC12660s
    /* JADX INFO: renamed from: a */
    public JSONObject mo56739a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_rom_ver", this.f53290h);
        jSONObject.put("_emui_ver", this.f53397a);
        jSONObject.put("_model", Build.MODEL);
        jSONObject.put("_mcc", this.f53288f);
        jSONObject.put("_mnc", this.f53289g);
        jSONObject.put("_package_name", this.f53398b);
        jSONObject.put("_app_ver", this.f53399c);
        jSONObject.put("_lib_ver", "2.2.0.308");
        jSONObject.put("_channel", this.f53400d);
        jSONObject.put("_lib_name", "hianalytics");
        jSONObject.put("_oaid_tracking_flag", this.f53401e);
        return jSONObject;
    }

    /* JADX INFO: renamed from: f */
    public void m56768f(String str) {
        this.f53288f = str;
    }

    /* JADX INFO: renamed from: g */
    public void m56769g(String str) {
        this.f53289g = str;
    }

    /* JADX INFO: renamed from: h */
    public void m56770h(String str) {
        this.f53290h = str;
    }
}
