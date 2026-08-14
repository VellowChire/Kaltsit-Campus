package com.tmall.campus.scancode;

import com.taobao.tao.log.TLogConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FlashMode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/scancode/FlashMode;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TORCH_ON", "TORCH_OFF", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FlashMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlashMode[] $VALUES;

    @NotNull
    private final String value;
    public static final FlashMode TORCH_ON = new FlashMode("TORCH_ON", 0, "torch");
    public static final FlashMode TORCH_OFF = new FlashMode("TORCH_OFF", 1, TLogConstant.TLOG_MODULE_OFF);

    private static final /* synthetic */ FlashMode[] $values() {
        return new FlashMode[]{TORCH_ON, TORCH_OFF};
    }

    @NotNull
    public static EnumEntries<FlashMode> getEntries() {
        return $ENTRIES;
    }

    public static FlashMode valueOf(String str) {
        return (FlashMode) Enum.valueOf(FlashMode.class, str);
    }

    public static FlashMode[] values() {
        return (FlashMode[]) $VALUES.clone();
    }

    private FlashMode(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        FlashMode[] flashModeArr$values = $values();
        $VALUES = flashModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(flashModeArr$values);
    }
}
