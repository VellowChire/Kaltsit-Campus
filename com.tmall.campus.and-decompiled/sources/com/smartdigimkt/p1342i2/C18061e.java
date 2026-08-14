package com.smartdigimkt.p1342i2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18061e implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f66718a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CountDownSkipIncentiveTaskView f66719b;

    public C18061e(CountDownSkipIncentiveTaskView countDownSkipIncentiveTaskView, String str) {
        this.f66719b = countDownSkipIncentiveTaskView;
        this.f66718a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        RoundImageView roundImageView;
        if (!TextUtils.equals(str, this.f66718a) || (roundImageView = this.f66719b.f69813f) == null) {
            return;
        }
        roundImageView.setImageBitmap(bitmap);
    }
}
