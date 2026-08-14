package com.baidu.mobads.sdk.internal;

import android.content.Context;
import com.baidu.mobads.sdk.api.FullScreenVideoAd;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.ScreenVideoAdListener;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.dh */
/* JADX INFO: loaded from: classes2.dex */
public class C5789dh extends C5791dj {

    /* JADX INFO: renamed from: a */
    private FullScreenVideoAd.FullScreenVideoAdListener f21589a;

    public C5789dh(Context context, String str, boolean z) {
        super(context, str, z, IAdInterListener.AdProdType.PRODUCT_FULLSCREENVIDEO);
    }

    @Override // com.baidu.mobads.sdk.internal.C5791dj
    /* JADX INFO: renamed from: a */
    public void mo18498a(ScreenVideoAdListener screenVideoAdListener) {
        super.mo18498a(screenVideoAdListener);
        if (screenVideoAdListener instanceof FullScreenVideoAd.FullScreenVideoAdListener) {
            this.f21589a = (FullScreenVideoAd.FullScreenVideoAdListener) screenVideoAdListener;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.C5791dj, com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18209g(String str) {
        FullScreenVideoAd.FullScreenVideoAdListener fullScreenVideoAdListener = this.f21589a;
        if (fullScreenVideoAdListener != null) {
            fullScreenVideoAdListener.onAdSkip(Float.parseFloat(str));
        }
    }
}
