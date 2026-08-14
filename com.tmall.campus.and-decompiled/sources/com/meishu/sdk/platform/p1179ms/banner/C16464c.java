package com.meishu.sdk.platform.p1179ms.banner;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.banner.IBannerAd;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.meishu_ad.banner.C16188a;
import com.meishu.sdk.platform.p1179ms.C16461b;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.banner.c */
/* JADX INFO: compiled from: MsBannerAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16464c extends C16461b implements IBannerAd {

    /* JADX INFO: renamed from: b */
    public C16188a f61166b;

    /* JADX INFO: renamed from: c */
    public Activity f61167c;

    /* JADX INFO: renamed from: d */
    public ViewGroup f61168d;

    public C16464c(C16188a c16188a) {
        super(c16188a);
        this.f61166b = c16188a;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: b */
    public AdType mo72072b() {
        return AdType.BANNER;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public Context getContext() {
        Activity activity = this.f61167c;
        if (activity != null) {
            return activity;
        }
        ViewGroup viewGroup = this.f61168d;
        return viewGroup != null ? viewGroup.getContext() : this.adView.getContext();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        resultBean.setCid(this.f61166b.getCid());
        resultBean.setCat(this.f61166b.getCat());
        resultBean.setAderId(this.f61166b.getAder_id());
        resultBean.setFromId(this.f61166b.getFromId());
        resultBean.setDrawing(this.f61166b.getDrawing());
        resultBean.setPid(this.f61166b.getPosId());
        resultBean.setReqId(this.f61166b.getReq_id());
        resultBean.setPrice(this.f61166b.getEcpm());
        resultBean.setEcpm(String.valueOf(this.f61166b.getEcpm()));
        resultBean.setS_code(this.f61166b.getS_code());
        resultBean.setS_ext(this.f61166b.getS_ext());
        resultBean.setSdkName("MS");
        resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f61166b));
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        try {
            int expire_timestamp = this.f61166b.getExpire_timestamp();
            return SystemClock.uptimeMillis() - this.f61166b.getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(getContext(), this.f61166b.getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(getContext(), this.f61166b.getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void setCloseButtonVisible(boolean z) {
        this.adView.findViewById(C15841R.id.ms_banner_close_button).setVisibility(z ? 0 : 4);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public void setInteractionListener(InteractionListener interactionListener) {
        super.setInteractionListener(interactionListener);
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void setWidthAndHeight(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        ImageView imageView = (ImageView) this.adView.findViewById(C15841R.id.ms_banner_image);
        imageView.getLayoutParams().width = i;
        imageView.getLayoutParams().height = i2;
        imageView.getParent().requestLayout();
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(ViewGroup viewGroup) {
        View view = this.adView;
        if (view == null) {
            return;
        }
        this.f61168d = viewGroup;
        if (viewGroup == null || view.getParent() != null) {
            return;
        }
        viewGroup.addView(this.adView);
        C16110p1.m71946a(viewGroup, this.f61166b.getPosId(), this.f61166b.getLoadedTime());
        C16110p1.m71953b(this.f61166b.getEventUrl());
    }

    @Override // com.meishu.sdk.core.p1175ad.banner.IBannerAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        View view = this.adView;
        if (view == null) {
            return;
        }
        this.f61167c = activity;
        this.f61168d = viewGroup;
        if (viewGroup == null || view.getParent() != null) {
            return;
        }
        viewGroup.addView(this.adView);
        C16110p1.m71946a(viewGroup, this.f61166b.getPosId(), this.f61166b.getLoadedTime());
        C16110p1.m71953b(this.f61166b.getEventUrl());
    }
}
