package com.kwad.components.p890ad.feed;

import androidx.annotation.NonNull;
import com.kwad.components.core.p974c.C13575b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13112f {
    /* JADX INFO: renamed from: p */
    public static String m59579p(@NonNull AdTemplate adTemplate) {
        String strM68791aA = C15132a.m68791aA(C15136e.m69168eO(adTemplate));
        if (!C13575b.m63004oL()) {
            return strM68791aA;
        }
        return (adTemplate.fromCache ? "【cache】" : "") + strM68791aA;
    }
}
