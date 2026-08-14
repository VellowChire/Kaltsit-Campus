package com.tmall.campus.p1481ad.mapper;

import com.anythink.nativead.api.NativeAd;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdMixMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\r\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ad/mapper/AdMixMapper;", "", "()V", "getRemainProgramCount", "", "data", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "programCount", "isExistProgramData", "", "list", "", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "isExitOperateData", "takuTransform", "takuAdData", "Lcom/anythink/nativead/api/NativeAd;", "ubixTransform", "programData", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAdMixMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMixMapper.kt\ncom/tmall/campus/ad/mapper/AdMixMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1#2:83\n1855#3,2:84\n1855#3,2:86\n1855#3,2:88\n1855#3,2:90\n*S KotlinDebug\n*F\n+ 1 AdMixMapper.kt\ncom/tmall/campus/ad/mapper/AdMixMapper\n*L\n23#1:84,2\n41#1:86,2\n67#1:88,2\n76#1:90,2\n*E\n"})
public final class AdMixMapper {

    @NotNull
    public static final AdMixMapper INSTANCE = new AdMixMapper();

    @NotNull
    public final List<AdResourceCode.ResourceData> ubixTransform(@Nullable AdResourceCode.AdResource data, @NotNull List<? extends UMNNativeAdBean> programData) {
        List<AdResourceCode.ResourceData> listEmptyList;
        Intrinsics.checkNotNullParameter(programData, "programData");
        ArrayList arrayList = new ArrayList();
        int topLimit = AdConfigManager.INSTANCE.getTopLimit();
        if (data == null || (listEmptyList = data.getResources()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (AdResourceCode.ResourceData resourceData : listEmptyList) {
            if (resourceData != null) {
                arrayList.add(resourceData);
            }
            if (arrayList.size() >= topLimit) {
                break;
            }
        }
        Iterator<T> it = programData.iterator();
        while (it.hasNext()) {
            arrayList.add(new AdResourceCode.ResourceData(null, null, null, null, null, null, null, null, (UMNNativeAdBean) it.next(), null));
        }
        return arrayList;
    }

    @NotNull
    public final List<AdResourceCode.ResourceData> takuTransform(@Nullable AdResourceCode.AdResource data, @NotNull List<? extends NativeAd> takuAdData) {
        List<AdResourceCode.ResourceData> listEmptyList;
        Intrinsics.checkNotNullParameter(takuAdData, "takuAdData");
        ArrayList arrayList = new ArrayList();
        int topLimit = AdConfigManager.INSTANCE.getTopLimit();
        if (data == null || (listEmptyList = data.getResources()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        for (AdResourceCode.ResourceData resourceData : listEmptyList) {
            if (resourceData != null) {
                arrayList.add(resourceData);
            }
            if (arrayList.size() >= topLimit) {
                break;
            }
        }
        Iterator<T> it = takuAdData.iterator();
        while (it.hasNext()) {
            arrayList.add(new AdResourceCode.ResourceData(null, null, null, null, null, null, null, null, null, (NativeAd) it.next()));
        }
        return arrayList;
    }

    public final int getRemainProgramCount(@Nullable AdResourceCode.AdResource data, int programCount) {
        List<AdResourceCode.ResourceData> listEmptyList;
        int topLimit = AdConfigManager.INSTANCE.getTopLimit();
        if (data == null || (listEmptyList = data.getResources()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        for (AdResourceCode.ResourceData resourceData : listEmptyList) {
            i++;
            if (i >= topLimit) {
                break;
            }
        }
        return Math.min(topLimit - i, programCount);
    }

    public final boolean isExitOperateData(@NotNull List<AdResourceCode.ResourceData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!(!list.isEmpty())) {
            return false;
        }
        for (AdResourceCode.ResourceData resourceData : list) {
            if (resourceData.getUbixData() == null && resourceData.getTakuAdData() == null) {
                return true;
            }
        }
        return false;
    }

    public final boolean isExistProgramData(@NotNull List<AdResourceCode.ResourceData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!(!list.isEmpty())) {
            return false;
        }
        for (AdResourceCode.ResourceData resourceData : list) {
            if (resourceData.getUbixData() != null || resourceData.getTakuAdData() != null) {
                return true;
            }
        }
        return false;
    }
}
