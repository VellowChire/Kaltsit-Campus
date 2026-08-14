package com.tmall.campus.p1499ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.ShareChannalEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.ShareToThirdUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareCopiedView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0018\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0002J\b\u0010'\u001a\u00020\u0018H\u0002J\b\u0010(\u001a\u00020\u0018H\u0002J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010*\u001a\u00020\u0018H\u0002J\u0018\u0010+\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0002R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R*\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/ShareCopiedView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "token", "", "channal", "", "(Landroid/content/Context;Ljava/lang/String;I)V", "(Landroid/content/Context;)V", "TAG", "animatorSet", "Landroid/animation/AnimatorSet;", "Ljava/lang/Integer;", "clShareBottom", "flShare", "Landroid/widget/FrameLayout;", "ivChannalIcon", "Landroid/widget/ImageView;", "ivShareOff", "llChannal", "Landroid/widget/LinearLayout;", "onShareItemClickListener", "Lkotlin/Function1;", "", "getOnShareItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnShareItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "popupView", "Landroid/view/View;", "popupWindow", "Landroid/widget/PopupWindow;", "tvChannel", "Landroid/widget/TextView;", "tvCopyContent", "dismissShareViewAnim", "view", "bgView", "initAnimation", WeexContainerFragment.KEY_INIT_DATA, "initView", "setPopupWindow", "showShareViewAnim", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareCopiedView extends ConstraintLayout {

    @NotNull
    public final String TAG;

    @Nullable
    public AnimatorSet animatorSet;

    @Nullable
    public Integer channal;
    public ConstraintLayout clShareBottom;
    public FrameLayout flShare;
    public ImageView ivChannalIcon;
    public ImageView ivShareOff;
    public LinearLayout llChannal;

    @Nullable
    public Function1<? super String, Unit> onShareItemClickListener;
    public View popupView;

    @Nullable
    public PopupWindow popupWindow;

    @Nullable
    public String token;
    public TextView tvChannel;
    public TextView tvCopyContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCopiedView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "ShareCopiedView";
    }

    @Nullable
    public final Function1<String, Unit> getOnShareItemClickListener() {
        return this.onShareItemClickListener;
    }

    public final void setOnShareItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onShareItemClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareCopiedView(@NotNull Context context, @NotNull String token, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.channal = Integer.valueOf(i);
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_share_copied, (ViewGroup) this, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.popupView = viewInflate;
        View view = this.popupView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view = null;
        }
        PopupWindow popupWindow = new PopupWindow(view, -1, -1);
        this.popupWindow = popupWindow;
        popupWindow.setClippingEnabled(false);
        View view3 = this.popupView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view3 = null;
        }
        View viewFindViewById = view3.findViewById(R$id.fl_share_background);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.flShare = (FrameLayout) viewFindViewById;
        View view4 = this.popupView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view4 = null;
        }
        View viewFindViewById2 = view4.findViewById(R$id.cl_share_bottom);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clShareBottom = (ConstraintLayout) viewFindViewById2;
        View view5 = this.popupView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view5 = null;
        }
        View viewFindViewById3 = view5.findViewById(R$id.iv_share_off);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivShareOff = (ImageView) viewFindViewById3;
        View view6 = this.popupView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view6 = null;
        }
        View viewFindViewById4 = view6.findViewById(R$id.tv_copy_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvCopyContent = (TextView) viewFindViewById4;
        View view7 = this.popupView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view7 = null;
        }
        View viewFindViewById5 = view7.findViewById(R$id.ll_channal);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.llChannal = (LinearLayout) viewFindViewById5;
        View view8 = this.popupView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
            view8 = null;
        }
        View viewFindViewById6 = view8.findViewById(R$id.iv_channal_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivChannalIcon = (ImageView) viewFindViewById6;
        View view9 = this.popupView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
        } else {
            view2 = view9;
        }
        View viewFindViewById7 = view2.findViewById(R$id.tv_channel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvChannel = (TextView) viewFindViewById7;
        setPopupWindow();
        initAnimation();
        initData();
    }

    private final void initData() {
        TextView textView = this.tvCopyContent;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCopyContent");
            textView = null;
        }
        textView.setText(this.token);
        Integer num = this.channal;
        int code = ShareChannalEnum.WECHAT.getCode();
        if (num != null && num.intValue() == code) {
            LinearLayout linearLayout2 = this.llChannal;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llChannal");
                linearLayout2 = null;
            }
            linearLayout2.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_wechat_100));
            ImageView imageView = this.ivChannalIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChannalIcon");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_weixin);
            TextView textView2 = this.tvChannel;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChannel");
                textView2 = null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.share_copied_btn_content), Arrays.copyOf(new Object[]{Resource.getString(R$string.share_title_wx)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
            LinearLayout linearLayout3 = this.llChannal;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llChannal");
            } else {
                linearLayout = linearLayout3;
            }
            ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.ShareCopiedView.initData.1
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
                    ShareToThirdUtil shareToThirdUtil = ShareToThirdUtil.INSTANCE;
                    Context context = ShareCopiedView.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    shareToThirdUtil.shareToWeChatByPackageName(context);
                    ShareCopiedView shareCopiedView = ShareCopiedView.this;
                    ConstraintLayout constraintLayout = shareCopiedView.clShareBottom;
                    FrameLayout frameLayout = null;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                        constraintLayout = null;
                    }
                    FrameLayout frameLayout2 = ShareCopiedView.this.flShare;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flShare");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    shareCopiedView.dismissShareViewAnim(constraintLayout, frameLayout);
                }
            });
            return;
        }
        int code2 = ShareChannalEnum.f71532QQ.getCode();
        if (num != null && num.intValue() == code2) {
            LinearLayout linearLayout4 = this.llChannal;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llChannal");
                linearLayout4 = null;
            }
            linearLayout4.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_qq_100));
            ImageView imageView2 = this.ivChannalIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChannalIcon");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_qq);
            TextView textView3 = this.tvChannel;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChannel");
                textView3 = null;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Resource.getString(R$string.share_copied_btn_content), Arrays.copyOf(new Object[]{Resource.getString(R$string.share_title_qq)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView3.setText(str2);
            LinearLayout linearLayout5 = this.llChannal;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llChannal");
            } else {
                linearLayout = linearLayout5;
            }
            ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.ShareCopiedView.initData.2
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
                    ShareToThirdUtil shareToThirdUtil = ShareToThirdUtil.INSTANCE;
                    Context context = ShareCopiedView.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    shareToThirdUtil.shareToQQByPackageName(context);
                    ShareCopiedView shareCopiedView = ShareCopiedView.this;
                    ConstraintLayout constraintLayout = shareCopiedView.clShareBottom;
                    FrameLayout frameLayout = null;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                        constraintLayout = null;
                    }
                    FrameLayout frameLayout2 = ShareCopiedView.this.flShare;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flShare");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    shareCopiedView.dismissShareViewAnim(constraintLayout, frameLayout);
                }
            });
            return;
        }
        int code3 = ShareChannalEnum.WEIBO.getCode();
        if (num != null && num.intValue() == code3) {
            LinearLayout linearLayout6 = this.llChannal;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llChannal");
                linearLayout6 = null;
            }
            linearLayout6.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_weibo_100));
            ImageView imageView3 = this.ivChannalIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChannalIcon");
                imageView3 = null;
            }
            imageView3.setImageResource(R$drawable.ic_weibo);
            TextView textView4 = this.tvChannel;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvChannel");
                textView4 = null;
            }
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str3 = String.format(Resource.getString(R$string.share_copied_btn_content), Arrays.copyOf(new Object[]{Resource.getString(R$string.share_title_weibo)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView4.setText(str3);
            LinearLayout linearLayout7 = this.llChannal;
            if (linearLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llChannal");
            } else {
                linearLayout = linearLayout7;
            }
            ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.ShareCopiedView.initData.3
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
                    ShareToThirdUtil shareToThirdUtil = ShareToThirdUtil.INSTANCE;
                    Context context = ShareCopiedView.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    shareToThirdUtil.shareToWeiBoByPackageName(context);
                    ShareCopiedView shareCopiedView = ShareCopiedView.this;
                    ConstraintLayout constraintLayout = shareCopiedView.clShareBottom;
                    FrameLayout frameLayout = null;
                    if (constraintLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                        constraintLayout = null;
                    }
                    FrameLayout frameLayout2 = ShareCopiedView.this.flShare;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flShare");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    shareCopiedView.dismissShareViewAnim(constraintLayout, frameLayout);
                }
            });
        }
    }

    private final void setPopupWindow() {
        PopupWindow popupWindow;
        Context context = getContext();
        View view = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            Logger.d$default(Logger.INSTANCE, this.TAG, "host activity is finished", null, 4, null);
            return;
        }
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 != null) {
            popupWindow2.setFocusable(true);
        }
        PopupWindow popupWindow3 = this.popupWindow;
        if (popupWindow3 != null) {
            popupWindow3.setBackgroundDrawable(new ColorDrawable());
        }
        PopupWindow popupWindow4 = this.popupWindow;
        if (popupWindow4 == null || popupWindow4.isShowing() || (popupWindow = this.popupWindow) == null) {
            return;
        }
        View view2 = this.popupView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupView");
        } else {
            view = view2;
        }
        popupWindow.showAtLocation(view, 80, 0, 0);
    }

    private final void initAnimation() {
        ConstraintLayout constraintLayout = this.clShareBottom;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
            constraintLayout = null;
        }
        FrameLayout frameLayout = this.flShare;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flShare");
            frameLayout = null;
        }
        showShareViewAnim(constraintLayout, frameLayout);
        FrameLayout frameLayout2 = this.flShare;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flShare");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.ShareCopiedView.initAnimation.1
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
                ShareCopiedView shareCopiedView = ShareCopiedView.this;
                ConstraintLayout constraintLayout2 = shareCopiedView.clShareBottom;
                FrameLayout frameLayout3 = null;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                    constraintLayout2 = null;
                }
                FrameLayout frameLayout4 = ShareCopiedView.this.flShare;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                } else {
                    frameLayout3 = frameLayout4;
                }
                shareCopiedView.dismissShareViewAnim(constraintLayout2, frameLayout3);
            }
        });
        ImageView imageView2 = this.ivShareOff;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivShareOff");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.ShareCopiedView.initAnimation.2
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
                ShareCopiedView shareCopiedView = ShareCopiedView.this;
                ConstraintLayout constraintLayout2 = shareCopiedView.clShareBottom;
                FrameLayout frameLayout3 = null;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clShareBottom");
                    constraintLayout2 = null;
                }
                FrameLayout frameLayout4 = ShareCopiedView.this.flShare;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flShare");
                } else {
                    frameLayout3 = frameLayout4;
                }
                shareCopiedView.dismissShareViewAnim(constraintLayout2, frameLayout3);
            }
        });
    }

    private final void showShareViewAnim(View view, View bgView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bgView, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", view.getHeight(), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissShareViewAnim(View view, View bgView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bgView, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, view.getHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.ShareCopiedView$dismissShareViewAnim$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                PopupWindow popupWindow;
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSet animatorSet2 = this.this$0.animatorSet;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                PopupWindow popupWindow2 = this.this$0.popupWindow;
                if (popupWindow2 == null || !popupWindow2.isShowing() || (popupWindow = this.this$0.popupWindow) == null) {
                    return;
                }
                popupWindow.dismiss();
            }
        });
        this.animatorSet = animatorSet;
    }
}
