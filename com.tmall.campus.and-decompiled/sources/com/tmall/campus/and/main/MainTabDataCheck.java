package com.tmall.campus.and.main;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.and.main.track.MainTabTracker;
import com.tmall.campus.home.bean.MainTabInfo;
import com.tmall.campus.home.bean.MainTabResource;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MainTabDataCheck.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/and/main/MainTabDataCheck;", "", "Lcom/tmall/campus/home/bean/MainTabResource;", "data", "", "checkTabConfig", "(Lcom/tmall/campus/home/bean/MainTabResource;)Z", "<init>", "()V", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainTabDataCheck.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabDataCheck.kt\ncom/tmall/campus/and/main/MainTabDataCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n766#2:61\n857#2,2:62\n*S KotlinDebug\n*F\n+ 1 MainTabDataCheck.kt\ncom/tmall/campus/and/main/MainTabDataCheck\n*L\n57#1:61\n57#1:62,2\n*E\n"})
public final class MainTabDataCheck {

    @NotNull
    public static final MainTabDataCheck INSTANCE = new MainTabDataCheck();

    public final boolean checkTabConfig(@NotNull MainTabResource data) {
        MainTabResource.MainTabData mainTabData;
        MainTabInfo planData;
        String endTime;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            List<MainTabResource.MainTabData> resourceFrameList = data.getResourceFrameList();
            if (resourceFrameList != null && (mainTabData = (MainTabResource.MainTabData) CollectionsKt___CollectionsKt.firstOrNull((List) resourceFrameList)) != null && (planData = mainTabData.getPlanData()) != null && (endTime = planData.getEndTime()) != null) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(endTime);
                if ((longOrNull != null ? longOrNull.longValue() : 0L) <= System.currentTimeMillis()) {
                    MainTabTracker mainTabTracker = MainTabTracker.INSTANCE;
                    String jSONString = JSON.toJSONString(data);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    mainTabTracker.reportCheckEvent("Invalid time:" + endTime, jSONString);
                    return false;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }
}
