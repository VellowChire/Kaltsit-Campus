package com.smartdigimkt.p1289a2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.a2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17470d implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RedPacketPage f65003a;

    public C17470d(RedPacketPage redPacketPage) {
        this.f65003a = redPacketPage;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f65003a.f69635k;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
