package com.kwad.sdk.core.report;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.h */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15110h extends C15131a {
    public int aVp;
    public long creativeId;
    public long llsid;
    public int score;
    public String source = "union";

    /* JADX INFO: renamed from: cI */
    public static C15110h m68724cI(AdTemplate adTemplate) {
        C15110h c15110h = new C15110h();
        c15110h.creativeId = C15136e.m69178eY(adTemplate);
        c15110h.llsid = C15136e.m69165eL(adTemplate);
        int iM69182fc = C15136e.m69182fc(adTemplate);
        c15110h.score = iM69182fc;
        c15110h.aVp = iM69182fc > 0 ? 1 : 0;
        return c15110h;
    }

    /* JADX INFO: renamed from: Nb */
    public final String m68725Nb() {
        return toJson().toString();
    }
}
