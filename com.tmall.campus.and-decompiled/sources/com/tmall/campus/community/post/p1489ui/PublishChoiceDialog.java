package com.tmall.campus.community.post.p1489ui;

import android.content.DialogInterface;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PublishChoiceDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0004R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR2\u0010 \u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PublishChoiceDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "", "initView", "()V", "", "getDialogLayoutId", "()I", "Landroid/content/DialogInterface;", MUSConstants.ARIA_ROLE_DIALOG, "onDismiss", "(Landroid/content/DialogInterface;)V", "", "canCancelableOutside", "()Z", "initAnim", "startEnterAnimation", "initPAGView", "Landroid/widget/ImageView;", "ivNormalPost", "Landroid/widget/ImageView;", "ivSecondHandPost", "Landroid/view/View;", "viewNormalPost", "Landroid/view/View;", "viewSecondHandPost", "Lorg/libpag/PAGView;", "pagClose", "Lorg/libpag/PAGView;", "dismissResult", "Ljava/lang/Boolean;", "Lkotlin/Function1;", "onDialogDismissListener", "Lkotlin/jvm/functions/Function1;", "getOnDialogDismissListener", "()Lkotlin/jvm/functions/Function1;", "setOnDialogDismissListener", "(Lkotlin/jvm/functions/Function1;)V", "<init>", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PublishChoiceDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public Boolean dismissResult;
    public ImageView ivNormalPost;
    public ImageView ivSecondHandPost;

    @Nullable
    public Function1<? super Boolean, Unit> onDialogDismissListener;
    public PAGView pagClose;
    public View viewNormalPost;
    public View viewSecondHandPost;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean canCancelableOutside() {
        return true;
    }

    public final void setOnDialogDismissListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onDialogDismissListener = function1;
    }

    /* JADX INFO: compiled from: PublishChoiceDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PublishChoiceDialog$Companion;", "", "()V", "PAG_CLOSE", "", "newInstance", "Lcom/tmall/campus/community/post/ui/PublishChoiceDialog;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PublishChoiceDialog newInstance() {
            return new PublishChoiceDialog();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.view_normal_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewNormalPost = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.view_second_hand_trade);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.viewSecondHandPost = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.iv_normal_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivNormalPost = (ImageView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.iv_second_hand_trade);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivSecondHandPost = (ImageView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R$id.pag_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.pagClose = (PAGView) viewFindViewById5;
        initPAGView();
        initAnim();
        View view = this.viewNormalPost;
        PAGView pAGView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewNormalPost");
            view = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PublishChoiceDialog$initView$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.dismissResult = Boolean.TRUE;
                this.this$0.dismiss();
            }
        });
        View view2 = this.viewSecondHandPost;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewSecondHandPost");
            view2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PublishChoiceDialog$initView$1$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.dismissResult = Boolean.FALSE;
                this.this$0.dismiss();
            }
        });
        PAGView pAGView2 = this.pagClose;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagClose");
        } else {
            pAGView = pAGView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(pAGView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.PublishChoiceDialog$initView$1$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.dismissResult = null;
                this.this$0.dismiss();
            }
        });
    }

    public final void initAnim() {
        float dimens = Resource.getDimens(R$dimen.dp_65);
        ImageView imageView = this.ivNormalPost;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNormalPost");
            imageView = null;
        }
        imageView.setTranslationY(dimens);
        ImageView imageView3 = this.ivNormalPost;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNormalPost");
            imageView3 = null;
        }
        imageView3.setAlpha(0.0f);
        ImageView imageView4 = this.ivSecondHandPost;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSecondHandPost");
            imageView4 = null;
        }
        imageView4.setTranslationY(dimens);
        ImageView imageView5 = this.ivSecondHandPost;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSecondHandPost");
        } else {
            imageView2 = imageView5;
        }
        imageView2.setAlpha(0.0f);
        getRootView().post(new Runnable() { // from class: com.tmall.campus.community.post.ui.PublishChoiceDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PublishChoiceDialog.initAnim$lambda$1(this.f$0);
            }
        });
    }

    public static final void initAnim$lambda$1(PublishChoiceDialog this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startEnterAnimation();
    }

    public final void startEnterAnimation() {
        ImageView imageView = this.ivNormalPost;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNormalPost");
            imageView = null;
        }
        imageView.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        ImageView imageView3 = this.ivSecondHandPost;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSecondHandPost");
        } else {
            imageView2 = imageView3;
        }
        imageView2.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(100L).setInterpolator(new DecelerateInterpolator()).start();
    }

    public final void initPAGView() {
        PAGView pAGView = this.pagClose;
        PAGView pAGView2 = null;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagClose");
            pAGView = null;
        }
        pAGView.setPath("assets://pag/publish_choice_close.pag");
        PAGView pAGView3 = this.pagClose;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagClose");
            pAGView3 = null;
        }
        pAGView3.setRepeatCount(1);
        PAGView pAGView4 = this.pagClose;
        if (pAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagClose");
        } else {
            pAGView2 = pAGView4;
        }
        PAGViewExtensionsKt.safePlay(pAGView2);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_publish_choice;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super Boolean, Unit> function1 = this.onDialogDismissListener;
        if (function1 != null) {
            function1.invoke(this.dismissResult);
        }
    }
}
