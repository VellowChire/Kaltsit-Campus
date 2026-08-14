package com.kwad.sdk.core.response.model;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class AdCouponReceiveParam extends C15131a implements Serializable {
    private static final long serialVersionUID = 3401922564904240855L;
    public String ext = "";
    public int flowType;
    public String receiveFailToast;
    public String receiveToast;
    public String sign;

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.sign) || this.flowType == 0;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        C15548ac.putValue(jSONObject, "receiveToast", this.receiveToast);
        C15548ac.putValue(jSONObject, "sign", this.sign);
        C15548ac.putValue(jSONObject, "ext", this.ext);
        C15548ac.putValue(jSONObject, "receiveFailToast", this.receiveFailToast);
        C15548ac.putValue(jSONObject, "flowType", this.flowType);
    }
}
