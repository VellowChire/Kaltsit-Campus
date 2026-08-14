package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15561ap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ap */
/* JADX INFO: loaded from: classes5.dex */
public final class C14049ap implements InterfaceC15240a {

    /* JADX INFO: renamed from: fi */
    private final C15229b f59460fi;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ap$a */
    @KsJson
    public static final class a extends C15131a {
        public String aqZ;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ap$b */
    @KsJson
    public static final class b extends C15131a {
        public double arg;
        public double arh;
        public long soFarBytes;
        public int status;
        public long totalBytes;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerProgressListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        a aVar = new a();
        AdTemplate adTemplate = new AdTemplate();
        try {
            aVar.parseJson(new JSONObject(str));
            adTemplate.parseJson(new JSONObject(aVar.aqZ));
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            adTemplate = null;
        }
        if (adTemplate == null || !C15136e.m69160eG(adTemplate) || this.f59460fi.bbW == null) {
            return;
        }
        C13609d c13609d = new C13609d(adTemplate);
        String strMo63314qo = c13609d.mo63314qo();
        c13609d.m63299b(m65073bH(strMo63314qo));
        this.f59460fi.bbW.m70988a(strMo63314qo, c13609d);
        this.f59460fi.bbW.m70989b(strMo63314qo, interfaceC15242c);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        C15561ap c15561ap = this.f59460fi.bbW;
        if (c15561ap != null) {
            c15561ap.release();
        }
    }

    /* JADX INFO: renamed from: bH */
    private KsAppDownloadListener m65073bH(String str) {
        return new AbstractC15004a(str) { // from class: com.kwad.components.core.webview.jshandler.ap.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                if (C14049ap.this.f59460fi.bbW != null) {
                    C14049ap.this.m65071a(1, 0.0f, C14049ap.this.f59460fi.bbW.m70991hR(m68357qo()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                if (C14049ap.this.f59460fi.bbW != null) {
                    C14049ap.this.m65071a(2, (i * 1.0f) / 100.0f, C14049ap.this.f59460fi.bbW.m70991hR(m68357qo()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                if (C14049ap.this.f59460fi.bbW != null) {
                    C14049ap.this.m65071a(5, 1.0f, C14049ap.this.f59460fi.bbW.m70991hR(m68357qo()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                if (C14049ap.this.f59460fi.bbW != null) {
                    C14049ap.this.m65071a(1, 0.0f, C14049ap.this.f59460fi.bbW.m70991hR(m68357qo()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                if (C14049ap.this.f59460fi.bbW != null) {
                    C14049ap.this.m65071a(6, 1.0f, C14049ap.this.f59460fi.bbW.m70991hR(m68357qo()));
                }
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                if (C14049ap.this.f59460fi.bbW != null) {
                    C14049ap.this.m65071a(3, (i * 1.0f) / 100.0f, C14049ap.this.f59460fi.bbW.m70991hR(m68357qo()));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65071a(int i, float f, InterfaceC15242c interfaceC15242c) {
        if (interfaceC15242c != null) {
            b bVar = new b();
            bVar.arg = f;
            bVar.status = i;
            bVar.totalBytes = C15136e.m69168eO(this.f59460fi.getAdTemplate()).totalBytes;
            long j = C15136e.m69168eO(this.f59460fi.getAdTemplate()).soFarBytes;
            bVar.soFarBytes = j;
            long j2 = bVar.totalBytes;
            if (j2 > 0) {
                bVar.arh = (j * 1.0d) / j2;
            } else {
                bVar.arh = 0.0d;
            }
            interfaceC15242c.mo64925b(bVar);
        }
    }
}
