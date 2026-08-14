package com.meishu.sdk.platform.p1179ms.interstitial;

import android.util.Log;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.interstitial.InterfaceC15919b;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAdLoader;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.C16196e0;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.interstitial.C16206b;
import com.meishu.sdk.meishu_ad.interstitial.C16207c;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.interstitial.b */
/* JADX INFO: compiled from: MeishuAdNativeWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16479b extends AbstractC16477g<C16206b, InterstitialAdLoader, InterfaceC15919b> {

    /* JADX INFO: renamed from: b */
    public C16276v f61201b;

    public C16479b(InterstitialAdLoader interstitialAdLoader, C16206b c16206b) {
        super(interstitialAdLoader, c16206b);
        this.f61201b = new C16276v(interstitialAdLoader.getContext());
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        Log.e("MeishuAdNativeWrapper", "loadAd: ");
        if (getLoaderListener() != 0) {
            ((InterfaceC15919b) getLoaderListener()).onAdLoaded(null);
        }
        C16276v c16276v = this.f61201b;
        C16478a c16478a = new C16478a(this, (InterfaceC15919b) getLoaderListener());
        c16276v.getClass();
        C16206b c16206b = (C16206b) this.f61198a;
        try {
            c16276v.f60870d = c16206b.getEventUrl();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (c16206b.getImageUrls() == null || c16206b.getImageUrls().length == 0) {
            LogUtil.m71804i("AdNative", "empty srcUrls");
            c16276v.m72164a(c16478a, "empty srcUrls", ErrorCodeUtil.EMPTY_SRC_URL);
        } else {
            SdkHandler.getInstance().runOnUiThread(new C16196e0(c16276v, c16478a, new C16207c(this, c16478a)));
        }
    }
}
