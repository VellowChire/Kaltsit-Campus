package com.tmall.campus.home.store.retail.paidmember;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

/* JADX INFO: compiled from: SpecialOfferPriceView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0019\u001a\u00020\u0012H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/paidmember/SpecialOfferPriceView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bgDrawable", "Landroid/graphics/drawable/Drawable;", "clContainer", "tvFinalPrice", "Landroid/widget/TextView;", "tvOriginalPrice", "initTypedArray", "", "attribute", "initView", "setFinalPrice", C5255e.a.f18114h, "", "setOriginalPrice", "updateBgDrawable", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSpecialOfferPriceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialOfferPriceView.kt\ncom/tmall/campus/home/store/retail/paidmember/SpecialOfferPriceView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class SpecialOfferPriceView extends ConstraintLayout {

    @Nullable
    public Drawable bgDrawable;
    public ConstraintLayout clContainer;
    public TextView tvFinalPrice;
    public TextView tvOriginalPrice;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpecialOfferPriceView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpecialOfferPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecialOfferPriceView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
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
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_special_offer_price, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_final_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvFinalPrice = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_original_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvOriginalPrice = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.cl_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clContainer = (ConstraintLayout) viewFindViewById3;
        TextView textView = this.tvOriginalPrice;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOriginalPrice");
            textView = null;
        }
        TextViewExtensionsKt.addStrikeThrough(textView);
    }

    private final void initTypedArray(Context context, AttributeSet attribute) {
        if (attribute != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attribute, R$styleable.SpecialOfferPriceView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.bgDrawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.SpecialOfferPriceView_so_bgDrawable);
            updateBgDrawable();
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void updateBgDrawable() {
        Drawable drawable = this.bgDrawable;
        if (drawable != null) {
            ConstraintLayout constraintLayout = this.clContainer;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clContainer");
                constraintLayout = null;
            }
            constraintLayout.setBackground(drawable);
        }
    }
}
