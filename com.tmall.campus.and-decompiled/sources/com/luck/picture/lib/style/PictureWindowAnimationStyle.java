package com.luck.picture.lib.style;

import androidx.annotation.AnimRes;
import com.luck.picture.lib.C15747R;

/* JADX INFO: loaded from: classes5.dex */
public class PictureWindowAnimationStyle {

    @AnimRes
    public int activityEnterAnimation;

    @AnimRes
    public int activityExitAnimation;

    @AnimRes
    public int activityPreviewEnterAnimation;

    @AnimRes
    public int activityPreviewExitAnimation;

    public static PictureWindowAnimationStyle ofDefaultWindowAnimationStyle() {
        return new PictureWindowAnimationStyle(C15747R.anim.ps_anim_enter, C15747R.anim.ps_anim_exit);
    }

    public PictureWindowAnimationStyle() {
    }

    public PictureWindowAnimationStyle(@AnimRes int i, @AnimRes int i2) {
        this.activityEnterAnimation = i;
        this.activityExitAnimation = i2;
        this.activityPreviewEnterAnimation = i;
        this.activityPreviewExitAnimation = i2;
    }

    public int getActivityEnterAnimation() {
        return this.activityEnterAnimation;
    }

    public void setActivityEnterAnimation(int i) {
        this.activityEnterAnimation = i;
    }

    public int getActivityExitAnimation() {
        return this.activityExitAnimation;
    }

    public void setActivityExitAnimation(int i) {
        this.activityExitAnimation = i;
    }

    public int getActivityPreviewEnterAnimation() {
        return this.activityPreviewEnterAnimation;
    }

    public void setActivityPreviewEnterAnimation(int i) {
        this.activityPreviewEnterAnimation = i;
    }

    public int getActivityPreviewExitAnimation() {
        return this.activityPreviewExitAnimation;
    }

    public void setActivityPreviewExitAnimation(int i) {
        this.activityPreviewExitAnimation = i;
    }
}
