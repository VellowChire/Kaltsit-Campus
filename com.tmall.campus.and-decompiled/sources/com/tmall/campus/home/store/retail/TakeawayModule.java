package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.MarginPageTransformer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakeawayModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010 \u001a\u00020\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/TakeawayModule;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CommonCouponInfo;", "bannerAdapter", "Lcom/tmall/campus/home/store/retail/CouponBannerAdapter;", "categoryView", "Lcom/tmall/campus/home/store/retail/TakeawayCategoryView;", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;", "mapper", "Lcom/tmall/campus/home/store/retail/TakeawayCouponMapper;", "getMapper", "()Lcom/tmall/campus/home/store/retail/TakeawayCouponMapper;", "mapper$delegate", "Lkotlin/Lazy;", "tvOperation", "Landroid/widget/TextView;", "fillBanner", "", "fillTakeawayCategory", "init", "setData", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTakeawayModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakeawayModule.kt\ncom/tmall/campus/home/store/retail/TakeawayModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
public final class TakeawayModule extends ConstraintLayout {
    public Banner<StoreOperateResourceCode.CommonCouponInfo> banner;

    @Nullable
    public CouponBannerAdapter bannerAdapter;
    public TakeawayCategoryView categoryView;

    @Nullable
    public StoreOperateResourceCode.TakeawayInfo data;

    /* JADX INFO: renamed from: mapper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapper;
    public TextView tvOperation;

    private final TakeawayCouponMapper getMapper() {
        return (TakeawayCouponMapper) this.mapper.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TakeawayModule(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TakeawayModule(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakeawayModule(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mapper = LazyKt__LazyJVMKt.lazy(new Function0<TakeawayCouponMapper>() { // from class: com.tmall.campus.home.store.retail.TakeawayModule$mapper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TakeawayCouponMapper invoke() {
                return new TakeawayCouponMapper();
            }
        });
        init(context);
    }

    public final void setData(@Nullable StoreOperateResourceCode.TakeawayInfo data) {
        this.data = data;
        TextView textView = this.tvOperation;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOperation");
            textView = null;
        }
        StoreUIExtensionsKt.initOperationText(textView, data != null ? data.getPromotionDesc() : null);
        Logger.INSTANCE.bindExposureTag(this, BlockEnum.STOREMODULE_TAKEAWAY.getBlock(), "0", data != null ? BeanUtils.INSTANCE.beanListToMap(data) : null);
        fillTakeawayCategory();
        if (StoreOperationMapper.isRetailStoreGoodsExist$default(StoreOperationMapper.INSTANCE, null, 1, null)) {
            fillBanner();
        }
    }

    private final void init(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.module_takeaway, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_operation);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvOperation = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.banner = (Banner) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.takeaway_category_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.categoryView = (TakeawayCategoryView) viewFindViewById3;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.TakeawayModule$init$1$1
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
                String jumpUrl;
                StoreOperateResourceCode.TakeawayInfo takeawayInfo = this.this$0.data;
                if (takeawayInfo == null || (jumpUrl = takeawayInfo.getJumpUrl()) == null) {
                    return;
                }
                View view = viewInflate;
                Intrinsics.checkNotNull(view);
                NavigatorHelperKt.openUrl(view, jumpUrl);
            }
        });
    }

    public final void fillTakeawayCategory() {
        List<StoreOperateResourceCode.TakeawayCategory> categoryList;
        StoreOperateResourceCode.TakeawayInfo takeawayInfo = this.data;
        TakeawayCategoryView takeawayCategoryView = null;
        List<StoreOperateResourceCode.TakeawayCategory> listFilterNotNull = (takeawayInfo == null || (categoryList = takeawayInfo.getCategoryList()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(categoryList);
        List<StoreOperateResourceCode.TakeawayCategory> list = listFilterNotNull;
        if (list == null || list.isEmpty()) {
            TakeawayCategoryView takeawayCategoryView2 = this.categoryView;
            if (takeawayCategoryView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("categoryView");
            } else {
                takeawayCategoryView = takeawayCategoryView2;
            }
            ViewExtensionsKt.gone(takeawayCategoryView);
            return;
        }
        TakeawayCategoryView takeawayCategoryView3 = this.categoryView;
        if (takeawayCategoryView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryView");
            takeawayCategoryView3 = null;
        }
        ViewExtensionsKt.visible(takeawayCategoryView3);
        TakeawayCategoryView takeawayCategoryView4 = this.categoryView;
        if (takeawayCategoryView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryView");
        } else {
            takeawayCategoryView = takeawayCategoryView4;
        }
        takeawayCategoryView.setData(listFilterNotNull);
    }

    public final void fillBanner() {
        Banner<StoreOperateResourceCode.CommonCouponInfo> banner;
        List<StoreOperateResourceCode.CouponCenterInfo> couponList;
        StoreOperateResourceCode.TakeawayInfo takeawayInfo = this.data;
        Banner<StoreOperateResourceCode.CommonCouponInfo> banner2 = null;
        List listFilterNotNull = (takeawayInfo == null || (couponList = takeawayInfo.getCouponList()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(couponList);
        List list = listFilterNotNull;
        if (list == null || list.isEmpty()) {
            Banner<StoreOperateResourceCode.CommonCouponInfo> banner3 = this.banner;
            if (banner3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
            } else {
                banner2 = banner3;
            }
            ViewExtensionsKt.gone(banner2);
            return;
        }
        Banner<StoreOperateResourceCode.CommonCouponInfo> banner4 = this.banner;
        if (banner4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner4 = null;
        }
        ViewExtensionsKt.visible(banner4);
        CouponBannerAdapter couponBannerAdapter = new CouponBannerAdapter();
        this.bannerAdapter = couponBannerAdapter;
        Banner<StoreOperateResourceCode.CommonCouponInfo> banner5 = this.banner;
        if (banner5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner5 = null;
        }
        banner5.setAdapter(couponBannerAdapter);
        Logger logger = Logger.INSTANCE;
        Banner<StoreOperateResourceCode.CommonCouponInfo> banner6 = this.banner;
        if (banner6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner = null;
        } else {
            banner = banner6;
        }
        Logger.bindExposureTag$default(logger, banner, BlockEnum.STOREMODULE_TAKEAWAY_COUPONS.getBlock(), "0", null, 8, null);
        Banner<StoreOperateResourceCode.CommonCouponInfo> banner7 = this.banner;
        if (banner7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
        } else {
            banner2 = banner7;
        }
        banner2.setOrientation(1);
        banner2.setScrollDuration(800);
        banner2.setData(getMapper().transform(listFilterNotNull));
        banner2.addPageTransformer(new MarginPageTransformer((int) StoreUIExtensionsKt.getMargin4()));
        banner2.setUserInputEnabled(false);
    }
}
