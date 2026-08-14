package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MEMKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MEMKVStorageWriteParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String key;

    @JvmField
    public boolean removeAfterRead;

    @JvmField
    public long ttl;

    @JvmField
    @NotNull
    public String value;

    @JvmStatic
    @Nullable
    public static final MEMKVStorageWriteParam createInstanceOrNull(@NotNull String str, @NotNull String str2) {
        return Companion.createInstanceOrNull(str, str2);
    }

    private MEMKVStorageWriteParam() {
        this.ttl = 15000L;
        this.key = "";
        this.value = "";
        this.removeAfterRead = true;
    }

    public /* synthetic */ MEMKVStorageWriteParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MEMKVStorageWriteParam(@Nullable Map<String, ? extends Object> map) {
        this();
        Long longValueOrDefault = MegaUtils.getLongValueOrDefault(map, RemoteMessageConst.TTL, 15000L);
        this.ttl = longValueOrDefault != null ? longValueOrDefault.longValue() : 15000L;
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "key", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("key 参数必传！");
        }
        this.key = stringValueOrDefault;
        String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "value", null);
        if (stringValueOrDefault2 == null) {
            throw new RuntimeException("value 参数必传！");
        }
        this.value = stringValueOrDefault2;
        Boolean booleanValueOrDefault = MegaUtils.getBooleanValueOrDefault(map, "removeAfterRead", Boolean.TRUE);
        this.removeAfterRead = booleanValueOrDefault != null ? booleanValueOrDefault.booleanValue() : true;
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
        public final MEMKVStorageWriteParam createInstanceOrNull(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            MEMKVStorageWriteParam mEMKVStorageWriteParam = new MEMKVStorageWriteParam((DefaultConstructorMarker) null);
            mEMKVStorageWriteParam.key = key;
            mEMKVStorageWriteParam.value = value;
            return mEMKVStorageWriteParam;
        }
    }
}
