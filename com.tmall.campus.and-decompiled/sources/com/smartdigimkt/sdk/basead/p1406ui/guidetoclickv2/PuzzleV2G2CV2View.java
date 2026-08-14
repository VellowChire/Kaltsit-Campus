package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1310d2.C17699u0;
import com.smartdigimkt.p1310d2.C17701v0;
import com.smartdigimkt.p1310d2.C17703w0;
import com.smartdigimkt.p1310d2.C17707y0;
import com.smartdigimkt.p1310d2.ViewOnClickListenerC17705x0;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.picverify.TextSeekbar;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class PuzzleV2G2CV2View extends BaseLifecycleG2CV2View {

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ int f69734t = 0;

    /* JADX INFO: renamed from: i */
    public ImageView f69735i;

    /* JADX INFO: renamed from: j */
    public ImageView f69736j;

    /* JADX INFO: renamed from: k */
    public ImageView f69737k;

    /* JADX INFO: renamed from: l */
    public int f69738l;

    /* JADX INFO: renamed from: m */
    public TranslateAnimation f69739m;

    /* JADX INFO: renamed from: n */
    public TextSeekbar f69740n;

    /* JADX INFO: renamed from: o */
    public int f69741o;

    /* JADX INFO: renamed from: p */
    public boolean f69742p;

    /* JADX INFO: renamed from: q */
    public boolean f69743q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f69744r;

    /* JADX INFO: renamed from: s */
    public int f69745s;

    public PuzzleV2G2CV2View(Context context) {
        super(context);
        this.f69745s = -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m77829a(PuzzleV2G2CV2View puzzleV2G2CV2View, int i) {
        TextSeekbar textSeekbar = puzzleV2G2CV2View.f69740n;
        if (textSeekbar != null) {
            textSeekbar.setClickable(false);
            puzzleV2G2CV2View.f69740n.setEnabled(false);
            if (puzzleV2G2CV2View.f69744r == null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 100);
                puzzleV2G2CV2View.f69744r = valueAnimatorOfInt;
                valueAnimatorOfInt.addUpdateListener(new C17707y0(puzzleV2G2CV2View));
                puzzleV2G2CV2View.f69744r.setDuration(300L);
                puzzleV2G2CV2View.f69744r.start();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77830b(PuzzleV2G2CV2View puzzleV2G2CV2View, int i) {
        ImageView imageView = puzzleV2G2CV2View.f69736j;
        if (imageView != null) {
            imageView.setTranslationX((i * puzzleV2G2CV2View.f69741o) / 100);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public boolean canStartNextAnim() {
        ValueAnimator valueAnimator = this.f69744r;
        return valueAnimator == null || !valueAnimator.isRunning();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View
    public int getClickArea() {
        return 45;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_puzzle_v2", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundColor(Color.parseColor("#80000000"));
        this.f69735i = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_close_iv", "id"));
        this.f69736j = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_lucky_bag_iv", "id"));
        this.f69737k = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_item_g2c_finger", "id"));
        if (this.f69736j != null) {
            String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10998l);
            if (!TextUtils.isEmpty(strM77413b)) {
                AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17699u0(this));
            }
        }
        if (this.f69737k != null) {
            String strM77413b2 = C18444d.m77410a().m77413b(C4522b.d.f10997k);
            if (!TextUtils.isEmpty(strM77413b2)) {
                AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b2), -1, -1, new C17701v0(this));
            }
        }
        this.f69738l = AbstractC19247k.m78321a(getContext(), 20.0f);
        this.f69741o = AbstractC19247k.m78321a(getContext(), 176.0f);
        TextSeekbar textSeekbar = (TextSeekbar) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_picvertify_seekbar", "id"));
        this.f69740n = textSeekbar;
        if (textSeekbar != null) {
            textSeekbar.hideAll();
            this.f69740n.setProgressDrawable(null);
            this.f69740n.setThumb(null);
            this.f69740n.setThumbOffset(0);
            this.f69740n.setOnSeekBarChangeListener(new C17703w0(this));
        }
        ImageView imageView = this.f69735i;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC17705x0(this));
        }
        if (this.f69739m != null || this.f69737k == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.f69738l, 0.0f, 0.0f);
        this.f69739m = translateAnimation;
        translateAnimation.setDuration(1000L);
        this.f69739m.setRepeatCount(-1);
        this.f69737k.startAnimation(this.f69739m);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View, com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void pauseAnim() {
        super.pauseAnim();
        TranslateAnimation translateAnimation = this.f69739m;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View, com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        TranslateAnimation translateAnimation = this.f69739m;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View, com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void resumeAnim() {
        super.resumeAnim();
        TranslateAnimation translateAnimation = this.f69739m;
        if (translateAnimation != null) {
            translateAnimation.start();
        }
    }

    public PuzzleV2G2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69745s = -1;
    }

    public PuzzleV2G2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69745s = -1;
    }
}
