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
public final class UserKVStorageBizParam {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public String bizID;

    @JvmStatic
    @Nullable
    public static final UserKVStorageBizParam createInstanceOrNull(@NotNull String str) {
        return Companion.createInstanceOrNull(str);
    }

    private UserKVStorageBizParam() {
        this.bizID = "";
    }

    public /* synthetic */ UserKVStorageBizParam(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public UserKVStorageBizParam(@Nullable Map<String, ? extends Object> map) {
        this();
        String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "bizID", null);
        if (stringValueOrDefault == null) {
            throw new RuntimeException("bizID 参数必传！");
        }
        this.bizID = stringValueOrDefault;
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
        public final UserKVStorageBizParam createInstanceOrNull(@NotNull String bizID) {
            Intrinsics.checkNotNullParameter(bizID, "bizID");
            UserKVStorageBizParam userKVStorageBizParam = new UserKVStorageBizParam((DefaultConstructorMarker) null);
            userKVStorageBizParam.bizID = bizID;
            return userKVStorageBizParam;
        }
    }
}
