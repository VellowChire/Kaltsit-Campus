package com.smartdigimkt.p1403s2;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.WTCommonJSBridgePlugin;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.intestitial.WTScreenJSBridgePlugin;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.splash.WTSplashJSBridgePlugin;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.s2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18843e {

    /* JADX INFO: renamed from: b */
    public static HashMap f68833b = new HashMap();

    /* JADX INFO: renamed from: a */
    public final WTWebView f68834a;

    public C18843e(WTWebView wTWebView) {
        this.f68834a = wTWebView;
        try {
            if (f68833b == null) {
                f68833b = new HashMap();
            }
            f68833b.put("common", WTCommonJSBridgePlugin.class);
            if (f68833b == null) {
                f68833b = new HashMap();
            }
            f68833b.put(MediationConstant.RIT_TYPE_SPLASH, WTSplashJSBridgePlugin.class);
            if (f68833b == null) {
                f68833b = new HashMap();
            }
            f68833b.put("inter", WTScreenJSBridgePlugin.class);
            if (f68833b == null) {
                f68833b = new HashMap();
            }
            f68833b.put("reward", WTScreenJSBridgePlugin.class);
        } catch (ClassNotFoundException unused) {
        }
    }
}
