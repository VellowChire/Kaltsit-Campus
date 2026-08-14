package com.kwad.components.p890ad.splashscreen.p970e;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.e.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13497c {
    /* JADX INFO: renamed from: a */
    public static void m62316a(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i2 >= 0) {
                marginLayoutParams.bottomMargin = C14445a.m66635a(view.getContext(), i2);
            }
            marginLayoutParams.leftMargin = C14445a.m66635a(view.getContext(), 16.0f);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m62317a(Context context, int i, int i2) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i3 = displayMetrics.widthPixels;
        int i4 = displayMetrics.heightPixels;
        int iM66635a = C14445a.m66635a(context, 10.0f);
        return Math.abs(i - i3) <= iM66635a && Math.abs(i2 - i4) <= iM66635a;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m62315A(@NonNull AdInfo adInfo) {
        return adInfo.adSplashInfo.skipButtonPosition == 0;
    }
}
