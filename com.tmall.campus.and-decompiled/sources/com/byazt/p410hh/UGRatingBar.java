package com.byazt.p410hh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p369fl.C7790dt;
import com.byazt.p369fl.C7798y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 495, 1800})
public class UGRatingBar extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public float f35107a;

    /* JADX INFO: renamed from: dt */
    public float f35108dt;

    /* JADX INFO: renamed from: i */
    public LinearLayout f35109i;

    /* JADX INFO: renamed from: mj */
    public Context f35110mj;

    /* JADX INFO: renamed from: t */
    public double f35111t;

    /* JADX INFO: renamed from: vf */
    public float f35112vf;

    /* JADX INFO: renamed from: w */
    public LinearLayout f35113w;

    /* JADX INFO: renamed from: y */
    public InterfaceC7246dt f35114y;

    public UGRatingBar(Context context) {
        super(context);
        this.f35110mj = context;
        this.f35109i = new LinearLayout(context);
        this.f35113w = new LinearLayout(context);
        this.f35109i.setOrientation(0);
        this.f35109i.setGravity(GravityCompat.START);
        this.f35113w.setOrientation(0);
        this.f35113w.setGravity(GravityCompat.START);
    }

    /* JADX INFO: renamed from: vf */
    public void m36534vf(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.f35109i.removeAllViews();
        this.f35113w.removeAllViews();
        this.f35112vf = (int) C7798y.m34335vf(this.f35110mj, f);
        this.f35107a = (int) C7798y.m34335vf(this.f35110mj, f);
        this.f35111t = d;
        this.f35108dt = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            mo36535vf(starImageView, "tt_ugen_rating_star");
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.f35113w.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            mo36535vf(starImageView2, "tt_ugen_rating_star");
            starImageView2.setColorFilter(i2);
            this.f35109i.addView(starImageView2);
        }
        addView(this.f35109i);
        addView(this.f35113w);
        requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    public void mo36535vf(ImageView imageView, String str) {
        imageView.setImageResource(C7790dt.m34313a(this.f35110mj, str));
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.f35112vf, (int) this.f35107a);
        float f = this.f35108dt;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f35114y;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29955vf(i, i2);
        }
        super.onMeasure(i, i2);
        this.f35109i.measure(i, i2);
        double dFloor = Math.floor(this.f35111t);
        float f = this.f35108dt;
        float f2 = this.f35112vf;
        this.f35113w.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (f + f + f2)) * dFloor) + ((double) f) + ((this.f35111t - dFloor) * ((double) f2))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f35109i.getMeasuredHeight(), 1073741824));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f35114y;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29950vf(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f35114y;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f35114y;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f35114y;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f35114y;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36536vf(InterfaceC7246dt interfaceC7246dt) {
        this.f35114y = interfaceC7246dt;
    }
}
