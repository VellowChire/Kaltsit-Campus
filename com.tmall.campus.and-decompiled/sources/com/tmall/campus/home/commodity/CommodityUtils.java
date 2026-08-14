package com.tmall.campus.home.commodity;

import com.alibaba.fastjson.JSON;
import com.anythink.nativead.api.NativeAd;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.home.main.bean.FeedsChannelResourceCode;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0005JE\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/home/commodity/CommodityUtils;", "", "", "Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannel;", "resolveFeedsChannel", "()Ljava/util/List;", "", "getFirstFeedsChannel", "()Ljava/lang/String;", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "resolveOperationCommodity", "type", "adNode", "programNode", "", "location", "Lcom/anythink/nativead/api/NativeAd;", "adData", "getCommodityAd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/anythink/nativead/api/NativeAd;)Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "getAdInterval", "()I", "", "isInListAdLoop", "()Z", "getResourceCount", "()Ljava/lang/Integer;", "getAdLocation", "(Ljava/lang/String;)Ljava/util/List;", "adId", "makeAdCommodityInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/anythink/nativead/api/NativeAd;)Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "<init>", "()V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommodityUtils {

    @NotNull
    public static final CommodityUtils INSTANCE = new CommodityUtils();

    @Nullable
    public final List<FeedsChannelResourceCode.FeedsChannel> resolveFeedsChannel() {
        try {
            return JSON.parseArray((String) KVPreferences.INSTANCE.get("commodity_feeds_channel", ""), FeedsChannelResourceCode.FeedsChannel.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String getFirstFeedsChannel() {
        FeedsChannelResourceCode.FeedsChannel feedsChannel;
        try {
            List<FeedsChannelResourceCode.FeedsChannel> listResolveFeedsChannel = resolveFeedsChannel();
            if (listResolveFeedsChannel == null || (feedsChannel = (FeedsChannelResourceCode.FeedsChannel) CollectionsKt___CollectionsKt.firstOrNull((List) listResolveFeedsChannel)) == null) {
                return null;
            }
            return feedsChannel.getChannelType();
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final List<CommodityInfo> resolveOperationCommodity() {
        try {
            return JSON.parseArray((String) KVPreferences.INSTANCE.get("operation_commodity_list", ""), CommodityInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final CommodityInfo getCommodityAd(@NotNull String type, @Nullable String adNode, @Nullable String programNode, @Nullable Integer location, @Nullable NativeAd adData) {
        Intrinsics.checkNotNullParameter(type, "type");
        String adid$default = CampusAd.getAdid$default(adNode, programNode, null, location, 4, null);
        if (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default)) {
            return null;
        }
        return makeAdCommodityInfo(type, adid$default, location, adData);
    }

    public final CommodityInfo makeAdCommodityInfo(String type, String adId, Integer location, NativeAd adData) {
        return new CommodityInfo(type, null, null, null, null, null, null, null, null, null, null, null, null, null, adId, location, adData);
    }

    public final int getAdInterval() {
        Integer intOrNull;
        String extension = CampusAd.INSTANCE.getExtension(AdNode.INLIST.getNode(), "interval");
        if (extension == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(extension)) == null) {
            return 5;
        }
        return intOrNull.intValue();
    }

    public final boolean isInListAdLoop() {
        Boolean booleanStrictOrNull;
        String extension = CampusAd.INSTANCE.getExtension(AdNode.INLIST.getNode(), "inlistLoop");
        if (extension == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(extension)) == null) {
            return false;
        }
        return booleanStrictOrNull.booleanValue();
    }

    @Nullable
    public final Integer getResourceCount() {
        return CampusAd.INSTANCE.getResourceCount(AdNode.INLIST.getNode());
    }

    @NotNull
    public final List<String> getAdLocation(@NotNull String adNode) {
        Intrinsics.checkNotNullParameter(adNode, "adNode");
        return CampusAd.INSTANCE.getAdLocation(adNode);
    }
}
