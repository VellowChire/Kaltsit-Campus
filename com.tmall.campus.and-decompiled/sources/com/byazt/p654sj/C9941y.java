package com.byazt.p654sj;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sj.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 482, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9941y implements InterfaceC9937mj {

    /* JADX INFO: renamed from: a */
    public float f44767a;

    /* JADX INFO: renamed from: dt */
    public float f44768dt;

    /* JADX INFO: renamed from: i */
    public float f44769i;

    /* JADX INFO: renamed from: t */
    public float f44770t;

    /* JADX INFO: renamed from: vf */
    public View f44771vf;

    /* JADX INFO: renamed from: w */
    public float f44772w;

    public C9941y(View view) {
        this.f44771vf = view;
    }

    /* JADX INFO: renamed from: vf */
    public void m47981vf(float f) {
        View view = this.f44771vf;
        if (view == null) {
            return;
        }
        this.f44767a = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    /* JADX INFO: renamed from: vf */
    public float m47980vf() {
        return this.f44767a;
    }

    /* JADX INFO: renamed from: a */
    public void m47976a(float f) {
        View view = this.f44771vf;
        if (view == null) {
            return;
        }
        this.f44770t = f;
        view.postInvalidate();
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRipple() {
        return this.f44770t;
    }

    /* JADX INFO: renamed from: t */
    public void m47979t(float f) {
        View view = this.f44771vf;
        if (view == null) {
            return;
        }
        this.f44768dt = f;
        view.postInvalidate();
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getShine() {
        return this.f44768dt;
    }

    /* JADX INFO: renamed from: dt */
    public void m47977dt(float f) {
        this.f44769i = f;
        this.f44771vf.postInvalidate();
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getStretch() {
        return this.f44769i;
    }

    /* JADX INFO: renamed from: i */
    public void m47978i(float f) {
        this.f44772w = f;
        this.f44771vf.postInvalidate();
    }

    @Override // com.byazt.p654sj.InterfaceC9937mj
    public float getRubIn() {
        return this.f44772w;
    }

    /* JADX INFO: renamed from: vf */
    public void m47982vf(int i) {
        View view = this.f44771vf;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
