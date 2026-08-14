package com.kwad.components.p890ad.interstitial.p921a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.p890ad.interstitial.report.C13210b;
import com.kwad.components.p890ad.interstitial.report.realtime.C13213a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.videocache.C15197f;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15637y;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13171a {
    /* JADX INFO: renamed from: w */
    public static boolean m60150w(@NonNull AdTemplate adTemplate) {
        boolean zM69382a;
        C15197f c15197fM69351cm;
        String strM68775M = C15132a.m68775M(C15136e.m69168eO(adTemplate));
        if (TextUtils.isEmpty(strM68775M)) {
            C13210b.m60500eX().m60502b(adTemplate, "empty videoUrl");
            return false;
        }
        C13210b.m60500eX().m60501B(adTemplate);
        int iM68098Ga = C14969e.m68098Ga();
        String str = "";
        if (iM68098Ga < 0) {
            File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68775M);
            if (C15637y.m71444Q(fileM68332cO)) {
                zM69382a = true;
            } else {
                C15072a.a aVar = new C15072a.a();
                zM69382a = C15000a.m68327Lx().m68330a(strM68775M, aVar);
                str = aVar.msg;
            }
            adTemplate.setDownloadSize(fileM68332cO != null ? fileM68332cO.length() : 0L);
            adTemplate.setDownloadType(2);
        } else if (iM68098Ga > 0) {
            C15072a.a aVar2 = new C15072a.a();
            if (C14969e.m68149KA() == 1) {
                c15197fM69351cm = C15190a.m69349b(ServiceProvider.getContext(), 1, 0);
            } else if (C14969e.m68149KA() == 2) {
                c15197fM69351cm = C15190a.m69349b(ServiceProvider.getContext(), 1, 1);
            } else {
                c15197fM69351cm = C15190a.m69351cm(ServiceProvider.getContext());
            }
            zM69382a = !c15197fM69351cm.m69386fz(strM68775M) ? c15197fM69351cm.m69382a(strM68775M, iM68098Ga * 1024, aVar2, null) : true;
            str = aVar2.msg;
            adTemplate.setDownloadSize(((long) iM68098Ga) * 1024);
            adTemplate.setDownloadType(3);
        } else {
            adTemplate.setDownloadSize(0L);
            adTemplate.setDownloadType(1);
            zM69382a = true;
        }
        if (!zM69382a) {
            adTemplate.setDownloadStatus(2);
            C13210b.m60500eX().m60502b(adTemplate, str);
            C13213a.m60530fd();
            C13213a.m60529b(str, adTemplate);
        } else {
            adTemplate.setDownloadStatus(1);
        }
        return zM69382a;
    }
}
