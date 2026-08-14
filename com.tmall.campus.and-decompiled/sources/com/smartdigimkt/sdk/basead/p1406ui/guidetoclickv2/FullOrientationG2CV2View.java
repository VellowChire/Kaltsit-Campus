package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1310d2.C17678k;
import com.smartdigimkt.p1310d2.C17680l;
import com.smartdigimkt.p1310d2.C17682m;
import com.smartdigimkt.p1310d2.InterfaceC17669g0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class FullOrientationG2CV2View extends BaseG2CV2View {
    public static final int DEFAULT_SIZE = 120;

    /* JADX INFO: renamed from: h */
    public ValueAnimator f69680h;

    /* JADX INFO: renamed from: i */
    public int f69681i;

    /* JADX INFO: renamed from: j */
    public ViewGroup f69682j;

    /* JADX INFO: renamed from: k */
    public ImageView f69683k;

    /* JADX INFO: renamed from: l */
    public float f69684l;

    /* JADX INFO: renamed from: m */
    public float f69685m;

    /* JADX INFO: renamed from: n */
    public float f69686n;

    /* JADX INFO: renamed from: o */
    public float f69687o;

    /* JADX INFO: renamed from: p */
    public int f69688p;

    /* JADX INFO: renamed from: q */
    public InterfaceC17669g0 f69689q;

    /* JADX INFO: renamed from: r */
    public RelativeLayout.LayoutParams f69690r;

    /* JADX INFO: renamed from: s */
    public final int f69691s;

    public FullOrientationG2CV2View(Context context) {
        super(context);
        this.f69681i = 0;
        this.f69691s = AbstractC19247k.m78321a(getContext(), 120.0f);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_full_orientation", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69688p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewGroup viewGroup = (ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_fullori_container", "id"));
        this.f69682j = viewGroup;
        RelativeLayout.LayoutParams layoutParams = this.f69690r;
        if (layoutParams != null) {
            viewGroup.setLayoutParams(layoutParams);
        }
        this.f69683k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_fullori_finger", "id"));
        if (this.f69680h == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, AbstractC19247k.m78321a(getContext(), 12.0f), 0.0f);
            this.f69680h = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.f69680h.setRepeatCount(-1);
            this.f69680h.addUpdateListener(new C17678k(this));
            this.f69680h.addListener(new C17680l(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC17669g0 interfaceC17669g0;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        while (true) {
            if (parent.getParent() == null) {
                interfaceC17669g0 = null;
                break;
            } else {
                if (parent instanceof InterfaceC17669g0) {
                    interfaceC17669g0 = (InterfaceC17669g0) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.f69689q = interfaceC17669g0;
        if (interfaceC17669g0 != null) {
            interfaceC17669g0.setCallback(new C17682m(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC17669g0 interfaceC17669g0 = this.f69689q;
        if (interfaceC17669g0 != null) {
            interfaceC17669g0.setCallback(null);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void pauseAnim() {
        ValueAnimator valueAnimator = this.f69680h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ValueAnimator valueAnimator = this.f69680h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void resumeAnim() {
        ValueAnimator valueAnimator = this.f69680h;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public void setViewMode(int i) {
        int i2 = this.f69691s;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        this.f69690r = layoutParams;
        if (i == 502 || i == 504 || i == 505) {
            layoutParams.addRule(13);
            return;
        }
        layoutParams.addRule(12);
        this.f69690r.addRule(14);
        this.f69690r.addRule(14);
        this.f69690r.setMargins(0, 0, 0, AbstractC19247k.m78321a(getContext(), 140.0f));
    }

    public void updateSize(int i) {
        int i2 = (int) (i * 0.72f);
        RelativeLayout.LayoutParams layoutParams = this.f69690r;
        layoutParams.width = -2;
        layoutParams.height = i2;
        this.f69682j.setBackgroundColor(0);
        View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_fullori_bg", "id"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams2.width = i2;
        layoutParams2.height = i2;
        layoutParams2.topMargin = 0;
        layoutParams2.addRule(15);
        viewFindViewById.setLayoutParams(layoutParams2);
        this.f69683k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_fullori_finger", "id"));
        float f = i2;
        float f2 = f * 0.5f;
        int i3 = (int) f2;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams3.topMargin = 0;
        layoutParams3.leftMargin = (int) ((f - f2) * 0.5f);
        layoutParams3.addRule(15);
        this.f69683k.setLayoutParams(layoutParams3);
        TextView textView = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_fullori_text", "id"));
        textView.setTextSize(2, 10.0f);
        textView.setText(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_fuu_ori_hint_small", "string"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.width = -2;
        layoutParams4.topMargin = 0;
        layoutParams4.leftMargin = AbstractC19247k.m78321a(getContext(), 10.0f);
        layoutParams4.addRule(15);
        layoutParams4.addRule(1, viewFindViewById.getId());
        textView.setLayoutParams(layoutParams4);
        this.f69682j.setLayoutParams(this.f69690r);
    }
}
