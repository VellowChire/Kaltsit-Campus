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
public final class MEMKVStorageWriteTTLParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String key;

    @JvmField
    public long ttl;

    @JvmStatic
    @Nullable
    public static final MEMKVStorageWriteTTLParam createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private MEMKVStorageWriteTTLParam() {
        this.ttl = 15000L;
        this.key = "";
    }

    public /* synthetic */ MEMKVStorageWriteTTLParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MEMKVStorageWriteTTLParam(@Nullable Map<String, ? extends Object> map) {
        this();
        Long longValueOrDefault = MegaUtils.getLongValueOrDefault(map, RemoteMessageConst.TTL, 15000L);
        this.ttl = longValueOrDefault != null ? longValueOrDefault.longValue() : 15000L;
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
        public final MEMKVStorageWriteTTLParam createInstanceOrNull(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            MEMKVStorageWriteTTLParam mEMKVStorageWriteTTLParam = new MEMKVStorageWriteTTLParam((DefaultConstructorMarker) null);
            mEMKVStorageWriteTTLParam.key = key;
            return mEMKVStorageWriteTTLParam;
        }
    }
}
