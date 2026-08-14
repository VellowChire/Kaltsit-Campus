package com.smartdigimkt.p1396r1;

import android.view.ViewGroup;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C18706r extends AbstractC17949c {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ BaseATView f68689h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18706r(BaseATView baseATView, ViewGroup viewGroup, AbstractC18074c abstractC18074c, C18016a c18016a, int i, InterfaceC17953e interfaceC17953e) {
        super(viewGroup, abstractC18074c, c18016a, i, interfaceC17953e);
        this.f68689h = baseATView;
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17949c
    /* JADX INFO: renamed from: a */
    public final ViewGroup.LayoutParams mo76930a() {
        return this.f68689h.getSpecialNoteViewLayoutParams();
    }
}
