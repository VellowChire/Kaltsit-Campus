package com.smartdigimkt.p1314e;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.e.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17735g implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RoundImageView f65630b;

    public C17735g(String str, RoundImageView roundImageView) {
        this.f65629a = str;
        this.f65630b = roundImageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f65629a)) {
            this.f65630b.setImageBitmap(bitmap);
        }
    }
}
