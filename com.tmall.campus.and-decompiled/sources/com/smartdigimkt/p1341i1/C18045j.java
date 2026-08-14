package com.smartdigimkt.p1341i1;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.sdk.basead.p1406ui.OwnNativeATView;

/* JADX INFO: renamed from: com.smartdigimkt.i1.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18045j extends AbstractC17949c {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC18047l f66674h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18045j(AbstractC18047l abstractC18047l, OwnNativeATView ownNativeATView, AbstractC18079h abstractC18079h, C18016a c18016a, int i, C18044i c18044i) {
        super(ownNativeATView, abstractC18079h, c18016a, i, c18044i);
        this.f66674h = abstractC18047l;
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17949c
    /* JADX INFO: renamed from: a */
    public final ViewGroup.LayoutParams mo76930a() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.f66674h.f66683q != null) {
            layoutParams.gravity = 81;
            layoutParams.setMargins(0, 0, 0, 0);
        }
        return layoutParams;
    }
}
