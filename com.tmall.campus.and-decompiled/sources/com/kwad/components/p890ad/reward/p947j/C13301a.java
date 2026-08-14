package com.kwad.components.p890ad.reward.p947j;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.j.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13301a {
    /* JADX INFO: renamed from: a */
    public static int m61166a(Activity activity) {
        TextView textViewM61169g;
        if (activity != null && !activity.isFinishing()) {
            View viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
            if ((viewFindViewById instanceof ViewGroup) && (textViewM61169g = m61169g((ViewGroup) viewFindViewById)) != null) {
                return m61168b(textViewM61169g);
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    private static TextView m61169g(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                TextView textViewM61169g = m61169g((ViewGroup) childAt);
                if (textViewM61169g != null) {
                    return textViewM61169g;
                }
            } else if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (m61167a(textView)) {
                    return textView;
                }
            } else {
                continue;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m61167a(TextView textView) {
        return textView != null && "topBarCallLabel".equals(textView.getContentDescription());
    }

    @SuppressLint({"InternalInsetResource"})
    /* JADX INFO: renamed from: b */
    private static int m61168b(TextView textView) {
        if (textView == null) {
            return -1;
        }
        int[] iArr = new int[2];
        textView.getLocationOnScreen(iArr);
        return iArr[1];
    }
}
