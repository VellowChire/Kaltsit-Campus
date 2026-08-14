package com.kwad.components.core.p1037t;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.core.t.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C13974q {
    public static boolean isInMultiWindowMode(@Nullable Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            return activity.isInMultiWindowMode();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m64734e(Activity activity) {
        int iM66657g = C14445a.m66657g(activity);
        if (isInMultiWindowMode(activity) && C14445a.m66643bA(activity) - iM66657g < C14445a.m66635a(activity, 100.0f)) {
            iM66657g = C14445a.m66662k(activity);
        }
        return ((float) iM66657g) / ((float) C14445a.m66658h(activity)) < 1.2f;
    }
}
