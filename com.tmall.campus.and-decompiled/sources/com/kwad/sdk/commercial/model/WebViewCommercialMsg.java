package com.kwad.sdk.commercial.model;

import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15674b;
import com.kwai.adclient.kscommerciallogger.model.SubBusinessType;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class WebViewCommercialMsg extends C15131a implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = -1007322423487775751L;
    public BusinessType biz;
    public String category;
    public String eventId;
    public JSONObject extraParam;
    public C14494a mBaseClMsgModel;
    public JSONObject msg;
    public String primaryKey;
    public double rate;
    public SubBusinessType subBiz;
    public String suffixRatio;
    public String tag;
    public C15674b type;

    public WebViewCommercialMsg(AdInfo adInfo) {
        if (adInfo != null) {
            this.mBaseClMsgModel = new C14494a(adInfo);
        }
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterParseJson(@Nullable JSONObject jSONObject) {
        C14494a c14494a;
        super.afterParseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("sub_biz")) {
            try {
                this.subBiz = SubBusinessType.valueOf(jSONObject.optString("sub_biz"));
            } catch (Exception unused) {
                this.subBiz = SubBusinessType.OTHER;
            }
        }
        if (jSONObject.has(C3719b.f5131l)) {
            try {
                this.biz = BusinessType.valueOf(jSONObject.optString(C3719b.f5131l));
            } catch (Exception unused2) {
                this.biz = BusinessType.OTHER;
            }
        }
        if (jSONObject.has("type")) {
            try {
                this.type = new C15674b(jSONObject.optString("type"));
            } catch (Exception unused3) {
                this.type = new C15674b("OTHER");
            }
        }
        JSONObject jSONObject2 = this.msg;
        if (jSONObject2 == null || (c14494a = this.mBaseClMsgModel) == null) {
            return;
        }
        C15548ac.m70817a(jSONObject2, c14494a.toJson(), false);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        C15548ac.putValue(jSONObject, C3719b.f5131l, this.biz.value);
        C15548ac.putValue(jSONObject, "subBiz", this.subBiz.value);
        C15548ac.putValue(jSONObject, "type", this.type.getValue());
    }
}
