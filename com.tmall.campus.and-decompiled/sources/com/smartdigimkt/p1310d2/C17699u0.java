package com.smartdigimkt.p1310d2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PuzzleV2G2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.u0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17699u0 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PuzzleV2G2CV2View f65553a;

    public C17699u0(PuzzleV2G2CV2View puzzleV2G2CV2View) {
        this.f65553a = puzzleV2G2CV2View;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f65553a.f69736j;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
