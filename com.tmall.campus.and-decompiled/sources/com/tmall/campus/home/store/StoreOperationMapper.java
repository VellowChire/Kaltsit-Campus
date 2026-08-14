package com.tmall.campus.home.store;

import com.tmall.campus.home.store.StoreOperateResourceCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000.ArrangeInfo;

/* JADX INFO: compiled from: StoreOperationMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0004J-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b)\u0010$J\u000f\u0010*\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b*\u0010$J%\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010,\u001a\u00020+2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\b\u0012\u0004\u0012\u0002000\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\b\u0012\u0004\u0012\u0002040\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\b\u0012\u0004\u0012\u0002040\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u000103¢\u0006\u0004\b7\u00106J\u001f\u0010:\u001a\b\u0012\u0004\u0012\u0002090\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010<¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\b\u0012\u0004\u0012\u00020=0\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010D¢\u0006\u0004\bH\u0010GJ\u0019\u0010I\u001a\u00020\u001c2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u001c¢\u0006\u0004\bK\u0010\u001eJ\u0019\u0010L\u001a\u00020\u001c2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bL\u0010JJ\u0019\u0010M\u001a\u00020\u001c2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bM\u0010JJ\r\u0010N\u001a\u00020\u001c¢\u0006\u0004\bN\u0010\u001eR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010O¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperationMapper;", "", "", "getMembershipGoodsNumber", "()I", "getSpecialOfferGoodsNumber", "getFullReductionGoodsNumber", "getCouponBagNumber", "getCouponCenterNumber", "getGroupBuyingCouponNumber", "couponBagNum", "couponCenterNum", "groupBuyingNum", "", "LArrangeInfo;", "handleCouponArrange", "(III)Ljava/util/List;", "specialOfferNumber", "fullReductionNumber", "handleLimitedTimeDiscountArrange", "(II)Ljava/util/List;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;", "data", "", "setData", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;)V", "getArrange", "()Ljava/util/List;", "", "isTakeawayExists", "()Z", "arrangeList", "isToStoreExists", "(Ljava/util/List;)Z", "", "getToStoreJumpUrl", "()Ljava/lang/String;", "getNonPaidMemberJumpUrl", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "getToStorePromotionDesc", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode$PromotionDesc;", "getCouponPackJumpUrl", "getCouponCenterJumpUrl", "Lcom/tmall/campus/home/store/StoreOperationItemType;", "moduleType", "getArrangeInfoByType", "(Lcom/tmall/campus/home/store/StoreOperationItemType;Ljava/util/List;)LArrangeInfo;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPromotion;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "getValidMSGoods", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPromotion;)Ljava/util/List;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityInfo;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityItem;", "getValidSOGoods", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$LimitedTimeActivityInfo;)Ljava/util/List;", "getValidFRGoods", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponBagPromotionInfo;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponPack;", "getValidCouponBags", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponBagPromotionInfo;)Ljava/util/List;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponListPromotion;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "getValidCouponCenters", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponListPromotion;)Ljava/util/List;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingInfo;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingItem;", "getValidGroupBuyingCoupons", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$GroupBuyingInfo;)Ljava/util/List;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayCategory;", "getValidTakeawaysCategories", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$TakeawayInfo;)Ljava/util/List;", "getValidTakeawayCoupons", "isUserInMembership", "(Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;)Z", "needToShowOpenGuide", "isStoreSupportedPaidMember", "isRetailStoreGoodsExist", "needShowMemberUI", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$StorePromotion;", "<init>", "()V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStoreOperationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreOperationMapper.kt\ncom/tmall/campus/home/store/StoreOperationMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1549#2:311\n1620#2,3:312\n1549#2:315\n1620#2,3:316\n766#2:320\n857#2,2:321\n766#2:323\n857#2,2:324\n766#2:326\n857#2,2:327\n766#2:329\n857#2,2:330\n766#2:332\n857#2,2:333\n766#2:335\n857#2,2:336\n766#2:338\n857#2,2:339\n766#2:341\n857#2,2:342\n1#3:319\n*S KotlinDebug\n*F\n+ 1 StoreOperationMapper.kt\ncom/tmall/campus/home/store/StoreOperationMapper\n*L\n84#1:311\n84#1:312,3\n94#1:315\n94#1:316,3\n148#1:320\n148#1:321,2\n156#1:323\n156#1:324,2\n164#1:326\n164#1:327,2\n172#1:329\n172#1:330,2\n180#1:332\n180#1:333,2\n188#1:335\n188#1:336,2\n196#1:338\n196#1:339,2\n204#1:341\n204#1:342,2\n*E\n"})
public final class StoreOperationMapper {

    @NotNull
    public static final StoreOperationMapper INSTANCE = new StoreOperationMapper();

    @Nullable
    public static StoreOperateResourceCode.StorePromotion data;

    public final void setData(@NotNull StoreOperateResourceCode.StorePromotion data2) {
        Intrinsics.checkNotNullParameter(data2, "data");
        data = data2;
    }

    @NotNull
    public final List<ArrangeInfo> getArrange() {
        ArrayList arrayList = new ArrayList();
        int membershipGoodsNumber = getMembershipGoodsNumber();
        int couponBagNumber = getCouponBagNumber();
        int couponCenterNumber = getCouponCenterNumber();
        int groupBuyingCouponNumber = getGroupBuyingCouponNumber();
        int specialOfferGoodsNumber = getSpecialOfferGoodsNumber();
        int fullReductionGoodsNumber = getFullReductionGoodsNumber();
        arrayList.addAll(handleCouponArrange(couponBagNumber, couponCenterNumber, groupBuyingCouponNumber));
        int i = membershipGoodsNumber > 0 ? membershipGoodsNumber : specialOfferGoodsNumber + fullReductionGoodsNumber;
        if (i > 0) {
            if (1 > i || i >= 4) {
                i = (4 > i || i >= 8) ? 8 : 4;
            }
            if (membershipGoodsNumber > 0) {
                arrayList.add(new ArrangeInfo(StoreOperationItemType.MEMBERSHIP_PRICE_GOODS, Math.min(4, membershipGoodsNumber), 1.0f));
            } else {
                arrayList.addAll(handleLimitedTimeDiscountArrange(specialOfferGoodsNumber, fullReductionGoodsNumber));
            }
            arrayList.add(new ArrangeInfo(StoreOperationItemType.TO_STORE, i, 1.0f));
        }
        return arrayList;
    }

    public final int getMembershipGoodsNumber() {
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return getValidMSGoods(storePromotion != null ? storePromotion.getMembershipPromotion() : null).size();
    }

    public final int getSpecialOfferGoodsNumber() {
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return getValidSOGoods(storePromotion != null ? storePromotion.getLimitedTimeActivity() : null).size();
    }

    public final int getFullReductionGoodsNumber() {
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return getValidFRGoods(storePromotion != null ? storePromotion.getLimitedTimeActivity() : null).size();
    }

    public final int getCouponBagNumber() {
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return getValidCouponBags(storePromotion != null ? storePromotion.getCouponPackPromotion() : null).size();
    }

    public final int getCouponCenterNumber() {
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return getValidCouponCenters(storePromotion != null ? storePromotion.getOfflineCouponListPromotion() : null).size();
    }

    public final int getGroupBuyingCouponNumber() {
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return getValidGroupBuyingCoupons(storePromotion != null ? storePromotion.getGroupBuyingInfo() : null).size();
    }

    public final boolean isTakeawayExists() {
        StoreOperateResourceCode.TakeawayInfo takeawayInfo;
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        List<StoreOperateResourceCode.TakeawayCategory> categoryList = (storePromotion == null || (takeawayInfo = storePromotion.getTakeawayInfo()) == null) ? null : takeawayInfo.getCategoryList();
        return !(categoryList == null || categoryList.isEmpty());
    }

    public final boolean isToStoreExists(@NotNull List<ArrangeInfo> arrangeList) {
        Intrinsics.checkNotNullParameter(arrangeList, "arrangeList");
        List<ArrangeInfo> list = arrangeList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ArrangeInfo) it.next()).getType());
        }
        return arrayList.contains(StoreOperationItemType.TO_STORE) || arrayList.contains(StoreOperationItemType.GROUP_BUYING_COUPON) || arrayList.contains(StoreOperationItemType.SAVE_MONEY_COUPON_BAG) || arrayList.contains(StoreOperationItemType.COUPON_CENTER);
    }

    @Nullable
    public final String getToStoreJumpUrl() {
        StoreOperateResourceCode.StorePromotion storePromotion;
        StoreOperateResourceCode.LimitedTimeActivityInfo limitedTimeActivity;
        StoreOperateResourceCode.MembershipPromotion membershipPromotion;
        if (getMembershipGoodsNumber() > 0) {
            StoreOperateResourceCode.StorePromotion storePromotion2 = data;
            if (storePromotion2 == null || (membershipPromotion = storePromotion2.getMembershipPromotion()) == null) {
                return null;
            }
            return membershipPromotion.getJumpUrl();
        }
        if ((getSpecialOfferGoodsNumber() <= 0 && getFullReductionGoodsNumber() <= 0) || (storePromotion = data) == null || (limitedTimeActivity = storePromotion.getLimitedTimeActivity()) == null) {
            return null;
        }
        return limitedTimeActivity.getJumpUrl();
    }

    @Nullable
    public final String getNonPaidMemberJumpUrl() {
        StoreOperateResourceCode.StorePromotion storePromotion;
        StoreOperateResourceCode.MembershipPromotion membershipPromotion;
        if (getMembershipGoodsNumber() <= 0 || (storePromotion = data) == null || (membershipPromotion = storePromotion.getMembershipPromotion()) == null) {
            return null;
        }
        return membershipPromotion.getJumpUrl();
    }

    @Nullable
    public final StoreOperateResourceCode.PromotionDesc getToStorePromotionDesc() {
        StoreOperateResourceCode.StorePromotion storePromotion;
        StoreOperateResourceCode.LimitedTimeActivityInfo limitedTimeActivity;
        StoreOperateResourceCode.MembershipPromotion membershipPromotion;
        if (getMembershipGoodsNumber() > 0) {
            StoreOperateResourceCode.StorePromotion storePromotion2 = data;
            if (storePromotion2 == null || (membershipPromotion = storePromotion2.getMembershipPromotion()) == null) {
                return null;
            }
            return membershipPromotion.getPromotionDesc();
        }
        if ((getSpecialOfferGoodsNumber() <= 0 && getFullReductionGoodsNumber() <= 0) || (storePromotion = data) == null || (limitedTimeActivity = storePromotion.getLimitedTimeActivity()) == null) {
            return null;
        }
        return limitedTimeActivity.getPromotionDesc();
    }

    @Nullable
    public final String getCouponPackJumpUrl() {
        StoreOperateResourceCode.StorePromotion storePromotion;
        StoreOperateResourceCode.CouponBagPromotionInfo couponPackPromotion;
        if (getCouponBagNumber() <= 0 || (storePromotion = data) == null || (couponPackPromotion = storePromotion.getCouponPackPromotion()) == null) {
            return null;
        }
        return couponPackPromotion.getJumpUrl();
    }

    @Nullable
    public final String getCouponCenterJumpUrl() {
        StoreOperateResourceCode.StorePromotion storePromotion;
        StoreOperateResourceCode.CouponListPromotion offlineCouponListPromotion;
        if (getCouponCenterNumber() <= 0 || (storePromotion = data) == null || (offlineCouponListPromotion = storePromotion.getOfflineCouponListPromotion()) == null) {
            return null;
        }
        return offlineCouponListPromotion.getJumpUrl();
    }

    @Nullable
    public final ArrangeInfo getArrangeInfoByType(@NotNull StoreOperationItemType moduleType, @NotNull List<ArrangeInfo> arrangeList) {
        Object next;
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(arrangeList, "arrangeList");
        Iterator<T> it = arrangeList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ArrangeInfo) next).getType() == moduleType) {
                break;
            }
        }
        return (ArrangeInfo) next;
    }

    public static /* synthetic */ List getValidMSGoods$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.MembershipPromotion membershipPromotion, int i, Object obj) {
        if ((i & 1) != 0) {
            membershipPromotion = null;
        }
        return storeOperationMapper.getValidMSGoods(membershipPromotion);
    }

    @NotNull
    public final List<StoreOperateResourceCode.MembershipPriceItem> getValidMSGoods(@Nullable StoreOperateResourceCode.MembershipPromotion data2) {
        String itemTitle;
        List<StoreOperateResourceCode.MembershipPriceItem> memberShipPromotionItems;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getMembershipPromotion() : null;
        }
        if (data2 != null && (memberShipPromotionItems = data2.getMemberShipPromotionItems()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(memberShipPromotionItems);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.MembershipPriceItem membershipPriceItem = (StoreOperateResourceCode.MembershipPriceItem) obj;
            if (membershipPriceItem.getOrdinaryPrice() != null && membershipPriceItem.getPromotionPrice() != null && (itemTitle = membershipPriceItem.getItemTitle()) != null && !StringsKt__StringsJVMKt.isBlank(itemTitle)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List getValidSOGoods$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.LimitedTimeActivityInfo limitedTimeActivityInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            limitedTimeActivityInfo = null;
        }
        return storeOperationMapper.getValidSOGoods(limitedTimeActivityInfo);
    }

    @NotNull
    public final List<StoreOperateResourceCode.LimitedTimeActivityItem> getValidSOGoods(@Nullable StoreOperateResourceCode.LimitedTimeActivityInfo data2) {
        String originalPrice;
        String price;
        String name;
        List<StoreOperateResourceCode.LimitedTimeActivityItem> activityList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getLimitedTimeActivity() : null;
        }
        if (data2 != null && (activityList = data2.getActivityList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(activityList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.LimitedTimeActivityItem limitedTimeActivityItem = (StoreOperateResourceCode.LimitedTimeActivityItem) obj;
            if (Intrinsics.areEqual(limitedTimeActivityItem.getType(), "ITEM") && (originalPrice = limitedTimeActivityItem.getOriginalPrice()) != null && !StringsKt__StringsJVMKt.isBlank(originalPrice) && (price = limitedTimeActivityItem.getPrice()) != null && !StringsKt__StringsJVMKt.isBlank(price) && (name = limitedTimeActivityItem.getName()) != null && !StringsKt__StringsJVMKt.isBlank(name)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List getValidFRGoods$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.LimitedTimeActivityInfo limitedTimeActivityInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            limitedTimeActivityInfo = null;
        }
        return storeOperationMapper.getValidFRGoods(limitedTimeActivityInfo);
    }

    @NotNull
    public final List<StoreOperateResourceCode.LimitedTimeActivityItem> getValidFRGoods(@Nullable StoreOperateResourceCode.LimitedTimeActivityInfo data2) {
        String detailDesc;
        String name;
        List<StoreOperateResourceCode.LimitedTimeActivityItem> activityList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getLimitedTimeActivity() : null;
        }
        if (data2 != null && (activityList = data2.getActivityList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(activityList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.LimitedTimeActivityItem limitedTimeActivityItem = (StoreOperateResourceCode.LimitedTimeActivityItem) obj;
            if (Intrinsics.areEqual(limitedTimeActivityItem.getType(), "SHOP") && (detailDesc = limitedTimeActivityItem.getDetailDesc()) != null && !StringsKt__StringsJVMKt.isBlank(detailDesc) && (name = limitedTimeActivityItem.getName()) != null && !StringsKt__StringsJVMKt.isBlank(name)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List getValidCouponBags$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.CouponBagPromotionInfo couponBagPromotionInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            couponBagPromotionInfo = null;
        }
        return storeOperationMapper.getValidCouponBags(couponBagPromotionInfo);
    }

    @NotNull
    public final List<StoreOperateResourceCode.CouponPack> getValidCouponBags(@Nullable StoreOperateResourceCode.CouponBagPromotionInfo data2) {
        String price;
        String originalPrice;
        List<StoreOperateResourceCode.CouponPack> couponPackList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getCouponPackPromotion() : null;
        }
        if (data2 != null && (couponPackList = data2.getCouponPackList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(couponPackList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.CouponPack couponPack = (StoreOperateResourceCode.CouponPack) obj;
            String itemShowName = couponPack.getItemShowName();
            if (itemShowName != null && !StringsKt__StringsJVMKt.isBlank(itemShowName) && (price = couponPack.getPrice()) != null && !StringsKt__StringsJVMKt.isBlank(price) && (originalPrice = couponPack.getOriginalPrice()) != null && !StringsKt__StringsJVMKt.isBlank(originalPrice)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List getValidCouponCenters$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.CouponListPromotion couponListPromotion, int i, Object obj) {
        if ((i & 1) != 0) {
            couponListPromotion = null;
        }
        return storeOperationMapper.getValidCouponCenters(couponListPromotion);
    }

    @NotNull
    public final List<StoreOperateResourceCode.CouponCenterInfo> getValidCouponCenters(@Nullable StoreOperateResourceCode.CouponListPromotion data2) {
        List<StoreOperateResourceCode.CouponCenterInfo> couponList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getOfflineCouponListPromotion() : null;
        }
        if (data2 != null && (couponList = data2.getCouponList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(couponList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            String displayAmount = ((StoreOperateResourceCode.CouponCenterInfo) obj).getDisplayAmount();
            if (!(displayAmount == null || StringsKt__StringsJVMKt.isBlank(displayAmount))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List getValidGroupBuyingCoupons$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.GroupBuyingInfo groupBuyingInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            groupBuyingInfo = null;
        }
        return storeOperationMapper.getValidGroupBuyingCoupons(groupBuyingInfo);
    }

    @NotNull
    public final List<StoreOperateResourceCode.GroupBuyingItem> getValidGroupBuyingCoupons(@Nullable StoreOperateResourceCode.GroupBuyingInfo data2) {
        String displayAmount;
        List<StoreOperateResourceCode.GroupBuyingItem> groupCouponInfoList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getGroupBuyingInfo() : null;
        }
        if (data2 != null && (groupCouponInfoList = data2.getGroupCouponInfoList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(groupCouponInfoList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.GroupBuyingItem groupBuyingItem = (StoreOperateResourceCode.GroupBuyingItem) obj;
            String name = groupBuyingItem.getName();
            if (name != null && !StringsKt__StringsJVMKt.isBlank(name) && (displayAmount = groupBuyingItem.getDisplayAmount()) != null && !StringsKt__StringsJVMKt.isBlank(displayAmount)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<StoreOperateResourceCode.TakeawayCategory> getValidTakeawaysCategories(@Nullable StoreOperateResourceCode.TakeawayInfo data2) {
        String picUrl;
        String jumpUrl;
        List<StoreOperateResourceCode.TakeawayCategory> categoryList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getTakeawayInfo() : null;
        }
        if (data2 != null && (categoryList = data2.getCategoryList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(categoryList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.TakeawayCategory takeawayCategory = (StoreOperateResourceCode.TakeawayCategory) obj;
            String name = takeawayCategory.getName();
            if (name != null && !StringsKt__StringsJVMKt.isBlank(name) && (picUrl = takeawayCategory.getPicUrl()) != null && !StringsKt__StringsJVMKt.isBlank(picUrl) && (jumpUrl = takeawayCategory.getJumpUrl()) != null && !StringsKt__StringsJVMKt.isBlank(jumpUrl)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<StoreOperateResourceCode.CouponCenterInfo> getValidTakeawayCoupons(@Nullable StoreOperateResourceCode.TakeawayInfo data2) {
        String name;
        List<StoreOperateResourceCode.CouponCenterInfo> couponList;
        List listFilterNotNull = null;
        if (data2 == null) {
            StoreOperateResourceCode.StorePromotion storePromotion = data;
            data2 = storePromotion != null ? storePromotion.getTakeawayInfo() : null;
        }
        if (data2 != null && (couponList = data2.getCouponList()) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(couponList);
        }
        if (listFilterNotNull == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            StoreOperateResourceCode.CouponCenterInfo couponCenterInfo = (StoreOperateResourceCode.CouponCenterInfo) obj;
            String displayAmount = couponCenterInfo.getDisplayAmount();
            if (displayAmount != null && !StringsKt__StringsJVMKt.isBlank(displayAmount) && (name = couponCenterInfo.getName()) != null && !StringsKt__StringsJVMKt.isBlank(name)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ boolean isUserInMembership$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.StorePromotion storePromotion, int i, Object obj) {
        if ((i & 1) != 0) {
            storePromotion = null;
        }
        return storeOperationMapper.isUserInMembership(storePromotion);
    }

    public final boolean isUserInMembership(@Nullable StoreOperateResourceCode.StorePromotion data2) {
        StoreOperateResourceCode.PaidMemberInfo paidMemberInfo;
        String opening;
        if (data2 == null) {
            data2 = data;
        }
        if (data2 == null || (paidMemberInfo = data2.getPaidMemberInfo()) == null || (opening = paidMemberInfo.getOpening()) == null) {
            return false;
        }
        return Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(opening), Boolean.TRUE);
    }

    public final boolean needToShowOpenGuide() {
        StoreOperateResourceCode.StoreInfo storeInfo;
        String paidMemberStore;
        StoreOperateResourceCode.StorePromotion storePromotion = data;
        return (storePromotion == null || (storeInfo = storePromotion.getStoreInfo()) == null || (paidMemberStore = storeInfo.getPaidMemberStore()) == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(paidMemberStore), Boolean.TRUE) || isUserInMembership$default(this, null, 1, null)) ? false : true;
    }

    public static /* synthetic */ boolean isStoreSupportedPaidMember$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.StorePromotion storePromotion, int i, Object obj) {
        if ((i & 1) != 0) {
            storePromotion = null;
        }
        return storeOperationMapper.isStoreSupportedPaidMember(storePromotion);
    }

    public final boolean isStoreSupportedPaidMember(@Nullable StoreOperateResourceCode.StorePromotion data2) {
        StoreOperateResourceCode.StoreInfo storeInfo;
        String paidMemberStore;
        if (data2 == null) {
            data2 = data;
        }
        if (data2 == null || (storeInfo = data2.getStoreInfo()) == null || (paidMemberStore = storeInfo.getPaidMemberStore()) == null) {
            return false;
        }
        return Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(paidMemberStore), Boolean.TRUE);
    }

    public static /* synthetic */ boolean isRetailStoreGoodsExist$default(StoreOperationMapper storeOperationMapper, StoreOperateResourceCode.StorePromotion storePromotion, int i, Object obj) {
        if ((i & 1) != 0) {
            storePromotion = null;
        }
        return storeOperationMapper.isRetailStoreGoodsExist(storePromotion);
    }

    public final boolean isRetailStoreGoodsExist(@Nullable StoreOperateResourceCode.StorePromotion data2) {
        if (data2 == null) {
            data2 = data;
        }
        if (!getValidMSGoods(data2 != null ? data2.getMembershipPromotion() : null).isEmpty()) {
            return true;
        }
        if (!getValidSOGoods(data2 != null ? data2.getLimitedTimeActivity() : null).isEmpty()) {
            return true;
        }
        return getValidFRGoods(data2 != null ? data2.getLimitedTimeActivity() : null).isEmpty() ^ true;
    }

    public final boolean needShowMemberUI() {
        return isStoreSupportedPaidMember$default(this, null, 1, null) || needToShowOpenGuide();
    }

    public final List<ArrangeInfo> handleCouponArrange(int couponBagNum, int couponCenterNum, int groupBuyingNum) {
        ArrayList arrayList = new ArrayList();
        int i = 2;
        if (groupBuyingNum > 0) {
            int iMin = Math.min(groupBuyingNum, 2);
            arrayList.add(new ArrangeInfo(StoreOperationItemType.GROUP_BUYING_COUPON, iMin, 1.0f));
            i = 2 - iMin;
        }
        if (couponBagNum > 0 && i > 0) {
            int iMin2 = Math.min(couponBagNum, i);
            arrayList.add(new ArrangeInfo(StoreOperationItemType.SAVE_MONEY_COUPON_BAG, iMin2, 1.0f));
            i -= iMin2;
        }
        if (couponCenterNum > 0 && i > 0) {
            arrayList.add(new ArrangeInfo(StoreOperationItemType.COUPON_CENTER, Math.min(couponCenterNum, i), 1.0f));
        }
        return arrayList;
    }

    public final List<ArrangeInfo> handleLimitedTimeDiscountArrange(int specialOfferNumber, int fullReductionNumber) {
        ArrayList arrayList = new ArrayList();
        if (specialOfferNumber <= 0 || fullReductionNumber <= 0) {
            if (specialOfferNumber > 0) {
                arrayList.add(new ArrangeInfo(StoreOperationItemType.SPECIAL_OFFER_GOODS, Math.min(specialOfferNumber, 4), 1.0f));
            } else if (fullReductionNumber > 0) {
                arrayList.add(new ArrangeInfo(StoreOperationItemType.FULL_REDUCTION_GOODS, Math.min(fullReductionNumber, 4), 1.0f));
            }
        } else if (specialOfferNumber >= 2 && fullReductionNumber >= 2) {
            arrayList.add(new ArrangeInfo(StoreOperationItemType.SPECIAL_OFFER_GOODS, Math.min(specialOfferNumber, 2), 0.5f));
            arrayList.add(new ArrangeInfo(StoreOperationItemType.FULL_REDUCTION_GOODS, Math.min(fullReductionNumber, 2), 0.5f));
        } else if (specialOfferNumber >= 2) {
            arrayList.add(new ArrangeInfo(StoreOperationItemType.SPECIAL_OFFER_GOODS, Math.min(specialOfferNumber, 3), 0.75f));
            arrayList.add(new ArrangeInfo(StoreOperationItemType.FULL_REDUCTION_GOODS, Math.min(fullReductionNumber, 1), 0.25f));
        } else if (fullReductionNumber >= 2) {
            arrayList.add(new ArrangeInfo(StoreOperationItemType.SPECIAL_OFFER_GOODS, Math.min(specialOfferNumber, 1), 0.25f));
            arrayList.add(new ArrangeInfo(StoreOperationItemType.FULL_REDUCTION_GOODS, Math.min(fullReductionNumber, 3), 0.75f));
        } else {
            arrayList.add(new ArrangeInfo(StoreOperationItemType.SPECIAL_OFFER_GOODS, Math.min(specialOfferNumber, 1), 0.5f));
            arrayList.add(new ArrangeInfo(StoreOperationItemType.FULL_REDUCTION_GOODS, Math.min(fullReductionNumber, 1), 0.5f));
        }
        return arrayList;
    }
}
