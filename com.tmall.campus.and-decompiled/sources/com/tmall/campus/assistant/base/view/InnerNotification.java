package com.tmall.campus.assistant.base.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.base.utils.PageUtils;
import com.tmall.campus.assistant.base.view.InnerNotification;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InnerNotification.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u0014J?\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/InnerNotification;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "text", "routeUrl", "", "duration", "", "iconResId", "", "show", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Integer;)V", "Lcom/tmall/campus/assistant/base/view/InnerNotification$NotificationView;", "notificationView", "dismissNotification$biz_assistant_release", "(Lcom/tmall/campus/assistant/base/view/InnerNotification$NotificationView;)V", "dismissNotification", "cleanupNotifications", "()V", "dismissAllNotificationsDirectly", "", "Ljava/lang/ref/WeakReference;", "activeNotifications", "Ljava/util/List;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "<init>", "NotificationView", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nInnerNotification.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNotification.kt\ncom/tmall/campus/assistant/base/view/InnerNotification\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n1855#2,2:325\n1855#2,2:327\n*S KotlinDebug\n*F\n+ 1 InnerNotification.kt\ncom/tmall/campus/assistant/base/view/InnerNotification\n*L\n112#1:325,2\n156#1:327,2\n*E\n"})
public final class InnerNotification {

    @NotNull
    public static final InnerNotification INSTANCE = new InnerNotification();

