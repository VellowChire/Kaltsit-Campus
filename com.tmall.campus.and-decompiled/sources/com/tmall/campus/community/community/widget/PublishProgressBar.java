package com.tmall.campus.community.community.widget;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.bean.PublishProcess;
import com.tmall.campus.community.post.bean.PublishResultEvent;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishProgressBar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 42\u00020\u0001:\u00014B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010&\u001a\u00020\r2\b\b\u0001\u0010'\u001a\u00020\tJ\u0010\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\tH\u0002J\u0010\u0010*\u001a\u00020\r2\b\b\u0001\u0010'\u001a\u00020\tJ\u0016\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.J\u0014\u0010/\u001a\u00020\r2\n\b\u0002\u00100\u001a\u0004\u0018\u000101H\u0002J\u0006\u00102\u001a\u00020\rJ\b\u00103\u001a\u00020\rH\u0002R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, m86443d2 = {"Lcom/tmall/campus/community/community/widget/PublishProgressBar;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "afterSuccessListener", "Lkotlin/Function0;", "", "getAfterSuccessListener", "()Lkotlin/jvm/functions/Function0;", "setAfterSuccessListener", "(Lkotlin/jvm/functions/Function0;)V", "clPublishResult", "Landroidx/constraintlayout/widget/ConstraintLayout;", "flCancel", "Landroid/widget/FrameLayout;", "flRetry", "groupRetry", "Landroidx/constraintlayout/widget/Group;", "mHandler", "Landroid/os/Handler;", "onCancelClick", "getOnCancelClick", "setOnCancelClick", "onRetryClick", "getOnRetryClick", "setOnRetryClick", "progressBar", "Lcom/tmall/campus/community/community/widget/CustomProgressBar;", "tvResult", "Landroid/widget/TextView;", "init", "setBackGroundColor", "resId", "setProgress", "progress", "setProgressColor", "setPublishResult", "handler", "publishResultEvent", "Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "showNetworkErrorUI", "errorTip", "", "showPublishStartUI", "showSuccessUI", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PublishProgressBar extends LinearLayout {

    @Nullable
    public Function0<Unit> afterSuccessListener;
    public ConstraintLayout clPublishResult;
    public FrameLayout flCancel;
    public FrameLayout flRetry;
    public Group groupRetry;

    @Nullable
    public Handler mHandler;

    @Nullable
    public Function0<Unit> onCancelClick;

    @Nullable
    public Function0<Unit> onRetryClick;
    public CustomProgressBar progressBar;
    public TextView tvResult;

    /* JADX INFO: compiled from: PublishProgressBar.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PublishProcess.values().length];
            try {
                iArr[PublishProcess.PUBLISH_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PublishProcess.PUBLISH_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PublishProcess.PUBLISH_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public final Function0<Unit> getOnRetryClick() {
        return this.onRetryClick;
    }

    public final void setOnRetryClick(@Nullable Function0<Unit> function0) {
        this.onRetryClick = function0;
    }

    @Nullable
    public final Function0<Unit> getOnCancelClick() {
        return this.onCancelClick;
    }

    public final void setOnCancelClick(@Nullable Function0<Unit> function0) {
        this.onCancelClick = function0;
    }

    @Nullable
    public final Function0<Unit> getAfterSuccessListener() {
        return this.afterSuccessListener;
    }

    public final void setAfterSuccessListener(@Nullable Function0<Unit> function0) {
        this.afterSuccessListener = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishProgressBar(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    private final void setProgress(int progress) {
        CustomProgressBar customProgressBar = this.progressBar;
        if (customProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            customProgressBar = null;
        }
        customProgressBar.setProgress(progress);
    }

    public final void setProgressColor(@ColorRes int resId) {
        CustomProgressBar customProgressBar = this.progressBar;
        if (customProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            customProgressBar = null;
        }
        customProgressBar.setProgressColor(resId);
    }

    public final void setBackGroundColor(@ColorRes int resId) {
        CustomProgressBar customProgressBar = this.progressBar;
        if (customProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            customProgressBar = null;
        }
        customProgressBar.setBackGroundColor(resId);
    }

    public final void setPublishResult(@NotNull Handler handler, @NotNull PublishResultEvent publishResultEvent) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(publishResultEvent, "publishResultEvent");
        this.mHandler = handler;
        TextView textView = this.tvResult;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvResult");
            textView = null;
        }
        textView.setTextColor(Resource.INSTANCE.getColor(R$color.white));
        int i = WhenMappings.$EnumSwitchMapping$0[publishResultEvent.getPublishProcess().ordinal()];
        if (i == 1) {
            showSuccessUI();
        } else {
            if (i != 2) {
                return;
            }
            showNetworkErrorUI(publishResultEvent.getErrorTip());
        }
    }

    public final void showSuccessUI() {
        Group group = this.groupRetry;
        TextView textView = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupRetry");
            group = null;
        }
        ViewExtensionsKt.gone(group);
        ConstraintLayout constraintLayout = this.clPublishResult;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPublishResult");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.cb_publish_success));
        TextView textView2 = this.tvResult;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvResult");
        } else {
            textView = textView2;
        }
        textView.setText(Resource.getString(R$string.publish_post_success));
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.tmall.campus.community.community.widget.PublishProgressBar$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PublishProgressBar.showSuccessUI$lambda$0(this.f$0);
                }
            }, 5000L);
        }
    }

    public static final void showSuccessUI$lambda$0(PublishProgressBar this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.afterSuccessListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showNetworkErrorUI(String errorTip) {
        Group group = this.groupRetry;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupRetry");
            group = null;
        }
        ViewExtensionsKt.visible(group);
        ConstraintLayout constraintLayout = this.clPublishResult;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPublishResult");
            constraintLayout = null;
        }
        constraintLayout.setBackgroundColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_FF485E));
        if (errorTip == null) {
            errorTip = Resource.getString(R$string.publish_unknown_error);
        }
        TextView textView = this.tvResult;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvResult");
            textView = null;
        }
        textView.setText(errorTip);
        ToastUtils.showToast$default(errorTip, 0, 2, null);
    }

    public final void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_publish_progressbar, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.fl_retry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.flRetry = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.fl_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.flCancel = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_publish_result);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvResult = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.group_retry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.groupRetry = (Group) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.bg_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.progressBar = (CustomProgressBar) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.cl_publish_result);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.clPublishResult = (ConstraintLayout) viewFindViewById6;
        showPublishStartUI();
        FrameLayout frameLayout = this.flRetry;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flRetry");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.community.widget.PublishProgressBar$init$1$1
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
                Function0<Unit> onRetryClick = this.this$0.getOnRetryClick();
                if (onRetryClick != null) {
                    onRetryClick.invoke();
                }
            }
        });
        FrameLayout frameLayout3 = this.flCancel;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCancel");
        } else {
            frameLayout2 = frameLayout3;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.community.widget.PublishProgressBar$init$1$2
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
                Function0<Unit> onCancelClick = this.this$0.getOnCancelClick();
                if (onCancelClick != null) {
                    onCancelClick.invoke();
                }
            }
        });
    }

    public final void showPublishStartUI() {
        Group group = this.groupRetry;
        CustomProgressBar customProgressBar = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupRetry");
            group = null;
        }
        ViewExtensionsKt.gone(group);
        ConstraintLayout constraintLayout = this.clPublishResult;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPublishResult");
            constraintLayout = null;
        }
        Resource resource = Resource.INSTANCE;
        constraintLayout.setBackgroundColor(resource.getColor(R.color.transparent));
        TextView textView = this.tvResult;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvResult");
            textView = null;
        }
        textView.setTextColor(resource.getColor(com.tmall.campus.p1499ui.R$color.color_FF2842));
        TextView textView2 = this.tvResult;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvResult");
            textView2 = null;
        }
        textView2.setText(Resource.getString(R$string.publishing));
        CustomProgressBar customProgressBar2 = this.progressBar;
        if (customProgressBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            customProgressBar = customProgressBar2;
        }
        customProgressBar.setProgress(80);
    }
}
