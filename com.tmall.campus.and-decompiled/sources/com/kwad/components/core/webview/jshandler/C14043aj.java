package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15559an;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.aj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14043aj implements InterfaceC15240a {
    private final C15229b apJ;
    private final Handler aqd = new Handler(Looper.getMainLooper());
    private final AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.aj$a */
    @KsJson
    public static final class a extends C15131a {
        public String appId;
        public String appName;
        public int aqE;
        public String aqF;
        public String aqG;

        @Deprecated
        public boolean aqH;
        public boolean aqI;
        public boolean aqJ;
        public String icon;
        public String md5;
        public String pkgName;

        /* JADX INFO: renamed from: tU */
        public String f59453tU;
        public int type;
        public String url;
        public String version;
        public int versionCode;
    }

    public C14043aj(C15229b c15229b) {
        this.apJ = c15229b;
        AdTemplate adTemplate = new AdTemplate();
        this.mAdTemplate = adTemplate;
        try {
            AdTemplate adTemplate2 = c15229b.getAdTemplate();
            if (adTemplate2 != null) {
                if (adTemplate2.mOriginJString != null) {
                    adTemplate.parseJson(new JSONObject(adTemplate2.mOriginJString));
                } else {
                    adTemplate.parseJson(adTemplate2.toJson());
                }
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (C15132a.m68802aL(C15136e.m69168eO(this.mAdTemplate))) {
            if (this.mApkDownloadHelper == null) {
                this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
            }
            this.mApkDownloadHelper.m63298aS(2);
        } else {
            AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
            a aVar = new a();
            try {
                aVar.parseJson(new JSONObject(str));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
            m65043a(adInfoM69168eO, aVar);
            if (this.mApkDownloadHelper == null) {
                this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
            }
            this.mApkDownloadHelper.m63298aS(1);
        }
        this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.aj.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13606a.m63178a(new C13606a.a(C14043aj.this.apJ.adW.getContext()).m63206aJ(C14043aj.this.mAdTemplate).m63229b(C14043aj.this.mApkDownloadHelper).m63200a(new C13606a.b() { // from class: com.kwad.components.core.webview.jshandler.aj.1.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                    }
                }));
            }
        });
        interfaceC15242c.mo64925b(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.aqd.removeCallbacksAndMessages(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "handleAdUrl";
    }

    /* JADX INFO: renamed from: a */
    private static void m65043a(@NonNull AdInfo adInfo, @NonNull a aVar) {
        AdInfo.AdConversionInfo adConversionInfo = adInfo.adConversionInfo;
        adConversionInfo.deeplinkUrl = aVar.aqF;
        adConversionInfo.marketUrl = aVar.aqG;
        AdInfo.AdBaseInfo adBaseInfo = adInfo.adBaseInfo;
        adBaseInfo.adOperationType = aVar.type;
        adBaseInfo.appPackageName = aVar.pkgName;
        adBaseInfo.appName = aVar.appName;
        adBaseInfo.appVersion = aVar.version;
        adBaseInfo.packageSize = aVar.aqE;
        adBaseInfo.appIconUrl = aVar.icon;
        adBaseInfo.appDescription = aVar.f59453tU;
        if (C15132a.m68802aL(adInfo)) {
            AdInfo.AdConversionInfo adConversionInfo2 = adInfo.adConversionInfo;
            String str = aVar.url;
            adConversionInfo2.appDownloadUrl = str;
            adInfo.downloadId = C15559an.md5(str);
            return;
        }
        adInfo.adConversionInfo.h5Url = aVar.url;
    }
}
