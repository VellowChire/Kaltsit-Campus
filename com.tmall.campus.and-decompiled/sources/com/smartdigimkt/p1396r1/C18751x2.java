package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.x2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18751x2 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GuideToClickView f68746a;

    public C18751x2(GuideToClickView guideToClickView) {
        this.f68746a = guideToClickView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f68746a.f69258c;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
