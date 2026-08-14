package com.tmall.campus.members;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PaymentMode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/members/PaymentMode;", "", "index", "", "(Ljava/lang/String;II)V", "getIndex", "()I", "WXPAY", "ALIPAY", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PaymentMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentMode[] $VALUES;
    private final int index;
    public static final PaymentMode WXPAY = new PaymentMode("WXPAY", 0, 0);
    public static final PaymentMode ALIPAY = new PaymentMode("ALIPAY", 1, 1);

    private static final /* synthetic */ PaymentMode[] $values() {
        return new PaymentMode[]{WXPAY, ALIPAY};
    }

    @NotNull
    public static EnumEntries<PaymentMode> getEntries() {
        return $ENTRIES;
    }

    public static PaymentMode valueOf(String str) {
        return (PaymentMode) Enum.valueOf(PaymentMode.class, str);
    }

    public static PaymentMode[] values() {
        return (PaymentMode[]) $VALUES.clone();
    }

    private PaymentMode(String str, int i, int i2) {
        this.index = i2;
    }

    public final int getIndex() {
        return this.index;
    }

    static {
        PaymentMode[] paymentModeArr$values = $values();
        $VALUES = paymentModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentModeArr$values);
    }
}
