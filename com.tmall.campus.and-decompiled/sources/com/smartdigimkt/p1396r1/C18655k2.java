package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.EndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.k2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18655k2 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f68621a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EndCardView f68622b;

    public C18655k2(EndCardView endCardView, AbstractC18074c abstractC18074c) {
        this.f68622b = endCardView;
        this.f68621a = abstractC18074c;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68621a.f66774f)) {
            this.f68622b.f69218g.setImageBitmap(bitmap);
            C19202e.m78157a().m78165c(new RunnableC19308c(this.f68622b.getContext(), bitmap, new C18647j2(this)));
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        InterfaceC18597d0 interfaceC18597d0 = this.f68622b.mListener;
    }
}
