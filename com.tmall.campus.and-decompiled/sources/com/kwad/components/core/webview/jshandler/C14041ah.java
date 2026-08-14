package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15626n;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ah */
/* JADX INFO: loaded from: classes5.dex */
public final class C14041ah implements InterfaceC15240a {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        interfaceC15242c.mo64925b(a.m65041yu());
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getKsPlayableDeviceInfo";
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ah$a */
    @KsJson
    public static final class a extends C15131a {

        /* JADX INFO: renamed from: Nq */
        public String f59449Nq;
        public String SDKVersion;
        public int SDKVersionCode;

        /* JADX INFO: renamed from: Sp */
        public int f59450Sp;

        /* JADX INFO: renamed from: Sq */
        public int f59451Sq;

        /* JADX INFO: renamed from: Un */
        public String f59452Un;
        public String appId;
        public String appName;
        public String appVersion;
        public int aqA;
        public int aqB;
        public String aqu;
        public String aqv;
        public int aqw;
        public String aqx;
        public int aqy;
        public String aqz;
        public String model;
        public String sdkApiVersion;
        public int sdkApiVersionCode;
        public int sdkType;

        /* JADX INFO: renamed from: yu */
        public static a m65041yu() {
            a aVar = new a();
            aVar.SDKVersion = BuildConfig.VERSION_NAME;
            aVar.SDKVersionCode = BuildConfig.VERSION_CODE;
            aVar.sdkApiVersion = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
            aVar.sdkApiVersionCode = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersionCode();
            aVar.sdkType = 1;
            Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
            aVar.appVersion = C15626n.m71399cZ(context);
            aVar.appName = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getAppName();
            aVar.appId = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getAppId();
            aVar.aqu = String.valueOf(C15562aq.m70993dB(context));
            aVar.aqv = C15594bt.m71235WU();
            aVar.model = C15594bt.m71225WK();
            aVar.f59449Nq = C15594bt.m71227WM();
            aVar.aqw = 1;
            aVar.aqx = C15594bt.getOsVersion();
            aVar.aqy = C15594bt.m71238WX();
            aVar.aqz = C15594bt.getLanguage();
            aVar.f59452Un = C15594bt.getLocale();
            aVar.f59451Sq = C15594bt.getScreenWidth(context);
            aVar.f59450Sp = C15594bt.getScreenHeight(context);
            aVar.aqA = C14445a.getStatusBarHeight(context);
            aVar.aqB = C14445a.m66635a(context, 50.0f);
            return aVar;
        }
    }
}
