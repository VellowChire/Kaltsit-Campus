package com.tmall.campus.p1499ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StateLayoutVH.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000f2\u00020\u00012\u00020\u0002:\u0001\u000fB#\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ui/adapter/StateLayoutVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Landroid/view/View;", "stateView", "", "changeStateView", "(Landroid/view/View;)V", "Landroid/widget/FrameLayout;", "stateLayout", "Landroid/widget/FrameLayout;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/widget/FrameLayout;)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class StateLayoutVH extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public final FrameLayout stateLayout;

    public /* synthetic */ StateLayoutVH(ViewGroup viewGroup, View view, FrameLayout frameLayout, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            INSTANCE.setStateView(frameLayout, view);
        }
        this(viewGroup, view, frameLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateLayoutVH(@NotNull ViewGroup parent, @Nullable View view, @NotNull FrameLayout stateLayout) {
        super(stateLayout);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(stateLayout, "stateLayout");
        this.stateLayout = stateLayout;
    }

    public final void changeStateView(@Nullable View stateView) {
        INSTANCE.setStateView(this.stateLayout, stateView);
    }

    /* JADX INFO: compiled from: StateLayoutVH.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/adapter/StateLayoutVH$Companion;", "", "()V", "setStateView", "", "rootView", "Landroid/view/ViewGroup;", "stateView", "Landroid/view/View;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void setStateView(ViewGroup rootView, View stateView) {
            if (stateView == null) {
                rootView.removeAllViews();
                return;
            }
            if (rootView.getChildCount() == 1 && Intrinsics.areEqual(rootView.getChildAt(0), stateView)) {
                return;
            }
            ViewParent parent = stateView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(stateView);
            }
            if (stateView.getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                stateView.setLayoutParams(layoutParams);
            } else {
                if (stateView.getLayoutParams().height == -1) {
                    rootView.getLayoutParams().height = -1;
                } else {
                    rootView.getLayoutParams().height = -2;
                }
                if (stateView.getLayoutParams().width == -1) {
                    rootView.getLayoutParams().width = -1;
                } else {
                    rootView.getLayoutParams().width = -2;
                }
            }
            rootView.removeAllViews();
            rootView.addView(stateView);
        }
    }
}
