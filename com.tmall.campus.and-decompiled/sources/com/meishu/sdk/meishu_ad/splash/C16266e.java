package com.meishu.sdk.meishu_ad.splash;

import android.content.Context;
import android.view.View;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.utils.C16099m;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.splash.e */
/* JADX INFO: compiled from: SplashPaddingUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16266e {

    /* JADX INFO: renamed from: a */
    public static int f60827a;

    /* JADX INFO: renamed from: a */
    public static int m72133a(Context context) {
        if (context == null) {
            return 12;
        }
        try {
            if (f60827a <= 0) {
                f60827a = C16099m.m71930a(context);
            }
            return (int) ((((double) f60827a) * 1.8d) / 100.0d);
        } catch (Exception unused) {
            return (int) (context.getResources().getDisplayMetrics().density * 12.0f);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m72135b(Context context) {
        if (context == null) {
            return 12;
        }
        try {
            return ((int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 3.6d)) / 100;
        } catch (Exception unused) {
            return (int) (context.getResources().getDisplayMetrics().density * 12.0f);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m72136c(Context context) {
        if (context == null) {
            return 12;
        }
        try {
            return (context.getResources().getDisplayMetrics().widthPixels * 10) / 100;
        } catch (Exception unused) {
            return (int) (context.getResources().getDisplayMetrics().density * 24.0f);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m72134a(MeishuSplashRootView meishuSplashRootView) {
        View viewFindViewById;
        if (meishuSplashRootView != null) {
            try {
                viewFindViewById = meishuSplashRootView.findViewById(C15841R.id.ms_skipView);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            viewFindViewById = null;
        }
        int iM71931b = (viewFindViewById == null || viewFindViewById.getMeasuredWidth() <= 0) ? 0 : (int) C16099m.m71931b(meishuSplashRootView.getContext(), viewFindViewById.getMeasuredWidth());
        if (iM71931b <= 0) {
            return 36;
        }
        return iM71931b;
    }
}
