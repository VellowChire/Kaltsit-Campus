package com.octopus.p1218ad.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: loaded from: classes6.dex */
public class RegionClickView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f64355a;

    /* JADX INFO: renamed from: b */
    private GradientDrawable f64356b;

    /* JADX INFO: renamed from: c */
    private TextView f64357c;

    public RegionClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f64355a = false;
        m75736a(context);
    }

    public RegionClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64355a = false;
        m75736a(context);
    }

    public RegionClickView(Context context) {
        super(context);
        this.f64355a = false;
        m75736a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m75737a(String str, float f) {
        setTitle(str);
        setTitleColor("#FFFFFF");
        setTitleSize(f * 14.0f);
        setBackGroundAlpha(0.7d);
        setBackgroundColor("#80000000");
    }

    public void setTitle(String str) {
        TextView textView = this.f64357c;
        if (textView == null || str == null) {
            return;
        }
        try {
            textView.setText(str);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    public void setBackgroundColor(String str) {
        GradientDrawable gradientDrawable = this.f64356b;
        if (gradientDrawable == null || str == null) {
            return;
        }
        try {
            gradientDrawable.setColor(Color.parseColor(str));
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    public void setTitleColor(String str) {
        TextView textView = this.f64357c;
        if (textView == null || str == null) {
            return;
        }
        try {
            textView.setTextColor(Color.parseColor(str));
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    public void setTitleSize(float f) {
        TextView textView = this.f64357c;
        if (textView == null || f <= 0.0f) {
            return;
        }
        textView.setTextSize(2, f);
    }

    public void setBackGroundAlpha(double d) {
        GradientDrawable gradientDrawable = this.f64356b;
        if (gradientDrawable == null || d <= 0.0d) {
            return;
        }
        gradientDrawable.setAlpha((int) (d * 255.0d));
    }

    /* JADX INFO: renamed from: a */
    private void m75735a(Context context, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f64356b = gradientDrawable;
        gradientDrawable.setColor(Color.parseColor("#80000000"));
        this.f64356b.setAlpha(178);
        if (i == 1) {
            this.f64356b.setStroke(1, Color.parseColor("#E8E8E8"));
        }
        this.f64356b.setCornerRadius(ViewUtil.dip2px(context, 30.0f));
        setBackgroundDrawable(this.f64356b);
    }

    /* JADX INFO: renamed from: a */
    public void m75736a(Context context) {
        if (this.f64355a) {
            return;
        }
        this.f64355a = true;
        m75735a(context, 1);
        TextView textView = new TextView(context);
        this.f64357c = textView;
        textView.getPaint().setFakeBoldText(true);
        this.f64357c.setLines(1);
        this.f64357c.setTextSize(2, 14.0f);
        this.f64357c.setTextColor(Color.parseColor("#FFFFFF"));
        this.f64357c.setText("点击跳转至第三方应用或详情页");
        this.f64357c.setGravity(17);
        setGravity(17);
        setOrientation(1);
        addView(this.f64357c);
    }
}
