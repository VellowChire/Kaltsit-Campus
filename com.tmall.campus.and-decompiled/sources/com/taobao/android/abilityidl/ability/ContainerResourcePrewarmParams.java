package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Container.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ContainerResourcePrewarmParams {

    @JvmField
    @NotNull
    public String mode;

    @JvmField
    @NotNull
    public String src;

    @JvmField
    @NotNull
    public String type;

    public ContainerResourcePrewarmParams() {
        this.src = "";
        this.type = "";
        this.mode = "only_if_cached";
    }

    public ContainerResourcePrewarmParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "src", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("src 参数必传！");
        }
        this.src = stringValueOrDefault;
        String strCast2Enum = ContainerResourceType.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, "type", null));
        if (strCast2Enum == null) {
            throw new RuntimeException("type 参数必传！");
        }
        this.type = strCast2Enum;
        String strCast2Enum2 = ContainerPrewarmMode.Companion.cast2Enum(MegaUtils.getStringValueOrDefault(map, Constants.KEY_MODE, "only_if_cached"));
        this.mode = strCast2Enum2 != null ? strCast2Enum2 : "only_if_cached";
    }
}
