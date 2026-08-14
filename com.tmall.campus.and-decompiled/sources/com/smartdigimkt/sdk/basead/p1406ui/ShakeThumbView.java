package com.smartdigimkt.sdk.basead.p1406ui;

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
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class ShakeThumbView extends BaseShakeView {

    /* JADX INFO: renamed from: m */
    public FrameLayout f69404m;

    /* JADX INFO: renamed from: n */
    public TextView f69405n;

    public ShakeThumbView(Context context) {
        super(context);
    }

    private void setBgDrawable(View view) {
        int iM78321a = AbstractC19247k.m78321a(getContext(), 88.0f);
        int color = Color.parseColor("#99262626");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(iM78321a);
        view.setBackgroundDrawable(gradientDrawable);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public final void mo77777a() {
        setOrientation(1);
        setGravity(1);
        View imageView = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AbstractC19247k.m78321a(getContext(), 80.0f), AbstractC19247k.m78321a(getContext(), 80.0f));
        layoutParams.gravity = 49;
        imageView.setLayoutParams(layoutParams);
        setBgDrawable(imageView);
        this.f69138a = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(AbstractC19247k.m78321a(getContext(), 48.0f), AbstractC19247k.m78321a(getContext(), 48.0f));
        layoutParams2.gravity = 49;
        layoutParams2.topMargin = AbstractC19247k.m78321a(getContext(), 16.0f);
        this.f69138a.setLayoutParams(layoutParams2);
        this.f69405n = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        this.f69405n.setGravity(1);
        this.f69405n.setMaxWidth(AbstractC19247k.m78321a(getContext(), 124.0f));
        this.f69405n.setMaxLines(2);
        this.f69405n.setEllipsize(TextUtils.TruncateAt.END);
        layoutParams3.gravity = 49;
        layoutParams3.topMargin = AbstractC19247k.m78321a(getContext(), 86.0f);
        this.f69405n.setLayoutParams(layoutParams3);
        this.f69405n.setText(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_shake_full_title", "string"));
        this.f69405n.setTextSize(1, 12.0f);
        this.f69405n.setTextColor(-1);
        this.f69405n.setBackgroundResource(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_bg_shake_thumb_hint", "drawable"));
        int iM78321a = AbstractC19247k.m78321a(getContext(), 6.0f);
        int iM78321a2 = AbstractC19247k.m78321a(getContext(), 12.0f);
        this.f69405n.setPadding(iM78321a2, iM78321a, iM78321a2, iM78321a);
        this.f69404m = new FrameLayout(getContext());
        this.f69404m.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f69404m.addView(imageView);
        this.f69404m.addView(this.f69138a);
        this.f69404m.addView(this.f69405n);
        addView(this.f69404m);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        try {
            FrameLayout frameLayout = this.f69404m;
            if (frameLayout != null) {
                frameLayout.setOnClickListener(onClickListener);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    public void setShakeSetting(AbstractC18075d abstractC18075d, int i) {
        super.setShakeSetting(abstractC18075d, i);
        if (this.f69405n != null) {
            if (TextUtils.isEmpty(this.f69145h)) {
                this.f69405n.setText(AbstractC19080z.m77983a(getContext(), i));
            } else {
                this.f69405n.setText(this.f69145h);
            }
        }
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
}
