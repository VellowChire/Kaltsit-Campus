package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C14082m implements InterfaceC15240a {

    /* JADX INFO: renamed from: QS */
    private C13609d f59478QS;
    private KsAppDownloadListener aph;
    private AdTemplate mAdTemplate;
    private Context mContext;

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f59479re;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.m$a */
    @KsJson
    public static class a extends C15131a {
        public String apH;
        public String packageName;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.m$b */
    @KsJson
    public static class b extends C15131a {
        public int apI;
        public int progress;
        public long soFarBytes;
        public int status;
        public long totalBytes;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "installAppForDownload";
    }

    public C14082m(Context context, AdTemplate adTemplate) {
        this.mContext = context;
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59479re = interfaceC15242c;
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(str));
            if (m65130s(aVar.apH, aVar.packageName)) {
                interfaceC15242c.onError(-1, "param is empty");
                return;
            }
            if (this.f59478QS == null) {
                m65128r(aVar.apH, aVar.packageName);
            }
            C13606a.a aVarM63224av = new C13606a.a(this.mContext).m63221as(true).m63222at(false).m63206aJ(this.mAdTemplate).m63224av(false);
            if (this.f59478QS.m63324w(aVarM63224av)) {
                return;
            }
            this.f59478QS.m63304d(this.aph);
            this.f59478QS.m63323v(aVarM63224av);
        } catch (Exception unused) {
            interfaceC15242c.onError(-1, "data parse error");
        }
    }

    /* JADX INFO: renamed from: s */
    private static boolean m65130s(String str, String str2) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2);
    }

    /* JADX INFO: renamed from: r */
    private synchronized void m65128r(String str, String str2) {
        this.f59478QS = new C13609d(this.mAdTemplate, null, str, str2);
        if (this.aph == null) {
            KsAppDownloadListener ksAppDownloadListenerM65131yr = m65131yr();
            this.aph = ksAppDownloadListenerM65131yr;
            this.f59478QS.m63299b(ksAppDownloadListenerM65131yr);
        }
    }

    /* JADX INFO: renamed from: yr */
    private KsAppDownloadListener m65131yr() {
        return new AbstractC15004a() { // from class: com.kwad.components.core.webview.jshandler.m.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                C14082m.this.m65129s(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                if (i == 0) {
                    C14082m.this.m65129s(1, 0);
                } else {
                    C14082m.this.m65129s(2, i);
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                C14082m.this.m65129s(8, 100);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                C14082m.this.m65129s(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                C14082m.this.m65129s(12, 100);
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                C14082m.this.m65129s(4, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m65129s(int i, int i2) {
        if (this.f59479re != null) {
            b bVar = new b();
            bVar.status = i;
            bVar.progress = i2;
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate != null) {
                bVar.totalBytes = C15136e.m69168eO(adTemplate).totalBytes;
                long j = C15136e.m69168eO(this.mAdTemplate).soFarBytes;
                bVar.soFarBytes = j;
                long j2 = bVar.totalBytes;
                if (j2 > 0) {
                    bVar.apI = (int) ((j * 100.0f) / j2);
                } else {
                    bVar.apI = 0;
                }
            }
            this.f59479re.mo64925b(bVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59479re = null;
    }
}
