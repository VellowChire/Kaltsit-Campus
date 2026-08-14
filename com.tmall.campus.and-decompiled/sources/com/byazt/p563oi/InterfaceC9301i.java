package com.byazt.p563oi;

import android.view.View;

/* JADX INFO: renamed from: com.byazt.oi.i */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9301i {
    boolean onNestedFling(View view, float f, float f2, boolean z);

    boolean onNestedPreFling(View view, float f, float f2);

    void onNestedPreScroll(View view, int i, int i2, int[] iArr);

    void onNestedScroll(View view, int i, int i2, int i3, int i4);

    void onNestedScrollAccepted(View view, View view2, int i);

    boolean onStartNestedScroll(View view, View view2, int i);

    void onStopNestedScroll(View view);
}
