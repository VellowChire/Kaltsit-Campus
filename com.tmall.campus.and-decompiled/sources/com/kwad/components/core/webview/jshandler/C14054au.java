package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15559an;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.au */
/* JADX INFO: loaded from: classes5.dex */
public final class C14054au implements InterfaceC15240a {

    @Nullable
    private KsAppDownloadListener aph;

    @Nullable
    private InterfaceC15242c apx;

    /* JADX INFO: renamed from: fi */
    private final C15229b f59463fi;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.au$a */
    @KsJson
    public static final class a extends C15131a {
        public double arg;
        public double arh;
        public long soFarBytes;
        public int status;
        public long totalBytes;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.au$b */
    @KsJson
    public static final class b extends C15131a {
        public String appName;
        public long aro;
        public String icon;
        public String md5;
        public String pkgName;

        /* JADX INFO: renamed from: tU */
        public String f59464tU;
        public String url;
        public String version;
        public int versionCode;
    }

    public C14054au(C15229b c15229b) {
        this.f59463fi = c15229b;
        try {
            this.mAdTemplate = new AdTemplate();
            AdTemplate adTemplate = c15229b.getAdTemplate();
            if (adTemplate != null) {
                if (adTemplate.mOriginJString != null) {
                    this.mAdTemplate.parseJson(new JSONObject(adTemplate.mOriginJString));
                } else {
                    this.mAdTemplate.parseJson(adTemplate.toJson());
                }
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            interfaceC15242c.onError(-1, "native photo is null");
            return;
        }
        if (C15132a.m68802aL(C15136e.m69168eO(adTemplate))) {
            if (this.mApkDownloadHelper == null) {
                this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
            }
            this.mApkDownloadHelper.m63298aS(2);
        } else {
            AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
            b bVar = new b();
            try {
                bVar.parseJson(new JSONObject(str));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
            m65081a(adInfoM69168eO, bVar);
            if (this.mApkDownloadHelper == null) {
                this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
            }
            this.mApkDownloadHelper.m63298aS(1);
        }
        this.apx = interfaceC15242c;
        KsAppDownloadListener ksAppDownloadListener = this.aph;
        if (ksAppDownloadListener == null) {
            KsAppDownloadListener ksAppDownloadListenerM65082yr = m65082yr();
            this.aph = ksAppDownloadListenerM65082yr;
            this.mApkDownloadHelper.m63299b(ksAppDownloadListenerM65082yr);
            return;
        }
        this.mApkDownloadHelper.m63304d(ksAppDownloadListener);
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
        return "registerApkStatusListener";
    }

    /* JADX INFO: renamed from: a */
    private static void m65081a(@NonNull AdInfo adInfo, @NonNull b bVar) {
        AdInfo.AdBaseInfo adBaseInfo = adInfo.adBaseInfo;
        adBaseInfo.adOperationType = 1;
        adBaseInfo.appPackageName = bVar.pkgName;
        adBaseInfo.appName = bVar.appName;
        adBaseInfo.appVersion = bVar.version;
        adBaseInfo.packageSize = bVar.aro;
        adBaseInfo.appIconUrl = bVar.icon;
        adBaseInfo.appDescription = bVar.f59464tU;
        AdInfo.AdConversionInfo adConversionInfo = adInfo.adConversionInfo;
        String str = bVar.url;
        adConversionInfo.appDownloadUrl = str;
        adInfo.downloadId = C15559an.md5(str);
    }

    /* JADX INFO: renamed from: yr */
    private KsAppDownloadListener m65082yr() {
        return new AbstractC15004a() { // from class: com.kwad.components.core.webview.jshandler.au.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                C14054au.this.m65079a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                C14054au.this.m65079a(2, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                C14054au.this.m65079a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                C14054au.this.m65079a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                C14054au.this.m65079a(6, 1.0f);
            }

            @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
            public final void onPaused(int i) {
                C14054au.this.m65079a(3, (i * 1.0f) / 100.0f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65079a(int i, float f) {
        if (this.apx != null) {
            a aVar = new a();
            aVar.arg = f;
            aVar.status = i;
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate != null) {
                aVar.totalBytes = C15136e.m69168eO(adTemplate).totalBytes;
                long j = C15136e.m69168eO(this.mAdTemplate).soFarBytes;
                aVar.soFarBytes = j;
                long j2 = aVar.totalBytes;
                if (j2 > 0) {
                    aVar.arh = (j * 1.0d) / j2;
                } else {
                    aVar.arh = 0.0d;
                }
            }
            this.apx.mo64925b(aVar);
        }
    }
}
