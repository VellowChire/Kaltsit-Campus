package com.huawei.hms.hatool;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.d1 */
/* JADX INFO: loaded from: classes5.dex */
public class C12622d1 extends AbstractC12652o {

    /* JADX INFO: renamed from: g */
    public String f53285g = "";

    @Override // com.huawei.hms.hatool.InterfaceC12660s
    /* JADX INFO: renamed from: a */
    public JSONObject mo56739a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "1");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.f53392d);
        jSONObject.put("appid", this.f53389a);
        jSONObject.put("hmac", this.f53285g);
        jSONObject.put("chifer", this.f53394f);
        jSONObject.put("timestamp", this.f53390b);
        jSONObject.put("servicetag", this.f53391c);
        jSONObject.put("requestid", this.f53393e);
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public void m56759g(String str) {
        this.f53285g = str;
    }
}
