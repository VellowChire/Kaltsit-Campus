package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.SdkBannerATView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.a5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18578a5 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68531a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RecycleImageView f68532b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ RecycleImageView f68533c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ SdkBannerATView f68534d;

    public C18578a5(SdkBannerATView sdkBannerATView, String str, RecycleImageView recycleImageView, RecycleImageView recycleImageView2) {
        this.f68534d = sdkBannerATView;
        this.f68531a = str;
        this.f68532b = recycleImageView;
        this.f68533c = recycleImageView2;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(this.f68531a, str)) {
            this.f68532b.setImageBitmap(bitmap);
            C19202e.m78157a().m78165c(new RunnableC19308c(this.f68534d.getContext(), bitmap, new C18767z4(this)));
        }
    }
}
