package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.smartdigimkt.p1448z4.InterfaceC19309d;
import com.smartdigimkt.sdk.basead.p1406ui.EndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.j2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18647j2 implements InterfaceC19309d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18655k2 f68611a;

    public C18647j2(C18655k2 c18655k2) {
        this.f68611a = c18655k2;
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77550a(Bitmap bitmap) {
        EndCardView endCardView = this.f68611a.f68622b;
        endCardView.f69221j = bitmap;
        endCardView.setBackgroundDrawable(new BitmapDrawable(this.f68611a.f68622b.f69221j));
        InterfaceC18597d0 interfaceC18597d0 = this.f68611a.f68622b.mListener;
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77549a() {
        InterfaceC18597d0 interfaceC18597d0 = this.f68611a.f68622b.mListener;
    }
}
