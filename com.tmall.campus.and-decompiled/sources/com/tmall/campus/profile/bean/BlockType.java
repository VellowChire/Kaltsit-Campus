package com.tmall.campus.profile.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BlockType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/BlockType;", "", "(Ljava/lang/String;I)V", "BLOCK", "UNBLOCK", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BlockType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BlockType[] $VALUES;
    public static final BlockType BLOCK = new BlockType("BLOCK", 0);
    public static final BlockType UNBLOCK = new BlockType("UNBLOCK", 1);

    private static final /* synthetic */ BlockType[] $values() {
        return new BlockType[]{BLOCK, UNBLOCK};
    }

    @NotNull
    public static EnumEntries<BlockType> getEntries() {
        return $ENTRIES;
    }

    public static BlockType valueOf(String str) {
        return (BlockType) Enum.valueOf(BlockType.class, str);
    }

    public static BlockType[] values() {
        return (BlockType[]) $VALUES.clone();
    }

    private BlockType(String str, int i) {
    }

    static {
        BlockType[] blockTypeArr$values = $values();
        $VALUES = blockTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(blockTypeArr$values);
    }
}
