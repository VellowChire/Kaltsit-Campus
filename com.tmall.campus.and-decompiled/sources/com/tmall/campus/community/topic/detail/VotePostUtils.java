package com.tmall.campus.community.topic.detail;

import android.graphics.Color;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VotePostUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/VotePostUtils;", "", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "votePostArgument", "", "isVoteEnd", "(Lcom/tmall/campus/community/topic/bean/VotePostArgument;)Z", "isTicketsLeft", "isVoteStart", "isFirstVoteToday", "()Z", "", "KEY_USER_VOTE_DATE", "Ljava/lang/String;", "", "defaultColor", "I", "getDefaultColor", "()I", "setDefaultColor", "(I)V", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVotePostUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VotePostUtils.kt\ncom/tmall/campus/community/topic/detail/VotePostUtils\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,55:1\n441#2:56\n*S KotlinDebug\n*F\n+ 1 VotePostUtils.kt\ncom/tmall/campus/community/topic/detail/VotePostUtils\n*L\n15#1:56\n*E\n"})
public final class VotePostUtils {

    @NotNull
    public static final VotePostUtils INSTANCE = new VotePostUtils();

    @NotNull
    public static final String KEY_USER_VOTE_DATE = "user_vote_date";
    public static int defaultColor = Color.parseColor("#5D55FF");

    public final int getDefaultColor() {
        return defaultColor;
    }

    public final boolean isVoteEnd(@Nullable VotePostArgument votePostArgument) {
        if (votePostArgument != null) {
            return Intrinsics.areEqual(votePostArgument.getAfterVoteEnd(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isTicketsLeft(@Nullable VotePostArgument votePostArgument) {
        Integer totalTicketLeft;
        return (votePostArgument == null || (totalTicketLeft = votePostArgument.getTotalTicketLeft()) == null || totalTicketLeft.intValue() <= 0) ? false : true;
    }

    public final boolean isVoteStart(@Nullable VotePostArgument votePostArgument) {
        if (votePostArgument != null) {
            return Intrinsics.areEqual(votePostArgument.getInVote(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isFirstVoteToday() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        String str = simpleDateFormat.format(new Date());
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        String str2 = KEY_USER_VOTE_DATE;
        if (Intrinsics.areEqual((String) kVPreferences.get(str2, ""), str)) {
            return false;
        }
        kVPreferences.put(str2, str);
        return true;
    }
}
