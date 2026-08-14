package com.smartdigimkt.p1342i2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.QAIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18067k implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ QAIncentiveTaskView f66725a;

    public C18067k(QAIncentiveTaskView qAIncentiveTaskView) {
        this.f66725a = qAIncentiveTaskView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f66725a.f69824i;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
