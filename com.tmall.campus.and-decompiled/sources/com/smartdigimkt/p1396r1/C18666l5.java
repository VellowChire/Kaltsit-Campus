package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18666l5 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18074c f68639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimplePlayerMediaView f68640b;

    public C18666l5(SimplePlayerMediaView simplePlayerMediaView, AbstractC18074c abstractC18074c) {
        this.f68640b = simplePlayerMediaView;
        this.f68639a = abstractC18074c;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68639a.f66774f)) {
            ImageView imageView = this.f68640b.f69440l;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            this.f68640b.f69439k.setImageBitmap(bitmap);
        }
    }
}
