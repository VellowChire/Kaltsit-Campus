package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MEMKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MEMKVStorageReadParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String key;

    @JvmStatic
    @Nullable
    public static final MEMKVStorageReadParam createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private MEMKVStorageReadParam() {
        this.key = "";
    }

    public /* synthetic */ MEMKVStorageReadParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MEMKVStorageReadParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault;
    }

    /* JADX INFO: compiled from: MEMKVStorage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final MEMKVStorageReadParam createInstanceOrNull(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            MEMKVStorageReadParam mEMKVStorageReadParam = new MEMKVStorageReadParam((DefaultConstructorMarker) null);
            mEMKVStorageReadParam.key = key;
            return mEMKVStorageReadParam;
        }
    }
}
