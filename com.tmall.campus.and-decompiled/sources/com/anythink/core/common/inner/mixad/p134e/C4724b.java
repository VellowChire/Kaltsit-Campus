package com.anythink.core.common.inner.mixad.p134e;

import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.p156g.InterfaceC4845a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.e.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4724b extends C4682x implements Serializable {
    public C4724b(InterfaceC4845a interfaceC4845a, C4672n c4672n, int i) {
        this.f13650i = c4672n.m10349x();
        this.f13642a = c4672n.m9532aO();
        this.f13646e = c4672n.m10150M();
        this.f13647f = c4672n.m9533aP();
        this.f13651j = c4672n.m10173Y();
        this.f13652k = c4672n.m9529aL();
        this.f13644c = c4672n.m9530aM();
        this.f13645d = c4672n.m10175Z();
        this.f13643b = i;
        this.f13655n = -1;
        this.f13653l = c4672n.m10312o();
        C4725c c4725c = new C4725c(interfaceC4845a);
        this.f13661t = c4725c;
        c4725c.m10798r(i);
    }

    public final String toString() {
        return "ThirdPartyAdRequestInfo{bidId='" + this.f13650i + DinamicTokenizer.TokenSQ + ", placementId='" + this.f13642a + DinamicTokenizer.TokenSQ + ", adsourceId='" + this.f13646e + DinamicTokenizer.TokenSQ + ", requestId='" + this.f13647f + DinamicTokenizer.TokenSQ + ", networkFirmId=" + this.f13651j + ", networkName='" + this.f13652k + DinamicTokenizer.TokenSQ + ", trafficGroupId=" + this.f13644c + ", groupId=" + this.f13645d + ", format=" + this.f13643b + ", tpBidId='" + this.f13653l + DinamicTokenizer.TokenSQ + ", requestUrl='" + this.f13658q + DinamicTokenizer.TokenSQ + ", bidResultOutDateTime=" + this.f13657p + ", baseAdSetting=" + this.f13661t + DinamicTokenizer.TokenRBR;
    }
}
