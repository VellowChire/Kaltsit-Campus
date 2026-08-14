package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import com.beizi.fusion.AbstractC6318jn;

/* JADX INFO: renamed from: com.beizi.fusion.xn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6770xn {
    /* JADX INFO: renamed from: a */
    public static void m25743a(Context context, View view, String str, int i, String str2, int i2) {
        view.setBackground(m25742a(context, str, i, str2, i2));
    }

    /* JADX INFO: renamed from: a */
    private static Drawable m25742a(Context context, String str, int i, String str2, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (AbstractC6531qo.m24040d(str)) {
            gradientDrawable.setColor(Color.parseColor(str));
        } else {
            gradientDrawable.setColor(0);
        }
        if (i2 > 0) {
            gradientDrawable.setCornerRadius(AbstractC6318jn.a.m22449a(context, i2));
        }
        if (i > 0 && AbstractC6531qo.m24040d(str2)) {
            gradientDrawable.setStroke(AbstractC6318jn.a.m22449a(context, i), Color.parseColor(str2));
        }
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: a */
    public static int m25741a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (AbstractC6531qo.m24042f(str)) {
            return (int) (i * AbstractC6531qo.m24047k(str));
        }
        return AbstractC6531qo.m24045i(str);
    }
}
