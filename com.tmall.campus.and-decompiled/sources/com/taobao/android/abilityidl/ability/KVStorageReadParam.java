package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: KVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class KVStorageReadParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String bizID;

    @JvmField
    @NotNull
    public String key;

    @JvmStatic
    @Nullable
    public static final KVStorageReadParam createInstanceOrNull(@NotNull String str, @NotNull String str2) {
        return Companion.createInstanceOrNull(str, str2);
    }

    private KVStorageReadParam() {
        this.bizID = "";
        this.key = "";
    }

    public /* synthetic */ KVStorageReadParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public KVStorageReadParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "bizID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizID 参数必传！");
        }
        this.bizID = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault2;
    }

    /* JADX INFO: compiled from: KVStorage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final KVStorageReadParam createInstanceOrNull(@NotNull String bizID, @NotNull String key) {
            Intrinsics.checkNotNullParameter(bizID, "bizID");
            Intrinsics.checkNotNullParameter(key, "key");
            KVStorageReadParam kVStorageReadParam = new KVStorageReadParam((DefaultConstructorMarker) null);
            kVStorageReadParam.bizID = bizID;
            kVStorageReadParam.key = key;
            return kVStorageReadParam;
        }
    }
}
