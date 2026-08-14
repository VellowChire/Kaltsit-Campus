package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1429w3.AbstractC19173a;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.n5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18682n5 extends AbstractC19173a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimplePlayerMediaView f68661a;

    public C18682n5(SimplePlayerMediaView simplePlayerMediaView) {
        this.f68661a = simplePlayerMediaView;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final int getImpressionMinPercentageViewed() {
        return 50;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final void recordImpression(View view) {
        C19221d c19221d;
        this.f68661a.f69444p.set(false);
        SimplePlayerMediaView simplePlayerMediaView = this.f68661a;
        if (simplePlayerMediaView.f69443o || (c19221d = simplePlayerMediaView.f69430b) == null) {
            return;
        }
        c19221d.m78205c();
    }
}
