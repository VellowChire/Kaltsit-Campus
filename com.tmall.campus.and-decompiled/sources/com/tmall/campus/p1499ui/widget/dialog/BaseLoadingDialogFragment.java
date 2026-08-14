package com.tmall.campus.p1499ui.widget.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$anim;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseLoadingDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\u001a\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tJ\b\u0010\u0015\u001a\u00020\nH\u0016R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/BaseLoadingDialogFragment;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "isAutoClose", "", "Ljava/lang/Boolean;", "ivLoading", "Landroid/widget/ImageView;", "onDialogDismissListener", "Lkotlin/Function1;", "", "title", "", "tvTitle", "Landroid/widget/TextView;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "setOnDialogDismissListener", "listener", "startWork", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BaseLoadingDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Boolean isAutoClose;
    public ImageView ivLoading;

    @Nullable
    public Function1<? super Boolean, Unit> onDialogDismissListener;

    @Nullable
    public String title;
    public TextView tvTitle;

    /* JADX INFO: compiled from: BaseLoadingDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/BaseLoadingDialogFragment$Companion;", "", "()V", "ARG_AUTO_CLOSE", "", "ARG_TITLE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/BaseLoadingDialogFragment;", "title", "isAutoClose", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ BaseLoadingDialogFragment newInstance$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.newInstance(str, z);
        }

        @NotNull
        public final BaseLoadingDialogFragment newInstance(@NotNull String title, boolean isAutoClose) {
            Intrinsics.checkNotNullParameter(title, "title");
            BaseLoadingDialogFragment baseLoadingDialogFragment = new BaseLoadingDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            bundle.putBoolean("auto_close", isAutoClose);
            baseLoadingDialogFragment.setArguments(bundle);
            return baseLoadingDialogFragment;
        }
    }

    @NotNull
    public final BaseLoadingDialogFragment setOnDialogDismissListener(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDialogDismissListener = listener;
        return this;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_base_loading;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.title = arguments != null ? arguments.getString("title") : null;
            Bundle arguments2 = getArguments();
            this.isAutoClose = arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("auto_close")) : null;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        ViewGroup.LayoutParams layoutParams;
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.iv_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivLoading = (ImageView) viewFindViewById2;
        String str = this.title;
        ImageView imageView = null;
        if (str == null || str.length() == 0) {
            TextView textView = this.tvTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView = null;
            }
            textView.setVisibility(8);
            ImageView imageView2 = this.ivLoading;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                imageView2 = null;
            }
            ViewParent parent = imageView2.getParent();
            ConstraintLayout constraintLayout = parent instanceof ConstraintLayout ? (ConstraintLayout) parent : null;
            int dimensionPixelSize = rootView.getResources().getDimensionPixelSize(R$dimen.dp_120);
            if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
                Intrinsics.checkNotNull(layoutParams);
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize;
            }
            ImageView imageView3 = this.ivLoading;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
                imageView3 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.topToBottom = -1;
                layoutParams3.topToTop = 0;
                layoutParams3.bottomToBottom = 0;
                layoutParams3.startToStart = 0;
                layoutParams3.endToEnd = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = 0;
            }
        } else {
            TextView textView2 = this.tvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            textView2.setText(this.title);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(rootView.getContext(), R$anim.anim_loading);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        ImageView imageView4 = this.ivLoading;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
        } else {
            imageView = imageView4;
        }
        imageView.setAnimation(animationLoadAnimation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.BaseLoadingDialogFragment$startWork$1 */
    /* JADX INFO: compiled from: BaseLoadingDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.BaseLoadingDialogFragment$startWork$1", m86453f = "BaseLoadingDialogFragment.kt", m86454i = {}, m86455l = {89}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C229201(Continuation<? super C229201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BaseLoadingDialogFragment.this.new C229201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Function1 function1 = BaseLoadingDialogFragment.this.onDialogDismissListener;
            if (function1 != null) {
                function1.invoke(Boxing.boxBoolean(true));
            }
            BaseLoadingDialogFragment.this.dismiss();
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
        if (Intrinsics.areEqual(this.isAutoClose, Boolean.TRUE)) {
            CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C229201(null), 2, (Object) null);
        }
    }
}
