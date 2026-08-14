package com.smartdigimkt.p1310d2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.PicVerifyG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.q0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17691q0 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65544a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PicVerifyG2CV2View f65545b;

    public C17691q0(PicVerifyG2CV2View picVerifyG2CV2View, int i) {
        this.f65545b = picVerifyG2CV2View;
        this.f65544a = i;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f65545b.f69728j)) {
            DisplayMetrics displayMetrics = this.f65545b.getContext().getResources().getDisplayMetrics();
            int[] iArrM78053a = AbstractC19107d.m78053a(displayMetrics.widthPixels, displayMetrics.heightPixels, bitmap.getWidth() / bitmap.getHeight());
            int i = this.f65544a * 2;
            if (bitmap.getWidth() < i || bitmap.getHeight() < i) {
                InterfaceC17653b interfaceC17653b = this.f65545b.f69654b;
                if (interfaceC17653b != null) {
                    ((C17684n) interfaceC17653b).f65527a.m76619c();
                    return;
                }
                return;
            }
            int iM78321a = AbstractC19247k.m78321a(this.f65545b.getContext(), 180.0f);
            if (iArrM78053a[0] < iM78321a || iArrM78053a[1] < iM78321a) {
                InterfaceC17653b interfaceC17653b2 = this.f65545b.f69654b;
                if (interfaceC17653b2 != null) {
                    ((C17684n) interfaceC17653b2).f65527a.m76619c();
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.f65545b.f69726h.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iArrM78053a[0];
                layoutParams.height = iArrM78053a[1];
                this.f65545b.f69726h.setLayoutParams(layoutParams);
            }
            this.f65545b.f69726h.setImageBitmap(bitmap);
            this.f65545b.post(new RunnableC17689p0(this));
        }
    }
}
