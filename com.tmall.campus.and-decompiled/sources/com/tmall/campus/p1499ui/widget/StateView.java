package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorRes;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StateView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002/0B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001c\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fJY\u0010\u001d\u001a\u00020\u00132\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u00152\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00152\b\u0010#\u001a\u0004\u0018\u00010\u00152\b\u0010$\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u000eJ\u000e\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0015J\u000e\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0015J\u000e\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u001aJ\u000e\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020.R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/StateView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "errorView", "Lcom/tmall/campus/ui/widget/AbnormalStateView;", "getErrorView", "()Lcom/tmall/campus/ui/widget/AbnormalStateView;", "errorView$delegate", "Lkotlin/Lazy;", "lifeScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "loadingView", "Lcom/tmall/campus/ui/widget/LoadingView;", "getLoadingView", "()Lcom/tmall/campus/ui/widget/LoadingView;", "loadingView$delegate", "bindErrorView", "", RemoteMessageConst.Notification.ICON, "", "message", "Landroid/text/SpannableStringBuilder;", "refresher", "Lcom/tmall/campus/ui/widget/StateView$Refresher;", "", "tip", "bindLifeScope", "bindLoadingView", "pagPath", "loadingContent", "textColor", "bgColor", "pagWidth", "pagHeight", "loadType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getLoadView", "setErrorBackground", "resId", "setLoadingBackground", "setRetryText", "text", AtomString.ATOM_EXT_setState, "state", "Lcom/tmall/campus/ui/widget/StateView$State;", "Refresher", "State", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateView.kt\ncom/tmall/campus/ui/widget/StateView\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,100:1\n35#2:101\n1313#3,2:102\n*S KotlinDebug\n*F\n+ 1 StateView.kt\ncom/tmall/campus/ui/widget/StateView\n*L\n31#1:101\n34#1:102,2\n*E\n"})
public final class StateView extends FrameLayout {

    /* JADX INFO: renamed from: errorView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy errorView;

    @Nullable
    public LifecycleCoroutineScope lifeScope;

    /* JADX INFO: renamed from: loadingView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy loadingView;

    /* JADX INFO: compiled from: StateView.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/StateView$Refresher;", "", "refresh", "", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface Refresher {
        @Nullable
        Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation);
    }

    /* JADX INFO: compiled from: StateView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateView(@NotNull final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.loadingView = LazyKt__LazyJVMKt.lazy(new Function0<LoadingView>() { // from class: com.tmall.campus.ui.widget.StateView$loadingView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoadingView invoke() {
                return new LoadingView(context);
            }
        });
        this.errorView = LazyKt__LazyJVMKt.lazy(new Function0<AbnormalStateView>() { // from class: com.tmall.campus.ui.widget.StateView$errorView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbnormalStateView invoke() {
                return new AbnormalStateView(context);
            }
        });
    }

    private final LoadingView getLoadingView() {
        return (LoadingView) this.loadingView.getValue();
    }

    private final AbnormalStateView getErrorView() {
        return (AbnormalStateView) this.errorView.getValue();
    }

    public final void setState(@NotNull State state) {
        View loadingView;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == State.SUCCESS) {
            ViewExtensionsKt.gone(getLoadingView());
            ViewExtensionsKt.gone(getErrorView());
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            loadingView = getLoadingView();
        } else if (i != 2) {
            return;
        } else {
            loadingView = getErrorView();
        }
        if (indexOfChild(loadingView) == -1) {
            addView(loadingView, -1, -1);
        }
        Iterator<View> it = ViewGroupKt.getChildren(this).iterator();
        while (it.hasNext()) {
            ViewExtensionsKt.gone(it.next());
        }
        ViewExtensionsKt.visible(loadingView);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: StateView.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/StateView$State;", "", "(Ljava/lang/String;I)V", "LOADING", "SUCCESS", "ERROR", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State LOADING = new State("LOADING", 0);
        public static final State SUCCESS = new State("SUCCESS", 1);
        public static final State ERROR = new State("ERROR", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{LOADING, SUCCESS, ERROR};
        }

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i) {
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }
    }

    public final void bindErrorView(int icon, @Nullable String message, @NotNull String tip, @Nullable final Refresher refresher) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        getErrorView().setErrorImage(icon);
        if (refresher != null) {
            getErrorView().setErrorStatus(message);
            getErrorView().setRetryEnable(true);
            getErrorView().setErrorTip(tip);
            getErrorView().setRefreshListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.StateView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StateView.bindErrorView$lambda$1(this.f$0, refresher, view);
                }
            });
            return;
        }
        getErrorView().setErrorTip(tip);
        getErrorView().setRetryEnable(false);
    }

    public static final void bindErrorView$lambda$1(StateView this$0, Refresher refresher, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LifecycleCoroutineScope lifecycleCoroutineScope = this$0.lifeScope;
        if (lifecycleCoroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new StateView$bindErrorView$1$1(refresher, null), 3, null);
        }
    }

    public final void bindErrorView(int icon, @NotNull SpannableStringBuilder message, @Nullable final Refresher refresher) {
        Intrinsics.checkNotNullParameter(message, "message");
        getErrorView().setErrorImage(icon);
        if (refresher != null) {
            getErrorView().setErrorStatus(message);
            getErrorView().setRetryEnable(true);
            getErrorView().setRefreshListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.StateView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StateView.bindErrorView$lambda$2(this.f$0, refresher, view);
                }
            });
        } else {
            getErrorView().setErrorTip(message);
            getErrorView().setRetryEnable(false);
        }
    }

    public static final void bindErrorView$lambda$2(StateView this$0, Refresher refresher, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LifecycleCoroutineScope lifecycleCoroutineScope = this$0.lifeScope;
        if (lifecycleCoroutineScope != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, null, null, new StateView$bindErrorView$2$1(refresher, null), 3, null);
        }
    }

    public final void bindLoadingView(@Nullable String pagPath, @Nullable String loadingContent, @ColorRes @Nullable Integer textColor, @ColorRes @Nullable Integer bgColor, @Nullable Integer pagWidth, @Nullable Integer pagHeight, @Nullable String loadType) {
        getLoadingView().setLoadingConfig(pagPath, loadingContent, textColor, bgColor, pagWidth, pagHeight, loadType);
    }

    public final void bindLifeScope(@Nullable LifecycleCoroutineScope lifeScope) {
        this.lifeScope = lifeScope;
    }

    public final void setLoadingBackground(int resId) {
        getLoadingView().setLoadingViewBackground(resId);
    }

    public final void setErrorBackground(int resId) {
        getErrorView().setErrorBackground(resId);
    }

    public final void setRetryText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getErrorView().setRetryText(text);
    }

    @NotNull
    public final LoadingView getLoadView() {
        return getLoadingView();
    }
}
