package com.kwad.sdk.core.p1104b.p1105a;

import com.anythink.network.p221ks.KSATConst;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cc */
/* JADX INFO: loaded from: classes5.dex */
public final class C14613cc implements InterfaceC14990d<AbstractC14472a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67364a((AbstractC14472a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67365b((AbstractC14472a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67364a(AbstractC14472a abstractC14472a, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        abstractC14472a.creativeId = jSONObject.optLong("creative_id");
        abstractC14472a.llsid = jSONObject.optLong(KSATConst.KS_LLS_ID);
        abstractC14472a.posId = jSONObject.optLong("pos_Id");
        abstractC14472a.templateId = jSONObject.optString("template_id");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(abstractC14472a.templateId)) {
            abstractC14472a.templateId = "";
        }
        abstractC14472a.templateVersion = jSONObject.optString("template_version");
        if (obj.toString().equals(abstractC14472a.templateVersion)) {
            abstractC14472a.templateVersion = "";
        }
        abstractC14472a.tkPublishType = jSONObject.optInt("tk_publish_type");
        abstractC14472a.errorCode = jSONObject.optInt("error_code");
        abstractC14472a.errorMsg = jSONObject.optString(MUSAppMonitor.ERROR_MSG);
        if (obj.toString().equals(abstractC14472a.errorMsg)) {
            abstractC14472a.errorMsg = "";
        }
        abstractC14472a.campaignType = jSONObject.optInt("campaign_type");
        abstractC14472a.ocpcActionType = jSONObject.optInt("ocpc_action_type");
        abstractC14472a.industryFirstLevelId = jSONObject.optInt("industry_first_level_id");
        abstractC14472a.adOperationType = jSONObject.optInt("ad_operation_type");
        abstractC14472a.webUriSourceType = jSONObject.optInt("web_uri_source_type");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67365b(AbstractC14472a abstractC14472a, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        long j = abstractC14472a.creativeId;
        if (j != 0) {
            C15548ac.putValue(jSONObject, "creative_id", j);
        }
        long j2 = abstractC14472a.llsid;
        if (j2 != 0) {
            C15548ac.putValue(jSONObject, KSATConst.KS_LLS_ID, j2);
        }
        long j3 = abstractC14472a.posId;
        if (j3 != 0) {
            C15548ac.putValue(jSONObject, "pos_Id", j3);
        }
        String str = abstractC14472a.templateId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "template_id", abstractC14472a.templateId);
        }
        String str2 = abstractC14472a.templateVersion;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "template_version", abstractC14472a.templateVersion);
        }
        int i = abstractC14472a.tkPublishType;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "tk_publish_type", i);
        }
        int i2 = abstractC14472a.errorCode;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "error_code", i2);
        }
        String str3 = abstractC14472a.errorMsg;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, MUSAppMonitor.ERROR_MSG, abstractC14472a.errorMsg);
        }
        int i3 = abstractC14472a.campaignType;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "campaign_type", i3);
        }
        int i4 = abstractC14472a.ocpcActionType;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "ocpc_action_type", i4);
        }
        int i5 = abstractC14472a.industryFirstLevelId;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "industry_first_level_id", i5);
        }
        int i6 = abstractC14472a.adOperationType;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "ad_operation_type", i6);
        }
        int i7 = abstractC14472a.webUriSourceType;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "web_uri_source_type", i7);
        }
        return jSONObject;
    }
}
