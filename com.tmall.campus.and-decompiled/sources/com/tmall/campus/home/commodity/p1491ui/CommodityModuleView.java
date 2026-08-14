package com.tmall.campus.home.commodity.p1491ui;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.commodity.adapter.CommodityFragmentAdapter;
import com.tmall.campus.home.commodity.p1491ui.CommodityModuleView;
import com.tmall.campus.home.main.bean.FeedsChannelResourceCode;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityModuleView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0006\u0010\u001f\u001a\u00020\u001dJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010!\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010\u0015J\u0016\u0010#\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/ui/CommodityModuleView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "commodityFragment", "Landroidx/fragment/app/Fragment;", "fragmentAdapter", "Lcom/tmall/campus/home/commodity/adapter/CommodityFragmentAdapter;", "ivSearch", "Landroid/widget/ImageView;", "llTabContainer", "Landroidx/appcompat/widget/LinearLayoutCompat;", "rlTab", "searchUrl", "", "tabCommodity", "Lcom/tmall/campus/home/commodity/ui/CommodityTabLayout;", "vpCommodity", "Landroidx/viewpager2/widget/ViewPager2;", "getChildRecyclerView", "Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "initLayoutParams", "", "initView", "reLayout", "setFragmentAdapter", "setSearchUrl", "url", "setTabList", "tabList", "", "Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannel;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommodityModuleView extends ConstraintLayout {

    @Nullable
    public Fragment commodityFragment;

    @Nullable
    public CommodityFragmentAdapter fragmentAdapter;
    public ImageView ivSearch;
    public LinearLayoutCompat llTabContainer;
    public ConstraintLayout rlTab;

    @Nullable
    public String searchUrl;
    public CommodityTabLayout tabCommodity;
    public ViewPager2 vpCommodity;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommodityModuleView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommodityModuleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommodityModuleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void setTabList(@Nullable List<FeedsChannelResourceCode.FeedsChannel> tabList) {
        List<FeedsChannelResourceCode.FeedsChannel> list = tabList;
        if (list == null || list.isEmpty()) {
            return;
        }
        CommodityTabLayout commodityTabLayout = this.tabCommodity;
        if (commodityTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommodity");
            commodityTabLayout = null;
        }
        commodityTabLayout.setTabContentList(tabList);
    }

    public final void setSearchUrl(@Nullable String url) {
        this.searchUrl = url;
        ImageView imageView = null;
        if (url != null && (!StringsKt__StringsJVMKt.isBlank(url))) {
            ImageView imageView2 = this.ivSearch;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSearch");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        ImageView imageView3 = this.ivSearch;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSearch");
        } else {
            imageView = imageView3;
        }
        ViewExtensionsKt.gone(imageView);
    }

    public final void setFragmentAdapter(@NotNull CommodityFragmentAdapter fragmentAdapter) {
        Intrinsics.checkNotNullParameter(fragmentAdapter, "fragmentAdapter");
        this.fragmentAdapter = fragmentAdapter;
        ViewPager2 viewPager2 = this.vpCommodity;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommodity");
            viewPager2 = null;
        }
        viewPager2.setAdapter(fragmentAdapter);
        CommodityTabLayout commodityTabLayout = this.tabCommodity;
        if (commodityTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommodity");
            commodityTabLayout = null;
        }
        ViewPager2 viewPager23 = this.vpCommodity;
        if (viewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommodity");
            viewPager23 = null;
        }
        commodityTabLayout.setUpWithViewPager2(viewPager23);
        ViewPager2 viewPager24 = this.vpCommodity;
        if (viewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommodity");
        } else {
            viewPager22 = viewPager24;
        }
        viewPager22.registerOnPageChangeCallback(new C222561(fragmentAdapter));
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.commodity.ui.CommodityModuleView$setFragmentAdapter$1 */
    /* JADX INFO: compiled from: CommodityModuleView.kt */
    @Metadata(m86442d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m86443d2 = {"com/tmall/campus/home/commodity/ui/CommodityModuleView$setFragmentAdapter$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C222561 extends ViewPager2.OnPageChangeCallback {
        public final /* synthetic */ CommodityFragmentAdapter $fragmentAdapter;

        public C222561(CommodityFragmentAdapter commodityFragmentAdapter) {
            this.$fragmentAdapter = commodityFragmentAdapter;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(final int position) {
            ViewPager2 viewPager2 = CommodityModuleView.this.vpCommodity;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vpCommodity");
                viewPager2 = null;
            }
            final CommodityModuleView commodityModuleView = CommodityModuleView.this;
            final CommodityFragmentAdapter commodityFragmentAdapter = this.$fragmentAdapter;
            viewPager2.postDelayed(new Runnable() { // from class: com.tmall.campus.home.commodity.ui.CommodityModuleView$setFragmentAdapter$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CommodityModuleView.C222561.onPageSelected$lambda$0(commodityModuleView, commodityFragmentAdapter, position);
                }
            }, 200L);
            super.onPageSelected(position);
        }

        public static final void onPageSelected$lambda$0(CommodityModuleView this$0, CommodityFragmentAdapter fragmentAdapter, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(fragmentAdapter, "$fragmentAdapter");
            this$0.commodityFragment = fragmentAdapter.getFragmentByIndex(i);
        }
    }

    @Nullable
    public final CommodityRecyclerView getChildRecyclerView() {
        Fragment fragment = this.commodityFragment;
        if (!(fragment instanceof CommodityFragment)) {
            return null;
        }
        CommodityFragment commodityFragment = fragment instanceof CommodityFragment ? (CommodityFragment) fragment : null;
        if (commodityFragment != null) {
            return commodityFragment.getRvCommodity();
        }
        return null;
    }

    public final void reLayout() {
        initLayoutParams();
    }

    private final void initLayoutParams() {
        ViewPager2 viewPager2 = this.vpCommodity;
        LinearLayoutCompat linearLayoutCompat = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpCommodity");
            viewPager2 = null;
        }
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        int correctDp = (int) UnitExtensionsKt.getCorrectDp(93);
        int correctDp2 = (int) UnitExtensionsKt.getCorrectDp(46);
        LinearLayoutCompat linearLayoutCompat2 = this.llTabContainer;
        if (linearLayoutCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llTabContainer");
        } else {
            linearLayoutCompat = linearLayoutCompat2;
        }
        layoutParams.height = ((DeviceUtils.INSTANCE.getScreenHeight() - correctDp) - correctDp2) - linearLayoutCompat.getMeasuredHeight();
    }

    private final void initView(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_commodity_module, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tab_commodity);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tabCommodity = (CommodityTabLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.vp_commodity);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.vpCommodity = (ViewPager2) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivSearch = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.ll_tab_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.llTabContainer = (LinearLayoutCompat) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.cl_tab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.rlTab = (ConstraintLayout) viewFindViewById5;
        LinearLayoutCompat linearLayoutCompat = this.llTabContainer;
        ImageView imageView = null;
        if (linearLayoutCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llTabContainer");
            linearLayoutCompat = null;
        }
        linearLayoutCompat.post(new Runnable() { // from class: com.tmall.campus.home.commodity.ui.CommodityModuleView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CommodityModuleView.initView$lambda$1$lambda$0(this.f$0);
            }
        });
        CommodityTabLayout commodityTabLayout = this.tabCommodity;
        if (commodityTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabCommodity");
            commodityTabLayout = null;
        }
        commodityTabLayout.setOnTabReselected(new Function1<Integer, Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommodityModuleView$initView$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Integer num) {
                if (num != null) {
                    CommodityModuleView commodityModuleView = this.this$0;
                    int iIntValue = num.intValue();
                    CommodityFragmentAdapter commodityFragmentAdapter = commodityModuleView.fragmentAdapter;
                    Fragment fragmentByIndex = commodityFragmentAdapter != null ? commodityFragmentAdapter.getFragmentByIndex(iIntValue) : null;
                    CommodityFragment commodityFragment = fragmentByIndex instanceof CommodityFragment ? (CommodityFragment) fragmentByIndex : null;
                    if (commodityFragment != null) {
                        commodityFragment.refreshCommodityFlow();
                    }
                }
            }
        });
        ImageView imageView2 = this.ivSearch;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSearch");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.ui.CommodityModuleView$initView$1$3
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
                String str = this.this$0.searchUrl;
                if (str != null) {
                    Context context2 = context;
                    INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                    if (iNavigator != null) {
                        Uri uri = Uri.parse(str);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        iNavigator.openPage(context2, uri);
                    }
                }
            }
        });
    }

    public static final void initView$lambda$1$lambda$0(CommodityModuleView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initLayoutParams();
    }
}
