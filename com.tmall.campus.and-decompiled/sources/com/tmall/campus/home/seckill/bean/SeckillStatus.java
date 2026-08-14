package com.tmall.campus.home.seckill.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SeckillStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/bean/SeckillStatus;", "", "(Ljava/lang/String;I)V", "PREHEATING", "ONGOING", "END", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SeckillStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SeckillStatus[] $VALUES;
    public static final SeckillStatus PREHEATING = new SeckillStatus("PREHEATING", 0);
    public static final SeckillStatus ONGOING = new SeckillStatus("ONGOING", 1);
    public static final SeckillStatus END = new SeckillStatus("END", 2);

    private static final /* synthetic */ SeckillStatus[] $values() {
        return new SeckillStatus[]{PREHEATING, ONGOING, END};
    }

    @NotNull
    public static EnumEntries<SeckillStatus> getEntries() {
        return $ENTRIES;
    }

    public static SeckillStatus valueOf(String str) {
        return (SeckillStatus) Enum.valueOf(SeckillStatus.class, str);
    }

    public static SeckillStatus[] values() {
        return (SeckillStatus[]) $VALUES.clone();
    }

    private SeckillStatus(String str, int i) {
    }

    static {
        SeckillStatus[] seckillStatusArr$values = $values();
        $VALUES = seckillStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(seckillStatusArr$values);
    }
}
