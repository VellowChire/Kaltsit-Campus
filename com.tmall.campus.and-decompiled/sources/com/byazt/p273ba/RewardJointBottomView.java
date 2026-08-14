package com.byazt.p273ba;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.lrx.SSWebView;
import com.byazt.oqi.SlideUpLoadMoreArrow;
import com.byazt.p271az.C7088k;
import com.byazt.p563oi.C9300dt;
import com.byazt.p563oi.InterfaceC9303t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11147xj;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 687, 975})
public class RewardJointBottomView extends FrameLayout implements InterfaceC9303t {

    /* JADX INFO: renamed from: a */
    public int[] f29813a;

    /* JADX INFO: renamed from: dt */
    public SSWebView f29814dt;

    /* JADX INFO: renamed from: fo */
    public final SlideUpLoadMoreArrow f29815fo;

    /* JADX INFO: renamed from: g */
    public boolean f29816g;

    /* JADX INFO: renamed from: i */
    public C9300dt f29817i;

    /* JADX INFO: renamed from: mj */
    public View.OnClickListener f29818mj;

    /* JADX INFO: renamed from: t */
    public int[] f29819t;

    /* JADX INFO: renamed from: vf */
    public float f29820vf;

    /* JADX INFO: renamed from: w */
    public int f29821w;

    /* JADX INFO: renamed from: y */
    public boolean f29822y;

    public RewardJointBottomView(Context context, C7088k c7088k) {
        super(context);
        this.f29813a = new int[2];
        this.f29819t = new int[2];
        this.f29821w = 0;
        this.f29822y = false;
        this.f29816g = false;
        SSWebView sSWebView = new SSWebView(context);
        this.f29814dt = sSWebView;
        sSWebView.setMaterialMeta(C11147xj.m54690vf(c7088k));
        this.f29814dt.setWebViewClient(null);
        addView(this.f29814dt, new ViewGroup.LayoutParams(-1, -1));
        this.f29814dt.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.byazt.ba.RewardJointBottomView.1
            @Override // android.view.View.OnScrollChangeListener
            public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                if (Math.abs((RewardJointBottomView.this.f29814dt.getWebView().getHeight() + RewardJointBottomView.this.f29814dt.getWebView().getScrollY()) - (RewardJointBottomView.this.f29814dt.getWebView().getContentHeight() * RewardJointBottomView.this.f29814dt.getWebView().getScale())) < 10.0f) {
                    if (RewardJointBottomView.this.f29822y) {
                        return;
                    }
                    RewardJointBottomView.this.f29822y = true;
                    return;
                }
                RewardJointBottomView.this.f29822y = false;
            }
        });
        getScrollingChildHelper().m43940vf(true);
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = new SlideUpLoadMoreArrow(getContext(), 36, true);
        this.f29815fo = slideUpLoadMoreArrow;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        addView(slideUpLoadMoreArrow, layoutParams);
        slideUpLoadMoreArrow.m44218vf();
    }

    public void setClickListener(View.OnClickListener onClickListener) {
        this.f29818mj = onClickListener;
    }

    /* JADX INFO: renamed from: vf */
    public void m29235vf(String str) {
        this.f29814dt.loadUrl(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f29821w = 0;
            this.f29820vf = motionEvent.getY();
            m29236vf(2, 0);
            this.f29816g = this.f29822y;
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY() - this.f29820vf;
                if (y < 0.0f) {
                    m29234vf();
                    if (m29237vf(0, (int) y, this.f29813a, this.f29819t, 0)) {
                        y -= this.f29813a[1];
                    }
                    this.f29821w += m29233vf((int) ((Math.floor((double) Math.abs(y)) != 0.0d ? y : 0.0f) - this.f29821w));
                } else {
                    int i = (int) (y - this.f29821w);
                    int iM29233vf = m29233vf(i);
                    this.f29821w += iM29233vf;
                    m29237vf(0, i - iM29233vf, this.f29813a, this.f29819t, 0);
                }
            }
        } else if (this.f29816g && this.f29820vf - motionEvent.getY() > 100.0f && (onClickListener = this.f29818mj) != null) {
            onClickListener.onClick(this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return super.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return super.dispatchNestedPreFling(f, f2);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29236vf(int i, int i2) {
        return getScrollingChildHelper().m43937a(0);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29237vf(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m43949vf(i, i2, iArr, iArr2, i3);
    }

    private C9300dt getScrollingChildHelper() {
        if (this.f29817i == null) {
            this.f29817i = new C9300dt(this);
        }
        return this.f29817i;
    }

    /* JADX INFO: renamed from: vf */
    public int m29233vf(int i) {
        if (i < 0) {
            return (int) (-Math.abs(Math.min(this.f29814dt.getWebView().getContentHeight() - (this.f29814dt.getWebView().getHeight() + this.f29814dt.getWebView().getScrollY()), -i)));
        }
        if (i > 0) {
            return Math.min(this.f29814dt.getWebView().getScrollY(), i);
        }
        return 0;
    }

    public SSWebView getWebView() {
        return this.f29814dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m29234vf() {
        SlideUpLoadMoreArrow slideUpLoadMoreArrow = this.f29815fo;
        if (slideUpLoadMoreArrow != null) {
            slideUpLoadMoreArrow.setVisibility(8);
            this.f29815fo.m44217a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29232a() {
        m29234vf();
    }
}
