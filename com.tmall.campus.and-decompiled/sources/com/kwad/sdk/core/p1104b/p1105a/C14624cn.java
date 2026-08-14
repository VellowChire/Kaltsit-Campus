package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cn */
/* JADX INFO: loaded from: classes5.dex */
public final class C14624cn implements InterfaceC14990d<C14543a.a> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67386a((C14543a.a) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67387b((C14543a.a) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67386a(C14543a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.aLf = jSONObject.optInt("ad_retry_type");
        aVar.templateId = jSONObject.optString("template_id");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.templateId)) {
            aVar.templateId = "";
        }
        aVar.aLg = jSONObject.optString("template_sub_id");
        if (obj.toString().equals(aVar.aLg)) {
            aVar.aLg = "";
        }
        aVar.aLh = jSONObject.optString("default_type");
        if (obj.toString().equals(aVar.aLh)) {
            aVar.aLh = "";
        }
        aVar.aLi = jSONObject.optString("tk_template_id");
        if (obj.toString().equals(aVar.aLi)) {
            aVar.aLi = "";
        }
        aVar.aLj = jSONObject.optString("tk_template_version");
        if (obj.toString().equals(aVar.aLj)) {
            aVar.aLj = "";
        }
        aVar.tkPublishType = jSONObject.optInt("tk_publish_type", new Integer("0").intValue());
        aVar.aLl = jSONObject.optString("template_show_type");
        if (obj.toString().equals(aVar.aLl)) {
            aVar.aLl = "";
        }
        aVar.aLm = jSONObject.optInt("network_download_status", new Integer("3").intValue());
        aVar.aLn = jSONObject.optInt("award_task_name");
        aVar.aLo = jSONObject.optInt("jumps_liveroom_type");
        aVar.aLp = jSONObject.optInt("universe_feature_freg");
        aVar.aLq = jSONObject.optInt("replace_url_succ");
        aVar.aLr = jSONObject.optBoolean("is_dp_opt");
        aVar.aLs = jSONObject.optString("component_module");
        if (obj.toString().equals(aVar.aLs)) {
            aVar.aLs = "";
        }
        aVar.aLu = jSONObject.optInt("is_carousel");
        aVar.aLv = jSONObject.optInt("is_special_preload");
        aVar.aLw = jSONObject.optInt("card_type");
        aVar.aLx = jSONObject.optInt("is_closure");
        aVar.aLy = jSONObject.optInt("is_click_invoked");
        aVar.aLz = jSONObject.optString("authorization_status");
        if (obj.toString().equals(aVar.aLz)) {
            aVar.aLz = "";
        }
        aVar.aLA = jSONObject.optString("login_source");
        if (obj.toString().equals(aVar.aLA)) {
            aVar.aLA = "";
        }
        aVar.aLB = jSONObject.optInt("is_login");
        aVar.aLC = jSONObject.optInt("interception_time");
        aVar.aLD = jSONObject.optInt("interception_reason");
        aVar.aLE = jSONObject.optInt("coupon_receive_status");
        aVar.aLG = jSONObject.optInt("deeplink_evocation_source");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67387b(C14543a.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = aVar.aLf;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "ad_retry_type", i);
        }
        String str = aVar.templateId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "template_id", aVar.templateId);
        }
        String str2 = aVar.aLg;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "template_sub_id", aVar.aLg);
        }
        String str3 = aVar.aLh;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "default_type", aVar.aLh);
        }
        String str4 = aVar.aLi;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "tk_template_id", aVar.aLi);
        }
        String str5 = aVar.aLj;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "tk_template_version", aVar.aLj);
        }
        C15548ac.putValue(jSONObject, "tk_publish_type", aVar.tkPublishType);
        String str6 = aVar.aLl;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "template_show_type", aVar.aLl);
        }
        C15548ac.putValue(jSONObject, "network_download_status", aVar.aLm);
        int i2 = aVar.aLn;
        if (i2 != 0) {
            C15548ac.putValue(jSONObject, "award_task_name", i2);
        }
        int i3 = aVar.aLo;
        if (i3 != 0) {
            C15548ac.putValue(jSONObject, "jumps_liveroom_type", i3);
        }
        int i4 = aVar.aLp;
        if (i4 != 0) {
            C15548ac.putValue(jSONObject, "universe_feature_freg", i4);
        }
        int i5 = aVar.aLq;
        if (i5 != 0) {
            C15548ac.putValue(jSONObject, "replace_url_succ", i5);
        }
        boolean z = aVar.aLr;
        if (z) {
            C15548ac.putValue(jSONObject, "is_dp_opt", z);
        }
        String str7 = aVar.aLs;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "component_module", aVar.aLs);
        }
        int i6 = aVar.aLu;
        if (i6 != 0) {
            C15548ac.putValue(jSONObject, "is_carousel", i6);
        }
        int i7 = aVar.aLv;
        if (i7 != 0) {
            C15548ac.putValue(jSONObject, "is_special_preload", i7);
        }
        int i8 = aVar.aLw;
        if (i8 != 0) {
            C15548ac.putValue(jSONObject, "card_type", i8);
        }
        int i9 = aVar.aLx;
        if (i9 != 0) {
            C15548ac.putValue(jSONObject, "is_closure", i9);
        }
        int i10 = aVar.aLy;
        if (i10 != 0) {
            C15548ac.putValue(jSONObject, "is_click_invoked", i10);
        }
        String str8 = aVar.aLz;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "authorization_status", aVar.aLz);
        }
        String str9 = aVar.aLA;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "login_source", aVar.aLA);
        }
        int i11 = aVar.aLB;
        if (i11 != 0) {
            C15548ac.putValue(jSONObject, "is_login", i11);
        }
        int i12 = aVar.aLC;
        if (i12 != 0) {
            C15548ac.putValue(jSONObject, "interception_time", i12);
        }
        int i13 = aVar.aLD;
        if (i13 != 0) {
            C15548ac.putValue(jSONObject, "interception_reason", i13);
        }
        int i14 = aVar.aLE;
        if (i14 != 0) {
            C15548ac.putValue(jSONObject, "coupon_receive_status", i14);
        }
        int i15 = aVar.aLG;
        if (i15 != 0) {
            C15548ac.putValue(jSONObject, "deeplink_evocation_source", i15);
        }
        return jSONObject;
    }
}
