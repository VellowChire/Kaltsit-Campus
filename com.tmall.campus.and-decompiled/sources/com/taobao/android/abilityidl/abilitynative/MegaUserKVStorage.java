package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsUserKVStorageAbility;
import com.taobao.android.abilityidl.ability.UserKVStorageBizParam;
import com.taobao.android.abilityidl.ability.UserKVStorageCurrentInfo;
import com.taobao.android.abilityidl.ability.UserKVStorageReadParam;
import com.taobao.android.abilityidl.ability.UserKVStorageWriteParam;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaUserKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaUserKVStorage {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsUserKVStorageAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaUserKVStorage createInstance() {
        return Companion.createInstance();
    }

    private MegaUserKVStorage(AbsUserKVStorageAbility absUserKVStorageAbility) {
        this.ability = absUserKVStorageAbility;
    }

    public /* synthetic */ MegaUserKVStorage(AbsUserKVStorageAbility absUserKVStorageAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absUserKVStorageAbility);
    }

    /* JADX INFO: compiled from: MegaUserKVStorage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaUserKVStorage createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "userKVStorage", null, 2, null);
                if (!(objLoad$default instanceof AbsUserKVStorageAbility)) {
                    objLoad$default = null;
                }
                return new MegaUserKVStorage((AbsUserKVStorageAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaUserKVStorage", "create internal ability error: " + th.getMessage());
                return new MegaUserKVStorage(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "userKVStorage", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void setItem(@NotNull String bizID, @NotNull String key, @NotNull String value) {
        AbsUserKVStorageAbility absUserKVStorageAbility;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        UserKVStorageWriteParam userKVStorageWriteParamCreateInstanceOrNull = UserKVStorageWriteParam.Companion.createInstanceOrNull(bizID, key, value);
        if (userKVStorageWriteParamCreateInstanceOrNull == null || (absUserKVStorageAbility = this.ability) == null) {
            return;
        }
        absUserKVStorageAbility.setItem(MegaAbilityContext.INSTANCE.create(), userKVStorageWriteParamCreateInstanceOrNull);
    }

    @NotNull
    public final Result<String, ErrorResult> getItem(@NotNull String bizID, @NotNull String key) {
        Result<String, ErrorResult> item;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        Intrinsics.checkNotNullParameter(key, "key");
        UserKVStorageReadParam userKVStorageReadParamCreateInstanceOrNull = UserKVStorageReadParam.Companion.createInstanceOrNull(bizID, key);
        if (userKVStorageReadParamCreateInstanceOrNull != null) {
            AbsUserKVStorageAbility absUserKVStorageAbility = this.ability;
            return (absUserKVStorageAbility == null || (item = absUserKVStorageAbility.getItem(MegaAbilityContext.INSTANCE.create(), userKVStorageReadParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : item;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    public final void removeItem(@NotNull String bizID, @NotNull String key) {
        AbsUserKVStorageAbility absUserKVStorageAbility;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        Intrinsics.checkNotNullParameter(key, "key");
        UserKVStorageReadParam userKVStorageReadParamCreateInstanceOrNull = UserKVStorageReadParam.Companion.createInstanceOrNull(bizID, key);
        if (userKVStorageReadParamCreateInstanceOrNull == null || (absUserKVStorageAbility = this.ability) == null) {
            return;
        }
        absUserKVStorageAbility.removeItem(MegaAbilityContext.INSTANCE.create(), userKVStorageReadParamCreateInstanceOrNull);
    }

    @NotNull
    public final Result<List<String>, ErrorResult> getAllKeys(@NotNull String bizID) {
        Result<List<String>, ErrorResult> allKeys;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        UserKVStorageBizParam userKVStorageBizParamCreateInstanceOrNull = UserKVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (userKVStorageBizParamCreateInstanceOrNull != null) {
            AbsUserKVStorageAbility absUserKVStorageAbility = this.ability;
            return (absUserKVStorageAbility == null || (allKeys = absUserKVStorageAbility.getAllKeys(MegaAbilityContext.INSTANCE.create(), userKVStorageBizParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : allKeys;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    public final void clear(@NotNull String bizID) {
        AbsUserKVStorageAbility absUserKVStorageAbility;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        UserKVStorageBizParam userKVStorageBizParamCreateInstanceOrNull = UserKVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (userKVStorageBizParamCreateInstanceOrNull == null || (absUserKVStorageAbility = this.ability) == null) {
            return;
        }
        absUserKVStorageAbility.clear(MegaAbilityContext.INSTANCE.create(), userKVStorageBizParamCreateInstanceOrNull);
    }

    @NotNull
    public final Result<UserKVStorageCurrentInfo, ErrorResult> getCurrentInfo(@NotNull String bizID) {
        Result<UserKVStorageCurrentInfo, ErrorResult> currentInfo;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        UserKVStorageBizParam userKVStorageBizParamCreateInstanceOrNull = UserKVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (userKVStorageBizParamCreateInstanceOrNull != null) {
            AbsUserKVStorageAbility absUserKVStorageAbility = this.ability;
            return (absUserKVStorageAbility == null || (currentInfo = absUserKVStorageAbility.getCurrentInfo(MegaAbilityContext.INSTANCE.create(), userKVStorageBizParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : currentInfo;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }
}
