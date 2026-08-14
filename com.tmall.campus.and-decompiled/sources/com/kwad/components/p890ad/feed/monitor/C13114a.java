package com.kwad.components.p890ad.feed.monitor;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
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

/* JADX INFO: renamed from: com.kwad.components.ad.feed.monitor.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13114a {
    /* JADX INFO: renamed from: q */
    public static Pair<Integer, String> m59583q(@NonNull AdTemplate adTemplate) {
        String strM68775M = C15132a.m68775M(C15136e.m69168eO(adTemplate));
        if (TextUtils.isEmpty(strM68775M)) {
            return new Pair<>(2, "empty videoUrl");
        }
        int iM68098Ga = C14969e.m68098Ga();
        int i = 1;
        String str = "";
        if (iM68098Ga < 0) {
            File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68775M);
            if (!C15637y.m71444Q(fileM68332cO)) {
                C15072a.a aVar = new C15072a.a();
                int i2 = C15000a.m68327Lx().m68330a(strM68775M, aVar) ? 1 : 2;
                str = aVar.msg;
                i = i2;
            }
            adTemplate.setDownloadSize(fileM68332cO != null ? fileM68332cO.length() : 0L);
        } else if (iM68098Ga > 0) {
            C15072a.a aVar2 = new C15072a.a();
            C15197f c15197fM69351cm = C15190a.m69351cm(ServiceProvider.getContext());
            if (!c15197fM69351cm.m69386fz(strM68775M)) {
                i = c15197fM69351cm.m69382a(strM68775M, (long) (iM68098Ga * 1024), aVar2, null) ? 1 : 2;
            }
            str = aVar2.msg;
            adTemplate.setDownloadSize(iM68098Ga * 1024);
        } else {
            adTemplate.setDownloadSize(0L);
        }
        return new Pair<>(Integer.valueOf(i), str);
    }
}
