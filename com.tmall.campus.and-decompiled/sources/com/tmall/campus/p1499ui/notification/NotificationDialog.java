package com.tmall.campus.p1499ui.notification;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$anim;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$style;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NotificationDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0018H\u0016J\u0012\u0010+\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010,\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010-\u001a\u00020(2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020(H\u0002R#\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u001c\u001a\n \r*\u0004\u0018\u00010\u00180\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0011\u001a\u0004\b\u001d\u0010\u001aR#\u0010\u001f\u001a\n \r*\u0004\u0018\u00010 0 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0011\u001a\u0004\b!\u0010\"R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010$\u001a\n \r*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0011\u001a\u0004\b%\u0010\u0015¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/ui/notification/NotificationDialog;", "Landroid/app/Dialog;", "Landroid/view/animation/Animation$AnimationListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "iconResId", "", "title", "", "content", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V", "container", "Landroid/view/View;", "kotlin.jvm.PlatformType", "getContainer", "()Landroid/view/View;", "container$delegate", "Lkotlin/Lazy;", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "contentTv$delegate", Constant.LOGIN_ACTIVITY_ENTER_ANIM, "Landroid/view/animation/Animation;", "getEnterAnim", "()Landroid/view/animation/Animation;", "enterAnim$delegate", Constant.LOGIN_ACTIVITY_EXIT_ANIM, "getExitAnim", "exitAnim$delegate", "iconIv", "Landroid/widget/ImageView;", "getIconIv", "()Landroid/widget/ImageView;", "iconIv$delegate", "titleTv", "getTitleTv", "titleTv$delegate", "dismiss", "", "onAnimationEnd", "animation", "onAnimationRepeat", "onAnimationStart", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NotificationDialog extends Dialog implements Animation.AnimationListener {

    /* JADX INFO: renamed from: container$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy container;

    @NotNull
    public final String content;

    /* JADX INFO: renamed from: contentTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy contentTv;

    /* JADX INFO: renamed from: enterAnim$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy enterAnim;

    /* JADX INFO: renamed from: exitAnim$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy exitAnim;

    /* JADX INFO: renamed from: iconIv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy iconIv;
    public final int iconResId;

    @NotNull
    public final String title;

    /* JADX INFO: renamed from: titleTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleTv;

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(@Nullable Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(@Nullable Animation animation) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationDialog(@NotNull final Context context, int i, @NotNull String title, @NotNull String content) {
        super(context, R$style.dialog_notification_top);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.iconResId = i;
        this.title = title;
        this.content = content;
        this.container = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.ui.notification.NotificationDialog$container$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                return this.this$0.findViewById(R$id.container);
            }
        });
        this.titleTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.ui.notification.NotificationDialog$titleTv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.tv_title);
            }
        });
        this.contentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.ui.notification.NotificationDialog$contentTv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.tv_content);
            }
        });
        this.iconIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.ui.notification.NotificationDialog$iconIv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R$id.icon_iv);
            }
        });
        this.enterAnim = LazyKt__LazyJVMKt.lazy(new Function0<Animation>() { // from class: com.tmall.campus.ui.notification.NotificationDialog$enterAnim$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Animation invoke() {
                return AnimationUtils.loadAnimation(context, R$anim.dialog_notification_enter);
            }
        });
        this.exitAnim = LazyKt__LazyJVMKt.lazy(new Function0<Animation>() { // from class: com.tmall.campus.ui.notification.NotificationDialog$exitAnim$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Animation invoke() {
                return AnimationUtils.loadAnimation(context, R$anim.dialog_notification_exit);
            }
        });
    }

    public final View getContainer() {
        return (View) this.container.getValue();
    }

    public final TextView getTitleTv() {
        return (TextView) this.titleTv.getValue();
    }

    public final TextView getContentTv() {
        return (TextView) this.contentTv.getValue();
    }

    public final ImageView getIconIv() {
        return (ImageView) this.iconIv.getValue();
    }

    public final Animation getEnterAnim() {
        return (Animation) this.enterAnim.getValue();
    }

    public final Animation getExitAnim() {
        return (Animation) this.exitAnim.getValue();
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.dialog_notification);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -1;
        }
        if (attributes != null) {
            attributes.flags = 8;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(false);
        setupViews();
    }

    public final void setupViews() {
        getTitleTv().setText(this.title);
        getContentTv().setText(this.content);
        getIconIv().setImageResource(this.iconResId);
        getContainer().startAnimation(getEnterAnim());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        getExitAnim().setAnimationListener(this);
        getContainer().startAnimation(getExitAnim());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(@NotNull Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.dismiss();
        getContainer().clearAnimation();
    }
}
