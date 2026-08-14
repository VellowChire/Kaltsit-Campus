package com.smartdigimkt.p1341i1;

import android.view.View;
import com.smartdigimkt.p1429w3.AbstractC19173a;

/* JADX INFO: renamed from: com.smartdigimkt.i1.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18042g extends AbstractC19173a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18047l f66671a;

    public C18042g(AbstractC18047l abstractC18047l) {
        this.f66671a = abstractC18047l;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final int getImpressionMinPercentageViewed() {
        return 25;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public final void recordImpression(View view) {
        AbstractC18047l abstractC18047l = this.f66671a;
        if (abstractC18047l.f66712l == 0) {
            abstractC18047l.f66712l = System.currentTimeMillis();
        }
    }
}
