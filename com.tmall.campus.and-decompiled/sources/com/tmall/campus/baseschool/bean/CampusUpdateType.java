package com.tmall.campus.baseschool.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CampusUpdateType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/baseschool/bean/CampusUpdateType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LOGIN", "REFRESH", "SELECT", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusUpdateType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CampusUpdateType[] $VALUES;
    public static final CampusUpdateType LOGIN = new CampusUpdateType("LOGIN", 0, "LOGIN");
    public static final CampusUpdateType REFRESH = new CampusUpdateType("REFRESH", 1, "REFRESH");
    public static final CampusUpdateType SELECT = new CampusUpdateType("SELECT", 2, "SELECT");

    @NotNull
    private final String value;

    private static final /* synthetic */ CampusUpdateType[] $values() {
        return new CampusUpdateType[]{LOGIN, REFRESH, SELECT};
    }

    @NotNull
    public static EnumEntries<CampusUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static CampusUpdateType valueOf(String str) {
        return (CampusUpdateType) Enum.valueOf(CampusUpdateType.class, str);
    }

    public static CampusUpdateType[] values() {
        return (CampusUpdateType[]) $VALUES.clone();
    }

    private CampusUpdateType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        CampusUpdateType[] campusUpdateTypeArr$values = $values();
        $VALUES = campusUpdateTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(campusUpdateTypeArr$values);
    }
}
