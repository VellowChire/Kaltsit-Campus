package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class ShakeThumbView extends BaseShakeView {

    /* JADX INFO: renamed from: l */
    private FrameLayout f14311l;

    /* JADX INFO: renamed from: m */
    private TextView f14312m;

    public ShakeThumbView(Context context) {
        super(context);
    }

    public ShakeThumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShakeThumbView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public ShakeThumbView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public final void mo11105a() {
        setOrientation(1);
        setGravity(1);
        View imageView = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C5202p.m14640a(getContext(), 80.0f), C5202p.m14640a(getContext(), 80.0f));
        layoutParams.gravity = 49;
        imageView.setLayoutParams(layoutParams);
        int iM14640a = C5202p.m14640a(getContext(), 88.0f);
        int color = Color.parseColor("#99262626");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(iM14640a);
        imageView.setBackgroundDrawable(gradientDrawable);
        this.f14154a = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C5202p.m14640a(getContext(), 48.0f), C5202p.m14640a(getContext(), 48.0f));
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = C5202p.m14640a(getContext(), 16.0f);
        this.f14154a.setLayoutParams(layoutParams2);
        this.f14312m = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        this.f14312m.setGravity(1);
        this.f14312m.setMaxWidth(C5202p.m14640a(getContext(), 124.0f));
        this.f14312m.setMaxLines(2);
        this.f14312m.setEllipsize(TextUtils.TruncateAt.END);
        layoutParams3.gravity = 49;
        layoutParams3.topMargin = C5202p.m14640a(getContext(), 86.0f);
        this.f14312m.setLayoutParams(layoutParams3);
        this.f14312m.setText(C5202p.m14641a(C4569s.m8182b().m8317g(), "myoffer_shake_full_title", "string"));
        this.f14312m.setTextSize(1, 12.0f);
        this.f14312m.setTextColor(-1);
        this.f14312m.setBackgroundResource(C5202p.m14641a(C4569s.m8182b().m8317g(), "myoffer_bg_shake_thumb_hint", "drawable"));
        int iM14640a2 = C5202p.m14640a(getContext(), 6.0f);
        int iM14640a3 = C5202p.m14640a(getContext(), 12.0f);
        this.f14312m.setPadding(iM14640a3, iM14640a2, iM14640a3, iM14640a2);
        this.f14311l = new FrameLayout(getContext());
        this.f14311l.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f14311l.addView(imageView);
        this.f14311l.addView(this.f14154a);
        this.f14311l.addView(this.f14312m);
        addView(this.f14311l);
    }

    /* JADX INFO: renamed from: a */
    private void m11179a(View view) {
        int iM14640a = C5202p.m14640a(getContext(), 88.0f);
        int color = Color.parseColor("#99262626");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(iM14640a);
        view.setBackgroundDrawable(gradientDrawable);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseShakeView
    public void setShakeSetting(AbstractC4683y abstractC4683y, int i) {
        super.setShakeSetting(abstractC4683y, i);
        if (this.f14312m != null) {
            if (!TextUtils.isEmpty(this.f14160g)) {
                this.f14312m.setText(this.f14160g);
                return;
            }
            TextView textView = this.f14312m;
            Context context = getContext();
            textView.setText((i == 1 || i == 4) ? C5202p.m14641a(context, "myoffer_shake_full_title_download_type", "string") : C5202p.m14641a(context, "myoffer_shake_full_title", "string"));
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        try {
            FrameLayout frameLayout = this.f14311l;
            if (frameLayout != null) {
                frameLayout.setOnClickListener(onClickListener);
            }
        } catch (Throwable unused) {
        }
    }
}
