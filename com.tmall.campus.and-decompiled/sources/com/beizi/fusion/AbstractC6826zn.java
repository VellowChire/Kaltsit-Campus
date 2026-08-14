package com.beizi.fusion;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.beizi.fusion.zn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6826zn {
    /* JADX INFO: renamed from: a */
    public static void m26387a(View view, String str, int i, String str2, int i2) {
        view.setBackground(m26385a(str, i, str2, i2));
    }

    /* JADX INFO: renamed from: a */
    public static void m26388a(View view, String str, int i, String str2, float[] fArr) {
        view.setBackground(m26386a(str, i, str2, fArr));
    }

    /* JADX INFO: renamed from: a */
    private static Drawable m26385a(String str, int i, String str2, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (!TextUtils.isEmpty(str) && str.startsWith("#")) {
            gradientDrawable.setColor(Color.parseColor(str));
        } else {
            gradientDrawable.setColor(Color.parseColor("#00000000"));
        }
        if (i2 > 0) {
            gradientDrawable.setCornerRadius(i2);
        }
        if (i > 0 && !TextUtils.isEmpty(str2) && str2.startsWith("#")) {
            gradientDrawable.setStroke(i, Color.parseColor(str2));
        }
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    private static Drawable m26386a(String str, int i, String str2, float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (!TextUtils.isEmpty(str) && str.startsWith("#")) {
            gradientDrawable.setColor(Color.parseColor(str));
        } else {
            gradientDrawable.setColor(Color.parseColor("#00000000"));
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            float f = fArr[i2];
            if (f >= 0.0f) {
                fArr2[i2] = f;
            } else {
                fArr2[i2] = 0.0f;
            }
        }
        gradientDrawable.setCornerRadii(fArr2);
        if (i > 0 && !TextUtils.isEmpty(str2) && str2.startsWith("#")) {
            gradientDrawable.setStroke(i, Color.parseColor(str2));
        }
        return gradientDrawable;
    }
}
