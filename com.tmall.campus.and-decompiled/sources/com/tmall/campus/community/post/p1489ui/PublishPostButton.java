package com.tmall.campus.community.post.p1489ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.R$styleable;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishPostButton.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0003J\u0010\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u001c\u001a\u00020\u00182\b\b\u0001\u0010\u001d\u001a\u00020\tJ\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/PublishPostButton;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "buttonContent", "", "buttonIcon", "Ljava/lang/Integer;", "clPublish", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ivButton", "Landroid/widget/ImageView;", "rootView", "Landroid/view/View;", "tvButtonContent", "Landroid/widget/TextView;", "init", "", "initTypedArray", "setButtonContent", "content", "setButtonIcon", "iconResId", "setEnable", "enable", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPublishPostButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishPostButton.kt\ncom/tmall/campus/community/post/ui/PublishPostButton\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n52#2,9:68\n1#3:77\n*S KotlinDebug\n*F\n+ 1 PublishPostButton.kt\ncom/tmall/campus/community/post/ui/PublishPostButton\n*L\n51#1:68,9\n*E\n"})
public final class PublishPostButton extends FrameLayout {

    @Nullable
    public String buttonContent;

    @Nullable
    public Integer buttonIcon;

    @Nullable
    public ConstraintLayout clPublish;
    public ImageView ivButton;

    @Nullable
    public View rootView;
    public TextView tvButtonContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublishPostButton(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublishPostButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPostButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
        initTypedArray(context, attributeSet);
    }

    public final void setEnable(boolean enable) {
        ConstraintLayout constraintLayout = this.clPublish;
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setEnabled(enable);
    }

    public final void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_post_button, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivButton = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_button_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvButtonContent = (TextView) viewFindViewById2;
        this.clPublish = (ConstraintLayout) viewInflate.findViewById(R$id.cl_publish);
        this.rootView = viewInflate;
    }

    @SuppressLint({"Recycle"})
    public final void initTypedArray(Context context, AttributeSet attributeSet) {
        int[] PublishPostButton = R$styleable.PublishPostButton;
        Intrinsics.checkNotNullExpressionValue(PublishPostButton, "PublishPostButton");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PublishPostButton, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.PublishPostButton_buttonContent);
        if (string == null) {
            string = Resource.getString(R$string.immediate_post);
        }
        this.buttonContent = string;
        this.buttonIcon = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.PublishPostButton_buttonIcon, R$drawable.ic_post_huhu));
        typedArrayObtainStyledAttributes.recycle();
        String str = this.buttonContent;
        if (str != null) {
            setButtonContent(str);
        }
        Integer num = this.buttonIcon;
        if (num != null) {
            setButtonIcon(num.intValue());
        }
    }

    public final void setButtonContent(@Nullable String content) {
        TextView textView = this.tvButtonContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonContent");
            textView = null;
        }
        textView.setText(content);
    }

    public final void setButtonIcon(@DrawableRes int iconResId) {
        ImageView imageView = this.ivButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivButton");
            imageView = null;
        }
        imageView.setImageResource(iconResId);
    }
}
