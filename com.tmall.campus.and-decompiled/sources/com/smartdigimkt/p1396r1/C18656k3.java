package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.MediaATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.k3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18656k3 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaATView f68623a;

    public C18656k3(MediaATView mediaATView) {
        this.f68623a = mediaATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(this.f68623a.f69072a.f66773e, str)) {
            this.f68623a.f69287o.setImageBitmap(bitmap);
        }
    }
}
