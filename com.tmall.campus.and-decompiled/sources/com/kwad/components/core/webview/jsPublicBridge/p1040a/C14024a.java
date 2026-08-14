package com.kwad.components.core.webview.jsPublicBridge.p1040a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.utils.SystemUtil;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jsPublicBridge.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14024a implements InterfaceC15240a {
    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "ksadUnionGetPlatformInfo";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        interfaceC15242c.mo64925b(a.m65003yq());
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jsPublicBridge.a.a$a */
    @KsJson
    public static final class a extends C15131a {
        public int apb;
        public int apc;
        public int apd;
        public String ape;
        public String apf;
        public String apg;
        public String appVersion;
        public int netType;

        /* JADX INFO: renamed from: yq */
        public static a m65003yq() {
            a aVar = new a();
            aVar.apb = 6;
            aVar.apc = 2;
            aVar.apd = 2;
            aVar.appVersion = C15626n.m71399cZ(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext());
            aVar.netType = m65002ym();
            aVar.ape = C14969e.m68174KZ();
            aVar.apf = "KSAdChinaMobile.ksadGetPhoneNumber";
            aVar.apg = "KSAdChinaMobile.ksadGetOperJudge";
            return aVar;
        }

        /* JADX INFO: renamed from: ym */
        private static int m65002ym() {
            if (!SystemUtil.m70673b(ServiceProvider.getContext(), C12995g.f54641b)) {
                return -1;
            }
            try {
                Context context = ServiceProvider.getContext();
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (connectivityManager == null) {
                    return -1;
                }
                boolean zIsDataEnabled = telephonyManager.isDataEnabled();
                boolean zIsWifiConnected = C15562aq.isWifiConnected(context);
                if (zIsDataEnabled && zIsWifiConnected) {
                    return 3;
                }
                if (zIsDataEnabled) {
                    return 1;
                }
                return zIsWifiConnected ? 2 : -1;
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
                return -1;
            }
        }
    }
}
