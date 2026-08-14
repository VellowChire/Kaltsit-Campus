package com.baidu.mobads.sdk.internal.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class AnimateLayoutChangeDetector {

    /* JADX INFO: renamed from: a */
    private static final ViewGroup.MarginLayoutParams f21701a;

    /* JADX INFO: renamed from: b */
    private LinearLayoutManager f21702b;

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f21701a = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public AnimateLayoutChangeDetector(@NonNull LinearLayoutManager linearLayoutManager) {
        this.f21702b = linearLayoutManager;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18628a() {
        return (!m18626b() || this.f21702b.getChildCount() <= 1) && m18627c();
    }

    /* JADX INFO: renamed from: b */
    private boolean m18626b() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int top2;
        int i;
        int bottom;
        int i2;
        int childCount = this.f21702b.getChildCount();
        if (childCount == 0) {
            return true;
        }
        boolean z = this.f21702b.getOrientation() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = this.f21702b.getChildAt(i3);
            if (childAt == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = f21701a;
            }
            int[] iArr2 = iArr[i3];
            if (z) {
                top2 = childAt.getLeft();
                i = marginLayoutParams.leftMargin;
            } else {
                top2 = childAt.getTop();
                i = marginLayoutParams.topMargin;
            }
            iArr2[0] = top2 - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = childAt.getRight();
                i2 = marginLayoutParams.rightMargin;
            } else {
                bottom = childAt.getBottom();
                i2 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new Comparator<int[]>() { // from class: com.baidu.mobads.sdk.internal.widget.AnimateLayoutChangeDetector.1
            @Override // java.util.Comparator
            public int compare(int[] iArr4, int[] iArr5) {
                return iArr4[0] - iArr5[0];
            }
        });
        for (int i4 = 1; i4 < childCount; i4++) {
            if (iArr[i4 - 1][1] != iArr[i4][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i5 = iArr4[1];
        int i6 = iArr4[0];
        return i6 <= 0 && iArr[childCount - 1][1] >= i5 - i6;
    }

    /* JADX INFO: renamed from: c */
    private boolean m18627c() {
        int childCount = this.f21702b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m18625a(this.f21702b.getChildAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m18625a(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m18625a(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
