package com.kwad.sdk.commercial.model;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.model.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14494a implements InterfaceC14555b {
    public int adOperationType;
    public int campaignType;
    public int industryFirstLevelId;
    public int ocpcActionType;
    public int webUriSourceType;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    public C14494a(AdInfo adInfo) {
        if (adInfo != null) {
            this.campaignType = C15132a.m68983dw(adInfo);
            this.ocpcActionType = C15132a.m68984dx(adInfo);
            this.industryFirstLevelId = C15132a.m68985dy(adInfo);
            this.adOperationType = C15132a.m68813aW(adInfo);
            this.webUriSourceType = C15132a.m68986dz(adInfo);
        }
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "campaign_type", this.campaignType);
        C15548ac.putValue(jSONObject, "ocpc_action_type", this.ocpcActionType);
        C15548ac.putValue(jSONObject, "industry_first_level_id", this.industryFirstLevelId);
        C15548ac.putValue(jSONObject, "ad_operation_type", this.adOperationType);
        C15548ac.putValue(jSONObject, "web_uri_source_type", this.webUriSourceType);
        return jSONObject;
    }
}
