package com.tmall.campus.home.store.garden;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.MarginPageTransformer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.ViewTarget;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.home.store.garden.GardenStoreList;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import com.tmall.campus.utils.DeviceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GardenStoreModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u001a\u001a\u00020\u0017H\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenStoreModule;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "bannerAdapter", "Lcom/tmall/campus/home/store/garden/GardenCouponBannerAdapter;", "data", "Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;", "dp16", "ivPromotion", "Landroidx/appcompat/widget/AppCompatImageView;", "llContainer", "Landroid/widget/LinearLayout;", "llGardenEnter", "buildCouponBanner", "", "buildStoreModule", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nGardenStoreModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GardenStoreModule.kt\ncom/tmall/campus/home/store/garden/GardenStoreModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
public final class GardenStoreModule extends ConstraintLayout {

    @NotNull
    public final Banner<StoreOperateResourceCode.CouponCenterInfo> banner;

    @Nullable
    public GardenCouponBannerAdapter bannerAdapter;

    @Nullable
    public GardenStoreList.GardenStore data;
    public final int dp16;

    @NotNull
    public final AppCompatImageView ivPromotion;

    @NotNull
    public final LinearLayout llContainer;

    @NotNull
    public final LinearLayout llGardenEnter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenStoreModule(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenStoreModule(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenStoreModule(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dp16 = (int) Resource.getDimens(R$dimen.dp_16);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.module_garden_store, (ViewGroup) this, true);
        viewInflate.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_garden_module));
        View viewFindViewById = viewInflate.findViewById(R$id.iv_promotion_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivPromotion = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_store_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.banner = (Banner) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.ll_garden_enter);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.llGardenEnter = (LinearLayout) viewFindViewById4;
        setPadding(0, 0, 0, (int) StoreUIExtensionsKt.getMargin8());
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.garden.GardenStoreModule.2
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
                GardenStoreList.GardenStore gardenStore = GardenStoreModule.this.data;
                if (gardenStore == null || (jumpUrl = gardenStore.getJumpUrl()) == null) {
                    return;
                }
                GardenStoreModule gardenStoreModule = GardenStoreModule.this;
                Logger.viewClick$default(Logger.INSTANCE, "Page_Home", BlockEnum.GARDEN_STORE_MORE.getBlock(), null, 4, null);
                NavigatorHelperKt.openUrl(gardenStoreModule, jumpUrl);
            }
        });
    }

    public /* synthetic */ GardenStoreModule(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(@NotNull GardenStoreList.GardenStore data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView();
    }

    private final void updateView() {
        ViewTarget viewTargetInto;
        GardenStoreList.GardenStore gardenStore = this.data;
        if (gardenStore != null) {
            Logger.INSTANCE.bindExposureTag(this, BlockEnum.GARDEN_STORE.getBlock(), "0", BeanUtils.INSTANCE.beanListToMap(gardenStore));
            String promotionPicUrl = gardenStore.getPromotionPicUrl();
            if (promotionPicUrl != null) {
                ViewExtensionsKt.visible(this.ivPromotion);
                viewTargetInto = Glide.with(this.ivPromotion).load(promotionPicUrl).override(Integer.MIN_VALUE, this.dp16).into(this.ivPromotion);
            } else {
                viewTargetInto = null;
            }
            if (viewTargetInto == null) {
                ViewExtensionsKt.gone(this.ivPromotion);
            }
            buildStoreModule();
            buildCouponBanner();
        }
    }

    public final void buildStoreModule() {
        GardenStoreList.GardenStore gardenStore = this.data;
        List<GardenStoreList.GardenStoreInfo> storeList = gardenStore != null ? gardenStore.getStoreList() : null;
        List<GardenStoreList.GardenStoreInfo> list = storeList;
        if (list == null || list.isEmpty()) {
            ViewExtensionsKt.gone(this.llContainer);
            return;
        }
        ViewExtensionsKt.visible(this.llContainer);
        this.llContainer.removeAllViews();
        float screenW = (((DeviceUtils.INSTANCE.getScreenW() - StoreUIExtensionsKt.getMargin24()) - StoreUIExtensionsKt.getMargin16()) - (4 * StoreUIExtensionsKt.getMargin78())) / 3;
        int size = storeList.size();
        for (int i = 0; i < size; i++) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GardenStoreItemView gardenStoreItemView = new GardenStoreItemView(context, null, 0, 6, null);
            gardenStoreItemView.setData(storeList.get(i));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i == 0) {
                layoutParams.setMarginStart((int) StoreUIExtensionsKt.getMargin8_5());
            } else {
                layoutParams.setMarginStart((int) screenW);
            }
            this.llContainer.addView(gardenStoreItemView, layoutParams);
        }
    }

    public final void buildCouponBanner() {
        List<StoreOperateResourceCode.CouponCenterInfo> couponList;
        GardenStoreList.GardenStore gardenStore = this.data;
        List<? extends StoreOperateResourceCode.CouponCenterInfo> listFilterNotNull = (gardenStore == null || (couponList = gardenStore.getCouponList()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(couponList);
        List<? extends StoreOperateResourceCode.CouponCenterInfo> list = listFilterNotNull;
        if (list == null || list.isEmpty()) {
            ViewExtensionsKt.gone(this.banner);
            return;
        }
        ViewExtensionsKt.visible(this.banner);
        GardenCouponBannerAdapter gardenCouponBannerAdapter = new GardenCouponBannerAdapter();
        this.bannerAdapter = gardenCouponBannerAdapter;
        Banner<StoreOperateResourceCode.CouponCenterInfo> banner = this.banner;
        banner.setAdapter(gardenCouponBannerAdapter);
        banner.setOrientation(1);
        banner.setScrollDuration(800);
        banner.setUserInputEnabled(false);
        banner.addPageTransformer(new MarginPageTransformer((int) StoreUIExtensionsKt.getMargin4()));
        banner.setData(listFilterNotNull);
    }
}
