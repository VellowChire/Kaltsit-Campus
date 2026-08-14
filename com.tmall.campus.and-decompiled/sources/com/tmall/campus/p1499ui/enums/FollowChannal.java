package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FollowChannal.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/FollowChannal;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "POST_TAB", "POST_RECOMMEND_FOLLOW", "POST_DETAIL", "POST_CHAT_DETAIL", "POST_PROFILE", "POST_FOLLOW_AND_FANS", "POST_TOPIC_DETAIL", "POST_NEW_FOLLOW", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FollowChannal {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FollowChannal[] $VALUES;

    @NotNull
    private final String value;
    public static final FollowChannal POST_TAB = new FollowChannal("POST_TAB", 0, "zdz_homepage");
    public static final FollowChannal POST_RECOMMEND_FOLLOW = new FollowChannal("POST_RECOMMEND_FOLLOW", 1, "zdz_recommend_follow");
    public static final FollowChannal POST_DETAIL = new FollowChannal("POST_DETAIL", 2, "zdz_pagedetail");
    public static final FollowChannal POST_CHAT_DETAIL = new FollowChannal("POST_CHAT_DETAIL", 3, "zdz_chat");
    public static final FollowChannal POST_PROFILE = new FollowChannal("POST_PROFILE", 4, "zdz_minepage");
    public static final FollowChannal POST_FOLLOW_AND_FANS = new FollowChannal("POST_FOLLOW_AND_FANS", 5, "zdz_myfans");
    public static final FollowChannal POST_TOPIC_DETAIL = new FollowChannal("POST_TOPIC_DETAIL", 6, "zdz_topic");
    public static final FollowChannal POST_NEW_FOLLOW = new FollowChannal("POST_NEW_FOLLOW", 7, "zdz_new_follow");

    private static final /* synthetic */ FollowChannal[] $values() {
        return new FollowChannal[]{POST_TAB, POST_RECOMMEND_FOLLOW, POST_DETAIL, POST_CHAT_DETAIL, POST_PROFILE, POST_FOLLOW_AND_FANS, POST_TOPIC_DETAIL, POST_NEW_FOLLOW};
    }

    @NotNull
    public static EnumEntries<FollowChannal> getEntries() {
        return $ENTRIES;
    }

    public static FollowChannal valueOf(String str) {
        return (FollowChannal) Enum.valueOf(FollowChannal.class, str);
    }

    public static FollowChannal[] values() {
        return (FollowChannal[]) $VALUES.clone();
    }

    private FollowChannal(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        FollowChannal[] followChannalArr$values = $values();
        $VALUES = followChannalArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(followChannalArr$values);
    }
}
