package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbnormalStateView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\tJ\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u001cR\u000e\u0010\u000b\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/AbnormalStateView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clError", "ivError", "Landroid/widget/ImageView;", "refreshListener", "Landroid/view/View$OnClickListener;", "tvErrorStatus", "Landroid/widget/TextView;", "tvErrorTip", "tvRetry", "initView", "", "setErrorBackground", "resId", "setErrorImage", "setErrorStatus", "content", "Landroid/text/SpannableStringBuilder;", "", "setErrorTip", "setRefreshListener", "listener", "setRetryEnable", "visible", "", "setRetryText", "text", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AbnormalStateView extends ConstraintLayout {
    public ConstraintLayout clError;
    public ImageView ivError;

    @Nullable
    public View.OnClickListener refreshListener;
    public TextView tvErrorStatus;
    public TextView tvErrorTip;
    public TextView tvRetry;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbnormalStateView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbnormalStateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbnormalStateView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_abnormal_state, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.cl_error);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clError = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_error_state);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvErrorStatus = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_error_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvErrorTip = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_retry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvRetry = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.iv_error);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivError = (ImageView) viewFindViewById5;
        TextView textView = this.tvRetry;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.AbnormalStateView.initView.2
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
                View.OnClickListener onClickListener = AbnormalStateView.this.refreshListener;
                if (onClickListener != null) {
                    TextView textView2 = AbnormalStateView.this.tvRetry;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
                        textView2 = null;
                    }
                    onClickListener.onClick(textView2);
                }
            }
        });
    }

    public final void setErrorTip(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = this.tvErrorTip;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorTip");
            textView = null;
        }
        ViewExtensionsKt.visible(textView);
        TextView textView3 = this.tvErrorTip;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorTip");
        } else {
            textView2 = textView3;
        }
        textView2.setText(content);
    }

    public final void setErrorTip(@NotNull SpannableStringBuilder content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = this.tvErrorTip;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorTip");
            textView = null;
        }
        ViewExtensionsKt.visible(textView);
        TextView textView3 = this.tvErrorTip;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorTip");
            textView3 = null;
        }
        textView3.setText(content);
        TextView textView4 = this.tvErrorTip;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorTip");
        } else {
            textView2 = textView4;
        }
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void setErrorStatus(@Nullable String content) {
        TextView textView = null;
        if (content == null) {
            TextView textView2 = this.tvErrorStatus;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvErrorStatus");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.gone(textView);
            return;
        }
        TextView textView3 = this.tvErrorStatus;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorStatus");
            textView3 = null;
        }
        ViewExtensionsKt.visible(textView3);
        TextView textView4 = this.tvErrorStatus;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorStatus");
        } else {
            textView = textView4;
        }
        textView.setText(content);
    }

    public final void setErrorStatus(@NotNull SpannableStringBuilder content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = this.tvErrorStatus;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorStatus");
            textView = null;
        }
        ViewExtensionsKt.visible(textView);
        TextView textView3 = this.tvErrorStatus;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvErrorStatus");
        } else {
            textView2 = textView3;
        }
        textView2.setText(content);
    }

    public final void setErrorImage(int resId) {
        ImageView imageView = this.ivError;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivError");
            imageView = null;
        }
        imageView.setImageResource(resId);
    }

    public final void setErrorBackground(int resId) {
        ConstraintLayout constraintLayout = this.clError;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clError");
            constraintLayout = null;
        }
        constraintLayout.setBackground(new ColorDrawable(Resource.INSTANCE.getColor(resId)));
    }

    public final void setRefreshListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.refreshListener = listener;
    }

    public final void setRetryEnable(boolean visible) {
        TextView textView = null;
        if (visible) {
            TextView textView2 = this.tvRetry;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
            } else {
                textView = textView2;
            }
            ViewExtensionsKt.visible(textView);
            return;
        }
        TextView textView3 = this.tvRetry;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.gone(textView);
    }

    public final void setRetryText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.tvRetry;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
            textView = null;
        }
        textView.setText(text);
    }
}
