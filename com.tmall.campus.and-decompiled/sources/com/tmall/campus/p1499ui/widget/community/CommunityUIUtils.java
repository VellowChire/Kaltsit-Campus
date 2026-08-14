package com.tmall.campus.p1499ui.widget.community;

import com.kuaishou.weapon.p887p0.C12930bg;
import com.tmall.campus.community.post.TimeExtensionsKt;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DateUtil;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.ubixnow.ooooo.oOO000o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityUIUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\tJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\t¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/CommunityUIUtils;", "", "", "timeStamp", "", "resolveTime", "(Ljava/lang/Long;)Ljava/lang/String;", "postId", "getPostIDKey", "(Ljava/lang/String;)Ljava/lang/String;", "getPostVoiceKey", "", "enableAISwitchOpen", "()Z", "durationStr", "formatDuration", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommunityUIUtils {

    @NotNull
    public static final CommunityUIUtils INSTANCE = new CommunityUIUtils();

    @Nullable
    public final String resolveTime(@Nullable Long timeStamp) {
        if (timeStamp == null) {
            return "";
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - timeStamp.longValue();
            DateUtil dateUtil = DateUtil.INSTANCE;
            if (!dateUtil.isThisYear(timeStamp.longValue())) {
                return dateUtil.convertTimeWithFormat(timeStamp.longValue(), oOO000o.OooO00o);
            }
            if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 300000) {
                return Resource.getString(R$string.comment_time_just_now);
            }
            if (300000 <= jCurrentTimeMillis && jCurrentTimeMillis < C12930bg.f54279s) {
                return Resource.getString(R$string.comment_time_several_minutes_ago, TimeExtensionsKt.toMinutes(jCurrentTimeMillis));
            }
            if (C12930bg.f54279s <= jCurrentTimeMillis && jCurrentTimeMillis < 86400000) {
                return Resource.getString(R$string.comment_time_several_hours_ago, TimeExtensionsKt.toHours(jCurrentTimeMillis));
            }
            if (dateUtil.isYesterday(timeStamp.longValue())) {
                return Resource.getString(R$string.comment_time_yesterday, dateUtil.convertTimeWithFormat(timeStamp.longValue(), "HH:mm"));
            }
            return dateUtil.convertTimeWithFormat(timeStamp.longValue(), "MM-dd");
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String getPostIDKey(@Nullable String postId) {
        if (postId == null || StringsKt__StringsJVMKt.isBlank(postId)) {
            return null;
        }
        return "post_id_" + postId;
    }

    @Nullable
    public final String getPostVoiceKey(@Nullable String postId) {
        if (postId == null || StringsKt__StringsJVMKt.isBlank(postId)) {
            return null;
        }
        return "post_voice_" + postId;
    }

    public final boolean enableAISwitchOpen() {
        return ConfigUtils.readBoolConfig("enable_post_ai", true) && ((Boolean) KVPreferences.INSTANCE.get("ai_switch_server", Boolean.TRUE)).booleanValue();
    }

    @NotNull
    public final String formatDuration(@Nullable String durationStr) {
        if (durationStr == null || StringsKt__StringsJVMKt.isBlank(durationStr)) {
            return "00:00";
        }
        try {
            Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(durationStr);
            int iDoubleValue = doubleOrNull != null ? (int) doubleOrNull.doubleValue() : 0;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iDoubleValue / 60), Integer.valueOf(iDoubleValue % 60)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception unused) {
            return "00:00";
        }
    }
}
