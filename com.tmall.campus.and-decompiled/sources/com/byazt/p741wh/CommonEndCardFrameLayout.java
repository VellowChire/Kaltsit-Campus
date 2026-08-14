package com.byazt.p741wh;

import android.annotation.SuppressLint;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.byazt.ivl.C8460w;
import com.byazt.lrx.SSWebView;
import com.byazt.oqi.PlayableEndcardFrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p273ba.RewardLpBottomView;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11147xj;
import com.byazt.sto.C10008a;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
@InterfaceC10114vf(m49241vf = {0, 1, 1199, 1654})
public class CommonEndCardFrameLayout extends AbstractEndCardFrameLayout {

    /* JADX INFO: renamed from: dt */
    public SSWebView f47502dt;

    /* JADX INFO: renamed from: i */
    public FrameLayout f47503i;

    /* JADX INFO: renamed from: mj */
    public PlayableEndcardFrameLayout f47504mj;

    /* JADX INFO: renamed from: t */
    public SSWebView f47505t;

    /* JADX INFO: renamed from: w */
    public RewardLpBottomView f47506w;

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public void setClickListener(C10008a c10008a) {
    }

    public CommonEndCardFrameLayout(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
    }

    /* JADX INFO: renamed from: t */
    private void m50981t() {
        SSWebView sSWebView = new SSWebView(this.f47501vf);
        sSWebView.setMaterialMeta(C11147xj.m54690vf(this.f47500a));
        sSWebView.setId(2114387697);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        this.f47505t = sSWebView;
        addView(sSWebView, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: dt */
    private void m50980dt() {
        SSWebView sSWebView = new SSWebView(this.f47501vf);
        sSWebView.setMaterialMeta(C11147xj.m54690vf(this.f47500a));
        sSWebView.setId(2114387859);
        sSWebView.setLayerType(2, null);
        sSWebView.setVisibility(4);
        this.f47502dt = sSWebView;
        this.f47504mj.addView(sSWebView, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    /* JADX INFO: renamed from: vf */
    public void mo50979vf() {
        setId(2114387542);
        if (!TextUtils.isEmpty(C7104ox.m28713g(this.f47500a)) || !C9390c.m44357a().m52368ri()) {
            m50981t();
        }
        LinearLayout linearLayout = new LinearLayout(this.f47501vf);
        linearLayout.setId(2114387541);
        linearLayout.setOrientation(1);
        PlayableEndcardFrameLayout playableEndcardFrameLayout = new PlayableEndcardFrameLayout(this.f47501vf);
        this.f47504mj = playableEndcardFrameLayout;
        playableEndcardFrameLayout.setId(2114387675);
        if (C11134ot.m54447a(this.f47500a)) {
            m50980dt();
        }
        FrameLayout frameLayout = new FrameLayout(this.f47501vf);
        frameLayout.setId(2114387919);
        frameLayout.setVisibility(8);
        this.f47504mj.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        View viewM38684a = C8460w.m38684a(this.f47501vf);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-2236963, -1});
        gradientDrawable.setShape(0);
        viewM38684a.setBackground(gradientDrawable);
        this.f47504mj.addView(viewM38684a, new FrameLayout.LayoutParams(-1, -1));
        RewardLpBottomView rewardLpBottomView = new RewardLpBottomView(this.f47501vf);
        rewardLpBottomView.setId(2114387824);
        rewardLpBottomView.setVisibility(8);
        this.f47506w = rewardLpBottomView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f47504mj.addView(rewardLpBottomView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        linearLayout.addView(this.f47504mj, layoutParams2);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(this.f47501vf);
        frameLayout2.setId(2114387798);
        frameLayout2.setBackgroundColor(0);
        frameLayout2.setVisibility(8);
        addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        this.f47503i = frameLayout2;
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public SSWebView getEndCardWebView() {
        if (this.f47505t == null) {
            m50981t();
        }
        return this.f47505t;
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public SSWebView getPlayableWebView() {
        if (this.f47502dt == null) {
            m50980dt();
        }
        return this.f47502dt;
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    public FrameLayout getVideoArea() {
        return this.f47503i;
    }

    @Override // com.byazt.p741wh.AbstractEndCardFrameLayout
    /* JADX INFO: renamed from: a */
    public void mo50978a() {
        super.mo50978a();
        RewardLpBottomView rewardLpBottomView = this.f47506w;
        if (rewardLpBottomView != null) {
            rewardLpBottomView.m29253a();
        }
    }
}
