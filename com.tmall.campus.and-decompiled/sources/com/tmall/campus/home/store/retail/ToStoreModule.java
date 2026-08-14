package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.home.store.retail.paidmember.FullReductionItemView;
import com.tmall.campus.home.store.retail.paidmember.SpecialOfferGoodsItemView;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.ArrangeInfo;

/* JADX INFO: compiled from: ToStoreModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010.\u001a\u00020/2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u00100\u001a\u00020/H\u0002J\b\u00101\u001a\u00020/H\u0002J\u0010\u00102\u001a\u00020/2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002JN\u00103\u001a\u00020/2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\fJ\u0010\u00104\u001a\u00020/2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b \u0010!R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/ToStoreModule;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ccArrangeInfo", "LArrangeInfo;", "ccMapper", "Lcom/tmall/campus/home/store/retail/CouponCenterMapper;", "getCcMapper", "()Lcom/tmall/campus/home/store/retail/CouponCenterMapper;", "ccMapper$delegate", "Lkotlin/Lazy;", "cpArrangeInfo", "cpMapper", "Lcom/tmall/campus/home/store/retail/CouponPackMapper;", "getCpMapper", "()Lcom/tmall/campus/home/store/retail/CouponPackMapper;", "cpMapper$delegate", "discountGoods", "", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityItem;", "frArrangeInfo", "gbArrangeInfo", "groupBuyingMapper", "Lcom/tmall/campus/home/store/retail/GroupBuyingCouponMapper;", "getGroupBuyingMapper", "()Lcom/tmall/campus/home/store/retail/GroupBuyingCouponMapper;", "groupBuyingMapper$delegate", "ivTitle", "Landroid/widget/ImageView;", "llContainer", "Landroid/widget/LinearLayout;", "llCouponContainer", "membershipGoods", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "mgArrangeInfo", "spArrangeInfo", "tvOperation", "Landroid/widget/TextView;", "fillCoupon", "", "fillLimitedTimeDiscountGoods", "fillMembershipGoods", "init", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nToStoreModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToStoreModule.kt\ncom/tmall/campus/home/store/retail/ToStoreModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n1#2:230\n1864#3,3:231\n*S KotlinDebug\n*F\n+ 1 ToStoreModule.kt\ncom/tmall/campus/home/store/retail/ToStoreModule\n*L\n184#1:231,3\n*E\n"})
public final class ToStoreModule extends ConstraintLayout {

    @Nullable
    public ArrangeInfo ccArrangeInfo;

    /* JADX INFO: renamed from: ccMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ccMapper;

    @Nullable
    public ArrangeInfo cpArrangeInfo;

    /* JADX INFO: renamed from: cpMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy cpMapper;

    @NotNull
    public final List<StoreOperateResourceCode.LimitedTimeActivityItem> discountGoods;

    @Nullable
    public ArrangeInfo frArrangeInfo;

    @Nullable
    public ArrangeInfo gbArrangeInfo;

    /* JADX INFO: renamed from: groupBuyingMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy groupBuyingMapper;
    public ImageView ivTitle;
    public LinearLayout llContainer;
    public LinearLayout llCouponContainer;

    @NotNull
    public final List<StoreOperateResourceCode.MembershipPriceItem> membershipGoods;

    @Nullable
    public ArrangeInfo mgArrangeInfo;

    @Nullable
    public ArrangeInfo spArrangeInfo;
    public TextView tvOperation;

    private final CouponPackMapper getCpMapper() {
        return (CouponPackMapper) this.cpMapper.getValue();
    }

    private final CouponCenterMapper getCcMapper() {
        return (CouponCenterMapper) this.ccMapper.getValue();
    }

    private final GroupBuyingCouponMapper getGroupBuyingMapper() {
        return (GroupBuyingCouponMapper) this.groupBuyingMapper.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToStoreModule(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToStoreModule(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToStoreModule(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.membershipGoods = new ArrayList();
        this.discountGoods = new ArrayList();
        this.cpMapper = LazyKt__LazyJVMKt.lazy(new Function0<CouponPackMapper>() { // from class: com.tmall.campus.home.store.retail.ToStoreModule$cpMapper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CouponPackMapper invoke() {
                return new CouponPackMapper();
            }
        });
        this.ccMapper = LazyKt__LazyJVMKt.lazy(new Function0<CouponCenterMapper>() { // from class: com.tmall.campus.home.store.retail.ToStoreModule$ccMapper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CouponCenterMapper invoke() {
                return new CouponCenterMapper();
            }
        });
        this.groupBuyingMapper = LazyKt__LazyJVMKt.lazy(new Function0<GroupBuyingCouponMapper>() { // from class: com.tmall.campus.home.store.retail.ToStoreModule$groupBuyingMapper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final GroupBuyingCouponMapper invoke() {
                return new GroupBuyingCouponMapper();
            }
        });
        init(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setData(@Nullable ArrangeInfo mgArrangeInfo, @Nullable ArrangeInfo spArrangeInfo, @Nullable ArrangeInfo frArrangeInfo, @Nullable ArrangeInfo cpArrangeInfo, @Nullable ArrangeInfo ccArrangeInfo, @Nullable ArrangeInfo gbArrangeInfo) {
        this.mgArrangeInfo = mgArrangeInfo;
        this.spArrangeInfo = spArrangeInfo;
        this.frArrangeInfo = frArrangeInfo;
        this.cpArrangeInfo = cpArrangeInfo;
        this.ccArrangeInfo = ccArrangeInfo;
        this.gbArrangeInfo = gbArrangeInfo;
        this.membershipGoods.clear();
        this.discountGoods.clear();
        List<StoreOperateResourceCode.MembershipPriceItem> list = this.membershipGoods;
        StoreOperationMapper storeOperationMapper = StoreOperationMapper.INSTANCE;
        list.addAll(StoreOperationMapper.getValidMSGoods$default(storeOperationMapper, null, 1, null));
        if (spArrangeInfo != null && spArrangeInfo.getNumber() > 0) {
            List<StoreOperateResourceCode.LimitedTimeActivityItem> list2 = this.discountGoods;
            if (spArrangeInfo != null) {
                List listEmptyList = StoreOperationMapper.getValidSOGoods$default(storeOperationMapper, null, 1, null).subList(0, spArrangeInfo.getNumber());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                list2.addAll(listEmptyList);
            }
        }
        if (frArrangeInfo != null && frArrangeInfo.getNumber() > 0) {
            List<StoreOperateResourceCode.LimitedTimeActivityItem> list3 = this.discountGoods;
            if (frArrangeInfo != null) {
                List listEmptyList2 = StoreOperationMapper.getValidFRGoods$default(storeOperationMapper, null, 1, null).subList(0, frArrangeInfo.getNumber());
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                list3.addAll(listEmptyList2);
            }
        }
        Logger.bindExposureTag$default(Logger.INSTANCE, this, BlockEnum.STOREMODULE_TOSTORE.getBlock(), "0", null, 8, null);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        updateView(context);
    }

    private final void init(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.module_to_store, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivTitle = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_operation);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvOperation = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.ll_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.llContainer = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.ll_coupon_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.llCouponContainer = (LinearLayout) viewFindViewById4;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.ToStoreModule$init$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                String toStoreJumpUrl = StoreOperationMapper.INSTANCE.getToStoreJumpUrl();
                if (toStoreJumpUrl != null) {
                    View view = viewInflate;
                    Intrinsics.checkNotNull(view);
                    NavigatorHelperKt.openUrl(view, toStoreJumpUrl);
                }
            }
        });
    }

    public final void updateView(Context context) {
        ArrangeInfo arrangeInfo;
        StoreOperationMapper storeOperationMapper = StoreOperationMapper.INSTANCE;
        LinearLayout linearLayout = null;
        if (storeOperationMapper.needShowMemberUI() && (arrangeInfo = this.mgArrangeInfo) != null && arrangeInfo.getNumber() > 0) {
            ImageView imageView = this.ivTitle;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_cost_save_member);
        } else {
            ImageView imageView2 = this.ivTitle;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTitle");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_tostore_logo);
        }
        TextView textView = this.tvOperation;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOperation");
            textView = null;
        }
        StoreUIExtensionsKt.initOperationText(textView, storeOperationMapper.getToStorePromotionDesc());
        LinearLayout linearLayout2 = this.llContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llContainer");
            linearLayout2 = null;
        }
        linearLayout2.removeAllViews();
        LinearLayout linearLayout3 = this.llContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llContainer");
        } else {
            linearLayout = linearLayout3;
        }
        ViewExtensionsKt.visible(linearLayout);
        if (this.mgArrangeInfo != null) {
            fillMembershipGoods();
        } else {
            fillLimitedTimeDiscountGoods();
        }
        ArrangeInfo arrangeInfo2 = this.cpArrangeInfo;
        int number = arrangeInfo2 != null ? arrangeInfo2.getNumber() : 0;
        ArrangeInfo arrangeInfo3 = this.ccArrangeInfo;
        int number2 = number + (arrangeInfo3 != null ? arrangeInfo3.getNumber() : 0);
        ArrangeInfo arrangeInfo4 = this.gbArrangeInfo;
        if (number2 + (arrangeInfo4 != null ? arrangeInfo4.getNumber() : 0) > 0) {
            fillCoupon(context);
        }
    }

    public final void fillMembershipGoods() {
        if (this.mgArrangeInfo == null) {
            return;
        }
        float screenW = ((DeviceUtils.INSTANCE.getScreenW() - StoreUIExtensionsKt.getMargin40()) - (4 * StoreUIExtensionsKt.getMargin75())) / 3;
        ArrangeInfo arrangeInfo = this.mgArrangeInfo;
        Intrinsics.checkNotNull(arrangeInfo);
        int number = arrangeInfo.getNumber();
        for (int i = 0; i < number; i++) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MembershipGoodsItemView membershipGoodsItemView = new MembershipGoodsItemView(context);
            membershipGoodsItemView.setData(this.membershipGoods.get(i));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i == 0) {
                layoutParams.setMarginStart((int) StoreUIExtensionsKt.getMargin8());
            }
            if (i != 0) {
                layoutParams.setMarginStart((int) screenW);
            }
            membershipGoodsItemView.setLayoutParams(layoutParams);
            LinearLayout linearLayout = this.llContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llContainer");
                linearLayout = null;
            }
            linearLayout.addView(membershipGoodsItemView);
        }
    }

    public final void fillLimitedTimeDiscountGoods() {
        ArrangeInfo arrangeInfo = this.spArrangeInfo;
        if (arrangeInfo == null && this.frArrangeInfo == null) {
            return;
        }
        int i = 0;
        int number = arrangeInfo != null ? arrangeInfo.getNumber() : 0;
        ArrangeInfo arrangeInfo2 = this.frArrangeInfo;
        int number2 = arrangeInfo2 != null ? arrangeInfo2.getNumber() : 0;
        float screenW = ((DeviceUtils.INSTANCE.getScreenW() - StoreUIExtensionsKt.getMargin40()) - (4 * StoreUIExtensionsKt.getMargin75())) / 3;
        while (true) {
            ViewGroup viewGroup = null;
            if (i >= number) {
                break;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SpecialOfferGoodsItemView specialOfferGoodsItemView = new SpecialOfferGoodsItemView(context);
            specialOfferGoodsItemView.setData(this.discountGoods.get(i));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i != 0) {
                layoutParams.leftMargin = (int) StoreUIExtensionsKt.getMargin8();
            } else {
                layoutParams.leftMargin = (int) screenW;
            }
            specialOfferGoodsItemView.setLayoutParams(layoutParams);
            LinearLayout linearLayout = this.llContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llContainer");
            } else {
                viewGroup = linearLayout;
            }
            viewGroup.addView(specialOfferGoodsItemView);
            i++;
        }
        int i2 = number2 + number;
        while (number < i2) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FullReductionItemView fullReductionItemView = new FullReductionItemView(context2);
            fullReductionItemView.setData(this.discountGoods.get(number));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            if (number != 0) {
                layoutParams2.leftMargin = (int) screenW;
            } else {
                layoutParams2.leftMargin = (int) StoreUIExtensionsKt.getMargin8();
            }
            fullReductionItemView.setLayoutParams(layoutParams2);
            LinearLayout linearLayout2 = this.llContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(fullReductionItemView);
            number++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void fillCoupon(Context context) {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        boolean z;
        LinearLayout linearLayout = this.llCouponContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llCouponContainer");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        ArrayList arrayList = new ArrayList();
        ArrangeInfo arrangeInfo = this.gbArrangeInfo;
        boolean z2 = true;
        if (arrangeInfo == null || arrangeInfo.getNumber() <= 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List validGroupBuyingCoupons$default = StoreOperationMapper.getValidGroupBuyingCoupons$default(StoreOperationMapper.INSTANCE, null, 1, null);
            ArrangeInfo arrangeInfo2 = this.gbArrangeInfo;
            listEmptyList = validGroupBuyingCoupons$default.subList(0, arrangeInfo2 != null ? arrangeInfo2.getNumber() : 0);
        }
        ArrangeInfo arrangeInfo3 = this.cpArrangeInfo;
        if (arrangeInfo3 == null || arrangeInfo3.getNumber() <= 0) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List validCouponBags$default = StoreOperationMapper.getValidCouponBags$default(StoreOperationMapper.INSTANCE, null, 1, null);
            ArrangeInfo arrangeInfo4 = this.cpArrangeInfo;
            listEmptyList2 = validCouponBags$default.subList(0, arrangeInfo4 != null ? arrangeInfo4.getNumber() : 0);
        }
        ArrangeInfo arrangeInfo5 = this.ccArrangeInfo;
        if (arrangeInfo5 == null || arrangeInfo5.getNumber() <= 0) {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List validCouponCenters$default = StoreOperationMapper.getValidCouponCenters$default(StoreOperationMapper.INSTANCE, null, 1, null);
            ArrangeInfo arrangeInfo6 = this.ccArrangeInfo;
            listEmptyList3 = validCouponCenters$default.subList(0, arrangeInfo6 != null ? arrangeInfo6.getNumber() : 0);
        }
        List<StoreOperateResourceCode.CommonCouponInfo> listTransform = getGroupBuyingMapper().transform(listEmptyList);
        List<StoreOperateResourceCode.CommonCouponInfo> listTransform2 = getCpMapper().transform(listEmptyList2);
        List<StoreOperateResourceCode.CommonCouponInfo> listTransform3 = getCcMapper().transform(listEmptyList3);
        arrayList.addAll(listTransform);
        arrayList.addAll(listTransform2);
        arrayList.addAll(listTransform3);
        int i = 1984282709;
        if (arrayList.size() != 2) {
            StoreOperateResourceCode.CommonCouponInfo commonCouponInfo = (StoreOperateResourceCode.CommonCouponInfo) arrayList.get(0);
            String type = commonCouponInfo.getType();
            if (type != null) {
                int iHashCode = type.hashCode();
                if (iHashCode != 2447897) {
                    if (iHashCode == 1304881286) {
                        if (type.equals("GROUP_BUY")) {
                            WholeLineGroupCouponItemView wholeLineGroupCouponItemView = new WholeLineGroupCouponItemView(context);
                            wholeLineGroupCouponItemView.setLayoutParams(new LinearLayout.LayoutParams(0, (int) StoreUIExtensionsKt.getMargin40(), 1.0f));
                            wholeLineGroupCouponItemView.setData(commonCouponInfo);
                            LinearLayout linearLayout2 = this.llCouponContainer;
                            if (linearLayout2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("llCouponContainer");
                                linearLayout2 = null;
                            }
                            linearLayout2.addView(wholeLineGroupCouponItemView);
                            return;
                        }
                        return;
                    }
                    if (iHashCode != 1984282709 || !type.equals("CENTER")) {
                        return;
                    }
                } else if (!type.equals("PACK")) {
                    return;
                }
                WholeLineCouponPackItemView wholeLineCouponPackItemView = new WholeLineCouponPackItemView(context, commonCouponInfo.getType(), null, 0, 12, null);
                wholeLineCouponPackItemView.setLayoutParams(new LinearLayout.LayoutParams(0, (int) StoreUIExtensionsKt.getMargin40(), 1.0f));
                wholeLineCouponPackItemView.setData(commonCouponInfo);
                LinearLayout linearLayout3 = this.llCouponContainer;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llCouponContainer");
                    linearLayout3 = null;
                }
                linearLayout3.addView(wholeLineCouponPackItemView);
                return;
            }
            return;
        }
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StoreOperateResourceCode.CommonCouponInfo commonCouponInfo2 = (StoreOperateResourceCode.CommonCouponInfo) obj;
            String type2 = commonCouponInfo2.getType();
            if (type2 != null) {
                int iHashCode2 = type2.hashCode();
                if (iHashCode2 != 2447897) {
                    if (iHashCode2 != 1304881286) {
                        if (iHashCode2 == i && type2.equals("CENTER")) {
                            HalfLineCouponPackItemView halfLineCouponPackItemView = new HalfLineCouponPackItemView(context, commonCouponInfo2.getType(), null, 0, 12, null);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, (int) StoreUIExtensionsKt.getMargin40(), 1.0f);
                            z = true;
                            if (i2 == 1) {
                                layoutParams.setMarginStart((int) StoreUIExtensionsKt.getMargin8());
                            }
                            halfLineCouponPackItemView.setLayoutParams(layoutParams);
                            halfLineCouponPackItemView.setData(commonCouponInfo2);
                            LinearLayout linearLayout4 = this.llCouponContainer;
                            if (linearLayout4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("llCouponContainer");
                                linearLayout4 = null;
                            }
                            linearLayout4.addView(halfLineCouponPackItemView);
                        }
                    } else if (type2.equals("GROUP_BUY")) {
                        HalfLineGroupCouponItemView halfLineGroupCouponItemView = new HalfLineGroupCouponItemView(context, null, 0, 6, null);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, (int) StoreUIExtensionsKt.getMargin40(), 1.0f);
                        if (i2 == 1) {
                            layoutParams2.setMarginStart((int) StoreUIExtensionsKt.getMargin8());
                        }
                        halfLineGroupCouponItemView.setLayoutParams(layoutParams2);
                        halfLineGroupCouponItemView.setData(commonCouponInfo2);
                        LinearLayout linearLayout5 = this.llCouponContainer;
                        if (linearLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("llCouponContainer");
                            linearLayout5 = null;
                        }
                        linearLayout5.addView(halfLineGroupCouponItemView);
                    }
                    z = true;
                } else if (!type2.equals("PACK")) {
                    z = true;
                }
            } else {
                z = z2;
            }
            z2 = z;
            i2 = i3;
            i = 1984282709;
        }
    }
}
