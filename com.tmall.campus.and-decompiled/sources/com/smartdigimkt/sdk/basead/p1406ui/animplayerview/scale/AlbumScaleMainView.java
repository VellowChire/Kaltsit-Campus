package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.smartdigimkt.p1415u1.InterfaceC19012l;
import com.smartdigimkt.p1427w1.C19168b;
import com.smartdigimkt.p1427w1.C19170d;
import com.smartdigimkt.p1427w1.C19171e;
import com.smartdigimkt.p1427w1.RunnableC19169c;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumScaleMainView extends FrameLayout implements InterfaceC19012l, Handler.Callback {
    public static final int MAIN_VIEW_INIT_HEIGHT = 42;
    public static final int MAIN_VIEW_INIT_WIDTH = 90;

    /* JADX INFO: renamed from: a */
    public final RoundImageView f69593a;

    /* JADX INFO: renamed from: b */
    public final WrapRoundImageView f69594b;

    /* JADX INFO: renamed from: c */
    public AlbumScaleMainView f69595c;

    /* JADX INFO: renamed from: d */
    public AnimatorSet f69596d;

    /* JADX INFO: renamed from: e */
    public AnimatorSet f69597e;

    /* JADX INFO: renamed from: f */
    public final Handler f69598f;

    /* JADX INFO: renamed from: g */
    public long f69599g;

    public AlbumScaleMainView(Context context) {
        this(context, null);
    }

    public float getMainViewScale() {
        if (getLayoutParams() == null) {
            return 1.0f;
        }
        return Math.min(getContext().getResources().getDisplayMetrics().widthPixels, getContext().getResources().getDisplayMetrics().heightPixels) / Math.min(r0.width, r0.height);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AlbumScaleMainView albumScaleMainView;
        if (message.what == 100 && (albumScaleMainView = this.f69595c) != null) {
            if (albumScaleMainView.getVisibility() != 0) {
                this.f69595c.setVisibility(0);
            }
            if (this.f69597e == null) {
                this.f69597e = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69595c, "scaleX", 1.0f, 1.3f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69595c, "scaleY", 1.0f, 1.3f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f69595c, "alpha", 0.4f, 0.0f);
                this.f69597e.setDuration(500L);
                this.f69597e.setInterpolator(new LinearInterpolator());
                this.f69597e.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                this.f69597e.addListener(new C19171e(this));
            }
            AnimatorSet animatorSet = this.f69597e;
            if (animatorSet != null && !animatorSet.isStarted()) {
                this.f69597e.start();
            }
        }
        return false;
    }

    public void initView(Bitmap bitmap, boolean z) {
        C19202e.m78157a().m78165c(new RunnableC19308c(getContext(), bitmap, new C19168b(this)));
        this.f69594b.post(new RunnableC19169c(this, bitmap));
        if (z) {
            AlbumScaleMainView albumScaleMainView = new AlbumScaleMainView(getContext());
            this.f69595c = albumScaleMainView;
            albumScaleMainView.initView(bitmap, false);
            this.f69595c.setVisibility(4);
            addView(this.f69595c, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void pause() {
        AnimatorSet animatorSet = this.f69596d;
        if (animatorSet != null) {
            animatorSet.pause();
        }
    }

    public void release() {
        stop();
        removeAllViews();
    }

    public void resume() {
        AnimatorSet animatorSet = this.f69596d;
        if (animatorSet != null) {
            animatorSet.resume();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void setBitmapResources(List<Bitmap> list) {
    }

    public void setStartDelay(long j) {
        this.f69599g = j;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void start() {
        float mainViewScale = getMainViewScale();
        if (mainViewScale == 1.0f) {
            return;
        }
        if (this.f69596d == null) {
            this.f69596d = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, mainViewScale);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, mainViewScale);
            long j = this.f69599g;
            if (j > 0) {
                this.f69596d.setStartDelay(j);
            }
            this.f69596d.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.f69596d.setDuration(4000L);
            this.f69596d.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f69596d.addListener(new C19170d(this));
        }
        this.f69596d.start();
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void stop() {
        AnimatorSet animatorSet = this.f69596d;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f69596d.cancel();
            this.f69596d = null;
        }
        AnimatorSet animatorSet2 = this.f69597e;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
            this.f69597e.cancel();
            this.f69597e = null;
        }
        Handler handler = this.f69598f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public AlbumScaleMainView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleMainView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        RoundImageView roundImageView = new RoundImageView(context);
        this.f69593a = roundImageView;
        WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(context);
        this.f69594b = wrapRoundImageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        roundImageView.setScaleType(scaleType);
        wrapRoundImageView.setScaleType(scaleType);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        addView(roundImageView, layoutParams);
        addView(wrapRoundImageView, layoutParams2);
        this.f69598f = new Handler(Looper.getMainLooper(), this);
    }
}
