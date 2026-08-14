package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.FullScreenHeaderPanelView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.u2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18730u2 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68723a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullScreenHeaderPanelView f68724b;

    public C18730u2(FullScreenHeaderPanelView fullScreenHeaderPanelView, String str) {
        this.f68724b = fullScreenHeaderPanelView;
        this.f68723a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68723a)) {
            this.f68724b.f69237e.setImageBitmap(bitmap);
        }
    }
}
