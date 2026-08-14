package com.tmall.campus.community.vote.bean;

import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VoteDuration.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/vote/bean/VoteDuration;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ONE_DAY", "THREE_DAY", "SEVEN_DAY", "TWO_WEEK", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VoteDuration {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VoteDuration[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String value;
    public static final VoteDuration ONE_DAY = new VoteDuration("ONE_DAY", 0, Resource.getString(R$string.vote_one_day));
    public static final VoteDuration THREE_DAY = new VoteDuration("THREE_DAY", 1, Resource.getString(R$string.vote_three_days));
    public static final VoteDuration SEVEN_DAY = new VoteDuration("SEVEN_DAY", 2, Resource.getString(R$string.vote_seven_days));
    public static final VoteDuration TWO_WEEK = new VoteDuration("TWO_WEEK", 3, Resource.getString(R$string.vote_two_weeks));

    private static final /* synthetic */ VoteDuration[] $values() {
        return new VoteDuration[]{ONE_DAY, THREE_DAY, SEVEN_DAY, TWO_WEEK};
    }

    @NotNull
    public static EnumEntries<VoteDuration> getEntries() {
        return $ENTRIES;
    }

    public static VoteDuration valueOf(String str) {
        return (VoteDuration) Enum.valueOf(VoteDuration.class, str);
    }

    public static VoteDuration[] values() {
        return (VoteDuration[]) $VALUES.clone();
    }

    private VoteDuration(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        VoteDuration[] voteDurationArr$values = $values();
        $VALUES = voteDurationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(voteDurationArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: VoteDuration.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/vote/bean/VoteDuration$Companion;", "", "()V", "findVoteDuration", "Lcom/tmall/campus/community/vote/bean/VoteDuration;", "value", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final VoteDuration findVoteDuration(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Intrinsics.areEqual(value, Resource.getString(R$string.vote_one_day)) ? VoteDuration.ONE_DAY : Intrinsics.areEqual(value, Resource.getString(R$string.vote_three_days)) ? VoteDuration.THREE_DAY : Intrinsics.areEqual(value, Resource.getString(R$string.vote_seven_days)) ? VoteDuration.SEVEN_DAY : VoteDuration.TWO_WEEK;
        }
    }
}
