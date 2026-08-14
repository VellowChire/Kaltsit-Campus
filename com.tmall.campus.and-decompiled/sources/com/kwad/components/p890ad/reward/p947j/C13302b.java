package com.kwad.components.p890ad.reward.p947j;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.j.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13302b {
    /* JADX INFO: renamed from: a */
    public static void m61172a(boolean z, AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable C14554b c14554b) {
        boolean zM64683a = C13959b.m64682wF().m64683a(adTemplate, jSONObject, c14554b);
        if (z && zM64683a) {
            C13350d.m61363e(C15136e.m69162eI(adTemplate) == 2, adTemplate);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m61171a(AdTemplate adTemplate, String str, String str2, C14554b c14554b, JSONObject jSONObject) {
        if (c14554b == null) {
            c14554b = new C14554b();
        }
        c14554b.m67224b(adTemplate, str, str2, null);
        C14552c.m67132a(adTemplate, c14554b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m61170a(final Context context, AdTemplate adTemplate, String str, final int i, JSONObject jSONObject) {
        C14554b c14554bM67229ee = new C14554b().m67229ee(18);
        c14554bM67229ee.m67224b(adTemplate, str, null, new InterfaceC15341a<AdTrackLog>() { // from class: com.kwad.components.ad.reward.j.b.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(AdTrackLog adTrackLog) {
                adTrackLog.rewardDetailStatusBarHeight = C14445a.getStatusBarHeight(context);
                adTrackLog.rewardDetailCallPositionY = i;
            }
        });
        C14552c.m67171d(adTemplate, jSONObject, c14554bM67229ee);
    }
}
