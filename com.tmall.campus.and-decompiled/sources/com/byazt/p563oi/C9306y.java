package com.byazt.p563oi;

import android.view.View;
import android.view.ViewParent;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.oi.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1576, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C9306y {
    /* JADX INFO: renamed from: vf */
    public static boolean m43977vf(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof InterfaceC9305w) {
            return ((InterfaceC9305w) viewParent).mo43970vf(view, view2, i, i2);
        }
        if (i2 != 0) {
            return false;
        }
        try {
            return viewParent.onStartNestedScroll(view, view2, i);
        } catch (AbstractMethodError e) {
            C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m43971a(ViewParent viewParent, View view, View view2, int i, int i2) {
        if ((viewParent instanceof InterfaceC9305w) || i2 != 0) {
            return;
        }
        try {
            viewParent.onNestedScrollAccepted(view, view2, i);
        } catch (AbstractMethodError e) {
            C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43972vf(ViewParent viewParent, View view, int i) {
        if ((viewParent instanceof InterfaceC9305w) || i != 0) {
            return;
        }
        try {
            viewParent.onStopNestedScroll(view);
        } catch (AbstractMethodError e) {
            C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43973vf(ViewParent viewParent, View view, int i, int i2, int i3, int i4, int i5) {
        if ((viewParent instanceof InterfaceC9305w) || i5 != 0) {
            return;
        }
        try {
            viewParent.onNestedScroll(view, i, i2, i3, i4);
        } catch (AbstractMethodError e) {
            C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43974vf(ViewParent viewParent, View view, int i, int i2, int[] iArr, int i3) {
        if (viewParent instanceof InterfaceC9305w) {
            ((InterfaceC9305w) viewParent).mo43969vf(view, i, i2, iArr, i3);
            return;
        }
        if (i3 == 0) {
            try {
                viewParent.onNestedPreScroll(view, i, i2, iArr);
            } catch (AbstractMethodError e) {
                C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43976vf(ViewParent viewParent, View view, float f, float f2, boolean z) {
        try {
            return viewParent.onNestedFling(view, f, f2, z);
        } catch (AbstractMethodError e) {
            C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43975vf(ViewParent viewParent, View view, float f, float f2) {
        try {
            return viewParent.onNestedPreFling(view, f, f2);
        } catch (AbstractMethodError e) {
            C8826qa.m41128t("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }
}
