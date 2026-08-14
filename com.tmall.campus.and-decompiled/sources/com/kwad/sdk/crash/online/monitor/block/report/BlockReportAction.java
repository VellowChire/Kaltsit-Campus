package com.kwad.sdk.crash.online.monitor.block.report;

import com.kwad.sdk.core.report.AbstractC15107e;
import com.kwad.sdk.utils.C15548ac;
import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BlockReportAction extends AbstractC15107e implements Serializable {
    private static final long serialVersionUID = 8432448382850235426L;
    public String msg;

    public BlockReportAction(String str) {
        this.actionId = UUID.randomUUID().toString();
        this.msg = str;
    }

    public BlockReportAction(JSONObject jSONObject) {
        parseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.actionId = jSONObject.optString("actionId");
        this.msg = jSONObject.optString("msg");
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "actionId", this.actionId);
        C15548ac.putValue(jSONObject, "msg", this.msg);
        return jSONObject;
    }
}
