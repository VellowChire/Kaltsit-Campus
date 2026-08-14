package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.model.AdSpacesBean;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class RegionClickView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private boolean f27259a;

    /* JADX INFO: renamed from: b */
    GradientDrawable f27260b;

    /* JADX INFO: renamed from: c */
    TextView f27261c;

    /* JADX INFO: renamed from: d */
    private Boolean f27262d;

    public RegionClickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27259a = false;
        init(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25429a(Context context, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f27260b = gradientDrawable;
        gradientDrawable.setColor(Color.parseColor("#80000000"));
        if (i == 1) {
            this.f27260b.setStroke(1, Color.parseColor("#E8E8E8"));
        }
        this.f27260b.setCornerRadius(AbstractC6670vo.m25097a(context, 30.0f));
        setBackgroundDrawable(this.f27260b);
    }

    public void init(Context context) {
        if (this.f27259a) {
            return;
        }
        this.f27259a = true;
        m25429a(context, 1);
        TextView textView = new TextView(context);
        this.f27261c = textView;
        textView.setLines(1);
        this.f27261c.setTextSize(2, 18.0f);
        this.f27261c.setTextColor(Color.parseColor("#949494"));
        this.f27261c.setText("点击跳转详情页或第三方应用     >");
        this.f27261c.setGravity(17);
        setGravity(17);
        setOrientation(1);
        addView(this.f27261c);
    }

    public void setBackGroundAlpha(double d) {
        GradientDrawable gradientDrawable = this.f27260b;
        if (gradientDrawable == null || d <= 0.0d) {
            return;
        }
        gradientDrawable.setAlpha((int) (d * 255.0d));
    }

    public void setBackgroundColor(String str) {
        GradientDrawable gradientDrawable = this.f27260b;
        if (gradientDrawable == null || str == null) {
            return;
        }
        try {
            gradientDrawable.setColor(Color.parseColor(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setDownloadApp(Boolean bool) {
        this.f27262d = bool;
    }

    public void setRegionalClickViewBean(AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean) {
        String downloadTitle;
        if (regionalClickViewBean == null) {
            return;
        }
        if (this.f27262d.booleanValue()) {
            downloadTitle = regionalClickViewBean.getDownloadTitle();
            if (TextUtils.isEmpty(downloadTitle)) {
                downloadTitle = "点击下载应用";
            }
        } else {
            downloadTitle = regionalClickViewBean.getTitle();
        }
        setTitle(downloadTitle);
        setTitleColor(regionalClickViewBean.getTitleColor());
        setBackGroundAlpha(regionalClickViewBean.getBackgroundAlpha());
        setBackgroundColor(regionalClickViewBean.getBackgroundColor());
    }

    public void setTitle(String str) {
        TextView textView = this.f27261c;
        if (textView == null || str == null) {
            return;
        }
        try {
            textView.setText(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setTitleColor(String str) {
        TextView textView = this.f27261c;
        if (textView == null || str == null) {
            return;
        }
        try {
            textView.setTextColor(Color.parseColor(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public RegionClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27259a = false;
        init(context);
    }

    public RegionClickView(Context context) {
        super(context);
        this.f27259a = false;
        init(context);
    }
}
