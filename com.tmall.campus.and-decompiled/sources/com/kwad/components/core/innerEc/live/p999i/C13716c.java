package com.kwad.components.core.innerEc.live.p999i;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15578bd;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.i.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13716c {

    /* JADX INFO: renamed from: XK */
    private static final CharSequence f59163XK = "navigationBarBackground";

    /* JADX INFO: renamed from: XL */
    public static final Float f59164XL = Float.valueOf(263.0f);

    /* JADX INFO: renamed from: XM */
    public static final Float f59165XM = Float.valueOf(201.5f);

    /* JADX INFO: renamed from: XN */
    private static int f59166XN = C15554ai.m70864VA();

    /* JADX INFO: renamed from: XO */
    private static int f59167XO;

    /* JADX INFO: renamed from: XP */
    private static int f59168XP;

    /* JADX INFO: renamed from: ay */
    public static int m63755ay(Context context) {
        return C14445a.m66635a(context, 20.0f);
    }

    /* JADX INFO: renamed from: b */
    public static int m63757b(Context context, boolean z) {
        if (f59167XO == 0) {
            f59167XO = C14445a.m66647bE(context).y;
        }
        return f59167XO;
    }

    /* JADX INFO: renamed from: bc */
    public static void m63758bc(int i) {
        if (i == f59166XN) {
            return;
        }
        f59166XN = i;
        C15554ai.m70947fW(i);
    }

    /* JADX INFO: renamed from: sK */
    public static int m63760sK() {
        return f59166XN;
    }

    /* JADX INFO: renamed from: c */
    public static int m63759c(Context context, boolean z) {
        return C14445a.m66635a(context, f59164XL.floatValue());
    }

    /* JADX INFO: renamed from: az */
    public static int m63756az(Context context) {
        if (f59168XP == 0) {
            f59168XP = C14445a.m66645bC(context).y;
            int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                f59168XP = context.getResources().getDimensionPixelSize(identifier);
            }
        }
        return f59168XP;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m63754a(Context context, Window window, int[] iArr) {
        if (C15578bd.m71078Wc()) {
            return C14445a.m66645bC(context).y > 0;
        }
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && childAt.getId() != -1) {
                if (TextUtils.equals(f59163XK, context.getResources().getResourceEntryName(childAt.getId())) && childAt.getVisibility() == 0) {
                    iArr[0] = childAt.getHeight();
                    return true;
                }
            }
        }
        return false;
    }
}
