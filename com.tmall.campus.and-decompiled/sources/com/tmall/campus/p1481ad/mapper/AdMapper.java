package com.tmall.campus.p1481ad.mapper;

import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ad/mapper/AdMapper;", "", "()V", "getAdDownloadUrl", "", "", "data", "Lcom/tmall/campus/ad/bean/AdResourceCode;", "getOperateFeedAdLcation", "getProgramFeedAdLocation", "getResourceUrlList", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "splashResourceExist", "", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAdMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMapper.kt\ncom/tmall/campus/ad/mapper/AdMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,104:1\n1855#2:105\n1855#2,2:106\n1856#2:108\n1855#2,2:109\n1855#2,2:111\n1855#2:113\n1855#2,2:114\n1856#2:116\n1549#2:117\n1620#2,3:118\n*S KotlinDebug\n*F\n+ 1 AdMapper.kt\ncom/tmall/campus/ad/mapper/AdMapper\n*L\n17#1:105\n20#1:106,2\n17#1:108\n40#1:109,2\n56#1:111,2\n75#1:113\n78#1:114,2\n75#1:116\n98#1:117\n98#1:118,3\n*E\n"})
public final class AdMapper {

    @NotNull
    public static final AdMapper INSTANCE = new AdMapper();

    @NotNull
    public final List<String> getAdDownloadUrl(@Nullable AdResourceCode data) {
        AdResourceCode.AdResource planData;
        List<AdResourceCode.ResourceData> resources;
        ArrayList arrayList = new ArrayList();
        if (data != null) {
            try {
                List<AdResourceCode.AdData> resourceFrameList = data.getResourceFrameList();
                if (resourceFrameList != null) {
                    for (AdResourceCode.AdData adData : resourceFrameList) {
                        if (adData != null && (planData = adData.getPlanData()) != null && Intrinsics.areEqual(planData.getNode(), AdNode.SPLASH.getNode()) && (resources = planData.getResources()) != null) {
                            for (AdResourceCode.ResourceData resourceData : resources) {
                                String url = resourceData != null ? resourceData.getUrl() : null;
                                if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                                    String url2 = resourceData != null ? resourceData.getUrl() : null;
                                    Intrinsics.checkNotNull(url2);
                                    arrayList.add(url2);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<String> getResourceUrlList(@NotNull List<AdResourceCode.ResourceData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        try {
            for (AdResourceCode.ResourceData resourceData : data) {
                String url = resourceData != null ? resourceData.getUrl() : null;
                if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                    String url2 = resourceData != null ? resourceData.getUrl() : null;
                    Intrinsics.checkNotNull(url2);
                    arrayList.add(url2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public final boolean splashResourceExist(@Nullable AdResourceCode data) {
        AdResourceCode.AdResource planData;
        if (data == null) {
            return false;
        }
        try {
            List<AdResourceCode.AdData> resourceFrameList = data.getResourceFrameList();
            if (resourceFrameList == null) {
                return false;
            }
            for (AdResourceCode.AdData adData : resourceFrameList) {
                if (adData != null && (planData = adData.getPlanData()) != null && Intrinsics.areEqual(planData.getType(), AdNode.SPLASH.getNode())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @NotNull
    public final List<String> getOperateFeedAdLcation(@Nullable AdResourceCode data) {
        AdResourceCode.AdResource planData;
        List<AdResourceCode.ResourceData> resources;
        ArrayList arrayList = new ArrayList();
        if (data != null) {
            try {
                List<AdResourceCode.AdData> resourceFrameList = data.getResourceFrameList();
                if (resourceFrameList != null) {
                    for (AdResourceCode.AdData adData : resourceFrameList) {
                        if (adData != null && (planData = adData.getPlanData()) != null && Intrinsics.areEqual(planData.getNode(), AdNode.INLIST.getNode()) && (resources = planData.getResources()) != null) {
                            for (AdResourceCode.ResourceData resourceData : resources) {
                                if ((resourceData != null ? resourceData.getLocation() : null) != null) {
                                    arrayList.add(AdNode.INLIST.getNode() + '_' + resourceData.getLocation());
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<String> getProgramFeedAdLocation() {
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) ConfigUtils.readStringConfig("ubix_feed_ad_location", ""), new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(AdConfigNode.INDEX_ITEM.getProgramNode() + '_' + ((String) it.next()));
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
