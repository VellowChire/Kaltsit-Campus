package p007cj.mobile.p012fw.component.widgets;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile._ox;

/* JADX INFO: loaded from: classes.dex */
public class PtgLogoView extends LinearLayout {

    /* JADX INFO: renamed from: _a */
    public ImageView f2887_a;

    /* JADX INFO: renamed from: _b */
    public TextView f2888_b;

    public PtgLogoView(Context context) {
        super(context);
        m1272_a(context);
    }

    public PtgLogoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1272_a(context);
    }

    public PtgLogoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1272_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public final void m1272_a(Context context) {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setGravity(17);
        setOrientation(0);
        setPadding((int) TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()));
        Context context2 = getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((int) TypedValue.applyDimension(1, 100.0f, context2.getResources().getDisplayMetrics()));
        gradientDrawable.setColor(-1724697805);
        setBackground(gradientDrawable);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 9.0f, context.getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 9.0f, context.getResources().getDisplayMetrics())));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setContentDescription("ImageLogo");
        _ox.m1075_a(imageView);
        this.f2887_a = imageView;
        addView(imageView);
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins((int) TypedValue.applyDimension(1, 5.0f, context.getResources().getDisplayMetrics()), 0, 0, 0);
        textView.setLayoutParams(layoutParams);
        textView.setText("广告");
        textView.setTextColor(-1);
        textView.setTextSize(2, 10.0f);
        textView.setGravity(17);
        this.f2888_b = textView;
        addView(textView);
    }

    public void setAdText(String str) {
        this.f2888_b.setText(str);
    }

    public void setAdTextColor(int i) {
        this.f2888_b.setTextColor(i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof GradientDrawable) {
            ((GradientDrawable) getBackground()).setColor(i);
        } else {
            super.setBackgroundColor(i);
        }
    }

    public void setLogoImageResource(int i) {
        this.f2887_a.setImageResource(i);
    }
}
