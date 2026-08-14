package com.kwad.sdk.commercial.p1090c;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.c.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public abstract class AbstractC14472a extends C15131a {
    public int adOperationType;
    public int campaignType;
    public long creativeId;
    public int errorCode;
    public String errorMsg;
    public int industryFirstLevelId;
    public long llsid;
    public int ocpcActionType;
    public long posId;
    public String templateId;
    public String templateVersion;
    public int tkPublishType;
    public int webUriSourceType;

    public AbstractC14472a setLlsid(long j) {
        this.llsid = j;
        return this;
    }

    public AbstractC14472a setPosId(long j) {
        this.posId = j;
        return this;
    }

    public AbstractC14472a setAdTemplate(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return this;
        }
        this.creativeId = C15136e.m69178eY(adTemplate);
        this.llsid = C15136e.m69165eL(adTemplate);
        this.posId = C15136e.m69161eH(adTemplate);
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.campaignType = C15132a.m68983dw(adInfoM69168eO);
        this.ocpcActionType = C15132a.m68984dx(adInfoM69168eO);
        this.industryFirstLevelId = C15132a.m68985dy(adInfoM69168eO);
        this.adOperationType = C15132a.m68813aW(adInfoM69168eO);
        this.webUriSourceType = C15132a.m68986dz(adInfoM69168eO);
        AdMatrixInfo.MatrixTemplate matrixTemplateM66911bB = C14484e.m66911bB(adTemplate);
        if (matrixTemplateM66911bB != null) {
            this.templateId = matrixTemplateM66911bB.templateId;
            this.templateVersion = String.valueOf(matrixTemplateM66911bB.templateVersionCode);
            this.tkPublishType = matrixTemplateM66911bB.publishType;
        }
        return this;
    }

    public AbstractC14472a setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }

    public AbstractC14472a setErrorMsg(String str) {
        this.errorMsg = str;
        return this;
    }
}
