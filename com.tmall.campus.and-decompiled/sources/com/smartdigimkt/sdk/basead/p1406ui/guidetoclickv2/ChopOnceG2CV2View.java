package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1310d2.C17659d;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17662e;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17665f;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17668g;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17671h;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class ChopOnceG2CV2View extends BaseLifecycleG2CV2View {

    /* JADX INFO: renamed from: i */
    public ImageView f69661i;

    /* JADX INFO: renamed from: j */
    public ImageView f69662j;

    /* JADX INFO: renamed from: k */
    public RotateAnimation f69663k;

    /* JADX INFO: renamed from: l */
    public TranslateAnimation f69664l;

    /* JADX INFO: renamed from: m */
    public ImageView f69665m;

    public ChopOnceG2CV2View(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View
    public int getClickArea() {
        return 44;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_chop_once", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundColor(Color.parseColor("#80000000"));
        this.f69661i = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_gift_group", "id"));
        this.f69662j = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_gift_chop", "id"));
        this.f69665m = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_close_iv", "id"));
        String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10992f);
        if (!TextUtils.isEmpty(strM77413b)) {
            AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17659d(this));
        }
        ImageView imageView = this.f69661i;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC17662e(this));
        }
        ImageView imageView2 = this.f69662j;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC17665f(this));
        }
        setOnClickListener(new ViewOnClickListenerC17668g());
        ImageView imageView3 = this.f69665m;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new ViewOnClickListenerC17671h(this));
        }
        setClipChildren(false);
        if (this.f69663k == null && this.f69661i != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.f69663k = rotateAnimation;
            rotateAnimation.setDuration(2000L);
            this.f69663k.setInterpolator(new LinearInterpolator());
            this.f69663k.setRepeatCount(-1);
            this.f69661i.startAnimation(this.f69663k);
        }
        if (this.f69664l != null || this.f69662j == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, AbstractC19247k.m78321a(getContext(), 10.0f));
        this.f69664l = translateAnimation;
        translateAnimation.setDuration(500L);
        this.f69664l.setRepeatCount(-1);
        this.f69664l.setRepeatMode(2);
        this.f69662j.startAnimation(this.f69664l);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View, com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void pauseAnim() {
        super.pauseAnim();
        RotateAnimation rotateAnimation = this.f69663k;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
        }
        TranslateAnimation translateAnimation = this.f69664l;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View, com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        RotateAnimation rotateAnimation = this.f69663k;
        if (rotateAnimation != null) {
            rotateAnimation.cancel();
            this.f69663k = null;
        }
        TranslateAnimation translateAnimation = this.f69664l;
        if (translateAnimation != null) {
            translateAnimation.cancel();
            this.f69664l = null;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View, com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void resumeAnim() {
        super.resumeAnim();
        RotateAnimation rotateAnimation = this.f69663k;
        if (rotateAnimation != null) {
            rotateAnimation.start();
        }
        TranslateAnimation translateAnimation = this.f69664l;
        if (translateAnimation != null) {
            translateAnimation.start();
        }
    }

    public ChopOnceG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ChopOnceG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
