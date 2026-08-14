package com.tmall.campus.community.post.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PublishProcess.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PublishProcess;", "", "(Ljava/lang/String;I)V", "PUBLISH_START", "PUBLISH_SUCCESS", "PUBLISH_FAILED", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PublishProcess {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PublishProcess[] $VALUES;
    public static final PublishProcess PUBLISH_START = new PublishProcess("PUBLISH_START", 0);
    public static final PublishProcess PUBLISH_SUCCESS = new PublishProcess("PUBLISH_SUCCESS", 1);
    public static final PublishProcess PUBLISH_FAILED = new PublishProcess("PUBLISH_FAILED", 2);

    private static final /* synthetic */ PublishProcess[] $values() {
        return new PublishProcess[]{PUBLISH_START, PUBLISH_SUCCESS, PUBLISH_FAILED};
    }

    @NotNull
    public static EnumEntries<PublishProcess> getEntries() {
        return $ENTRIES;
    }

    public static PublishProcess valueOf(String str) {
        return (PublishProcess) Enum.valueOf(PublishProcess.class, str);
    }

    public static PublishProcess[] values() {
        return (PublishProcess[]) $VALUES.clone();
    }

    private PublishProcess(String str, int i) {
    }

    static {
        PublishProcess[] publishProcessArr$values = $values();
        $VALUES = publishProcessArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(publishProcessArr$values);
    }
}
