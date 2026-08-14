package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ShakeView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f27296a;

    /* JADX INFO: renamed from: b */
    ImageView f27297b;

    /* JADX INFO: renamed from: c */
    TextView f27298c;

    /* JADX INFO: renamed from: d */
    private String f27299d;

    /* JADX INFO: renamed from: e */
    private AnimationDrawable f27300e;

    /* JADX INFO: renamed from: f */
    private boolean f27301f;

    public ShakeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27296a = false;
        init(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25444a() {
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        this.f27297b = imageView;
        imageView.setBackgroundResource(C5985R.drawable.beizi_anim_shake_download);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        addView(this.f27297b, layoutParams);
        this.f27300e = (AnimationDrawable) this.f27297b.getBackground();
    }

    public void init(Context context) {
        if (this.f27296a) {
            return;
        }
        this.f27296a = true;
        ImageView imageView = new ImageView(context);
        this.f27297b = imageView;
        imageView.setBackgroundResource(C5985R.drawable.beizi_anim_shake);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        addView(this.f27297b, layoutParams);
        this.f27300e = (AnimationDrawable) this.f27297b.getBackground();
    }

    public void setDownloadApp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        this.f27301f = zBooleanValue;
        if (zBooleanValue) {
            m25444a();
        }
    }

    public void setTitleText(String str) {
        this.f27299d = str;
        TextView textView = this.f27298c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void startShake() {
        AnimationDrawable animationDrawable = this.f27300e;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void stopShake() {
        AnimationDrawable animationDrawable = this.f27300e;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    public void updateTwistRollAnim() {
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        this.f27297b = imageView;
        imageView.setBackgroundResource(C5985R.drawable.beizi_twist_roll);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        setOrientation(1);
        addView(this.f27297b, layoutParams);
        this.f27300e = (AnimationDrawable) this.f27297b.getBackground();
    }

    public ShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27296a = false;
        init(context);
    }

    public ShakeView(Context context) {
        super(context);
        this.f27296a = false;
        init(context);
    }
}
