package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$styleable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SettingsItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\fJ\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\tJ\u000e\u0010&\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0012R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/SettingsItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isRightIconVisible", "", "Ljava/lang/Boolean;", "isRightTitleVisible", "ivRight", "Landroid/widget/ImageView;", "leftTitle", "", "onItemClickListener", "Landroid/view/View$OnClickListener;", "rightTextColor", "Ljava/lang/Integer;", "rightTitle", "tvContent", "Landroid/widget/TextView;", "tvRightContent", "initTypedArray", "", "initView", "setContent", "content", "setOnItemClickListener", "listener", "setRightArrowVisible", "visible", "setRightColor", "resId", "setRightContent", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSettingsItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsItemView.kt\ncom/tmall/campus/ui/widget/SettingsItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
public final class SettingsItemView extends ConstraintLayout {

    @Nullable
    public Boolean isRightIconVisible;

    @Nullable
    public Boolean isRightTitleVisible;
    public ImageView ivRight;

    @Nullable
    public String leftTitle;

    @Nullable
    public View.OnClickListener onItemClickListener;

    @Nullable
    public Integer rightTextColor;

    @Nullable
    public String rightTitle;
    public TextView tvContent;
    public TextView tvRightContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingsItemView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingsItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
        initTypedArray(context, attributeSet);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_settings, this);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvContent = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvRightContent = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivRight = (ImageView) viewFindViewById3;
    }

    private final void initTypedArray(Context context, AttributeSet attributeSet) {
        TextView textView = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SettingsItemView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.leftTitle = typedArrayObtainStyledAttributes.getString(R$styleable.SettingsItemView_left_content);
            this.rightTitle = typedArrayObtainStyledAttributes.getString(R$styleable.SettingsItemView_right_content);
            this.isRightIconVisible = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.SettingsItemView_right_icon_visible, true));
            this.isRightTitleVisible = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.SettingsItemView_right_content_visible, true));
            this.rightTextColor = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R$styleable.SettingsItemView_right_content_color, context.getResources().getColor(R$color.color_191919, null)));
            typedArrayObtainStyledAttributes.recycle();
        }
        TextView textView2 = this.tvContent;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            textView2 = null;
        }
        textView2.setText(this.leftTitle);
        TextView textView3 = this.tvRightContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRightContent");
            textView3 = null;
        }
        textView3.setText(this.rightTitle);
        Integer num = this.rightTextColor;
        if (num != null) {
            int iIntValue = num.intValue();
            TextView textView4 = this.tvRightContent;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRightContent");
                textView4 = null;
            }
            textView4.setTextColor(iIntValue);
        }
        Boolean bool = this.isRightIconVisible;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            ImageView imageView = this.ivRight;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRight");
                imageView = null;
            }
            ViewExtensionsKt.visible(imageView);
        } else {
            ImageView imageView2 = this.ivRight;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRight");
                imageView2 = null;
            }
            ViewExtensionsKt.gone(imageView2);
        }
        if (Intrinsics.areEqual(this.isRightTitleVisible, bool2)) {
            TextView textView5 = this.tvRightContent;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRightContent");
            } else {
                textView = textView5;
            }
            ViewExtensionsKt.visible(textView);
        } else {
            TextView textView6 = this.tvRightContent;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRightContent");
            } else {
                textView = textView6;
            }
            ViewExtensionsKt.gone(textView);
        }
        View rootView = getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.SettingsItemView.initTypedArray.3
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
                View.OnClickListener onClickListener = SettingsItemView.this.onItemClickListener;
                if (onClickListener != null) {
                    onClickListener.onClick(SettingsItemView.this.getRootView());
                }
            }
        });
    }

    public final void setRightContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = this.tvRightContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRightContent");
            textView = null;
        }
        textView.setText(content);
    }

    public final void setRightColor(int resId) {
        TextView textView = this.tvRightContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRightContent");
            textView = null;
        }
        textView.setTextColor(Resource.INSTANCE.getColor(resId));
    }

    public final void setRightArrowVisible(boolean visible) {
        ImageView imageView = null;
        if (visible) {
            ImageView imageView2 = this.ivRight;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRight");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        ImageView imageView3 = this.ivRight;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRight");
        } else {
            imageView = imageView3;
        }
        ViewExtensionsKt.gone(imageView);
    }

    public final void setContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = this.tvContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            textView = null;
        }
        textView.setText(content);
    }

    public final void setOnItemClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }
}
