package com.tmall.campus.p1499ui.widget.notification;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.utils.AppInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: PopupNotification.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00017B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b5\u00106J5\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001a\u0010\fR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00102R\u0016\u00104\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010/¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/notification/PopupNotification;", "Landroid/view/View$OnTouchListener;", "", "url", "Landroid/graphics/drawable/Drawable;", RemoteMessageConst.Notification.ICON, "title", "content", "", C25842a.f78984d, "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;)V", "show", "()V", "dismiss", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "parentView", "initViews", "(Landroid/view/View;)V", "animShow", "animDismiss", "createTitleView", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "Landroid/view/WindowManager;", "windowManager$delegate", "Lkotlin/Lazy;", "getWindowManager", "()Landroid/view/WindowManager;", "windowManager", "", "downY", "I", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "Landroid/widget/ImageView;", "largeIv", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "titleTv", "Landroid/widget/TextView;", "contentTv", "iconIv", "<init>", "(Landroid/content/Context;)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PopupNotification implements View.OnTouchListener {
    public LinearLayout container;
    public TextView contentTv;
    public int downY;

    @NotNull
    public final Handler handler;
    public ImageView iconIv;
    public ImageView largeIv;

    @NotNull
    public final Context mContext;
    public TextView titleTv;

    /* JADX INFO: renamed from: windowManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy windowManager;

    public PopupNotification(@NotNull Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.windowManager = LazyKt__LazyJVMKt.lazy(new Function0<WindowManager>() { // from class: com.tmall.campus.ui.widget.notification.PopupNotification$windowManager$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WindowManager invoke() {
                Object systemService = AppInfo.getAppContext().getSystemService(AtomString.ATOM_EXT_window);
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                return (WindowManager) systemService;
            }
        });
        this.handler = new Handler(Looper.getMainLooper());
        createTitleView();
    }

    public final WindowManager getWindowManager() {
        return (WindowManager) this.windowManager.getValue();
    }

    public final void initViews(View parentView) {
        View viewFindViewById = parentView.findViewById(R$id.avatar_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.largeIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = parentView.findViewById(R$id.title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = parentView.findViewById(R$id.content_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.contentTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = parentView.findViewById(R$id.icon_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.iconIv = (ImageView) viewFindViewById4;
    }

    public final void animShow() {
        LinearLayout linearLayout = this.container;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        float[] fArr = new float[2];
        LinearLayout linearLayout3 = this.container;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout2 = linearLayout3;
        }
        fArr[0] = -linearLayout2.getMeasuredHeight();
        fArr[1] = 0.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.start();
    }

    public final void animDismiss() {
        LinearLayout linearLayout = this.container;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        if (linearLayout.getParent() == null) {
            return;
        }
        LinearLayout linearLayout3 = this.container;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout3 = null;
        }
        float[] fArr = new float[2];
        LinearLayout linearLayout4 = this.container;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout4 = null;
        }
        fArr[0] = linearLayout4.getTranslationY();
        LinearLayout linearLayout5 = this.container;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout2 = linearLayout5;
        }
        fArr[1] = -linearLayout2.getMeasuredHeight();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout3, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.notification.PopupNotification.animDismiss.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                LinearLayout linearLayout6 = PopupNotification.this.container;
                LinearLayout linearLayout7 = null;
                if (linearLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    linearLayout6 = null;
                }
                if (linearLayout6.getParent() != null) {
                    WindowManager windowManager = PopupNotification.this.getWindowManager();
                    LinearLayout linearLayout8 = PopupNotification.this.container;
                    if (linearLayout8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                    } else {
                        linearLayout7 = linearLayout8;
                    }
                    windowManager.removeView(linearLayout7);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void update(@Nullable String url, @Nullable Drawable icon, @Nullable String title, @Nullable String content) {
        String str;
        TextView textView = null;
        if (url != null && url.length() != 0) {
            ImageView imageView = this.largeIv;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("largeIv");
                imageView = null;
            }
            ImageViewExtensionsKt.loadWithAppContext(imageView, url, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 64) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF & 128) == 0 ? null : null);
        }
        if (icon != null) {
            ImageView imageView2 = this.iconIv;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconIv");
                imageView2 = null;
            }
            imageView2.setImageDrawable(icon);
            ImageView imageView3 = this.iconIv;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconIv");
                imageView3 = null;
            }
            ViewExtensionsKt.visible(imageView3);
        } else {
            ImageView imageView4 = this.iconIv;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconIv");
                imageView4 = null;
            }
            ViewExtensionsKt.gone(imageView4);
        }
        TextView textView2 = this.titleTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            str = title;
            textView2 = null;
        } else {
            str = title;
        }
        textView2.setText(str);
        TextView textView3 = this.contentTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
        } else {
            textView = textView3;
        }
        textView.setText(content);
    }

    public final void show() {
        LinearLayout linearLayout = null;
        this.handler.removeCallbacksAndMessages(null);
        LinearLayout linearLayout2 = this.container;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout2 = null;
        }
        if (linearLayout2.getParent() == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.flags = 1320;
            layoutParams.type = 1003;
            layoutParams.gravity = 48;
            layoutParams.x = 0;
            layoutParams.y = 0;
            layoutParams.format = -3;
            layoutParams.alpha = 1.0f;
            LinearLayout linearLayout3 = this.container;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout3 = null;
            }
            linearLayout3.measure(0, 0);
            LinearLayout linearLayout4 = this.container;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                linearLayout4 = null;
            }
            layoutParams.height = linearLayout4.getMeasuredHeight();
            WindowManager windowManager = getWindowManager();
            LinearLayout linearLayout5 = this.container;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                linearLayout = linearLayout5;
            }
            windowManager.addView(linearLayout, layoutParams);
            animShow();
        }
        this.handler.postDelayed(new Runnable() { // from class: com.tmall.campus.ui.widget.notification.PopupNotification$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PopupNotification.show$lambda$0(this.f$0);
            }
        }, C3774b.f5560a);
    }

    public static final void show$lambda$0(PopupNotification this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.animDismiss();
    }

    public final void dismiss() {
        animDismiss();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void createTitleView() {
        this.container = new LinearLayout(this.mContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = this.container;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout = null;
        }
        linearLayout.setLayoutParams(layoutParams);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        int i = R$layout.view_notification_pop;
        LinearLayout linearLayout3 = this.container;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout3 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) linearLayout3, false);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
        LinearLayout linearLayout4 = this.container;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            linearLayout4 = null;
        }
        linearLayout4.setOnTouchListener(this);
        LinearLayout linearLayout5 = this.container;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            linearLayout2 = linearLayout5;
        }
        linearLayout2.addView(viewInflate);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(@NotNull View v, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            LinearLayout linearLayout = null;
            if (action == 1) {
                LinearLayout linearLayout2 = this.container;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    linearLayout2 = null;
                }
                double dAbs = Math.abs(linearLayout2.getTranslationY());
                LinearLayout linearLayout3 = this.container;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                    linearLayout3 = null;
                }
                if (dAbs > ((double) linearLayout3.getMeasuredHeight()) / 1.5d) {
                    animDismiss();
                } else {
                    LinearLayout linearLayout4 = this.container;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                    } else {
                        linearLayout = linearLayout4;
                    }
                    linearLayout.setTranslationY(0.0f);
                }
            } else if (action == 2) {
                if (((int) event.getRawY()) - this.downY < 0) {
                    LinearLayout linearLayout5 = this.container;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("container");
                    } else {
                        linearLayout = linearLayout5;
                    }
                    linearLayout.setTranslationY(r8 - this.downY);
                }
            }
        } else {
            this.downY = (int) event.getRawY();
        }
        return true;
    }
}
