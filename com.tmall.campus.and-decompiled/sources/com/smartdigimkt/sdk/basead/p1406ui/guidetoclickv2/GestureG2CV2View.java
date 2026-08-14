package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1310d2.C17704x;
import com.smartdigimkt.p1310d2.InterfaceC17669g0;
import com.smartdigimkt.p1310d2.RunnableC17702w;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class GestureG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public ImageView f69699h;

    /* JADX INFO: renamed from: i */
    public ImageView f69700i;

    /* JADX INFO: renamed from: j */
    public TextView f69701j;

    /* JADX INFO: renamed from: k */
    public TranslateAnimation f69702k;

    /* JADX INFO: renamed from: l */
    public int f69703l;

    /* JADX INFO: renamed from: m */
    public boolean f69704m;

    /* JADX INFO: renamed from: n */
    public RelativeLayout f69705n;

    /* JADX INFO: renamed from: o */
    public float f69706o;

    /* JADX INFO: renamed from: p */
    public float f69707p;

    /* JADX INFO: renamed from: q */
    public int f69708q;

    /* JADX INFO: renamed from: r */
    public InterfaceC17669g0 f69709r;

    public GestureG2CV2View(Context context) {
        super(context);
        this.f69704m = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_gesture", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69708q = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f69699h = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_slide_finger", "id"));
        this.f69700i = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_white_line", "id"));
        this.f69701j = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_slide_hint", "id"));
        this.f69705n = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_container", "id"));
        this.f69703l = AbstractC19247k.m78321a(getContext(), 36.0f);
        if (i == 1 || i == 3) {
            this.f69705n.setBackgroundResource(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_gesture_bg", "drawable"));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC19247k.m78321a(getContext(), 270.0f), AbstractC19247k.m78321a(getContext(), 100.0f));
            layoutParams.addRule(13);
            this.f69705n.setLayoutParams(layoutParams);
            this.f69700i.setVisibility(0);
        } else if (i == 2) {
            this.f69705n.setBackgroundColor(Color.parseColor("#80000000"));
            this.f69700i.setVisibility(0);
            if (this.f69704m) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69700i.getLayoutParams();
                layoutParams2.width = AbstractC19247k.m78321a(getContext(), 240.0f);
                this.f69700i.setLayoutParams(layoutParams2);
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = this.f69699h.getLayoutParams();
            layoutParams3.height = AbstractC19247k.m78321a(getContext(), 24.0f);
            layoutParams3.width = AbstractC19247k.m78321a(getContext(), 24.0f);
            this.f69703l = AbstractC19247k.m78321a(getContext(), 24.0f);
            this.f69699h.setLayoutParams(layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f69700i.getLayoutParams();
            layoutParams4.width = AbstractC19247k.m78321a(getContext(), 150.0f);
            layoutParams4.height = AbstractC19247k.m78321a(getContext(), 4.0f);
            layoutParams4.setMargins(layoutParams4.leftMargin, layoutParams4.topMargin, layoutParams4.rightMargin, AbstractC19247k.m78321a(getContext(), 8.0f));
            this.f69700i.setLayoutParams(layoutParams4);
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.f69701j.getLayoutParams();
            layoutParams5.setMargins(AbstractC19247k.m78321a(getContext(), 8.0f), layoutParams5.topMargin, layoutParams5.rightMargin, layoutParams5.bottomMargin);
            this.f69701j.setTextSize(1, 10.0f);
            setBackgroundColor(Color.parseColor("#80000000"));
            post(new RunnableC17702w(this));
        }
        if (this.f69702k == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.f69703l, 0.0f, 0.0f);
            this.f69702k = translateAnimation;
            translateAnimation.setDuration(1000L);
            this.f69702k.setRepeatCount(-1);
            this.f69702k.setRepeatMode(2);
            this.f69699h.startAnimation(this.f69702k);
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
        this.f69709r = interfaceC17669g0;
        if (interfaceC17669g0 != null) {
            interfaceC17669g0.setCallback(new C17704x(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC17669g0 interfaceC17669g0 = this.f69709r;
        if (interfaceC17669g0 != null) {
            interfaceC17669g0.setCallback(null);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void pauseAnim() {
        TranslateAnimation translateAnimation = this.f69702k;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        TranslateAnimation translateAnimation = this.f69702k;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void resumeAnim() {
        TranslateAnimation translateAnimation = this.f69702k;
        if (translateAnimation != null) {
            translateAnimation.start();
        }
    }

    public void setVerticalLandscape(boolean z) {
        this.f69704m = z;
    }
}
