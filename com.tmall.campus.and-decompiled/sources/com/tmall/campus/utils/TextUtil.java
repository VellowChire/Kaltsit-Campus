package com.tmall.campus.utils;

import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TextUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/utils/TextUtil;", "", "()V", "formatFansCount", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "formatVoteCount", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TextUtil {

    @NotNull
    public static final TextUtil INSTANCE = new TextUtil();

    @NotNull
    public final String formatFansCount(int count) {
        if (count < 10000) {
            return String.valueOf(count);
        }
        if (count < 100000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            double d = 10;
            String str = String.format("%.1f万", Arrays.copyOf(new Object[]{Double.valueOf(Math.floor((((double) count) / 10000.0d) * d) / d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "9999万+";
    }

    @NotNull
    public final String formatVoteCount(int count) {
        if (count < 10000) {
            return String.valueOf(count);
        }
        if (count < 100000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            double d = 10;
            String str = String.format("%.1fw", Arrays.copyOf(new Object[]{Double.valueOf(Math.floor((((double) count) / 10000.0d) * d) / d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return "9999.9w+";
    }
}
