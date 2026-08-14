package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.anythink.core.p212d.p214b.C5255e;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.R$styleable;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MembershipPriceView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/MembershipPriceView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attribute", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bgDrawable", "Landroid/graphics/drawable/Drawable;", "clContainer", "ivTag", "Landroid/widget/ImageView;", "tvFinalPrice", "Landroid/widget/TextView;", "tvOriginalPrice", "initTypedArray", "", "initView", "setFinalPrice", C5255e.a.f18114h, "", "setOriginalPrice", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMembershipPriceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipPriceView.kt\ncom/tmall/campus/home/store/retail/MembershipPriceView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class MembershipPriceView extends ConstraintLayout {

    @Nullable
    public Drawable bgDrawable;
    public ConstraintLayout clContainer;
    public ImageView ivTag;
    public TextView tvFinalPrice;
    public TextView tvOriginalPrice;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MembershipPriceView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MembershipPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MembershipPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bgDrawable = Resource.INSTANCE.getDrawable(R$drawable.bg_membership_price_gray);
        initView(context);
        initTypedArray(context, attributeSet);
    }

    public final void setOriginalPrice(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextView textView = this.tvOriginalPrice;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOriginalPrice");
            textView = null;
        }
        textView.setText(Resource.getString(R$string.store_membership_origin_price, price));
    }

    public final void setFinalPrice(@NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        TextView textView = this.tvFinalPrice;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFinalPrice");
            textView = null;
        }
        textView.setText(Resource.getString(R$string.store_membership_origin_price, price));
        TextView textView2 = this.tvFinalPrice;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFinalPrice");
            textView2 = null;
        }
        StoreUIExtensionsKt.handlePriceUI$default(textView2, price, false, 2, null);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_membership_price, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_original_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvOriginalPrice = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_final_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvFinalPrice = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivTag = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.cl_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.clContainer = (ConstraintLayout) viewFindViewById4;
        ImageView imageView = this.ivTag;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTag");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_membership_save);
        TextView textView2 = this.tvOriginalPrice;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOriginalPrice");
        } else {
            textView = textView2;
        }
        TextViewExtensionsKt.addStrikeThrough(textView);
    }

    public final void initTypedArray(Context context, AttributeSet attribute) {
        if (attribute != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attribute, R$styleable.MembershipPriceView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.MembershipPriceView_ms_bgDrawable);
            this.bgDrawable = drawable;
            if (drawable != null) {
                ConstraintLayout constraintLayout = this.clContainer;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clContainer");
                    constraintLayout = null;
                }
                constraintLayout.setBackground(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
