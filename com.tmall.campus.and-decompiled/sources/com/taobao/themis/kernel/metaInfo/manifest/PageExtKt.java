package com.taobao.themis.kernel.metaInfo.manifest;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PageExt.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PageExtKt {
    public static final boolean isSwiper(@NotNull AppManifest.Page page) {
        List<String> children;
        Intrinsics.checkNotNullParameter(page, "<this>");
        return (!Intrinsics.areEqual(page.getPageType(), "swiper") || (children = page.getChildren()) == null || children.isEmpty()) ? false : true;
    }

    public static final int getSwiperDefaultIndex(@NotNull AppManifest.Page page) {
        int intValue;
        List<String> children;
        JSONObject groupConfig;
        Intrinsics.checkNotNullParameter(page, "<this>");
        try {
            groupConfig = page.getGroupConfig();
        } catch (Exception unused) {
        }
        if (groupConfig != null) {
            intValue = groupConfig.getIntValue("defaultIndex");
            children = page.getChildren();
            if (children != null && intValue >= 0 && intValue < children.size()) {
                return intValue;
            }
            return 0;
        }
        intValue = 0;
        children = page.getChildren();
        if (children != null) {
            return intValue;
        }
        return 0;
    }
}
