package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class SessionKVStorageReadParam {

    @JvmField
    @NotNull
    public String key;

    public SessionKVStorageReadParam() {
        this.key = "";
    }

    public SessionKVStorageReadParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault;
    }
}
