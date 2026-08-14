package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UserKVStorageWriteParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String bizID;

    @JvmField
    @NotNull
    public String key;

    @JvmField
    @NotNull
    public String value;

    @JvmStatic
    @Nullable
    public static final UserKVStorageWriteParam createInstanceOrNull(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        return Companion.createInstanceOrNull(str, str2, str3);
    }

    private UserKVStorageWriteParam() {
        this.bizID = "";
        this.key = "";
        this.value = "";
    }

    public /* synthetic */ UserKVStorageWriteParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public UserKVStorageWriteParam(@Nullable Map<String, ? extends Object> map) {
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
        String stringValueOrDefault3 = MegaUtils.getStringValueOrDefault(map, "value", null);
        if (stringValueOrDefault3 == null) {
            throw new RuntimeException("value 参数必传！");
        }
        this.value = stringValueOrDefault3;
    }

    /* JADX INFO: compiled from: UserKVStorage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final UserKVStorageWriteParam createInstanceOrNull(@NotNull String bizID, @NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(bizID, "bizID");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            UserKVStorageWriteParam userKVStorageWriteParam = new UserKVStorageWriteParam((DefaultConstructorMarker) null);
            userKVStorageWriteParam.bizID = bizID;
            userKVStorageWriteParam.key = key;
            userKVStorageWriteParam.value = value;
            return userKVStorageWriteParam;
        }
    }
}
