package com.tmall.campus.bill.bean;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BillSourceType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/bill/bean/BillSourceType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CREATE", "EDIT", "SELECT", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BillSourceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BillSourceType[] $VALUES;
    public static final BillSourceType CREATE = new BillSourceType("CREATE", 0, AtomString.ATOM_EXT_create);
    public static final BillSourceType EDIT = new BillSourceType("EDIT", 1, "edit");
    public static final BillSourceType SELECT = new BillSourceType("SELECT", 2, "select");

    @NotNull
    private final String value;

    private static final /* synthetic */ BillSourceType[] $values() {
        return new BillSourceType[]{CREATE, EDIT, SELECT};
    }

    @NotNull
    public static EnumEntries<BillSourceType> getEntries() {
        return $ENTRIES;
    }

    public static BillSourceType valueOf(String str) {
        return (BillSourceType) Enum.valueOf(BillSourceType.class, str);
    }

    public static BillSourceType[] values() {
        return (BillSourceType[]) $VALUES.clone();
    }

    private BillSourceType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        BillSourceType[] billSourceTypeArr$values = $values();
        $VALUES = billSourceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(billSourceTypeArr$values);
    }
}
