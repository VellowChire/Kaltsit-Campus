package com.byazt.p592pr;

import android.os.Build;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.pr.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9512g {
    /* JADX INFO: renamed from: a */
    private static void m45489a(InterfaceC9139dt interfaceC9139dt) {
        try {
            interfaceC9139dt.removeJavascriptInterface("searchBoxJavaBridge_");
            interfaceC9139dt.removeJavascriptInterface("accessibility");
            interfaceC9139dt.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            C9514mj.m45500vf("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45490vf(InterfaceC9139dt interfaceC9139dt) {
        m45489a(interfaceC9139dt);
        try {
            interfaceC9139dt.setJavaScriptEnabled(true);
            interfaceC9139dt.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            C9514mj.m45500vf("WebViewSettings", "setJavaScriptEnabled error", th);
        }
        try {
            interfaceC9139dt.setSupportZoom(false);
        } catch (Throwable th2) {
            C9514mj.m45500vf("WebViewSettings", "setSupportZoom error", th2);
        }
        interfaceC9139dt.setLoadWithOverviewMode(true);
        interfaceC9139dt.setUseWideViewPort(true);
        interfaceC9139dt.setDomStorageEnabled(true);
        interfaceC9139dt.setAllowFileAccess(false);
        interfaceC9139dt.setBlockNetworkImage(false);
        interfaceC9139dt.setDisplayZoomControls(false);
        int i = Build.VERSION.SDK_INT;
        interfaceC9139dt.setAllowFileAccessFromFileURLs(false);
        interfaceC9139dt.setAllowUniversalAccessFromFileURLs(false);
        interfaceC9139dt.setSavePassword(false);
        boolean z = i >= 28;
        try {
        } catch (Throwable th3) {
            C9514mj.m45500vf("WebViewSettings", "setLayerType error", th3);
        }
        if (!z) {
            interfaceC9139dt.setLayerType(0, null);
        } else {
            if (z) {
                interfaceC9139dt.setLayerType(2, null);
            }
            interfaceC9139dt.setMixedContentMode(0);
        }
        interfaceC9139dt.setMixedContentMode(0);
    }
}
