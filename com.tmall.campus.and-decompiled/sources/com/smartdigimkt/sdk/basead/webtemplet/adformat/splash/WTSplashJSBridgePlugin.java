package com.smartdigimkt.sdk.basead.webtemplet.adformat.splash;

import com.smartdigimkt.p1422v2.C19103a;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.WTCommonJSBridgePlugin;

/* JADX INFO: loaded from: classes6.dex */
public class WTSplashJSBridgePlugin extends WTCommonJSBridgePlugin {
    @Override // com.smartdigimkt.sdk.basead.webtemplet.adformat.WTCommonJSBridgePlugin
    public void initialize(WTWebView wTWebView) {
        super.initialize(wTWebView);
        try {
            if (wTWebView.getJsCommunicationObject() == null || !(wTWebView.getJsCommunicationObject() instanceof C19103a)) {
                return;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
