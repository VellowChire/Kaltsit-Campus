package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.extra.p001uc.interfaces.INetworkDecider;

/* JADX INFO: loaded from: classes.dex */
public class AliNetworkDecider implements INetworkDecider {
    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetworkDecider
    public int chooseNetwork(String str) {
        return (str.startsWith("ws://") || str.startsWith("wss://") || !WVUCWebView.getUseTaobaoNetwork()) ? 0 : 2;
    }
}
