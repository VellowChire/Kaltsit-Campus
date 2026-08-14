package com.byazt.p797yu;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p633ro.C9786a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1662})
public class ClickSlideUpView2 extends SlideUpView {

    /* JADX INFO: renamed from: a */
    public ImageView f50151a;

    /* JADX INFO: renamed from: dt */
    public ImageView f50152dt;

    /* JADX INFO: renamed from: i */
    public int f50153i;

    /* JADX INFO: renamed from: t */
    public ImageView f50154t;

    /* JADX INFO: renamed from: vf */
    public TextView f50155vf;

    /* JADX INFO: renamed from: w */
    public AnimatorSet f50156w;

    @Override // com.byazt.p797yu.SlideUpView
    /* JADX INFO: renamed from: vf */
    public void mo53599vf(Context context) {
    }

    public ClickSlideUpView2(Context context) {
        super(context);
        this.f50156w = new AnimatorSet();
        m53600a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m53600a(Context context) {
        addView(C9786a.m47165a(context));
        this.f50151a = (ImageView) findViewById(2097610751);
        this.f50154t = (ImageView) findViewById(2097610750);
        this.f50152dt = (ImageView) findViewById(2097610749);
        this.f50155vf = (TextView) findViewById(2097610748);
    }

    public void setButtonText(String str) {
        if (this.f50155vf == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f50155vf.setText(str);
    }

    /* JADX INFO: renamed from: dt */
    private void m53601dt() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    public float getAlphaColor() {
        return this.f50153i;
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        ImageView imageView = this.f50152dt;
        int iRgb = Color.rgb(i2, i2, i2);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iRgb, mode);
        int i3 = ((i + 20) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.f50154t.setColorFilter(Color.rgb(i3, i3, i3), mode);
        int i4 = ((i + 40) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.f50151a.setColorFilter(Color.rgb(i4, i4, i4), mode);
    }

    @Override // com.byazt.p797yu.SlideUpView
    /* JADX INFO: renamed from: vf */
    public void mo53598vf() {
        m53601dt();
    }

    @Override // com.byazt.p797yu.SlideUpView
    /* JADX INFO: renamed from: a */
    public void mo53597a() {
        this.f50156w.cancel();
    }
}
