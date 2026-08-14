package com.kwad.components.core.p1037t;

import android.R;
import android.app.Activity;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15578bd;
import com.p1574uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.kwad.components.core.t.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13961d {
    /* JADX INFO: renamed from: wJ */
    public static boolean m64693wJ() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m64689a(@NonNull Activity activity, int i, boolean z) {
        m64690a(activity, 0, true, true);
    }

    /* JADX INFO: renamed from: a */
    public static void m64690a(@NonNull Activity activity, int i, boolean z, boolean z2) {
        if (m64693wJ()) {
            m64692b(activity, i, z);
            if (z2) {
                return;
            }
            activity.findViewById(R.id.content).setPadding(0, C14445a.getStatusBarHeight(activity), 0, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m64692b(@NonNull Activity activity, int i, boolean z) {
        int i2;
        Window window = activity.getWindow();
        if (z) {
            window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
            window.addFlags(Integer.MIN_VALUE);
            if (C15578bd.m71077Wb()) {
                m64691a(activity, true);
            } else if (C15578bd.m71078Wc()) {
                C13973p.m64732b(activity, true);
            }
            i2 = 9472;
        } else {
            i2 = LogType.UNEXP_ANR;
        }
        window.getDecorView().setSystemUiVisibility(i2);
        window.setStatusBarColor(i);
        window.setNavigationBarColor(window.getNavigationBarColor());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64691a(@NonNull Activity activity, boolean z) {
        try {
            Integer num = (Integer) C15547ab.m70800au("android.view.MiuiWindowManager$LayoutParams", "EXTRA_FLAG_STATUS_BAR_DARK_MODE");
            num.intValue();
            C15547ab.callMethod(activity.getWindow(), "setExtraFlags", num, num);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
