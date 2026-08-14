package com.kwad.components.core.p1037t;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.offline.p1008a.p1012d.InterfaceC13781a;
import com.kwad.components.core.p974c.C13574a;
import com.kwad.components.core.p974c.C13580g;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.t.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13959b {
    private static volatile C13959b alo;

    @NonNull
    /* JADX INFO: renamed from: wF */
    public static C13959b m64682wF() {
        if (alo == null) {
            synchronized (C13959b.class) {
                try {
                    if (alo == null) {
                        alo = new C13959b();
                    }
                } finally {
                }
            }
        }
        return alo;
    }

    private C13959b() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m64683a(final AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable C14554b c14554b) {
        boolean z = false;
        if (((DevelopMangerComponents) C14513d.m67002f(DevelopMangerComponents.class)) != null) {
            C14994c.m68247d("AdEventHelper", "processAdImpress notImpression: false");
        }
        if (c14554b != null) {
            c14554b.m67224b(adTemplate, null, null, null);
        }
        boolean zM67146b = C14552c.m67146b(adTemplate, jSONObject, c14554b);
        try {
            SceneImpl sceneImpl = adTemplate.mAdScene;
            if (sceneImpl != null && sceneImpl.adStyle == 10000) {
                z = true;
            }
            int i = adTemplate.adStyle;
            if (i == 3 || i == 2 || i == 13 || z) {
                C15136e.m69168eO(adTemplate);
                if (zM67146b && C14513d.m67002f(InterfaceC13781a.class) != null) {
                    C14513d.m67002f(InterfaceC13781a.class);
                }
            }
        } catch (Throwable unused) {
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.t.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13574a c13574aM62994oI = C13574a.m62994oI();
                if (c13574aM62994oI != null) {
                    c13574aM62994oI.m63001z(C15136e.m69178eY(adTemplate));
                }
            }
        });
        C13580g.m63030oV().m63032aC(adTemplate);
        m64681bg(adTemplate);
        if (zM67146b && C15132a.m68959dG(C15136e.m69168eO(adTemplate))) {
            C13753a.m63905aP(adTemplate);
        }
        return zM67146b;
    }

    /* JADX INFO: renamed from: bg */
    private static void m64681bg(AdTemplate adTemplate) {
        if (C13637f.m63455aK(adTemplate)) {
            C13637f.init();
        }
    }
}
