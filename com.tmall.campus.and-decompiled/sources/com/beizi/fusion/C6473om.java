package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.AdResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.s2s.S2SAdVerifyModel;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.om */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6473om {

    /* JADX INFO: renamed from: a */
    private AdResponseModel f25601a;

    /* JADX INFO: renamed from: b */
    private final String f25602b;

    public C6473om(String str) {
        this.f25602b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m23539a(Context context) {
        JSONObject jSONObjectM23793c;
        if (TextUtils.isEmpty(this.f25602b) || (jSONObjectM23793c = AbstractC6495pg.m23793c(((InterfaceC6336kd) C6229gh.m21489a().m25701b(context)).mo21201a(this.f25602b, "101,1001", InterfaceC6336kd.a.STEP_BY_STEP, true))) == null) {
            return;
        }
        this.f25601a = new AdResponseModel(jSONObjectM23793c);
    }

    /* JADX INFO: renamed from: b */
    public AdResponseModel m23540b() {
        return this.f25601a;
    }

    /* JADX INFO: renamed from: c */
    public String m23541c() {
        S2SAdVerifyModel s2SAdVerify;
        AdResponseModel adResponseModel = this.f25601a;
        return (adResponseModel == null || (s2SAdVerify = adResponseModel.getS2SAdVerify()) == null) ? "" : s2SAdVerify.getS2sReqId();
    }

    /* JADX INFO: renamed from: a */
    public String m23538a() {
        S2SAdVerifyModel s2SAdVerify;
        AdResponseModel adResponseModel = this.f25601a;
        if (adResponseModel != null && (s2SAdVerify = adResponseModel.getS2SAdVerify()) != null) {
            return s2SAdVerify.getS2sSpaceId();
        }
        return "";
    }
}
