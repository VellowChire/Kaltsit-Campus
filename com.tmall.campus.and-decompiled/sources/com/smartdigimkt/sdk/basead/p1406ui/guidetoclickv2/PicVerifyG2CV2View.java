package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import com.smartdigimkt.p1310d2.C17687o0;
import com.smartdigimkt.p1310d2.C17691q0;
import com.smartdigimkt.p1310d2.C17693r0;
import com.smartdigimkt.p1310d2.C17695s0;
import com.smartdigimkt.p1310d2.C17697t0;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.picverify.PictureVerifyView;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.picverify.TextSeekbar;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class PicVerifyG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public PictureVerifyView f69726h;

    /* JADX INFO: renamed from: i */
    public TextSeekbar f69727i;

    /* JADX INFO: renamed from: j */
    public String f69728j;

    /* JADX INFO: renamed from: k */
    public boolean f69729k;

    /* JADX INFO: renamed from: l */
    public boolean f69730l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f69731m;

    /* JADX INFO: renamed from: n */
    public ValueAnimator f69732n;

    /* JADX INFO: renamed from: o */
    public int f69733o;

    public PicVerifyG2CV2View(Context context) {
        super(context);
        this.f69733o = -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m77826a(PicVerifyG2CV2View picVerifyG2CV2View) {
        if (picVerifyG2CV2View.f69731m == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 15);
            picVerifyG2CV2View.f69731m = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new C17695s0(picVerifyG2CV2View));
            picVerifyG2CV2View.f69731m.setRepeatMode(2);
            picVerifyG2CV2View.f69731m.setRepeatCount(-1);
            picVerifyG2CV2View.f69731m.setDuration(500L);
        }
        if (picVerifyG2CV2View.f69731m.isStarted() || picVerifyG2CV2View.f69732n != null) {
            return;
        }
        picVerifyG2CV2View.f69731m.start();
    }

    /* JADX INFO: renamed from: b */
    public static void m77828b(PicVerifyG2CV2View picVerifyG2CV2View) {
        ValueAnimator valueAnimator = picVerifyG2CV2View.f69731m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public boolean canStartNextAnim() {
        return this.f69732n == null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_pic_vertify", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69726h = (PictureVerifyView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_picvertify", "id"));
        this.f69727i = (TextSeekbar) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_picvertify_seekbar", "id"));
        int iM78321a = AbstractC19247k.m78321a(getContext(), 48.0f);
        this.f69726h.setBlockSize(iM78321a);
        this.f69726h.callback(new C17687o0(this));
        if (!TextUtils.isEmpty(this.f69728j)) {
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69728j), -1, -1, new C17691q0(this, iM78321a));
        }
        this.f69727i.setProgressDrawable(getResources().getDrawable(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_seek_bar_bg", "drawable")));
        TextSeekbar textSeekbar = this.f69727i;
        Context context = getContext();
        int iM78322a = AbstractC19247k.m78322a(getContext(), "myoffer_seek_bar_icon", "drawable");
        textSeekbar.setThumb(new BitmapDrawable(getResources(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(context.getResources(), iM78322a), AbstractC19247k.m78321a(getContext(), 60.0f), AbstractC19247k.m78321a(getContext(), 24.0f), false)));
        this.f69727i.setThumbOffset(0);
        this.f69727i.setOnSeekBarChangeListener(new C17693r0(this));
    }

    public void loadImage(String str) {
        this.f69728j = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        ValueAnimator valueAnimator = this.f69731m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f69732n;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77827a(PicVerifyG2CV2View picVerifyG2CV2View, int i) {
        picVerifyG2CV2View.f69727i.setClickable(false);
        picVerifyG2CV2View.f69727i.setEnabled(false);
        picVerifyG2CV2View.f69727i.getProgressDrawable().setAlpha(255);
        if (picVerifyG2CV2View.f69732n == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, 100);
            picVerifyG2CV2View.f69732n = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new C17697t0(picVerifyG2CV2View));
            picVerifyG2CV2View.f69732n.setDuration(300L);
            picVerifyG2CV2View.f69732n.start();
        }
    }
}
