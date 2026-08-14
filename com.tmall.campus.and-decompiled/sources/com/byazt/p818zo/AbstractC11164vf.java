package com.byazt.p818zo;

import com.byazt.p427hz.C8196w;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 16})
public abstract class AbstractC11164vf implements InterfaceC11153dt {

    /* JADX INFO: renamed from: vf */
    public C8196w f51217vf;

    /* JADX INFO: renamed from: vf */
    public void m54806vf(C8196w c8196w) {
        this.f51217vf = c8196w;
    }

    /* JADX INFO: renamed from: vf */
    public C8196w m54805vf() {
        return this.f51217vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m54807vf(JSONObject jSONObject) {
        try {
            C8196w c8196w = this.f51217vf;
            if (c8196w == null || jSONObject == null) {
                return;
            }
            JSONObject passThroughJson = c8196w.getPassThroughJson();
            jSONObject.put("pitaya_cache_size", this.f51217vf.getPitayaCacheSize());
            jSONObject.put("pitaya_code", this.f51217vf.getPitayaCode());
            jSONObject.put("pitaya_msg", this.f51217vf.getPitayaErrorMsg());
            jSONObject.put("ext_plugin_code", passThroughJson.optInt("ext_plugin_code"));
            jSONObject.put("package", passThroughJson.optJSONObject("package"));
        } catch (Exception unused) {
        }
    }
}
