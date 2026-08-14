package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ali.user.open.core.context.KernelContext;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: MainRefreshHeader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\"H\u0016J \u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nH\u0016J \u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nH\u0016J0\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\"2\u0006\u00103\u001a\u00020)2\u0006\u0010\f\u001a\u00020\n2\u0006\u00104\u001a\u00020\n2\u0006\u00100\u001a\u00020\nH\u0016J \u00105\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u00104\u001a\u00020\n2\u0006\u00100\u001a\u00020\nH\u0016J \u00106\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\nH\u0016J \u00107\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u001bH\u0016J\u0014\u00109\u001a\u00020\u000f2\n\u0010:\u001a\u00020;\"\u00020\nH\u0016J\u000e\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u0015R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/MainRefreshHeader;", "Landroid/widget/LinearLayout;", "Lcom/scwang/smart/refresh/layout/api/RefreshHeader;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TypedValues.CycleType.S_WAVE_OFFSET, "onScrollDistanceListener", "Lkotlin/Function2;", "", "getOnScrollDistanceListener", "()Lkotlin/jvm/functions/Function2;", "setOnScrollDistanceListener", "(Lkotlin/jvm/functions/Function2;)V", "onScrollStateChangedListener", "", "getOnScrollStateChangedListener", "setOnScrollStateChangedListener", "refreshPagView", "Lorg/libpag/PAGView;", "state", "Lcom/scwang/smart/refresh/layout/constant/RefreshState;", "getSpinnerStyle", "Lcom/scwang/smart/refresh/layout/constant/SpinnerStyle;", "getView", "Landroid/view/View;", "initView", "isSupportHorizontalDrag", "", DAttrConstant.VIEW_EVENT_FINISH, "refreshLayout", "Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "success", "onHorizontalDrag", "percentX", "", "offsetX", "offSetMax", "onInitialized", KernelContext.TAG, "Lcom/scwang/smart/refresh/layout/api/RefreshKernel;", "height", "extendHeight", "onMoving", "isDragging", "percent", "headerHeight", "onReleased", "onStartAnimator", "onStateChanged", "refreshState", "setPrimaryColors", "colors", "", "setRefreshPagPath", FileProvider.ATTR_PATH, "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainRefreshHeader extends LinearLayout implements RefreshHeader {
    public int offset;

    @Nullable
    public Function2<? super Integer, ? super Integer, Unit> onScrollDistanceListener;

    @Nullable
    public Function2<? super String, ? super Integer, Unit> onScrollStateChangedListener;
    public PAGView refreshPagView;

    @Nullable
    public RefreshState state;

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public boolean isSupportHorizontalDrag() {
        return false;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(@NotNull RefreshLayout refreshLayout, boolean success) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onHorizontalDrag(float percentX, int offsetX, int offSetMax) {
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onInitialized(@NotNull RefreshKernel kernel, int height, int extendHeight) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onStartAnimator(@NotNull RefreshLayout refreshLayout, int height, int extendHeight) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void setPrimaryColors(@NotNull int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    @Nullable
    public final Function2<Integer, Integer, Unit> getOnScrollDistanceListener() {
        return this.onScrollDistanceListener;
    }

    public final void setOnScrollDistanceListener(@Nullable Function2<? super Integer, ? super Integer, Unit> function2) {
        this.onScrollDistanceListener = function2;
    }

    @Nullable
    public final Function2<String, Integer, Unit> getOnScrollStateChangedListener() {
        return this.onScrollStateChangedListener;
    }

    public final void setOnScrollStateChangedListener(@Nullable Function2<? super String, ? super Integer, Unit> function2) {
        this.onScrollStateChangedListener = function2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainRefreshHeader(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainRefreshHeader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainRefreshHeader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewFindViewById = LayoutInflater.from(context).inflate(R$layout.header_refresh_loading, (ViewGroup) this, true).findViewById(R$id.pag_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        PAGView pAGView = (PAGView) viewFindViewById;
        this.refreshPagView = pAGView;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshPagView");
            pAGView = null;
        }
        pAGView.setRepeatCount(-1);
    }

    public final void setRefreshPagPath(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        PAGView pAGView = this.refreshPagView;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshPagView");
            pAGView = null;
        }
        pAGView.setPath(path);
    }

    @Override // com.scwang.smart.refresh.layout.listener.OnStateChangedListener
    public void onStateChanged(@NotNull RefreshLayout refreshLayout, @NotNull RefreshState state, @NotNull RefreshState refreshState) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(refreshState, "refreshState");
        this.state = state;
        Function2<? super String, ? super Integer, Unit> function2 = this.onScrollStateChangedListener;
        if (function2 != null) {
            function2.mo86887invoke(state.name(), Integer.valueOf(this.offset));
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NotNull
    public SpinnerStyle getSpinnerStyle() {
        SpinnerStyle Translate = SpinnerStyle.Translate;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onMoving(boolean isDragging, float percent, int offset, int headerHeight, int extendHeight) {
        Function2<? super Integer, ? super Integer, Unit> function2;
        try {
            this.offset = offset;
            float f = offset / extendHeight;
            if (isDragging) {
                PAGView pAGView = this.refreshPagView;
                if (pAGView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("refreshPagView");
                    pAGView = null;
                }
                pAGView.setProgress(f);
            }
            if (this.state == RefreshState.Loading || (function2 = this.onScrollDistanceListener) == null) {
                return;
            }
            function2.mo86887invoke(Integer.valueOf(offset), Integer.valueOf(headerHeight));
        } catch (Exception unused) {
        }
    }

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    public void onReleased(@NotNull RefreshLayout refreshLayout, int headerHeight, int extendHeight) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Log.d("MainRefreshHeader", "onReleased: headerHeight: " + headerHeight + " extendHeight: " + extendHeight);
        PAGView pAGView = this.refreshPagView;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshPagView");
            pAGView = null;
        }
        PAGViewExtensionsKt.safePlay(pAGView);
    }
}
