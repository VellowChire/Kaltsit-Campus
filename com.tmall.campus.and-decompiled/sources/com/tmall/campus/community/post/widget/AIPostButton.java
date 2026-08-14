package com.tmall.campus.community.post.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPostButton.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0015\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u000b\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/community/post/widget/AIPostButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clRoot", "ivButton", "Landroid/widget/ImageView;", "maskView", "Landroid/view/View;", "tvButton", "Landroid/widget/TextView;", "initView", "", "setButtonIcon", "resId", "(Ljava/lang/Integer;)V", "setButtonText", "text", "", "setEnable", "enable", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIPostButton extends ConstraintLayout {
    public ConstraintLayout clRoot;
    public ImageView ivButton;
    public View maskView;
    public TextView tvButton;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPostButton(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPostButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPostButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        TextView textView;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_ai_post_button, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivButton = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvButton = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.cl_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clRoot = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.view_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.maskView = viewFindViewById4;
        ConstraintLayout constraintLayout = this.clRoot;
        TextView textView2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRoot");
            constraintLayout = null;
        }
        constraintLayout.setEnabled(false);
        PostUtils postUtils = PostUtils.INSTANCE;
        TextView textView3 = this.tvButton;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            textView = null;
        } else {
            textView = textView3;
        }
        TextView textView4 = this.tvButton;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButton");
        } else {
            textView2 = textView4;
        }
        String string = textView2.getText().toString();
        Resource resource = Resource.INSTANCE;
        postUtils.setTextGradient(textView, string, resource.getColor(R$color.ct_ai_keyword), Integer.valueOf(resource.getColor(R$color.cb_ai_keyword_center)), resource.getColor(R$color.cb_ai_keyword_end));
    }

    public final void setButtonIcon(@Nullable Integer resId) {
        ImageView imageView = null;
        if (resId == null) {
            ImageView imageView2 = this.ivButton;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivButton");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.gone(imageView);
            return;
        }
        ImageView imageView3 = this.ivButton;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButton");
            imageView3 = null;
        }
        ViewExtensionsKt.visible(imageView3);
        ImageView imageView4 = this.ivButton;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButton");
        } else {
            imageView = imageView4;
        }
        imageView.setImageResource(resId.intValue());
    }

    public final void setButtonText(@NotNull String text) {
        TextView textView;
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView2 = this.tvButton;
        TextView textView3 = null;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            textView2 = null;
        }
        textView2.setText(text);
        PostUtils postUtils = PostUtils.INSTANCE;
        TextView textView4 = this.tvButton;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            textView = null;
        } else {
            textView = textView4;
        }
        TextView textView5 = this.tvButton;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButton");
        } else {
            textView3 = textView5;
        }
        String string = textView3.getText().toString();
        Resource resource = Resource.INSTANCE;
        postUtils.setTextGradient(textView, string, resource.getColor(R$color.ct_ai_keyword), Integer.valueOf(resource.getColor(R$color.cb_ai_keyword_center)), resource.getColor(R$color.cb_ai_keyword_end));
    }

    public final void setEnable(boolean enable) {
        ConstraintLayout constraintLayout = this.clRoot;
        View view = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clRoot");
            constraintLayout = null;
        }
        constraintLayout.setEnabled(enable);
        if (enable) {
            View view2 = this.maskView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("maskView");
            } else {
                view = view2;
            }
            ViewExtensionsKt.gone(view);
            return;
        }
        View view3 = this.maskView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
        } else {
            view = view3;
        }
        ViewExtensionsKt.visible(view);
    }
}
