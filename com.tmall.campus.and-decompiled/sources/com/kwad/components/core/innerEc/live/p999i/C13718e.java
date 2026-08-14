package com.kwad.components.core.innerEc.live.p999i;

import com.kwad.components.core.innerEc.C13636e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveInfo;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.i.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13718e {
    /* JADX INFO: renamed from: g */
    public static String m63765g(AdTemplate adTemplate, int i) {
        LiveInfo liveInfo = adTemplate.liveInfo;
        String str = liveInfo.liveStreamId + "_" + i;
        liveInfo.pageDataKey = str;
        liveInfo.livePageType = 0;
        return str;
    }

    /* JADX INFO: renamed from: aM */
    public static String m63762aM(AdTemplate adTemplate) {
        return adTemplate.liveInfo.liveStreamId;
    }

    /* JADX INFO: renamed from: e */
    public static void m63764e(AdTemplate adTemplate, String str) {
        adTemplate.liveInfo.liveStreamId = str;
    }

    public static String getKwaiUserId() {
        StringBuilder sb = new StringBuilder();
        sb.append(C13636e.m63439rf().getUserId());
        return sb.toString();
    }

    /* JADX INFO: renamed from: aN */
    public static String m63763aN(AdTemplate adTemplate) {
        return String.valueOf(adTemplate.liveInfo.authorId);
    }
}
