package com.kwad.components.core.innerEc.logger;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class BaseInnerEcMsg extends AbstractC14472a implements Serializable {
    private static final long serialVersionUID = -3013275432545179290L;
    public int adStyle;
    public int materialType;
    public int status;
    public String userId;

    @Override // com.kwad.sdk.commercial.p1090c.AbstractC14472a
    public AbstractC14472a setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.adStyle = C15136e.m69162eI(adTemplate);
        this.materialType = C15132a.m68881bk(adInfoM69168eO);
        return this;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public String toString() {
        try {
            return toJson().toString();
        } catch (Exception unused) {
            return super.toString();
        }
    }
}
