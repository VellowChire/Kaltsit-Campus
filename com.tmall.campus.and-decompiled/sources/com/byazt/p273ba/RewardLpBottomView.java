package com.byazt.p273ba;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.byazt.oqi.SlideUpLoadMoreArrow;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 687, 1264})
public class RewardLpBottomView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public SlideUpLoadMoreArrow f29841a;

    /* JADX INFO: renamed from: t */
    public RewardLandingPageAppInfoView f29842t;

    /* JADX INFO: renamed from: vf */
    public boolean f29843vf;

    public RewardLpBottomView(Context context) {
        super(context);
        this.f29843vf = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m29255vf(C7088k c7088k, String str) {
        if (c7088k == null) {
            return;
        }
        this.f29843vf = m29252vf(c7088k);
        m29250t();
        if (!C7115tn.m28860t(c7088k)) {
            m29248a(c7088k, str);
        }
        setOrientation(1);
        setVisibility(8);
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, -2013265920}));
    }

    /* JADX INFO: renamed from: t */
    private void m29250t() {
        this.f29841a = new SlideUpLoadMoreArrow(getContext(), this.f29843vf ? 12 : 48, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        addView(this.f29841a, layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m29252vf(C7088k c7088k) {
        return c7088k.mo28209g() == 4;
    }

    /* JADX INFO: renamed from: vf */
    public void m29254vf() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = this.f29841a;
        if (slideUpLoadMoreArrow != null) {
            slideUpLoadMoreArrow.m44218vf();
        }
        m29249dt();
    }

    /* JADX INFO: renamed from: a */
    public void m29253a() {
        SlideUpLoadMoreArrow slideUpLoadMoreArrow;
        if (getVisibility() == 0 && (slideUpLoadMoreArrow = this.f29841a) != null) {
            slideUpLoadMoreArrow.m44217a();
            this.f29841a.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29248a(C7088k c7088k, String str) {
        if (this.f29843vf) {
            RewardLandingPageAppInfoView rewardLandingPageAppInfoView = new RewardLandingPageAppInfoView(getContext());
            this.f29842t = rewardLandingPageAppInfoView;
            rewardLandingPageAppInfoView.m29246vf(c7088k, str);
            addView(this.f29842t, new LinearLayout.LayoutParams(-2, -2));
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m29249dt() {
        if (this.f29842t == null) {
            return;
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.ba.RewardLpBottomView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RewardLpBottomView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (RewardLpBottomView.this.f29842t == null) {
                    return;
                }
                int measuredHeight = RewardLpBottomView.this.f29842t.getMeasuredHeight();
                View viewFindViewById = RewardLpBottomView.this.getRootView().findViewById(2114387658);
                if (viewFindViewById == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.leftMargin = 0;
                    layoutParams2.bottomMargin = measuredHeight;
                    viewFindViewById.setLayoutParams(layoutParams2);
                }
            }
        });
    }

    public void setDownLoadClickListener(View.OnClickListener onClickListener) {
        RewardLandingPageAppInfoView rewardLandingPageAppInfoView = this.f29842t;
        if (rewardLandingPageAppInfoView == null || onClickListener == null) {
            return;
        }
        rewardLandingPageAppInfoView.setDownLoadClickListener(onClickListener);
    }
}
