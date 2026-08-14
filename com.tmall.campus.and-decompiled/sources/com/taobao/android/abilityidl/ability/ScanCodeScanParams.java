package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScanCode.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ScanCodeScanParams {

    @JvmField
    @NotNull
    public String pssource;

    @JvmField
    @Nullable
    public String type;

    public ScanCodeScanParams() {
        this.pssource = "";
    }

    public ScanCodeScanParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "pssource", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("pssource 参数必传！");
        }
        this.pssource = stringValueOrDefault;
        this.type = ScanCodeScanType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "type", null));
    }
}
