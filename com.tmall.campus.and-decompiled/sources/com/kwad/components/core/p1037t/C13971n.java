package com.kwad.components.core.p1037t;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.core.t.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C13971n {
    /* JADX INFO: renamed from: e */
    public static boolean m64725e(@NonNull AdTemplate adTemplate, boolean z) {
        if (!z && C15133b.m69027dQ(C15136e.m69168eO(adTemplate))) {
            return C14969e.m68200Kz();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static void m64726i(@NonNull Context context, @NonNull AdTemplate adTemplate) {
        C13606a.m63178a(new C13606a.a(context).m63219aq(true).m63206aJ(adTemplate));
    }
}
