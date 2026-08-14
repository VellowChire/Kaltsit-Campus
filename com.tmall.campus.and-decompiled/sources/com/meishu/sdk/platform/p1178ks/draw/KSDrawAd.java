package com.meishu.sdk.platform.p1178ks.draw;

import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.p1175ad.draw.DrawAd;

/* JADX INFO: loaded from: classes5.dex */
public class KSDrawAd extends DrawAd {
    public KSDrawAd(InterfaceC15986d interfaceC15986d) {
        super(interfaceC15986d, "KS");
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void destroy() {
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public int getDrawType() {
        return 2;
    }
}
