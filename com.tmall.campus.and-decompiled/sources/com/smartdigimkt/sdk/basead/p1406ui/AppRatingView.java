package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class AppRatingView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final Context f68992a;

    /* JADX INFO: renamed from: b */
    public ArrayList f68993b;

    /* JADX INFO: renamed from: c */
    public int f68994c;

    /* JADX INFO: renamed from: d */
    public int f68995d;

    public AppRatingView(Context context) {
        this(context, null, 0);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setRating(int i) {
        for (int i2 = 0; i2 < this.f68993b.size(); i2++) {
            StarLevelView starLevelView = (StarLevelView) this.f68993b.get(i2);
            if (i2 < i) {
                starLevelView.setState(true);
            } else {
                starLevelView.setState(false);
            }
        }
    }

    public void setStarMargin(int i) {
        this.f68995d = i;
    }

    public void setStarNum(int i) {
        if (this.f68993b == null) {
            this.f68993b = new ArrayList();
        }
        this.f68993b.clear();
        removeAllViews();
        setOrientation(0);
        for (int i2 = 0; i2 < i; i2++) {
            StarLevelView starLevelView = new StarLevelView(getContext());
            int i3 = this.f68994c;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            if (i2 != i - 1) {
                layoutParams.setMargins(0, 0, dip2px(getContext(), this.f68995d), 0);
            }
            starLevelView.setLayoutParams(layoutParams);
            addView(starLevelView);
            this.f68993b.add(starLevelView);
        }
    }

    public void setStarSizeInDp(int i) {
        this.f68994c = dip2px(this.f68992a, i);
    }

    public AppRatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppRatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f68992a = context;
        setStarSizeInDp(17);
        setStarMargin(8);
    }
}
