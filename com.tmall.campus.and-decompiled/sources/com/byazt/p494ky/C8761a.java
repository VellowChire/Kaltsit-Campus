package com.byazt.p494ky;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ky.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 874, 63})
public class C8761a implements InterfaceC8762vf {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8762vf f38882vf;

    @Override // com.byazt.p494ky.InterfaceC8762vf
    /* JADX INFO: renamed from: vf */
    public void mo40732vf(JSONObject jSONObject) throws JSONException {
        InterfaceC8762vf interfaceC8762vf = this.f38882vf;
        if (interfaceC8762vf != null) {
            interfaceC8762vf.mo40732vf(jSONObject);
        }
        jSONObject.put("event_ts", System.currentTimeMillis());
    }
}
