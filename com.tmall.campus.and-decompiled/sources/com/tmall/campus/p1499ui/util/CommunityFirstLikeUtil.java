package com.tmall.campus.p1499ui.util;

import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CommunityFirstLikeUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/util/CommunityFirstLikeUtil;", "", "", "topicId", "", "canShowSpecialLike", "(Ljava/lang/String;)Z", "", "recordLike", "(Ljava/lang/String;)V", "getToday", "()Ljava/lang/String;", "today", "", "getTodayLikeCount", "(Ljava/lang/String;Ljava/lang/String;)I", "getMaxDailySpecialLikeCount", "()I", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommunityFirstLikeUtil {

    @NotNull
    public static final CommunityFirstLikeUtil INSTANCE = new CommunityFirstLikeUtil();

    public final boolean canShowSpecialLike(@NotNull String topicId) {
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        return getTodayLikeCount(topicId, getToday()) < getMaxDailySpecialLikeCount();
    }

    public final void recordLike(@NotNull String topicId) {
        Intrinsics.checkNotNullParameter(topicId, "topicId");
        String today = getToday();
        int todayLikeCount = getTodayLikeCount(topicId, today) + 1;
        KVPreferences.INSTANCE.put("daily_like_count" + topicId + '_' + today, String.valueOf(todayLikeCount));
    }

    public final String getToday() {
        String str = new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final int getTodayLikeCount(String topicId, String today) {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) KVPreferences.INSTANCE.get("daily_like_count" + topicId + '_' + today, "0"));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public final int getMaxDailySpecialLikeCount() {
        return ConfigUtils.readIntConfig("max_daily_special_like_count", 5);
    }
}
