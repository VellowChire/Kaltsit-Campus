package com.tmall.campus.home.main.mapper;

import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.course.CourseOnlineConfigs;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.home.commodity.bean.CommodityOperationResourceCode;
import com.tmall.campus.home.commodity.bean.RecommendCommodityResourceCode;
import com.tmall.campus.home.main.HomeModuleType;
import com.tmall.campus.home.main.bean.FeedsChannelResourceCode;
import com.tmall.campus.home.main.bean.GrandPromotionInfo;
import com.tmall.campus.home.main.bean.HomeListItem;
import com.tmall.campus.home.main.bean.MainPageInfo;
import com.tmall.campus.home.main.bean.MemberBenefitsResourceCode;
import com.tmall.campus.home.main.bean.MemberCodeDetail;
import com.tmall.campus.home.main.bean.MemberCodeInfo;
import com.tmall.campus.home.main.bean.NewUserEqualityEntranceCodeSecond;
import com.tmall.campus.home.main.bean.OperationInfo;
import com.tmall.campus.home.seckill.bean.SeckillAndBenefits;
import com.tmall.campus.home.seckill.bean.SeckillResourceCode;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.home.store.associated.AssociatedStoreList;
import com.tmall.campus.home.store.garden.GardenStoreList;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1499ui.bean.BannerResourceCode;
import com.tmall.campus.p1499ui.bean.ImageBannerInfo;
import com.tmall.campus.p1499ui.bean.MemberGuideResourceCode;
import com.tmall.campus.p1499ui.bean.NormalBannerResourceCode;
import com.tmall.campus.p1499ui.bean.QuickLinkResourceCode;
import com.tmall.campus.p1499ui.bean.WaistCincherResourceCode;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HomeListItemMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 $2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0002J\u0016\u0010\n\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0002J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002H\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0014\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0014\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0002¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#H\u0016¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/home/main/mapper/HomeListItemMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "", "Lcom/tmall/campus/home/main/bean/HomeListItem;", "Lcom/tmall/campus/home/main/bean/MainPageInfo;", "()V", "checkGirdleAd", "", "resultList", "", "downGradeQuickLink", "getDownGradeService", "Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkInfo;", "isAssociateStoreValid", "", "associateStoreList", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStore;", "isBannerListNotExit", "list", "isGardenStoreValid", "gardenStoreList", "Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStore;", "isProductBannerListExit", "isStoreOperationValid", "storePromotion", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;", "quickLinkHooks", "(Ljava/util/List;)Lkotlin/Unit;", "removeNormalBannerList", "safeParseQuickLink", "base64Str", "", "transform", "data", "index", "", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nHomeListItemMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeListItemMapper.kt\ncom/tmall/campus/home/main/mapper/HomeListItemMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n1855#2:363\n1045#2:365\n1855#2,2:366\n1855#2,2:368\n1856#2:370\n1855#2,2:371\n1855#2,2:373\n1864#2,3:375\n1#3:364\n*S KotlinDebug\n*F\n+ 1 HomeListItemMapper.kt\ncom/tmall/campus/home/main/mapper/HomeListItemMapper\n*L\n43#1:363\n120#1:365\n120#1:366,2\n127#1:368,2\n43#1:370\n240#1:371,2\n254#1:373,2\n313#1:375,3\n*E\n"})
public final class HomeListItemMapper extends BaseMapper<List<? extends HomeListItem>, MainPageInfo> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public List<HomeListItem> transform(@NotNull MainPageInfo data, int index) {
        List<String> loadModules;
        BannerResourceCode bannerResourceCode;
        BannerResourceCode.BannerCode bannerCode;
        List<QuickLinkResourceCode.QuickLinkInfo> quickInfoList;
        QuickLinkResourceCode quickLinkResourceCode;
        QuickLinkResourceCode.QuickLinkCode quickLinkCode;
        List<ImageBannerInfo> data2;
        WaistCincherResourceCode waistCincherResourceCode;
        WaistCincherResourceCode.WaistCincherCode waistCincherCode;
        MemberGuideResourceCode memberGuideResourceCode;
        MemberGuideResourceCode.MemberGuideCode memberGuideCode;
        NormalBannerResourceCode normalBannerResourceCode;
        NormalBannerResourceCode.NormalBannerCode normalBannerCode;
        List<MemberBenefitsResourceCode.MemberBenefitsInfo> data3;
        Object next;
        MemberBenefitsResourceCode membershipBenefitsResourceCode;
        MemberBenefitsResourceCode.MemberBenefitsCode newMemberBenefitsCode;
        StoreOperateResourceCode storeOperateResourceCode;
        AssociatedStoreList associatedStoreList;
        Integer resIndex;
        StoreOperateResourceCode storeOperateResourceCode2;
        AssociatedStoreList associatedStoreList2;
        StoreOperateResourceCode storeOperateResourceCode3;
        StoreOperateResourceCode.StoreOperateList storeOperateList;
        Integer resIndex2;
        StoreOperateResourceCode storeOperateResourceCode4;
        StoreOperateResourceCode.StoreOperateList storeOperateList2;
        StoreOperateResourceCode storeOperateResourceCode5;
        GardenStoreList gardenStoreList;
        Integer resIndex3;
        StoreOperateResourceCode storeOperateResourceCode6;
        GardenStoreList gardenStoreList2;
        CommodityOperationResourceCode commodityOperationResourceCode;
        CommodityOperationResourceCode.CommodityOperationCode commodityOperationCode;
        List<FeedsChannelResourceCode.FeedsChannel> data4;
        FeedsChannelResourceCode feedChannelResourceCode;
        String operationText;
        MemberCodeInfo memberCodeInfo;
        MemberCodeDetail memberCodeDetail;
        SeckillResourceCode secKillResourceCode;
        SeckillResourceCode.SeckillCode seckillCode;
        Unit unit;
        RecommendCommodityResourceCode recommendCommodityResourceCode;
        RecommendCommodityResourceCode.RecommendCommodityCode recommendCommodityCode;
        GrandPromotionInfo.MainArea mainArea;
        GrandPromotionInfo grandPromotionInfo;
        GrandPromotionInfo.GrandPromotionDetail grandPromotionDetail;
        GrandPromotionInfo.Data data5;
        NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond;
        NewUserEqualityEntranceCodeSecond.NewUserEquityEntrance newUserEquityEntrance;
        Intrinsics.checkNotNullParameter(data, "data");
        final ArrayList arrayList = new ArrayList();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MainPageInfo.MainPageData resultValue = data.getResultValue();
        boolean z = false;
        if (resultValue != null && (loadModules = resultValue.getLoadModules()) != null) {
            boolean z2 = false;
            SeckillAndBenefits seckillAndBenefits = null;
            for (String str : loadModules) {
                try {
                    HomeModuleType homeModuleType = HomeModuleType.TYPE_PRODUCT_BANNER;
                    if (Intrinsics.areEqual(str, homeModuleType.getServerModuleName())) {
                        MainPageInfo.MainPageContent data6 = resultValue.getData();
                        List<BannerResourceCode.BannerInfo> data7 = (data6 == null || (bannerResourceCode = data6.getBannerResourceCode()) == null || (bannerCode = bannerResourceCode.getBannerCode()) == null) ? null : bannerCode.getData();
                        if (data7 != null && data7.size() >= 4) {
                            arrayList.add(new HomeListItem(homeModuleType.getType(), data7));
                        }
                    } else {
                        HomeModuleType homeModuleType2 = HomeModuleType.TYPE_QUICK_LINK;
                        if (Intrinsics.areEqual(str, homeModuleType2.getServerModuleName())) {
                            MainPageInfo.MainPageContent data8 = resultValue.getData();
                            List<QuickLinkResourceCode.QuickLinkList> data9 = (data8 == null || (quickLinkResourceCode = data8.getQuickLinkResourceCode()) == null || (quickLinkCode = quickLinkResourceCode.getQuickLinkCode()) == null) ? null : quickLinkCode.getData();
                            if (data9 != null && (!data9.isEmpty()) && (quickInfoList = data9.get(0).getQuickInfoList()) != null && (!quickInfoList.isEmpty())) {
                                arrayList.add(new HomeListItem(homeModuleType2.getType(), data9.get(0).getQuickInfoList()));
                            }
                        } else {
                            HomeModuleType homeModuleType3 = HomeModuleType.TYPE_WAIST_BANNER;
                            if (Intrinsics.areEqual(str, homeModuleType3.getServerModuleName())) {
                                MainPageInfo.MainPageContent data10 = resultValue.getData();
                                List<WaistCincherResourceCode.WaistCincherList> data11 = (data10 == null || (waistCincherResourceCode = data10.getWaistCincherResourceCode()) == null || (waistCincherCode = waistCincherResourceCode.getWaistCincherCode()) == null) ? null : waistCincherCode.getData();
                                if (data11 != null && (!data11.isEmpty()) && (data2 = data11.get(0).getData()) != null && (!data2.isEmpty())) {
                                    arrayList.add(new HomeListItem(homeModuleType3.getType(), data11));
                                }
                            } else {
                                HomeModuleType homeModuleType4 = HomeModuleType.TYPE_MEMBER_GUIDE_CODE;
                                if (Intrinsics.areEqual(str, homeModuleType4.getServerModuleName())) {
                                    MainPageInfo.MainPageContent data12 = resultValue.getData();
                                    MemberGuideResourceCode.GuideData data13 = (data12 == null || (memberGuideResourceCode = data12.getMemberGuideResourceCode()) == null || (memberGuideCode = memberGuideResourceCode.getMemberGuideCode()) == null) ? null : memberGuideCode.getData();
                                    if ((data13 != null ? data13.getIconUrl() : null) != null) {
                                        arrayList.add(new HomeListItem(homeModuleType4.getType(), data13));
                                    }
                                } else {
                                    HomeModuleType homeModuleType5 = HomeModuleType.TYPE_NORMAL_BANNER;
                                    if (Intrinsics.areEqual(str, homeModuleType5.getServerModuleName())) {
                                        MainPageInfo.MainPageContent data14 = resultValue.getData();
                                        List<NormalBannerResourceCode.NormalBannerInfo> data15 = (data14 == null || (normalBannerResourceCode = data14.getNormalBannerResourceCode()) == null || (normalBannerCode = normalBannerResourceCode.getNormalBannerCode()) == null) ? null : normalBannerCode.getData();
                                        if (data15 != null && (!data15.isEmpty())) {
                                            arrayList.add(new HomeListItem(homeModuleType5.getType(), data15));
                                        }
                                    } else {
                                        HomeModuleType homeModuleType6 = HomeModuleType.TYPE_MEMBER_BENEFITS;
                                        if (Intrinsics.areEqual(str, homeModuleType6.getServerModuleName())) {
                                            MainPageInfo.MainPageContent data16 = resultValue.getData();
                                            MemberBenefitsResourceCode.MemberBenefitsList data17 = (data16 == null || (membershipBenefitsResourceCode = data16.getMembershipBenefitsResourceCode()) == null || (newMemberBenefitsCode = membershipBenefitsResourceCode.getNewMemberBenefitsCode()) == null) ? null : newMemberBenefitsCode.getData();
                                            if (data17 != null && (data3 = data17.getData()) != null && data3.size() >= 1) {
                                                if (seckillAndBenefits != null) {
                                                    seckillAndBenefits.setNewMemberBenefitsList(data17);
                                                    Iterator it = arrayList.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it.next();
                                                        if (((HomeListItem) next).getType() == HomeModuleType.TYPE_SECKILL.getType()) {
                                                            break;
                                                        }
                                                    }
                                                    HomeListItem homeListItem = (HomeListItem) next;
                                                    if (homeListItem != null) {
                                                        homeListItem.setData(seckillAndBenefits);
                                                    }
                                                } else {
                                                    arrayList.add(new HomeListItem(homeModuleType6.getType(), data17));
                                                }
                                            }
                                        } else if (Intrinsics.areEqual(str, HomeModuleType.TYPE_STORE_OPERATE.getServerModuleName())) {
                                            MainPageInfo.MainPageContent data18 = resultValue.getData();
                                            final GardenStoreList.GardenStore data19 = (data18 == null || (storeOperateResourceCode6 = data18.getStoreOperateResourceCode()) == null || (gardenStoreList2 = storeOperateResourceCode6.getGardenStoreList()) == null) ? null : gardenStoreList2.getData();
                                            MainPageInfo.MainPageContent data20 = resultValue.getData();
                                            int iIntValue = (data20 == null || (storeOperateResourceCode5 = data20.getStoreOperateResourceCode()) == null || (gardenStoreList = storeOperateResourceCode5.getGardenStoreList()) == null || (resIndex3 = gardenStoreList.getResIndex()) == null) ? 1 : resIndex3.intValue();
                                            MainPageInfo.MainPageContent data21 = resultValue.getData();
                                            final List<StoreOperateResourceCode.StorePromotion> data22 = (data21 == null || (storeOperateResourceCode4 = data21.getStoreOperateResourceCode()) == null || (storeOperateList2 = storeOperateResourceCode4.getStoreOperateList()) == null) ? null : storeOperateList2.getData();
                                            MainPageInfo.MainPageContent data23 = resultValue.getData();
                                            int iIntValue2 = (data23 == null || (storeOperateResourceCode3 = data23.getStoreOperateResourceCode()) == null || (storeOperateList = storeOperateResourceCode3.getStoreOperateList()) == null || (resIndex2 = storeOperateList.getResIndex()) == null) ? 2 : resIndex2.intValue();
                                            MainPageInfo.MainPageContent data24 = resultValue.getData();
                                            final List<AssociatedStoreList.AssociatedStore> data25 = (data24 == null || (storeOperateResourceCode2 = data24.getStoreOperateResourceCode()) == null || (associatedStoreList2 = storeOperateResourceCode2.getAssociatedStoreList()) == null) ? null : associatedStoreList2.getData();
                                            MainPageInfo.MainPageContent data26 = resultValue.getData();
                                            Iterator it2 = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m86450to(Integer.valueOf(iIntValue), new Function0<Unit>() { // from class: com.tmall.campus.home.main.mapper.HomeListItemMapper$transform$1$1$indexedStores$1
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
                                                    if (this.this$0.isGardenStoreValid(data19)) {
                                                        arrayList.add(new HomeListItem(HomeModuleType.TYPE_GARDEN_STORE_LIST.getType(), data19));
                                                    }
                                                }
                                            }), TuplesKt.m86450to(Integer.valueOf(iIntValue2), new Function0<Unit>() { // from class: com.tmall.campus.home.main.mapper.HomeListItemMapper$transform$1$1$indexedStores$2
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
                                                    List<StoreOperateResourceCode.StorePromotion> list = data22;
                                                    if (list == null || list.isEmpty() || !this.isStoreOperationValid(data22.get(0))) {
                                                        return;
                                                    }
                                                    arrayList.add(new HomeListItem(HomeModuleType.TYPE_STORE_OPERATE.getType(), data22.get(0)));
                                                }
                                            }), TuplesKt.m86450to(Integer.valueOf((data26 == null || (storeOperateResourceCode = data26.getStoreOperateResourceCode()) == null || (associatedStoreList = storeOperateResourceCode.getAssociatedStoreList()) == null || (resIndex = associatedStoreList.getResIndex()) == null) ? 3 : resIndex.intValue()), new Function0<Unit>() { // from class: com.tmall.campus.home.main.mapper.HomeListItemMapper$transform$1$1$indexedStores$3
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
                                                    List<AssociatedStoreList.AssociatedStore> list = data25;
                                                    if (list == null || list.isEmpty() || !this.isAssociateStoreValid(data25.get(0))) {
                                                        return;
                                                    }
                                                    arrayList.add(new HomeListItem(HomeModuleType.TYPE_ASSOCIATED_STORE_LIST.getType(), data25.get(0)));
                                                    booleanRef.element = true;
                                                }
                                            })}), new Comparator() { // from class: com.tmall.campus.home.main.mapper.HomeListItemMapper$transform$lambda$6$lambda$5$$inlined$sortedBy$1
                                                /* JADX WARN: Multi-variable type inference failed */
                                                @Override // java.util.Comparator
                                                public final int compare(T t, T t2) {
                                                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t).getFirst(), (Integer) ((Pair) t2).getFirst());
                                                }
                                            }).iterator();
                                            while (it2.hasNext()) {
                                                ((Function0) ((Pair) it2.next()).getSecond()).invoke();
                                            }
                                        } else if (Intrinsics.areEqual(str, HomeModuleType.TYPE_COMMODITY_OPERATION.getServerModuleName())) {
                                            MainPageInfo.MainPageContent data27 = resultValue.getData();
                                            List<CommodityInfo> data28 = (data27 == null || (commodityOperationResourceCode = data27.getCommodityOperationResourceCode()) == null || (commodityOperationCode = commodityOperationResourceCode.getCommodityOperationCode()) == null) ? null : commodityOperationCode.getData();
                                            if (data28 == null || !(!data28.isEmpty())) {
                                                KVPreferences.INSTANCE.put("operation_commodity_list", "");
                                            } else {
                                                Iterator<T> it3 = data28.iterator();
                                                while (it3.hasNext()) {
                                                    ((CommodityInfo) it3.next()).setType(HomeModuleType.TYPE_COMMODITY_OPERATION.getModuleName());
                                                }
                                                KVPreferences.INSTANCE.put("operation_commodity_list", new JSONArray(data28).toString());
                                            }
                                        } else if (Intrinsics.areEqual(str, HomeModuleType.TYPE_FEEDS_CHANNEL.getServerModuleName())) {
                                            MainPageInfo.MainPageContent data29 = resultValue.getData();
                                            FeedsChannelResourceCode.FeedsChannelCode feedsChannelCode = (data29 == null || (feedChannelResourceCode = data29.getFeedChannelResourceCode()) == null) ? null : feedChannelResourceCode.getFeedsChannelCode();
                                            if (!booleanRef.element && feedsChannelCode != null && (data4 = feedsChannelCode.getData()) != null && (!data4.isEmpty())) {
                                                try {
                                                    KVPreferences.INSTANCE.put("commodity_feeds_channel", new JSONArray(feedsChannelCode.getData()).toString());
                                                } catch (Exception unused) {
                                                }
                                                z2 = true;
                                            } else {
                                                try {
                                                    KVPreferences.INSTANCE.put("commodity_feeds_channel", "");
                                                } catch (Exception unused2) {
                                                }
                                                z2 = false;
                                            }
                                        } else if (Intrinsics.areEqual(str, HomeModuleType.TYPE_MEMBER_CODE.getServerModuleName())) {
                                            MainPageInfo.MainPageContent data30 = resultValue.getData();
                                            List<OperationInfo> data31 = (data30 == null || (memberCodeInfo = data30.getMemberCodeInfo()) == null || (memberCodeDetail = memberCodeInfo.getMemberCodeDetail()) == null) ? null : memberCodeDetail.getData();
                                            List<OperationInfo> list = data31;
                                            if (list != null && !list.isEmpty()) {
                                                OperationInfo operationInfo = data31.get(0);
                                                if (operationInfo != null && (operationText = operationInfo.getOperationText()) != null && (!StringsKt__StringsJVMKt.isBlank(operationText))) {
                                                    KVPreferences.INSTANCE.put("home_member_code_info", operationInfo.getOperationText());
                                                } else {
                                                    KVPreferences.INSTANCE.put("home_member_code_info", "");
                                                }
                                            } else {
                                                KVPreferences.INSTANCE.put("home_member_code_info", "");
                                            }
                                        } else {
                                            HomeModuleType homeModuleType7 = HomeModuleType.TYPE_SECKILL;
                                            if (Intrinsics.areEqual(str, homeModuleType7.getServerModuleName())) {
                                                MainPageInfo.MainPageContent data32 = resultValue.getData();
                                                SeckillResourceCode.SeckillActivities data33 = (data32 == null || (secKillResourceCode = data32.getSecKillResourceCode()) == null || (seckillCode = secKillResourceCode.getSeckillCode()) == null) ? null : seckillCode.getData();
                                                List<SeckillResourceCode.SeckillActivity> activities = data33 != null ? data33.getActivities() : null;
                                                if (activities != null && !activities.isEmpty()) {
                                                    if (seckillAndBenefits == null) {
                                                        seckillAndBenefits = new SeckillAndBenefits(null, data33);
                                                    } else {
                                                        seckillAndBenefits.setSeckillActivities(data33);
                                                    }
                                                    arrayList.add(new HomeListItem(homeModuleType7.getType(), seckillAndBenefits));
                                                }
                                            } else if (Intrinsics.areEqual(str, HomeModuleType.TYPE_COMMODITY_MODULE.getServerModuleName())) {
                                                MainPageInfo.MainPageContent data34 = resultValue.getData();
                                                List<RecommendCommodityResourceCode.CommodityList> data35 = (data34 == null || (recommendCommodityResourceCode = data34.getRecommendCommodityResourceCode()) == null || (recommendCommodityCode = recommendCommodityResourceCode.getRecommendCommodityCode()) == null) ? null : recommendCommodityCode.getData();
                                                List<RecommendCommodityResourceCode.CommodityList> list2 = data35;
                                                if (list2 != null && !list2.isEmpty()) {
                                                    String searchBoxJumpUrl = data35.get(0).getSearchBoxJumpUrl();
                                                    if (searchBoxJumpUrl != null) {
                                                        KVPreferences.INSTANCE.put("commodity_search_url", searchBoxJumpUrl);
                                                        unit = Unit.INSTANCE;
                                                    } else {
                                                        unit = null;
                                                    }
                                                    if (unit == null) {
                                                        KVPreferences.INSTANCE.put("commodity_search_url", "");
                                                    }
                                                } else {
                                                    KVPreferences.INSTANCE.put("commodity_search_url", "");
                                                }
                                            } else {
                                                HomeModuleType homeModuleType8 = HomeModuleType.TYPE_GRAND_PROMOTION;
                                                if (Intrinsics.areEqual(str, homeModuleType8.getServerModuleName())) {
                                                    MainPageInfo.MainPageContent data36 = resultValue.getData();
                                                    GrandPromotionInfo.GrandPromotion grandPromotion = (data36 == null || (grandPromotionInfo = data36.getGrandPromotionInfo()) == null || (grandPromotionDetail = grandPromotionInfo.getGrandPromotionDetail()) == null || (data5 = grandPromotionDetail.getData()) == null) ? null : data5.getGrandPromotion();
                                                    String picUrl = (grandPromotion == null || (mainArea = grandPromotion.getMainArea()) == null) ? null : mainArea.getPicUrl();
                                                    if (picUrl != null && !StringsKt__StringsJVMKt.isBlank(picUrl)) {
                                                        arrayList.add(new HomeListItem(homeModuleType8.getType(), grandPromotion));
                                                    }
                                                } else {
                                                    HomeModuleType homeModuleType9 = HomeModuleType.TYPE_NEW_USER_EQUALITY_ENTRANCE_SECOND;
                                                    if (Intrinsics.areEqual(str, homeModuleType9.getServerModuleName())) {
                                                        MainPageInfo.MainPageContent data37 = resultValue.getData();
                                                        NewUserEqualityEntranceCodeSecond.Data data38 = (data37 == null || (newUserEqualityEntranceCodeSecond = data37.getNewUserEqualityEntranceCodeSecond()) == null || (newUserEquityEntrance = newUserEqualityEntranceCodeSecond.getNewUserEquityEntrance()) == null) ? null : newUserEquityEntrance.getData();
                                                        String imgUrl = data38 != null ? data38.getImgUrl() : null;
                                                        if (imgUrl != null && !StringsKt__StringsJVMKt.isBlank(imgUrl)) {
                                                            arrayList.add(new HomeListItem(homeModuleType9.getType(), data38));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception unused3) {
                }
            }
            z = z2;
        }
        downGradeQuickLink(arrayList);
        quickLinkHooks(arrayList);
        checkGirdleAd(arrayList);
        if (z) {
            arrayList.add(new HomeListItem(HomeModuleType.TYPE_COMMODITY_MODULE.getType(), null));
        }
        if (!z && (!arrayList.isEmpty())) {
            arrayList.add(new HomeListItem(HomeModuleType.TYPE_NO_MORE_FOOTER.getType(), null));
        }
        return arrayList;
    }

    public final boolean isGardenStoreValid(GardenStoreList.GardenStore gardenStoreList) {
        List<GardenStoreList.GardenStoreInfo> storeList;
        return (gardenStoreList == null || (storeList = gardenStoreList.getStoreList()) == null || storeList.size() < 3) ? false : true;
    }

    public final boolean isAssociateStoreValid(AssociatedStoreList.AssociatedStore associateStoreList) {
        List<AssociatedStoreList.AssociatedStoreInfo> storeList = associateStoreList != null ? associateStoreList.getStoreList() : null;
        return !(storeList == null || storeList.isEmpty());
    }

    public final void checkGirdleAd(List<HomeListItem> resultList) {
        if (resultList.isEmpty()) {
            return;
        }
        String adid$default = CampusAd.getAdid$default(AdNode.GIRDLE.getNode(), AdConfigNode.INDEX_GIRDLE.getProgramNode(), null, null, 12, null);
        Log.d("HomeListItemMapper", "checkGirdleAd: " + adid$default);
        if (adid$default == null || !(!StringsKt__StringsJVMKt.isBlank(adid$default))) {
            return;
        }
        resultList.add(new HomeListItem(HomeModuleType.TYPE_GIRDLE_AD.getType(), adid$default));
    }

    public final boolean isProductBannerListExit(@NotNull List<HomeListItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (HomeListItem homeListItem : list) {
            if (homeListItem.getType() == HomeModuleType.TYPE_PRODUCT_BANNER.getType()) {
                Object data = homeListItem.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.collections.List<com.tmall.campus.ui.bean.BannerResourceCode.BannerInfo>");
                if (((List) data).size() >= 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isBannerListNotExit(@NotNull List<HomeListItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (HomeListItem homeListItem : list) {
            if (homeListItem.getType() == HomeModuleType.TYPE_PRODUCT_BANNER.getType()) {
                Object data = homeListItem.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.collections.List<com.tmall.campus.ui.bean.BannerResourceCode.BannerInfo>");
                if (((List) data).size() >= 4) {
                    return false;
                }
            }
            if (homeListItem.getType() == HomeModuleType.TYPE_NORMAL_BANNER.getType()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final List<HomeListItem> removeNormalBannerList(@NotNull List<HomeListItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        boolean zIsProductBannerListExit = isProductBannerListExit(list);
        List<HomeListItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ListIterator<HomeListItem> listIterator = mutableList.listIterator();
        while (listIterator.hasNext()) {
            HomeListItem next = listIterator.next();
            if (next.getType() == HomeModuleType.TYPE_NORMAL_BANNER.getType() && zIsProductBannerListExit) {
                listIterator.remove();
            }
            if (next.getType() == HomeModuleType.TYPE_MEMBER_GUIDE_CODE.getType()) {
                listIterator.remove();
            }
        }
        return mutableList;
    }

    public final List<QuickLinkResourceCode.QuickLinkInfo> getDownGradeService() {
        if (ConfigUtils.readBoolConfig("home_share_service_downgrade", false)) {
            return safeParseQuickLink(ConfigUtils.readStringConfig("home_share_service_downgrade_list", ""));
        }
        return null;
    }

    public final List<QuickLinkResourceCode.QuickLinkInfo> safeParseQuickLink(String base64Str) {
        try {
            return JSON.parseArray(Base64Utils.INSTANCE.decodeToString(base64Str), QuickLinkResourceCode.QuickLinkInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void downGradeQuickLink(List<HomeListItem> resultList) {
        try {
            int i = 0;
            int i2 = -1;
            for (Object obj : resultList) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((HomeListItem) obj).getType() == HomeModuleType.TYPE_QUICK_LINK.getType()) {
                    i2 = i;
                }
                i = i3;
            }
            List<QuickLinkResourceCode.QuickLinkInfo> downGradeService = getDownGradeService();
            if (downGradeService != null && (!downGradeService.isEmpty()) && (!resultList.isEmpty())) {
                HomeListItem homeListItem = new HomeListItem(HomeModuleType.TYPE_QUICK_LINK.getType(), downGradeService);
                if (i2 != -1) {
                    resultList.set(i2, homeListItem);
                } else {
                    resultList.add(1, homeListItem);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean isStoreOperationValid(StoreOperateResourceCode.StorePromotion storePromotion) {
        if (storePromotion == null) {
            return false;
        }
        StoreOperationMapper storeOperationMapper = StoreOperationMapper.INSTANCE;
        storeOperationMapper.setData(storePromotion);
        return (storeOperationMapper.getValidCouponCenters(storePromotion.getOfflineCouponListPromotion()).isEmpty() ^ true) || (storeOperationMapper.getValidCouponBags(storePromotion.getCouponPackPromotion()).isEmpty() ^ true) || (storeOperationMapper.getValidFRGoods(storePromotion.getLimitedTimeActivity()).isEmpty() ^ true) || (storeOperationMapper.getValidSOGoods(storePromotion.getLimitedTimeActivity()).isEmpty() ^ true) || (storeOperationMapper.getValidMSGoods(storePromotion.getMembershipPromotion()).isEmpty() ^ true) || (storeOperationMapper.getValidTakeawaysCategories(storePromotion.getTakeawayInfo()).isEmpty() ^ true) || (storeOperationMapper.getValidTakeawayCoupons(storePromotion.getTakeawayInfo()).isEmpty() ^ true) || (storeOperationMapper.getValidGroupBuyingCoupons(storePromotion.getGroupBuyingInfo()).isEmpty() ^ true);
    }

    public final Unit quickLinkHooks(List<HomeListItem> resultList) {
        Object next;
        CourseOnlineConfigs.CourseQuickLink courseQuickLink;
        try {
            Iterator<T> it = resultList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((HomeListItem) next).getType() == HomeModuleType.TYPE_QUICK_LINK.getType()) {
                    break;
                }
            }
            HomeListItem homeListItem = (HomeListItem) next;
            Object data = homeListItem != null ? homeListItem.getData() : null;
            ArrayList arrayList = data instanceof ArrayList ? (ArrayList) data : null;
            if (arrayList == null || (courseQuickLink = CourseOnlineConfigs.INSTANCE.getCourseQuickLink()) == null) {
                return null;
            }
            if (courseQuickLink.getIndex() >= 0 && courseQuickLink.getIndex() <= arrayList.size()) {
                QuickLinkResourceCode.QuickLinkInfo quickLinkInfo = new QuickLinkResourceCode.QuickLinkInfo(courseQuickLink.getIcon(), "0", courseQuickLink.getTitle(), courseQuickLink.getJumpUrl(), Integer.valueOf(courseQuickLink.getIndex()));
                Object obj = arrayList.get(courseQuickLink.getIndex());
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (Intrinsics.areEqual(((QuickLinkResourceCode.QuickLinkInfo) obj).getTitle(), quickLinkInfo.getTitle())) {
                    arrayList.set(courseQuickLink.getIndex(), quickLinkInfo);
                } else {
                    arrayList.add(courseQuickLink.getIndex(), quickLinkInfo);
                }
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            e.printStackTrace();
            return Unit.INSTANCE;
        }
    }
}
