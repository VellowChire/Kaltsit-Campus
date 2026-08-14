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
public final class KVStorageBizParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String bizID;

    @JvmStatic
    @Nullable
    public static final KVStorageBizParam createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private KVStorageBizParam() {
        this.bizID = "";
    }

    public /* synthetic */ KVStorageBizParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public KVStorageBizParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "bizID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizID 参数必传！");
        }
        this.bizID = stringValueOrDefault;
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
        public final KVStorageBizParam createInstanceOrNull(@NotNull String bizID) {
            Intrinsics.checkNotNullParameter(bizID, "bizID");
            KVStorageBizParam kVStorageBizParam = new KVStorageBizParam((DefaultConstructorMarker) null);
            kVStorageBizParam.bizID = bizID;
            return kVStorageBizParam;
        }
    }
}
