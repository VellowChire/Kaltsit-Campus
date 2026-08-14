package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.inner.p136ui.BaseMediaATView;
import com.anythink.core.common.inner.p136ui.MediaATView;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4840d;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartyNativeTemplateView extends MediaATView implements InterfaceC4840d {

    /* JADX INFO: renamed from: r */
    ATNativeAdInfo.AdPrepareInfo f14514r;

    /* JADX INFO: renamed from: s */
    private BaseAd f14515s;

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4840d
    public void destroyNativeAd() {
    }

    public ThirdPartyNativeTemplateView(Context context, AbstractC4681w abstractC4681w, C4682x c4682x, boolean z, BaseMediaATView.InterfaceC4737a interfaceC4737a, BaseAd baseAd) {
        super(context, abstractC4681w, c4682x, z, interfaceC4737a);
        this.f14515s = baseAd;
    }

    @Override // com.anythink.core.common.inner.p136ui.MediaATView, com.anythink.core.common.inner.p136ui.BaseMediaATView
    public void init(int i, int i2, int i3) {
        super.init(i, i2, i3);
        ATNativeAdInfo.AdPrepareInfo adPrepareInfo = new ATNativeAdInfo.AdPrepareInfo();
        this.f14514r = adPrepareInfo;
        adPrepareInfo.setTitleView(((MediaATView) this).f14268j);
        this.f14514r.setDescView(this.f14273o);
        this.f14514r.setIconView(this.f14272n);
        this.f14514r.setMainImageView(this.f14271m);
        this.f14514r.setCtaView(((MediaATView) this).f14269k);
        this.f14514r.setParentView(this);
        this.f14514r.setCloseView(this.f14107g);
        this.f14514r.setAdLogoView(this.f14274p);
        this.f14514r.getClickViewList().clear();
        ArrayList arrayList = new ArrayList();
        arrayList.add(((MediaATView) this).f14269k);
        if (this.f14103c.f13661t.m10793q() == 0) {
            arrayList.add(((MediaATView) this).f14268j);
            arrayList.add(this.f14273o);
            arrayList.add(this.f14272n);
            arrayList.add(this.f14271m);
            arrayList.add(this);
        }
        this.f14514r.setClickViewList(arrayList);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C5202p.m14640a(getContext(), 32.0f), C5202p.m14640a(getContext(), 12.0f));
        layoutParams.gravity = 85;
        this.f14514r.setChoiceViewLayoutParams(layoutParams);
        View adIconView = this.f14515s.getAdIconView();
        RoundImageView roundImageView = this.f14272n;
        if (roundImageView != null && adIconView != null) {
            if (roundImageView.getParent() != null && (this.f14272n.getParent() instanceof ViewGroup)) {
                C5180ak.m14359a(adIconView);
                this.f14272n.setVisibility(0);
                ((ViewGroup) this.f14272n.getParent()).addView(adIconView, this.f14272n.getLayoutParams());
            }
            if (this.f14103c.f13661t.m10793q() != 0) {
                C4807c.m11372a(adIconView);
            }
        }
        View adLogoView = this.f14515s.getAdLogoView();
        ImageView imageView = this.f14274p;
        if (imageView != null && adLogoView != null && imageView.getParent() != null && (this.f14274p.getParent() instanceof ViewGroup)) {
            C5180ak.m14359a(adLogoView);
            this.f14274p.setVisibility(4);
            ((ViewGroup) this.f14274p.getParent()).addView(adLogoView, this.f14274p.getLayoutParams());
        }
        if (this.f14109i != null) {
            C4471b c4471b = new C4471b();
            this.f14109i.m11220a(this.f14515s, c4471b, true);
            this.f14514r.setDomainView(c4471b.m7467h());
            this.f14514r.setWarningView(c4471b.m7469i());
            this.f14514r.setAdFromView(c4471b.m7463f());
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.MediaATView
    /* JADX INFO: renamed from: a */
    public final void mo11154a(int i, int i2) {
        ViewGroup viewGroup = (ViewGroup) findViewById(C5202p.m14641a(getContext(), "myoffer_media_ad_main_image_container", "id"));
        View adMediaView = this.f14515s.getAdMediaView(viewGroup);
        if (viewGroup != null && adMediaView != null) {
            if (this.f14103c.f13661t.m10793q() != 0) {
                C4807c.m11372a(adMediaView);
            }
            C5180ak.m14359a(adMediaView);
            viewGroup.addView(adMediaView, new ViewGroup.LayoutParams(-1, -1));
        } else {
            super.mo11154a(i, i2);
        }
        this.f14515s.setVideoMute(true);
        View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_ad_lable", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.MediaATView
    /* JADX INFO: renamed from: a */
    public final boolean mo11155a() {
        return this.f14515s.getAdIconView() == null && super.mo11155a();
    }

    public ATNativeAdInfo.AdPrepareInfo getAdPrepareInfo() {
        return this.f14514r;
    }
}
