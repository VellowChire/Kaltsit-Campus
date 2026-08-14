package com.smartdigimkt.p1289a2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.a2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C17480n implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RedPacketPage f65015b;

    public C17480n(RedPacketPage redPacketPage, String str) {
        this.f65015b = redPacketPage;
        this.f65014a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f65014a)) {
            RoundImageView roundImageView = this.f65015b.f69627c;
            if (roundImageView != null) {
                roundImageView.setImageBitmap(bitmap);
            }
            RoundImageView roundImageView2 = this.f65015b.f69628d;
            if (roundImageView2 != null) {
                roundImageView2.setImageBitmap(bitmap);
            }
        }
    }
}
