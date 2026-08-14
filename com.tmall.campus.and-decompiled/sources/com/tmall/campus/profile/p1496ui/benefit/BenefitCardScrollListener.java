package com.tmall.campus.profile.p1496ui.benefit;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.profile.p1496ui.benefit.BenefitAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BenefitCardScrollListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitCardScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "narrowWidth", "", "wideWidth", "transitionDistance", "halfItemMargin", "(IIII)V", "onScrolled", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "dy", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BenefitCardScrollListener extends RecyclerView.OnScrollListener {
    public final int halfItemMargin;
    public final int narrowWidth;
    public final int transitionDistance;
    public final int wideWidth;

    public BenefitCardScrollListener(int i, int i2, int i3, int i4) {
        this.narrowWidth = i;
        this.wideWidth = i2;
        this.transitionDistance = i3;
        this.halfItemMargin = i4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || this.transitionDistance == 0) {
            return;
        }
        int childCount = layoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = layoutManager.getChildAt(i);
            if (childAt != null) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
                BenefitAdapter.BaseViewHolder baseViewHolder = childViewHolder instanceof BenefitAdapter.BaseViewHolder ? (BenefitAdapter.BaseViewHolder) childViewHolder : null;
                if (baseViewHolder != null) {
                    float fCoerceIn = RangesKt___RangesKt.coerceIn(1.0f - ((childAt.getLeft() - (layoutManager.getPaddingLeft() + this.halfItemMargin)) / this.transitionDistance), 0.0f, 1.0f);
                    int i2 = this.wideWidth;
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(this.narrowWidth + ((i2 - r5) * fCoerceIn));
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams.width != iRoundToInt) {
                        marginLayoutParams.width = iRoundToInt;
                        childAt.setLayoutParams(marginLayoutParams);
                    }
                    baseViewHolder.updateTransition(fCoerceIn);
                }
            }
        }
    }
}
