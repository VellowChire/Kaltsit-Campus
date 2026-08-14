package p007cj.mobile.p012fw.component.widgets;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile._mr;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgShakeView extends LinearLayout {

    /* JADX INFO: renamed from: _a */
    public ImageView f2889_a;

    /* JADX INFO: renamed from: _b */
    public TextView f2890_b;

    /* JADX INFO: renamed from: _c */
    public int f2891_c;

    /* JADX INFO: renamed from: _d */
    public _mr f2892_d;

    /* JADX INFO: renamed from: _e */
    public final int[] f2893_e;

    /* JADX INFO: renamed from: _f */
    public final int[] f2894_f;

    /* JADX INFO: renamed from: _g */
    public final int[] f2895_g;

    /* JADX INFO: renamed from: _h */
    public final int[] f2896_h;

    public PtgShakeView(Context context) {
        super(context);
        this.f2893_e = new int[]{20, 70};
        this.f2894_f = new int[]{5, 10};
        this.f2895_g = new int[]{8, 14};
        this.f2896_h = new int[]{5, 10};
        m1273_a(context);
    }

    public PtgShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2893_e = new int[]{20, 70};
        this.f2894_f = new int[]{5, 10};
        this.f2895_g = new int[]{8, 14};
        this.f2896_h = new int[]{5, 10};
        m1273_a(context);
    }

    public PtgShakeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2893_e = new int[]{20, 70};
        this.f2894_f = new int[]{5, 10};
        this.f2895_g = new int[]{8, 14};
        this.f2896_h = new int[]{5, 10};
        m1273_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public final void m1273_a(Context context) {
        this.f2891_c = (int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics());
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setGravity(17);
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setGravity(17);
        Context context2 = getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((int) TypedValue.applyDimension(1, 100.0f, context2.getResources().getDisplayMetrics()));
        gradientDrawable.setColor(-1724697805);
        linearLayout.setBackground(gradientDrawable);
        addView(linearLayout);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics());
        ImageView imageView = new ImageView(context);
        int i = this.f2891_c;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        imageView.setImageResource(C1244R.drawable.fw_icon_shark);
        imageView.setPadding(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
        imageView.setRotation(0.0f);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f2889_a = imageView;
        linearLayout.addView(imageView);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setText("摇动手机 了解更多");
        textView.setTextColor(Color.parseColor("#ffffff"));
        textView.setTextSize(1, 16.0f);
        textView.setGravity(17);
        textView.setPadding(0, (int) TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()), 0, 0);
        textView.setShadowLayer((int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()), 0.0f, (int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics()), Color.parseColor("#A0000000"));
        this.f2890_b = textView;
        addView(textView);
        _mr _mrVar = this.f2892_d;
        if (_mrVar != null) {
            _mrVar.cancel();
            this.f2892_d = null;
        }
        float f = this.f2891_c / 2.0f;
        _mr _mrVar2 = new _mr(f, f);
        this.f2892_d = _mrVar2;
        _mrVar2.setDuration(800L);
        this.f2892_d.setRepeatMode(2);
        this.f2892_d.setRepeatCount(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ImageView imageView;
        super.onAttachedToWindow();
        if (getVisibility() != 0 || (imageView = this.f2889_a) == null || this.f2892_d == null) {
            return;
        }
        imageView.clearAnimation();
        this.f2889_a.startAnimation(this.f2892_d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f2889_a;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            ImageView imageView = this.f2889_a;
            if (imageView != null) {
                imageView.clearAnimation();
                return;
            }
            return;
        }
        ImageView imageView2 = this.f2889_a;
        if (imageView2 == null || this.f2892_d == null) {
            return;
        }
        imageView2.clearAnimation();
        this.f2889_a.startAnimation(this.f2892_d);
    }
}
