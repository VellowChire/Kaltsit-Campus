package com.kwad.components.core.innerEc.live.p988a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w;
import com.kwad.sdk.core.response.p1125a.C15131a;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13646d extends AbstractC14127w {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerLiveEndListener";
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.d$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: TE */
        public boolean f58865TE;

        /* JADX INFO: renamed from: rw */
        public static a m63485rw() {
            return new a();
        }

        /* JADX INFO: renamed from: aK */
        public final a m63486aK(boolean z) {
            this.f58865TE = true;
            return this;
        }
    }
}
