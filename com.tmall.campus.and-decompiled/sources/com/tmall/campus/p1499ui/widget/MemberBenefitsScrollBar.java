package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberBenefitsScrollBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002J \u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u001c\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\tR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/MemberBenefitsScrollBar;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "scrollView", "Landroid/widget/HorizontalScrollView;", "slider", "Landroid/view/View;", "computeRecyclerSlide", "", "computeScrollViewSlide", TypedValues.CycleType.S_WAVE_OFFSET, "totalScrollRange", "visibleRange", "doSlide", "horizontalOffset", "initView", "registerDataChangeListener", "setUpWithRecycleView", "setUpWithScrollView", "maxScrollRange", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MemberBenefitsScrollBar extends LinearLayout {

    @Nullable
    public RecyclerView recyclerView;

    @Nullable
    public HorizontalScrollView scrollView;

    @Nullable
    public View slider;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MemberBenefitsScrollBar(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MemberBenefitsScrollBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemberBenefitsScrollBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void initView(Context context) {
        this.slider = LayoutInflater.from(context).inflate(R$layout.view_benefits_scroll_bar, (ViewGroup) this, true).getRootView().findViewById(R$id.view_bar_handle);
        registerDataChangeListener();
    }

    public final void setUpWithRecycleView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.ui.widget.MemberBenefitsScrollBar.setUpWithRecycleView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                MemberBenefitsScrollBar.this.computeRecyclerSlide();
            }
        });
    }

    public final void setUpWithScrollView(@NotNull HorizontalScrollView scrollView, final int maxScrollRange) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.scrollView = scrollView;
        final float screenWidth = DeviceUtils.INSTANCE.getScreenWidth() - (Resource.getDimens(R$dimen.dp_12) * 2);
        scrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.tmall.campus.ui.widget.MemberBenefitsScrollBar$$ExternalSyntheticLambda0
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                MemberBenefitsScrollBar.setUpWithScrollView$lambda$1(this.f$0, maxScrollRange, screenWidth, view, i, i2, i3, i4);
            }
        });
    }

    public static final void setUpWithScrollView$lambda$1(MemberBenefitsScrollBar this$0, int i, float f, View view, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.computeScrollViewSlide(i2, i, (int) f);
    }

    public final void registerDataChangeListener() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.tmall.campus.ui.widget.MemberBenefitsScrollBar.registerDataChangeListener.1
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                super.onChanged();
                MemberBenefitsScrollBar.this.computeRecyclerSlide();
            }
        });
    }

    public final void computeScrollViewSlide(int offset, int totalScrollRange, int visibleRange) {
        int i = totalScrollRange - visibleRange;
        if (offset >= i) {
            doSlide(i, totalScrollRange, visibleRange);
        } else if (offset <= 0) {
            doSlide(0, totalScrollRange, visibleRange);
        } else {
            doSlide(offset, totalScrollRange, visibleRange);
        }
    }

    public final void computeRecyclerSlide() {
        RecyclerView recyclerView = this.recyclerView;
        int iComputeHorizontalScrollRange = recyclerView != null ? recyclerView.computeHorizontalScrollRange() : 0;
        RecyclerView recyclerView2 = this.recyclerView;
        int iComputeHorizontalScrollOffset = recyclerView2 != null ? recyclerView2.computeHorizontalScrollOffset() : 0;
        RecyclerView recyclerView3 = this.recyclerView;
        doSlide(iComputeHorizontalScrollOffset, iComputeHorizontalScrollRange, recyclerView3 != null ? recyclerView3.computeHorizontalScrollExtent() : 0);
    }

    public final void doSlide(int horizontalOffset, int totalScrollRange, int visibleRange) {
        Log.d("BenefitsScrollBar", "doSlide: " + horizontalOffset + ' ' + totalScrollRange + ' ' + visibleRange);
        float f = ((float) horizontalOffset) / ((float) (totalScrollRange - visibleRange));
        int width = getWidth();
        float width2 = f * (width - (this.slider != null ? r5.getWidth() : 0));
        View view = this.slider;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart((int) width2);
        View view2 = this.slider;
        if (view2 == null) {
            return;
        }
        view2.setLayoutParams(layoutParams);
    }
}
