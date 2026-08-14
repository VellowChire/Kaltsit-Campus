package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FlowerBizType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/FlowerBizType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "DZ_CHAT", "DZ_POST", "DZ_COMMENT", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FlowerBizType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlowerBizType[] $VALUES;

    @NotNull
    private final String type;
    public static final FlowerBizType DZ_CHAT = new FlowerBizType("DZ_CHAT", 0, "DZ_CHAT");
    public static final FlowerBizType DZ_POST = new FlowerBizType("DZ_POST", 1, "DZ_POST");
    public static final FlowerBizType DZ_COMMENT = new FlowerBizType("DZ_COMMENT", 2, "DZ_COMMENT");

    private static final /* synthetic */ FlowerBizType[] $values() {
        return new FlowerBizType[]{DZ_CHAT, DZ_POST, DZ_COMMENT};
    }

    @NotNull
    public static EnumEntries<FlowerBizType> getEntries() {
        return $ENTRIES;
    }

    public static FlowerBizType valueOf(String str) {
        return (FlowerBizType) Enum.valueOf(FlowerBizType.class, str);
    }

    public static FlowerBizType[] values() {
        return (FlowerBizType[]) $VALUES.clone();
    }

    private FlowerBizType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        FlowerBizType[] flowerBizTypeArr$values = $values();
        $VALUES = flowerBizTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(flowerBizTypeArr$values);
    }
}
