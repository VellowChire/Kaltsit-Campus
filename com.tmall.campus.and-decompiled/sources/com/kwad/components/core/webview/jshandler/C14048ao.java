package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ao */
/* JADX INFO: loaded from: classes5.dex */
public final class C14048ao implements InterfaceC15240a {
    private List<c> mHolders = new ArrayList();

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ao$b */
    @KsJson
    public static class b extends C15131a {
        public long creativeId = -1;
    }

    public C14048ao(List<AdTemplate> list, List<C13609d> list2) {
        if (list == null || list2 == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            this.mHolders.add(new c(list2.get(i), list.get(i)));
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerMultiProgressListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                b bVar = new b();
                bVar.parseJson(jSONObject);
                c cVarM65063X = m65063X(bVar.creativeId);
                if (cVarM65063X != null) {
                    cVarM65063X.f59459re = interfaceC15242c;
                    cVarM65063X.m65069a(new a(cVarM65063X));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private c m65063X(long j) {
        if (j == -1) {
            return null;
        }
        for (c cVar : this.mHolders) {
            if (cVar.getCreativeId() == j) {
                return cVar;
            }
        }
        return null;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        Iterator<c> it = this.mHolders.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m65064a(c cVar, int i, float f) {
        if (cVar == null || cVar.f59459re == null) {
            return;
        }
        C14994c.m68247d("MultiProgressListener", "notifyDownloadProgress: " + cVar.f59459re + f);
        InterfaceC15242c interfaceC15242c = cVar.f59459re;
        C14063bc.a aVar = new C14063bc.a();
        aVar.arE = f;
        aVar.status = i;
        aVar.creativeId = cVar.getCreativeId();
        aVar.totalBytes = C15136e.m69168eO(cVar.mAdTemplate).totalBytes;
        long j = C15136e.m69168eO(cVar.mAdTemplate).soFarBytes;
        aVar.soFarBytes = j;
        long j2 = aVar.totalBytes;
        if (j2 > 0) {
            aVar.arF = (j * 1.0f) / j2;
        } else {
            aVar.arF = 0.0f;
        }
        interfaceC15242c.mo64925b(aVar);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ao$c */
    public static class c {
        private C13609d ard;
        private a are;
        private AdTemplate mAdTemplate;

        /* JADX INFO: renamed from: re */
        private InterfaceC15242c f59459re;

        public c(C13609d c13609d, AdTemplate adTemplate) {
            this.ard = c13609d;
            this.mAdTemplate = adTemplate;
        }

        /* JADX INFO: renamed from: a */
        public final void m65069a(a aVar) {
            this.ard.m63299b(aVar);
            this.are = aVar;
        }

        public final void destroy() {
            a aVar;
            C13609d c13609d = this.ard;
            if (c13609d == null || (aVar = this.are) == null) {
                return;
            }
            c13609d.m63302c(aVar);
        }

        public final long getCreativeId() {
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate == null) {
                return -1L;
            }
            return C15136e.m69178eY(adTemplate);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ao$a */
    public static class a extends AbstractC15004a {
        private c arc;

        public a(c cVar) {
            this.arc = cVar;
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            C14048ao.m65064a(this.arc, 1, 0.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
            C14048ao.m65064a(this.arc, 2, (i * 1.0f) / 100.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            C14048ao.m65064a(this.arc, 5, 1.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            C14048ao.m65064a(this.arc, 1, 0.0f);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            C14048ao.m65064a(this.arc, 6, 1.0f);
        }

        @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
        public final void onPaused(int i) {
            C14048ao.m65064a(this.arc, 3, (i * 1.0f) / 100.0f);
        }
    }
}
