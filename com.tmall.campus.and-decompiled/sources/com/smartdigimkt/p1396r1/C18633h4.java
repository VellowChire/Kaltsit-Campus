package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.PanelView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.h4 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18633h4 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68595a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PanelView f68596b;

    public C18633h4(PanelView panelView, String str) {
        this.f68596b = panelView;
        this.f68595a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68595a)) {
            this.f68596b.f69327b.setImageBitmap(bitmap);
        }
    }
}
