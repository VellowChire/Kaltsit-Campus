package com.smartdigimkt.p1289a2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.a2.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C17485s implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65020a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SecondEndCardView f65021b;

    public C17485s(SecondEndCardView secondEndCardView, String str) {
        this.f65021b = secondEndCardView;
        this.f65020a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        RoundImageView roundImageView;
        if (!TextUtils.equals(str, this.f65020a) || (roundImageView = this.f65021b.f69646b) == null) {
            return;
        }
        roundImageView.setImageBitmap(bitmap);
    }
}
