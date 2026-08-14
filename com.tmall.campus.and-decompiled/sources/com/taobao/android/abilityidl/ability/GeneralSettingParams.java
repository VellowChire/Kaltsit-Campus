package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GeneralSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class GeneralSettingParams {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String key;

    @JvmStatic
    @Nullable
    public static final GeneralSettingParams createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private GeneralSettingParams() {
        this.key = "";
    }

    public /* synthetic */ GeneralSettingParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public GeneralSettingParams(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault;
    }

    /* JADX INFO: compiled from: GeneralSetting.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final GeneralSettingParams createInstanceOrNull(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            GeneralSettingParams generalSettingParams = new GeneralSettingParams((DefaultConstructorMarker) null);
            generalSettingParams.key = key;
            return generalSettingParams;
        }
    }
}
