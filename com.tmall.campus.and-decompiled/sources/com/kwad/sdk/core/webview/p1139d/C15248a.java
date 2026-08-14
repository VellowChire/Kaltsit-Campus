package com.kwad.sdk.core.webview.p1139d;

import android.content.Context;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14517h;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15626n;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15248a implements InterfaceC15240a {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        interfaceC15242c.mo64925b(a.m69578PL());
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getDeviceInfo";
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.webview.d.a$a */
    @KsJson
    public static final class a extends C15131a {

        /* JADX INFO: renamed from: Nq */
        public String f59660Nq;
        public String SDKVersion;
        public int SDKVersionCode;

        /* JADX INFO: renamed from: Sp */
        public int f59661Sp;

        /* JADX INFO: renamed from: Sq */
        public int f59662Sq;

        /* JADX INFO: renamed from: Un */
        public String f59663Un;
        public String aQZ;
        public String aRa;
        public String aWY;
        public String aWn;
        public String aXa;
        public String aXb;
        public String aXo;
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
        public String bda;
        public String bdb;
        public boolean bdc;
        public String bdd;
        public String model;
        public String sdkApiVersion;
        public int sdkApiVersionCode;
        public int sdkType;

        /* JADX INFO: renamed from: PL */
        public static a m69578PL() {
            a aVar = new a();
            aVar.SDKVersion = BuildConfig.VERSION_NAME;
            aVar.SDKVersionCode = BuildConfig.VERSION_CODE;
            aVar.aWn = "6.2.3";
            aVar.bdd = XStateConstants.VALUE_OPEN_PV;
            aVar.sdkApiVersion = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion();
            aVar.sdkApiVersionCode = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersionCode();
            aVar.sdkType = 1;
            Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
            aVar.appVersion = C15626n.m71399cZ(context);
            aVar.appName = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getAppName();
            aVar.appId = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getAppId();
            aVar.bda = "";
            aVar.aXb = C15554ai.getEGid();
            InterfaceC14517h interfaceC14517h = (InterfaceC14517h) C14513d.m67002f(InterfaceC14517h.class);
            if (interfaceC14517h != null) {
                aVar.aXa = interfaceC14517h.mo63379qQ();
            }
            aVar.aqu = String.valueOf(C15562aq.m70993dB(context));
            aVar.aqv = C15594bt.m71235WU();
            aVar.model = C15594bt.m71225WK();
            aVar.f59660Nq = C15594bt.m71227WM();
            aVar.aqw = 1;
            aVar.aqx = C15594bt.getOsVersion();
            aVar.aqy = C15594bt.m71238WX();
            aVar.aqz = C15594bt.getLanguage();
            aVar.f59663Un = C15594bt.getLocale();
            aVar.bdc = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu();
            aVar.bdb = C15580bf.getDeviceId();
            aVar.f59662Sq = C15594bt.getScreenWidth(context);
            aVar.f59661Sp = C15594bt.getScreenHeight(context);
            aVar.aQZ = C15580bf.m71103dO(context);
            aVar.aRa = C15580bf.getOaid();
            aVar.aWY = C15580bf.m71104dP(context);
            aVar.aXo = C15580bf.m71105dQ(context);
            aVar.aqA = C14445a.getStatusBarHeight(context);
            aVar.aqB = C14445a.m66635a(context, 50.0f);
            return aVar;
        }
    }
}
