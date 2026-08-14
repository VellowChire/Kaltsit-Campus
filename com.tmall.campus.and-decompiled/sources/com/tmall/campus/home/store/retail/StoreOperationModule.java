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
import androidx.lifecycle.LifecycleOwner;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationItemType;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.home.store.retail.paidmember.OpenGuideModule;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.ArrangeInfo;

/* JADX INFO: compiled from: StoreOperationModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002JL\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\r2\b\u0010$\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\r2\b\u0010&\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u000fJ\b\u0010,\u001a\u00020\u001fH\u0002J\b\u0010-\u001a\u00020\u001fH\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/StoreOperationModule;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "arrangeList", "", "LArrangeInfo;", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;", "ivRight", "Landroid/widget/ImageView;", "ivStoreIcon", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "llModuleContainer", "Landroid/widget/LinearLayout;", "llOpenGuideContainer", "rootView", "Landroid/view/View;", "titleContainer", "tvMore", "Landroid/widget/TextView;", "tvTitle", "addLifeCycleOwner", "", "buildOpenGuideModule", "buildTakeawayModule", "buildToStoreModule", "mgArrangeInfo", "soArrangeInfo", "frArrangeInfo", "cpArrangeInfo", "ccArrangeInfo", "gbArrangeInfo", "initView", "setData", "storePromotion", "updateTitleContainer", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nStoreOperationModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreOperationModule.kt\ncom/tmall/campus/home/store/retail/StoreOperationModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
public final class StoreOperationModule extends ConstraintLayout {

    @NotNull
    public final List<ArrangeInfo> arrangeList;

    @Nullable
    public StoreOperateResourceCode.StorePromotion data;
    public ImageView ivRight;
    public ImageView ivStoreIcon;

    @Nullable
    public LifecycleOwner lifecycleOwner;
    public LinearLayout llModuleContainer;
    public LinearLayout llOpenGuideContainer;
    public View rootView;
    public ConstraintLayout titleContainer;
    public TextView tvMore;
    public TextView tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoreOperationModule(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoreOperationModule(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreOperationModule(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.arrangeList = new ArrayList();
        initView(context);
    }

    public final void setData(@NotNull StoreOperateResourceCode.StorePromotion storePromotion) {
        Intrinsics.checkNotNullParameter(storePromotion, "storePromotion");
        this.data = storePromotion;
        this.arrangeList.clear();
        StoreOperationMapper.INSTANCE.setData(storePromotion);
        updateView();
    }

    public final void addLifeCycleOwner(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
    }

    private final void initView(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.module_store_operate, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        View viewFindViewById = viewInflate.findViewById(R$id.tv_store_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_open_guide_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llOpenGuideContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.title_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.titleContainer = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_store_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivStoreIcon = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvMore = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivRight = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.ll_module_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.llModuleContainer = (LinearLayout) viewFindViewById7;
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.StoreOperationModule$initView$1$1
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
                String defaultUrl;
                StoreOperateResourceCode.StorePromotion storePromotion = this.this$0.data;
                if (storePromotion == null || (defaultUrl = storePromotion.getDefaultUrl()) == null) {
                    return;
                }
                NavigatorHelperKt.openUrl(viewInflate, defaultUrl);
                Logger.INSTANCE.viewClick("Page_Home", BlockEnum.STOREMODULE_MORE.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, defaultUrl));
            }
        });
    }

    private final void updateView() {
        StoreOperateResourceCode.StorePromotion storePromotion = this.data;
        if (storePromotion != null) {
            Logger.INSTANCE.bindExposureTag(this, BlockEnum.STOREMODULE.getBlock(), "0", BeanUtils.INSTANCE.beanListToMap(storePromotion));
            LinearLayout linearLayout = this.llModuleContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llModuleContainer");
                linearLayout = null;
            }
            linearLayout.removeAllViews();
            LinearLayout linearLayout2 = this.llOpenGuideContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llOpenGuideContainer");
                linearLayout2 = null;
            }
            linearLayout2.removeAllViews();
            String storeName = storePromotion.getStoreName();
            if (storeName != null) {
                TextView textView = this.tvTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView = null;
                }
                textView.setText(storeName);
            }
            List<ArrangeInfo> list = this.arrangeList;
            StoreOperationMapper storeOperationMapper = StoreOperationMapper.INSTANCE;
            list.addAll(storeOperationMapper.getArrange());
            ArrangeInfo arrangeInfoByType = storeOperationMapper.getArrangeInfoByType(StoreOperationItemType.MEMBERSHIP_PRICE_GOODS, this.arrangeList);
            ArrangeInfo arrangeInfoByType2 = storeOperationMapper.getArrangeInfoByType(StoreOperationItemType.SPECIAL_OFFER_GOODS, this.arrangeList);
            ArrangeInfo arrangeInfoByType3 = storeOperationMapper.getArrangeInfoByType(StoreOperationItemType.FULL_REDUCTION_GOODS, this.arrangeList);
            ArrangeInfo arrangeInfoByType4 = storeOperationMapper.getArrangeInfoByType(StoreOperationItemType.SAVE_MONEY_COUPON_BAG, this.arrangeList);
            ArrangeInfo arrangeInfoByType5 = storeOperationMapper.getArrangeInfoByType(StoreOperationItemType.COUPON_CENTER, this.arrangeList);
            ArrangeInfo arrangeInfoByType6 = storeOperationMapper.getArrangeInfoByType(StoreOperationItemType.GROUP_BUYING_COUPON, this.arrangeList);
            updateTitleContainer();
            if (StoreOperationMapper.isStoreSupportedPaidMember$default(storeOperationMapper, null, 1, null) || StoreOperationMapper.isUserInMembership$default(storeOperationMapper, null, 1, null)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                buildOpenGuideModule(context);
            }
            if (storeOperationMapper.isTakeawayExists()) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                buildTakeawayModule(context2);
            }
            if (storeOperationMapper.isToStoreExists(this.arrangeList)) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                buildToStoreModule(context3, arrangeInfoByType, arrangeInfoByType2, arrangeInfoByType3, arrangeInfoByType4, arrangeInfoByType5, arrangeInfoByType6);
            }
        }
    }

    public final void buildOpenGuideModule(Context context) {
        StoreOperateResourceCode.StoreInfo storeInfo;
        LinearLayout linearLayout = null;
        if (StoreOperationMapper.INSTANCE.needToShowOpenGuide()) {
            LinearLayout linearLayout2 = this.llOpenGuideContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llOpenGuideContainer");
                linearLayout2 = null;
            }
            ViewExtensionsKt.visible(linearLayout2);
            OpenGuideModule openGuideModule = new OpenGuideModule(context);
            StoreOperateResourceCode.StorePromotion storePromotion = this.data;
            if (storePromotion != null && (storeInfo = storePromotion.getStoreInfo()) != null) {
                openGuideModule.setData(storeInfo);
            }
            LinearLayout linearLayout3 = this.llOpenGuideContainer;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llOpenGuideContainer");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.addView(openGuideModule, -1, -2);
            return;
        }
        LinearLayout linearLayout4 = this.llOpenGuideContainer;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llOpenGuideContainer");
        } else {
            linearLayout = linearLayout4;
        }
        ViewExtensionsKt.gone(linearLayout);
    }

    public final void buildTakeawayModule(Context context) {
        StoreOperateResourceCode.TakeawayInfo takeawayInfo;
        StoreOperateResourceCode.StorePromotion storePromotion = this.data;
        if (storePromotion == null || (takeawayInfo = storePromotion.getTakeawayInfo()) == null) {
            return;
        }
        TakeawayModule takeawayModule = new TakeawayModule(context);
        takeawayModule.setData(takeawayInfo);
        takeawayModule.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = this.llModuleContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llModuleContainer");
            linearLayout = null;
        }
        linearLayout.addView(takeawayModule);
    }

    public final void buildToStoreModule(Context context, ArrangeInfo mgArrangeInfo, ArrangeInfo soArrangeInfo, ArrangeInfo frArrangeInfo, ArrangeInfo cpArrangeInfo, ArrangeInfo ccArrangeInfo, ArrangeInfo gbArrangeInfo) {
        ToStoreModule toStoreModule = new ToStoreModule(context);
        toStoreModule.setData(mgArrangeInfo, soArrangeInfo, frArrangeInfo, cpArrangeInfo, ccArrangeInfo, gbArrangeInfo);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (StoreOperationMapper.INSTANCE.isTakeawayExists()) {
            layoutParams.topMargin = (int) StoreUIExtensionsKt.getMargin9_5();
        }
        toStoreModule.setLayoutParams(layoutParams);
        LinearLayout linearLayout = this.llModuleContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llModuleContainer");
            linearLayout = null;
        }
        linearLayout.addView(toStoreModule);
    }

    public final void updateTitleContainer() {
        View view = null;
        if (StoreOperationMapper.isUserInMembership$default(StoreOperationMapper.INSTANCE, null, 1, null)) {
            ConstraintLayout constraintLayout = this.titleContainer;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
                constraintLayout = null;
            }
            Resource resource = Resource.INSTANCE;
            constraintLayout.setBackground(resource.getDrawable(R$drawable.bg_paid_member_title));
            ImageView imageView = this.ivStoreIcon;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivStoreIcon");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_paid_member_store);
            TextView textView = this.tvMore;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMore");
                textView = null;
            }
            textView.setTextColor(resource.getColor(R$color.ct_open_member_guide));
            ImageView imageView2 = this.ivRight;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivRight");
                imageView2 = null;
            }
            imageView2.setImageResource(R$drawable.ic_right_yellowarrow);
            TextView textView2 = this.tvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            textView2.setTextColor(resource.getColor(R$color.ct_open_member_guide));
            View view2 = this.rootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view2 = null;
            }
            view2.setBackground(null);
            LinearLayout linearLayout = this.llModuleContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("llModuleContainer");
            } else {
                view = linearLayout;
            }
            view.setBackground(resource.getDrawable(R$drawable.bg_retail_module));
            return;
        }
        ConstraintLayout constraintLayout2 = this.titleContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleContainer");
            constraintLayout2 = null;
        }
        constraintLayout2.setBackground(null);
        ImageView imageView3 = this.ivStoreIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStoreIcon");
            imageView3 = null;
        }
        imageView3.setImageResource(R$drawable.store_promotion);
        TextView textView3 = this.tvMore;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMore");
            textView3 = null;
        }
        Resource resource2 = Resource.INSTANCE;
        textView3.setTextColor(resource2.getColor(R$color.color_999999));
        ImageView imageView4 = this.ivRight;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRight");
            imageView4 = null;
        }
        imageView4.setImageResource(com.tmall.campus.p1499ui.R$drawable.ic_right_grayarrow);
        TextView textView4 = this.tvTitle;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView4 = null;
        }
        textView4.setTextColor(resource2.getColor(R$color.color_191919));
        LinearLayout linearLayout2 = this.llModuleContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llModuleContainer");
            linearLayout2 = null;
        }
        linearLayout2.setBackground(null);
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view3;
        }
        view.setBackground(resource2.getDrawable(R$drawable.bg_retail_module));
    }
}
