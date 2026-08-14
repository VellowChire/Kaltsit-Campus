package com.byazt.bhf;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p271az.C7066d;
import com.byazt.p505ln.C8819lg;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 2029})
public class RockView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public TextView f30033a;

    /* JADX INFO: renamed from: t */
    public TextView f30034t;

    /* JADX INFO: renamed from: vf */
    public ImageView f30035vf;

    /* JADX INFO: renamed from: com.byazt.bhf.RockView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 1643})
    public static class InterpolatorC7206vf implements Interpolator {
        private InterpolatorC7206vf() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }
    }

    public RockView(Context context) {
        super(context);
        m29520a(context);
    }

    /* JADX INFO: renamed from: vf */
    private View m29521vf(Context context) {
        Resources resources = context.getResources();
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 110.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 110.0f, resources.getDisplayMetrics()));
        layoutParams2.gravity = 17;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        OvalShape ovalShape = new OvalShape();
        int iM54256t = C11112ab.m54256t(context, 120.0f);
        shapeDrawable.setShape(ovalShape);
        shapeDrawable.setIntrinsicHeight(iM54256t);
        shapeDrawable.setIntrinsicWidth(iM54256t);
        shapeDrawable.getPaint().setColor(Color.parseColor("#57000000"));
        linearLayout2.setBackground(shapeDrawable);
        linearLayout2.setGravity(17);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        this.f30035vf = imageView;
        imageView.setId(2114387566);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        C8819lg.m41042vf(context, "tt_splash_rock", this.f30035vf, 320);
        this.f30035vf.setLayoutParams(layoutParams3);
        linearLayout2.addView(this.f30035vf);
        TextView textView = new TextView(context);
        this.f30033a = textView;
        textView.setId(2114387564);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        this.f30033a.setSingleLine();
        this.f30033a.setText("摇一摇");
        this.f30033a.setTextColor(-1);
        this.f30033a.setTextSize(14.0f);
        this.f30033a.setLayoutParams(layoutParams4);
        linearLayout2.addView(this.f30033a);
        TextView textView2 = new TextView(context);
        this.f30034t = textView2;
        textView2.setId(2114387563);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 17;
        layoutParams5.topMargin = C11112ab.m54256t(context, 12.0f);
        this.f30034t.setLayoutParams(layoutParams5);
        this.f30034t.setText("前往详情页或第三方应用");
        this.f30034t.setShadowLayer(4.0f, 3.0f, 3.0f, Color.parseColor("#99000000"));
        this.f30034t.setTextColor(-1);
        linearLayout.addView(this.f30034t);
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m29520a(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        View viewM29521vf = m29521vf(context);
        if (viewM29521vf == null) {
            return;
        }
        addView(viewM29521vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m29524vf(C7066d c7066d) {
        setVisibility(0);
        setAlpha(0.0f);
        TextView textView = this.f30033a;
        if (textView != null) {
            textView.setText(c7066d.m27729z());
            this.f30033a.setTextSize(2, c7066d.m27702ju().m27731a());
        }
        TextView textView2 = this.f30034t;
        if (textView2 != null) {
            textView2.setText(c7066d.m27682a());
            this.f30034t.setTextSize(2, c7066d.m27704l().m27731a());
            this.f30034t.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29523vf() {
        if (this.f30035vf != null) {
            final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
            rotateAnimation.setInterpolator(new InterpolatorC7206vf());
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.bhf.RockView.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RockView.this.postDelayed(new Runnable() { // from class: com.byazt.bhf.RockView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            RockView.this.f30035vf.startAnimation(rotateAnimation);
                        }
                    }, 250L);
                }
            });
            this.f30035vf.startAnimation(rotateAnimation);
        }
    }
}
