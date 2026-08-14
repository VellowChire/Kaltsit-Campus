package com.tmall.campus.p1481ad.miaozhen;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u001a4\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005¨\u0006\n"}, m86443d2 = {"reportMiaoZhenClick", "", "eventId", "", "sourceData", "", "activityId", "spid", "isReport", "reportMiaoZhenExposure", "campus_ad_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ViewExtensionsKt {
    public static final void reportMiaoZhenExposure(int i, @NotNull String sourceData, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(sourceData, "sourceData");
        if (str3 == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(str3), Boolean.TRUE)) {
            return;
        }
        if (str != null && !StringsKt__StringsJVMKt.isBlank(str) && str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
            MiaozhenTracker.INSTANCE.exposure(i, str, sourceData);
            MiaoZhenManager.INSTANCE.reportExposure(str, str2);
            return;
        }
        MiaozhenTracker.INSTANCE.noAdvertiseIdentifier("sourceData:" + sourceData + ",spid:" + str2 + ",caid:" + str);
    }

    public static final void reportMiaoZhenClick(int i, @NotNull String sourceData, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(sourceData, "sourceData");
        if (str3 == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(str3), Boolean.TRUE)) {
            return;
        }
        if (str != null && !StringsKt__StringsJVMKt.isBlank(str) && str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
            MiaozhenTracker.INSTANCE.click(i, str, sourceData);
            MiaoZhenManager.INSTANCE.reportClick(str, str2);
            return;
        }
        MiaozhenTracker.INSTANCE.noAdvertiseIdentifier("sourceData:" + sourceData + ",spid:" + str2 + ",caid:" + str);
    }
}
