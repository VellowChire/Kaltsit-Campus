package com.tmall.campus.p1481ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdCustomView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!B-\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b \u0010\u0011J#\u0010\u0006\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/ad/AdCustomView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "", "", "listener", "setOnCustomClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "data", "", "resourceIndex", "initView", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/lang/Integer;)V", "onBannerItemClick", "Lkotlin/jvm/functions/Function1;", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "clAdTag", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/ad/AdBannerAdapter;", "bannerAdapter$delegate", "Lkotlin/Lazy;", "getBannerAdapter", "()Lcom/tmall/campus/ad/AdBannerAdapter;", "bannerAdapter", "<init>", "(Landroid/content/Context;)V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAdCustomView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdCustomView.kt\ncom/tmall/campus/ad/AdCustomView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1#2:75\n777#3:76\n788#3:77\n1864#3,2:78\n789#3,2:80\n1866#3:82\n791#3:83\n766#3:84\n857#3,2:85\n*S KotlinDebug\n*F\n+ 1 AdCustomView.kt\ncom/tmall/campus/ad/AdCustomView\n*L\n45#1:76\n45#1:77\n45#1:78,2\n45#1:80,2\n45#1:82\n45#1:83\n63#1:84\n63#1:85,2\n*E\n"})
public final class AdCustomView extends ConstraintLayout {
    public Banner<AdResourceCode.ResourceData> banner;

    /* JADX INFO: renamed from: bannerAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy bannerAdapter;
    public ConstraintLayout clAdTag;

    @Nullable
    public Function1<? super String, Unit> onBannerItemClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdCustomView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bannerAdapter = LazyKt__LazyJVMKt.lazy(new Function0<AdBannerAdapter>() { // from class: com.tmall.campus.ad.AdCustomView$bannerAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AdBannerAdapter invoke() {
                return new AdBannerAdapter();
            }
        });
    }

    private final AdBannerAdapter getBannerAdapter() {
        return (AdBannerAdapter) this.bannerAdapter.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdCustomView(@NotNull Context context, @NotNull ViewGroup parent, @NotNull AdResourceCode.AdResource data, @Nullable Integer num) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        initView(context, parent, data, num);
    }

    public /* synthetic */ AdCustomView(Context context, ViewGroup viewGroup, AdResourceCode.AdResource adResource, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, viewGroup, adResource, (i & 8) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initView(Context context, ViewGroup parent, AdResourceCode.AdResource data, Integer resourceIndex) {
        Boolean booleanStrictOrNull;
        parent.removeAllViews();
        String strIsCarousel = data.isCarousel();
        int i = 0;
        boolean zBooleanValue = (strIsCarousel == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsCarousel)) == null) ? false : booleanStrictOrNull.booleanValue();
        List<AdResourceCode.ResourceData> resources = data.getResources();
        View viewInflate = LayoutInflater.from(context).inflate(resources != null && resources.size() > 0 ? R$layout.view_ad_custom : R$layout.view_ad_custom_no_indicator, parent, true);
        View viewFindViewById = viewInflate.findViewById(R$id.banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Banner<AdResourceCode.ResourceData> banner = (Banner) viewFindViewById;
        this.banner = banner;
        ConstraintLayout constraintLayout = null;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        banner.addLifeCycleObserver((LifecycleOwner) context);
        getBannerAdapter().setAdNode(data.getNode());
        Banner<AdResourceCode.ResourceData> banner2 = this.banner;
        if (banner2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner2 = null;
        }
        banner2.setAdapter(getBannerAdapter());
        Banner<AdResourceCode.ResourceData> banner3 = this.banner;
        if (banner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner3 = null;
        }
        banner3.setAutoLoop(zBooleanValue);
        String duration = data.getDuration();
        if (duration != null) {
            Banner<AdResourceCode.ResourceData> banner4 = this.banner;
            if (banner4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
                banner4 = null;
            }
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(duration);
            banner4.setLoopInterval(intOrNull != null ? intOrNull.intValue() : 5000);
        }
        List<AdResourceCode.ResourceData> resources2 = data.getResources();
        if (resources2 != null) {
            try {
                if (resourceIndex != null) {
                    Banner<AdResourceCode.ResourceData> banner5 = this.banner;
                    if (banner5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("banner");
                        banner5 = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : resources2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (i == resourceIndex.intValue()) {
                            arrayList.add(obj);
                        }
                        i = i2;
                    }
                    banner5.setData(arrayList);
                } else {
                    Banner<AdResourceCode.ResourceData> banner6 = this.banner;
                    if (banner6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("banner");
                        banner6 = null;
                    }
                    banner6.setData(resources2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        View viewFindViewById2 = viewInflate.findViewById(R$id.cl_ad_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clAdTag = (ConstraintLayout) viewFindViewById2;
        String strIsShowAdTag = data.isShowAdTag();
        if (strIsShowAdTag != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsShowAdTag), Boolean.TRUE)) {
            ConstraintLayout constraintLayout2 = this.clAdTag;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
            } else {
                constraintLayout = constraintLayout2;
            }
            ViewExtensionsKt.visible(constraintLayout);
            return;
        }
        ConstraintLayout constraintLayout3 = this.clAdTag;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
        } else {
            constraintLayout = constraintLayout3;
        }
        ViewExtensionsKt.gone(constraintLayout);
    }

    public final void setOnCustomClickListener(@Nullable Function1<? super String, Unit> listener) {
        this.onBannerItemClick = listener;
        getBannerAdapter().setOnItemClickListener(this.onBannerItemClick);
    }
}
