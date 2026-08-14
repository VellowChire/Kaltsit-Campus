package com.kwad.components.p890ad.reward.retryReward;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.c */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13456c extends AbstractC14472a {

    /* JADX INFO: renamed from: BA */
    public String f57663BA;

    /* JADX INFO: renamed from: Bz */
    public String f57664Bz;
    public int convertType;
    public int errorCode;
    public String errorMsg;
    public String productName;
    public int status;

    /* JADX INFO: renamed from: tT */
    public String f57665tT;

    /* JADX INFO: renamed from: kE */
    public static C13456c m62133kE() {
        return new C13456c();
    }

    /* JADX INFO: renamed from: aq */
    public final C13456c m62136aq(int i) {
        this.status = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: ar, reason: merged with bridge method [inline-methods] */
    public final C13456c setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final C13456c setErrorMsg(String str) {
        this.errorMsg = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C13456c m62138c(C13459f c13459f) {
        if (c13459f == null) {
            return this;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(c13459f.mAdTemplate);
        super.setAdTemplate(c13459f.mAdTemplate);
        this.productName = C15132a.m68794aD(adInfoM69168eO);
        this.convertType = C15132a.m68984dx(adInfoM69168eO);
        return this;
    }

    /* JADX INFO: renamed from: ae */
    public final C13456c m62135ae(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return this;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        super.setAdTemplate(adTemplate);
        this.productName = C15132a.m68794aD(adInfoM69168eO);
        this.convertType = C15132a.m68984dx(adInfoM69168eO);
        return this;
    }
}
