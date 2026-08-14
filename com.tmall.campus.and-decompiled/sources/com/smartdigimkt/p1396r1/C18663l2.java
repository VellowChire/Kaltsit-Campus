package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.EndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18663l2 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68633a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f68634b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EndCardView f68635c;

    public C18663l2(EndCardView endCardView, String str, int i) {
        this.f68635c = endCardView;
        this.f68633a = str;
        this.f68634b = i;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68633a)) {
            int i = this.f68634b;
            ViewGroup.LayoutParams layoutParams = this.f68635c.f69219h.getLayoutParams();
            layoutParams.width = (int) (i * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()));
            layoutParams.height = i;
            this.f68635c.f69219h.setLayoutParams(layoutParams);
            this.f68635c.f69219h.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f68635c.f69219h.setImageBitmap(bitmap);
        }
    }
}
