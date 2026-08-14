package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bc */
/* JADX INFO: loaded from: classes5.dex */
public final class C14063bc implements InterfaceC15240a {

    @Nullable
    private KsAppDownloadListener aph;

    @Nullable
    private InterfaceC15242c apx;

    @Nullable
    private KsAppDownloadListener arC;

    /* JADX INFO: renamed from: fi */
    private final C15229b f59467fi;
    private C13609d mApkDownloadHelper;

    public C14063bc(C15229b c15229b, @Nullable C13609d c13609d) {
        this.f59467fi = c15229b;
        this.mApkDownloadHelper = c13609d;
    }

    public C14063bc(C15229b c15229b, @Nullable C13609d c13609d, @Nullable KsAppDownloadListener ksAppDownloadListener) {
        this.f59467fi = c15229b;
        this.mApkDownloadHelper = c13609d;
        this.arC = ksAppDownloadListener;
    }

    public final void setApkDownloadHelper(C13609d c13609d) {
        this.mApkDownloadHelper.mo63311qC();
        C15007b.m68362Lz().m68374a(this.mApkDownloadHelper);
        if (C14969e.m68177Kc()) {
            NetworkMonitor.getInstance().m67024a(this.mApkDownloadHelper);
        }
        this.mApkDownloadHelper = c13609d;
        KsAppDownloadListener ksAppDownloadListenerM65103yr = m65103yr();
        this.aph = ksAppDownloadListenerM65103yr;
        this.mApkDownloadHelper.m63299b(ksAppDownloadListenerM65103yr);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.f59467fi.m69501Pv()) {
            interfaceC15242c.onError(-1, "native photo is null");
            return;
        }
        this.apx = interfaceC15242c;
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d != null) {
            KsAppDownloadListener ksAppDownloadListener = this.aph;
            if (ksAppDownloadListener == null) {
                KsAppDownloadListener ksAppDownloadListenerM65103yr = m65103yr();
                this.aph = ksAppDownloadListenerM65103yr;
                this.mApkDownloadHelper.m63299b(ksAppDownloadListenerM65103yr);
                return;
            }
            c13609d.m63304d(ksAppDownloadListener);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        KsAppDownloadListener ksAppDownloadListener;
        this.apx = null;
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (ksAppDownloadListener = this.aph) == null) {
            return;
        }
        c13609d.m63302c(ksAppDownloadListener);
        this.aph = null;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerProgressListener";
    }

    /* JADX INFO: renamed from: yr */
    private KsAppDownloadListener m65103yr() {
        return new AbstractC15004a() { // from class: com.kwad.components.core.webview.jshandler.bc.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                C14063bc.this.m65101a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                C14063bc.this.m65101a(2, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                C14063bc.this.m65101a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                C14063bc.this.m65101a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                C14063bc.this.m65101a(6, 1.0f);
                if (C14063bc.this.arC != null) {
                    C14063bc.this.arC.onInstalled();
                }
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                C14063bc.this.m65101a(3, (i * 1.0f) / 100.0f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65101a(int i, float f) {
        if (this.apx != null) {
            a aVar = new a();
            aVar.arE = f;
            aVar.status = i;
            aVar.totalBytes = C15136e.m69168eO(this.f59467fi.getAdTemplate()).totalBytes;
            long j = C15136e.m69168eO(this.f59467fi.getAdTemplate()).soFarBytes;
            aVar.soFarBytes = j;
            long j2 = aVar.totalBytes;
            if (j2 > 0) {
                aVar.arF = (j * 1.0f) / j2;
            } else {
                aVar.arF = 0.0f;
            }
            this.apx.mo64925b(aVar);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bc$a */
    public static final class a implements InterfaceC14555b {
        public float arE;
        public float arF;
        public long creativeId;
        public long soFarBytes;
        public int status;
        public long totalBytes;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "progress", this.arE);
            C15548ac.putValue(jSONObject, "status", this.status);
            C15548ac.putValue(jSONObject, "totalBytes", this.totalBytes);
            C15548ac.putValue(jSONObject, "soFarBytes", this.soFarBytes);
            C15548ac.putValue(jSONObject, "realProgress", this.arF);
            C15548ac.putValue(jSONObject, "creativeId", this.creativeId);
            return jSONObject;
        }
    }
}
