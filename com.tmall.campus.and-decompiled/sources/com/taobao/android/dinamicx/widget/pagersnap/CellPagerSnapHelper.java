package com.taobao.android.dinamicx.widget.pagersnap;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class CellPagerSnapHelper extends PagerSnapHelper {

    @Nullable
    private CellPagerSnapOrientationHelper mMyHorizontalHelper;

    @Nullable
    private CellPagerSnapOrientationHelper mMyVerticalHelper;

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    @Nullable
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(layoutManager, view, getCellPagerSnapHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = distanceToCenter(layoutManager, view, getCellPagerSnapVerticalHelper(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public int distanceToCenter(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view, OrientationHelper orientationHelper) {
        int end;
        int decoratedStart = orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) / 2);
        if (layoutManager.getClipToPadding()) {
            end = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
        } else {
            end = (orientationHelper.getEnd() / 2) - ((orientationHelper.getEnd() - orientationHelper.getDecoratedMeasurement(view)) / 2);
        }
        int i = decoratedStart - end;
        if (Math.abs(i) > 1) {
            return i;
        }
        return 0;
    }

    @NonNull
    public OrientationHelper getCellPagerSnapVerticalHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
        CellPagerSnapOrientationHelper cellPagerSnapOrientationHelper = this.mMyVerticalHelper;
        if (cellPagerSnapOrientationHelper == null || cellPagerSnapOrientationHelper.getLayoutManager() != layoutManager) {
            this.mMyVerticalHelper = CellPagerSnapOrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.mMyVerticalHelper.getOrientationHelper();
    }

    @NonNull
    public OrientationHelper getCellPagerSnapHorizontalHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
        CellPagerSnapOrientationHelper cellPagerSnapOrientationHelper = this.mMyHorizontalHelper;
        if (cellPagerSnapOrientationHelper == null || cellPagerSnapOrientationHelper.getLayoutManager() != layoutManager) {
            this.mMyHorizontalHelper = CellPagerSnapOrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.mMyHorizontalHelper.getOrientationHelper();
    }
}
