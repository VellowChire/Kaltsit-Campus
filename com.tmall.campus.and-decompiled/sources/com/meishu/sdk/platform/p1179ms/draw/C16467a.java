package com.meishu.sdk.platform.p1179ms.draw;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.draw.DrawAd;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.ResultBean;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.draw.a */
/* JADX INFO: compiled from: MeishuDrawAd.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16467a extends DrawAd implements InterfaceC16465c {

    /* JADX INFO: renamed from: a */
    public AdSlot f61169a;

    /* JADX INFO: renamed from: b */
    public View f61170b;

    /* JADX INFO: renamed from: c */
    public ViewGroup f61171c;

    public C16467a(AdSlot adSlot, View view) {
        super(null, "MS");
        this.f61169a = adSlot;
        this.f61170b = view;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: a */
    public AdSlot mo72070a() {
        return this.f61169a;
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    /* JADX INFO: renamed from: b */
    public AdType mo72072b() {
        return null;
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void destroy() {
        View view = this.f61170b;
        if (view == null || !(view instanceof NormalMediaView)) {
            return;
        }
        ((NormalMediaView) view).m72092d();
    }

    @Override // com.meishu.sdk.platform.p1179ms.InterfaceC16465c
    public Context getContext() {
        ViewGroup viewGroup = this.f61171c;
        return viewGroup != null ? viewGroup.getContext() : this.f61170b.getContext();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public ResultBean getData() {
        ResultBean resultBean = new ResultBean();
        AdSlot adSlot = this.f61169a;
        if (adSlot instanceof C16233f) {
            resultBean.setCid(((C16233f) adSlot).getCid());
            resultBean.setCat(((C16233f) this.f61169a).getCat());
            resultBean.setAderId(((C16233f) this.f61169a).getAder_id());
            resultBean.setFromId(((C16233f) this.f61169a).getFromId());
            resultBean.setDrawing(((C16233f) this.f61169a).getDrawing());
            resultBean.setPid(((C16233f) this.f61169a).getPosId());
            resultBean.setReqId(((C16233f) this.f61169a).getReq_id());
            resultBean.setPrice(((C16233f) this.f61169a).getEcpm());
            resultBean.setEcpm(((C16233f) this.f61169a).getEcpm() + "");
            resultBean.setS_code(((C16233f) this.f61169a).getS_code());
            resultBean.setS_ext(((C16233f) this.f61169a).getS_ext());
            resultBean.setSdkName("MS");
            resultBean.setAdInfo(C16062a.m71810a((BaseAdSlot) this.f61169a));
        }
        return resultBean;
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public int getDrawType() {
        return 2;
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public int getInteractionType() {
        return this.f61169a.getInteractionType();
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.p1175ad.IAd
    public boolean isAdValid() {
        try {
            int expire_timestamp = ((C16233f) this.f61169a).getExpire_timestamp();
            return SystemClock.uptimeMillis() - ((C16233f) this.f61169a).getLoadedTime() < (expire_timestamp <= 0 ? 1740000L : (long) (expire_timestamp * 1000));
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void pause() {
        super.pause();
        View view = this.f61170b;
        if (view == null || !(view instanceof NormalMediaView)) {
            return;
        }
        ((NormalMediaView) view).pause();
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void resume() {
        super.resume();
        View view = this.f61170b;
        if (view != null && (view instanceof NormalMediaView) && view.getVisibility() == 0) {
            ((NormalMediaView) this.f61170b).resume();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendLossNotification(Map map) {
        C16063a0.m71816a(getContext(), ((C16233f) this.f61169a).getLossUrl(), (Map<String, Object>) map);
    }

    @Override // com.meishu.sdk.core.p1175ad.AbstractC15902a, com.meishu.sdk.core.s2s.ISBidding
    public void sendWinNotification(Map map) {
        C16063a0.m71826b(getContext(), ((C16233f) this.f61169a).getWinUrl(), map);
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void setVideoMute(boolean z) {
        View view = this.f61170b;
        if (view == null || !(view instanceof NormalMediaView)) {
            return;
        }
        if (z) {
            ((NormalMediaView) view).m72095g();
        } else {
            ((NormalMediaView) view).m72098j();
        }
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void showAd(Activity activity, ViewGroup viewGroup) {
        this.f61171c = viewGroup;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            View adView = getAdView();
            if (adView == null) {
                return;
            }
            if (adView.getParent() != null && (adView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) adView.getParent()).removeView(adView);
            }
            viewGroup.addView(adView);
        }
        View view = this.f61170b;
        if (view != null && (view instanceof NormalMediaView)) {
            ((NormalMediaView) view).start();
        }
        super.showAd(activity, viewGroup);
        C16110p1.m71946a(viewGroup, ((C16233f) this.f61169a).getPosId(), ((C16233f) this.f61169a).getLoadedTime());
    }

    @Override // com.meishu.sdk.core.p1175ad.draw.DrawAd, com.meishu.sdk.core.p1175ad.draw.IDrawAd
    public void showAd(ViewGroup viewGroup) {
        this.f61171c = viewGroup;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            View adView = getAdView();
            if (adView == null) {
                return;
            }
            if (adView.getParent() != null && (adView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) adView.getParent()).removeView(adView);
            }
            viewGroup.addView(adView);
        }
        View view = this.f61170b;
        if (view != null && (view instanceof NormalMediaView)) {
            ((NormalMediaView) view).start();
        }
        AdSlot adSlot = this.f61169a;
        if (adSlot instanceof BaseAdSlot) {
            C16110p1.m71953b(((BaseAdSlot) adSlot).getEventUrl());
        }
        C16110p1.m71946a(viewGroup, ((C16233f) this.f61169a).getPosId(), ((C16233f) this.f61169a).getLoadedTime());
    }
}
