package com.smartdigimkt.p1371n1;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1361l3.C18190a;

/* JADX INFO: renamed from: com.smartdigimkt.n1.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18313l extends AbstractC17949c {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C18314m f67901h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18313l(C18314m c18314m, ViewGroup viewGroup, C18190a c18190a, C18016a c18016a, C18312k c18312k) {
        super(viewGroup, c18190a, c18016a, 5, c18312k);
        this.f67901h = c18314m;
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17949c
    /* JADX INFO: renamed from: a */
    public final ViewGroup.LayoutParams mo76930a() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.f67901h.f67905j != null) {
            layoutParams.gravity = 81;
            layoutParams.setMargins(0, 0, 0, 0);
        }
        return layoutParams;
    }
}