    @NotNull
    public static final List<WeakReference<NotificationView>> activeNotifications = new ArrayList();

    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public final void show(@NotNull final Context context, @NotNull final String text, @Nullable final String routeUrl, final long duration, @Nullable final Integer iconResId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            mainHandler.post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    InnerNotification.show$lambda$2(context, text, routeUrl, iconResId, duration);
                }
            });
        }
    }

    public static final void show$lambda$2(final Context context, String text, final String str, Integer num, long j) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(text, "$text");
        Activity activity = (Activity) context;
        if (activity.isFinishing() || activity.isDestroyed() || (viewGroup = (ViewGroup) activity.findViewById(R.id.content)) == null) {
            return;
        }
        INSTANCE.dismissAllNotificationsDirectly();
        final NotificationView notificationView = new NotificationView(context, text, str, num);
        notificationView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InnerNotification.show$lambda$2$lambda$0(str, context, notificationView, view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 48;
        layoutParams.topMargin = (int) UnitExtensionsKt.getDp(55);
        viewGroup.addView(notificationView, layoutParams);
        activeNotifications.add(new WeakReference<>(notificationView));
        notificationView.slideIn(new InnerNotification$show$1$2(j, notificationView));
    }

    public static final void show$lambda$2$lambda$0(String str, Context context, NotificationView notificationView, View view) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(notificationView, "$notificationView");
        if (str != null && str.length() != 0) {
            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            iNavigator.openPage(context, uri);
        }
        INSTANCE.dismissNotification$biz_assistant_release(notificationView);
    }

    public final void cleanupNotifications() {
        CollectionsKt__MutableCollectionsKt.removeAll((List) activeNotifications, (Function1) new Function1<WeakReference<NotificationView>, Boolean>() { // from class: com.tmall.campus.assistant.base.view.InnerNotification.cleanupNotifications.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull WeakReference<NotificationView> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.get() == null);
            }
        });
    }

    public final void dismissAllNotificationsDirectly() {
        cleanupNotifications();
        Iterator it = CollectionsKt___CollectionsKt.toList(activeNotifications).iterator();
        while (it.hasNext()) {
            NotificationView notificationView = (NotificationView) ((WeakReference) it.next()).get();
            if (notificationView != null) {
                try {
                    notificationView.clearAnimation();
                    ViewParent parent = notificationView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(notificationView);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        activeNotifications.clear();
    }

    public final void dismissNotification$biz_assistant_release(@NotNull final NotificationView notificationView) {
        Intrinsics.checkNotNullParameter(notificationView, "notificationView");
        mainHandler.post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                InnerNotification.dismissNotification$lambda$5(notificationView);
            }
        });
    }

    public static final void dismissNotification$lambda$5(final NotificationView notificationView) {
        Intrinsics.checkNotNullParameter(notificationView, "$notificationView");
        notificationView.slideOut(new Function0<Unit>() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$dismissNotification$1$1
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
                try {
                    ViewParent parent = notificationView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(notificationView);
                    }
                    List list = InnerNotification.activeNotifications;
                    final InnerNotification.NotificationView notificationView2 = notificationView;
                    CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) new Function1<WeakReference<InnerNotification.NotificationView>, Boolean>() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$dismissNotification$1$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        @NotNull
                        public final Boolean invoke(@NotNull WeakReference<InnerNotification.NotificationView> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(Intrinsics.areEqual(it.get(), notificationView2));
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: compiled from: InnerNotification.kt */
    @Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dJ\u0018\u0010\u001e\u001a\u00020\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/InnerNotification$NotificationView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "text", "", "routeUrl", "iconResId", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "closeButton", "Landroid/widget/ImageView;", "Ljava/lang/Integer;", "initialTranslationY", "", "isDragging", "", "minSwipeDistance", "startX", "startY", "swipeVelocityThreshold", "textView", "Landroid/widget/TextView;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "slideIn", "", "onAnimationEnd", "Lkotlin/Function0;", "slideOut", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class NotificationView extends FrameLayout {

        @NotNull
        public final ImageView closeButton;

        @Nullable
        public final Integer iconResId;
        public float initialTranslationY;
        public boolean isDragging;
        public final float minSwipeDistance;

        @Nullable
        public final String routeUrl;
        public float startX;
        public float startY;
        public final float swipeVelocityThreshold;

        @NotNull
        public final String text;

        @NotNull
        public final TextView textView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationView(@NotNull final Context context, @NotNull String text, @Nullable String str, @Nullable Integer num) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.routeUrl = str;
            this.iconResId = num;
            this.minSwipeDistance = 100.0f;
            this.swipeVelocityThreshold = 500.0f;
            View.inflate(context, R$layout.view_common_notification, this);
            View viewFindViewById = findViewById(R$id.tv_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.textView = textView;
            textView.setText(text);
            View viewFindViewById2 = findViewById(R$id.iv_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById2;
            this.closeButton = imageView;
            Logger.INSTANCE.bindExposureTag(this, BlockEnum.AI_NOTIFICATION.getBlock(), "0", MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("text", text)));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$NotificationView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InnerNotification.NotificationView._init_$lambda$1(context, this, view);
                }
            });
        }

        public static final void _init_$lambda$1(Context context, NotificationView this$0, View view) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            try {
                String pageName = PageUtils.INSTANCE.getPageName((Activity) context);
                if (pageName != null) {
                    Logger.viewClick$default(Logger.INSTANCE, pageName, BlockEnum.AI_NOTIFICATION_CLOSE.getBlock(), null, 4, null);
                }
            } catch (Exception unused) {
            }
            InnerNotification.INSTANCE.dismissNotification$biz_assistant_release(this$0);
        }

        @Override // android.view.View
        public boolean onTouchEvent(@NotNull MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            int action = event.getAction();
            if (action == 0) {
                this.startY = event.getRawY();
                this.startX = event.getRawX();
                this.initialTranslationY = getTranslationY();
                this.isDragging = false;
                return true;
            }
            if (action != 1) {
                if (action == 2) {
                    float rawY = event.getRawY() - this.startY;
                    float rawX = event.getRawX() - this.startX;
                    if (!this.isDragging && Math.abs(rawY) > Math.abs(rawX) && Math.abs(rawY) > 20.0f) {
                        this.isDragging = true;
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    if (this.isDragging && rawY < 0.0f) {
                        setTranslationY(this.initialTranslationY + rawY);
                        setAlpha(RangesKt___RangesKt.coerceAtLeast(1.0f - (Math.abs(rawY) / (getHeight() * 2.0f)), 0.3f));
                    }
                    return true;
                }
                if (action != 3) {
                    return super.onTouchEvent(event);
                }
            }
            if (!this.isDragging) {
                if (Math.abs(event.getRawY() - this.startY) < 20.0f && Math.abs(event.getRawX() - this.startX) < 20.0f) {
                    performClick();
                }
                return true;
            }
            float rawY2 = event.getRawY() - this.startY;
            float fAbs = Math.abs(rawY2) / (System.currentTimeMillis() - event.getDownTime());
            if (rawY2 < (-this.minSwipeDistance) || fAbs > this.swipeVelocityThreshold) {
                InnerNotification.INSTANCE.dismissNotification$biz_assistant_release(this);
            } else {
                animate().translationY(this.initialTranslationY).alpha(1.0f).setDuration(200L).start();
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            this.isDragging = false;
            return true;
        }

        public final void slideIn(@Nullable final Function0<Unit> onAnimationEnd) {
            post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$NotificationView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    InnerNotification.NotificationView.slideIn$lambda$3(this.f$0, onAnimationEnd);
                }
            });
        }

        public static final void slideIn$lambda$3(final NotificationView this$0, final Function0 function0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, -this$0.getHeight(), 0, 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            translateAnimation.setFillAfter(true);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$NotificationView$slideIn$1$slideInAnimation$1$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(@Nullable Animation animation) {
                    this.this$0.setAlpha(1.0f);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(@Nullable Animation animation) {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            this$0.startAnimation(translateAnimation);
        }

        public final void slideOut(@Nullable final Function0<Unit> onAnimationEnd) {
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 0, 0.0f, 0, -(getHeight() + ((int) UnitExtensionsKt.getDp(55))));
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            translateAnimation.setFillAfter(true);
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$NotificationView$slideOut$slideOutAnimation$1$1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(@Nullable Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(@Nullable Animation animation) {
                    Function0<Unit> function0 = onAnimationEnd;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            startAnimation(translateAnimation);
        }
    }
}
