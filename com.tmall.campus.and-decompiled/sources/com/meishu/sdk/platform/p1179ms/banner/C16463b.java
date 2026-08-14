package com.meishu.sdk.platform.p1179ms.banner;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.banner.BannerAdLoader;
import com.meishu.sdk.core.p1175ad.banner.InterfaceC15905b;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.meishu_ad.C16184a;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.banner.C16188a;
import com.meishu.sdk.meishu_ad.banner.MeishuBannerRootView;
import com.meishu.sdk.platform.p1179ms.AbstractC16477g;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.banner.b */
/* JADX INFO: compiled from: MeishuViewWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16463b extends AbstractC16477g<C16188a, BannerAdLoader, InterfaceC15905b> {

    /* JADX INFO: renamed from: b */
    public C16276v f61165b;

    public C16463b(BannerAdLoader bannerAdLoader, C16188a c16188a) {
        super(bannerAdLoader, c16188a);
        this.f61165b = new C16276v(bannerAdLoader.getContext());
    }

    @Override // com.meishu.sdk.core.loader.IAdLoader
    public void loadAd() {
        ((InterfaceC15905b) getLoaderListener()).onAdLoaded(new C16464c((C16188a) this.f61198a));
        C16276v c16276v = this.f61165b;
        C16188a c16188a = (C16188a) this.f61198a;
        C16462a c16462a = new C16462a(this, (InterfaceC15905b) getLoaderListener());
        c16276v.getClass();
        try {
            c16276v.f60870d = c16188a.getEventUrl();
        } catch (Exception e) {
            e.printStackTrace();
        }
        MeishuBannerRootView meishuBannerRootView = (MeishuBannerRootView) LayoutInflater.from(c16276v.f60867a).inflate(C15841R.layout.ms_banner_ad_layout, (ViewGroup) null);
        meishuBannerRootView.setAdListener(c16462a);
        C15950i c15950i = new C15950i(meishuBannerRootView);
        GifImageView gifImageView = (GifImageView) meishuBannerRootView.findViewById(C15841R.id.ms_banner_image);
        if (c16188a.getImageUrls() == null || c16188a.getImageUrls().length == 0) {
            LogUtil.m71804i("AdNative", "empty srcUrls");
            c16276v.m72164a(c16462a, "empty srcUrls", ErrorCodeUtil.EMPTY_SRC_URL);
            return;
        }
        if (c16188a.getAdPatternType() == 2) {
            StringBuilder sbM71655a = C15897a.m71655a("unsupported type: ");
            sbM71655a.append(c16188a.getAdPatternType());
            LogUtil.m71804i("AdNative", sbM71655a.toString());
            c16276v.m72164a(c16462a, "unsupported type", ErrorCodeUtil.UNSUPPORTED_TYPE);
            return;
        }
        if (!AdSdk.adConfig().showLogo()) {
            c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71672d(8);
        } else if (!TextUtils.isEmpty(c16188a.getFromLogo())) {
            c15950i.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(c16188a.getFromLogo(), false);
        }
        new DownloadView().handleDownloadView(meishuBannerRootView, c16188a);
        c16276v.f60880n = System.currentTimeMillis();
        C15953a.m71680a(c16188a.getImageUrls()[0], new C16184a(c16276v, c16462a, c16188a, meishuBannerRootView, gifImageView, c15950i), true);
    }
}
