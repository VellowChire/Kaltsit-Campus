package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class SlideClickView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f27314a;

    /* JADX INFO: renamed from: b */
    private ImageView f27315b;

    /* JADX INFO: renamed from: c */
    private TextView f27316c;

    /* JADX INFO: renamed from: d */
    private String f27317d;

    /* JADX INFO: renamed from: e */
    private int f27318e;

    /* JADX INFO: renamed from: f */
    private int f27319f;

    /* JADX INFO: renamed from: g */
    private int f27320g;

    /* JADX INFO: renamed from: h */
    private AnimationDrawable f27321h;

    public SlideClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27314a = false;
        this.f27319f = 45;
        this.f27320g = 45;
        init(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25453a() {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        this.f27321h = animationDrawable;
        animationDrawable.addFrame(getResources().getDrawable(C5985R.drawable.beizi_slide_down_one), 600);
        this.f27321h.addFrame(getResources().getDrawable(C5985R.drawable.beizi_slide_down_two), 600);
        this.f27321h.addFrame(getResources().getDrawable(C5985R.drawable.beizi_slide_down_three), 600);
        this.f27321h.setOneShot(false);
        ImageView imageView = this.f27315b;
        if (imageView != null) {
            imageView.setImageDrawable(this.f27321h);
        }
    }

    public void init(Context context) {
        if (this.f27314a) {
            return;
        }
        this.f27314a = true;
        TextView textView = new TextView(context);
        this.f27316c = textView;
        textView.setGravity(17);
        this.f27315b = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        setOrientation(1);
        setGravity(17);
        addView(this.f27316c, layoutParams);
        addView(this.f27315b, layoutParams2);
        m25453a();
    }

    public void setImageWidthAndHeight(int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        ImageView imageView = this.f27315b;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams);
        }
    }

    public void setTitleFont(int i) {
        TextView textView;
        this.f27318e = i;
        if (i == 0 || (textView = this.f27316c) == null) {
            return;
        }
        textView.setTextSize(2, i);
    }

    public void setTitleText(String str) {
        TextView textView;
        this.f27317d = str;
        if (TextUtils.isEmpty(str) || (textView = this.f27316c) == null) {
            return;
        }
        textView.setText(str);
        this.f27316c.setTypeface(Typeface.DEFAULT, 1);
        this.f27316c.setTextColor(Color.parseColor("#FFFFFFFF"));
        this.f27316c.setShadowLayer(5.0f, 1.0f, 1.0f, Color.parseColor("#80000000"));
    }

    public void startAnim() {
        AnimationDrawable animationDrawable = this.f27321h;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void stopAnim() {
        AnimationDrawable animationDrawable = this.f27321h;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    public SlideClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27314a = false;
        this.f27319f = 45;
        this.f27320g = 45;
        init(context);
    }

    public SlideClickView(Context context) {
        super(context);
        this.f27314a = false;
        this.f27319f = 45;
        this.f27320g = 45;
        init(context);
    }
}
