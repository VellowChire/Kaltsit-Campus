package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsKVStorageAbility;
import com.taobao.android.abilityidl.ability.KVStorageBizParam;
import com.taobao.android.abilityidl.ability.KVStorageCurrentInfo;
import com.taobao.android.abilityidl.ability.KVStorageCurrentInfoAndKeys;
import com.taobao.android.abilityidl.ability.KVStorageReadParam;
import com.taobao.android.abilityidl.ability.KVStorageWriteParam;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaKVStorage {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsKVStorageAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaKVStorage createInstance() {
        return Companion.createInstance();
    }

    private MegaKVStorage(AbsKVStorageAbility absKVStorageAbility) {
        this.ability = absKVStorageAbility;
    }

    public /* synthetic */ MegaKVStorage(AbsKVStorageAbility absKVStorageAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absKVStorageAbility);
    }

    /* JADX INFO: compiled from: MegaKVStorage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaKVStorage createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "kvStorage", null, 2, null);
                if (!(objLoad$default instanceof AbsKVStorageAbility)) {
                    objLoad$default = null;
                }
                return new MegaKVStorage((AbsKVStorageAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaKVStorage", "create internal ability error: " + th.getMessage());
                return new MegaKVStorage(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "kvStorage", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void setItem(@NotNull String bizID, @NotNull String key, @NotNull String value) {
        AbsKVStorageAbility absKVStorageAbility;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        KVStorageWriteParam kVStorageWriteParamCreateInstanceOrNull = KVStorageWriteParam.Companion.createInstanceOrNull(bizID, key, value);
        if (kVStorageWriteParamCreateInstanceOrNull == null || (absKVStorageAbility = this.ability) == null) {
            return;
        }
        absKVStorageAbility.setItem(MegaAbilityContext.INSTANCE.create(), kVStorageWriteParamCreateInstanceOrNull);
    }

    @NotNull
    public final Result<String, ErrorResult> getItem(@NotNull String bizID, @NotNull String key) {
        Result<String, ErrorResult> item;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        Intrinsics.checkNotNullParameter(key, "key");
        KVStorageReadParam kVStorageReadParamCreateInstanceOrNull = KVStorageReadParam.Companion.createInstanceOrNull(bizID, key);
        if (kVStorageReadParamCreateInstanceOrNull != null) {
            AbsKVStorageAbility absKVStorageAbility = this.ability;
            return (absKVStorageAbility == null || (item = absKVStorageAbility.getItem(MegaAbilityContext.INSTANCE.create(), kVStorageReadParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : item;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    public final void removeItem(@NotNull String bizID, @NotNull String key) {
        AbsKVStorageAbility absKVStorageAbility;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        Intrinsics.checkNotNullParameter(key, "key");
        KVStorageReadParam kVStorageReadParamCreateInstanceOrNull = KVStorageReadParam.Companion.createInstanceOrNull(bizID, key);
        if (kVStorageReadParamCreateInstanceOrNull == null || (absKVStorageAbility = this.ability) == null) {
            return;
        }
        absKVStorageAbility.removeItem(MegaAbilityContext.INSTANCE.create(), kVStorageReadParamCreateInstanceOrNull);
    }

    @NotNull
    public final Result<List<String>, ErrorResult> getAllKeys(@NotNull String bizID) {
        Result<List<String>, ErrorResult> allKeys;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        KVStorageBizParam kVStorageBizParamCreateInstanceOrNull = KVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (kVStorageBizParamCreateInstanceOrNull != null) {
            AbsKVStorageAbility absKVStorageAbility = this.ability;
            return (absKVStorageAbility == null || (allKeys = absKVStorageAbility.getAllKeys(MegaAbilityContext.INSTANCE.create(), kVStorageBizParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : allKeys;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    public final void clear(@NotNull String bizID) {
        AbsKVStorageAbility absKVStorageAbility;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        KVStorageBizParam kVStorageBizParamCreateInstanceOrNull = KVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (kVStorageBizParamCreateInstanceOrNull == null || (absKVStorageAbility = this.ability) == null) {
            return;
        }
        absKVStorageAbility.clear(MegaAbilityContext.INSTANCE.create(), kVStorageBizParamCreateInstanceOrNull);
    }

    @NotNull
    public final Result<KVStorageCurrentInfo, ErrorResult> getCurrentInfo(@NotNull String bizID) {
        Result<KVStorageCurrentInfo, ErrorResult> currentInfo;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        KVStorageBizParam kVStorageBizParamCreateInstanceOrNull = KVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (kVStorageBizParamCreateInstanceOrNull != null) {
            AbsKVStorageAbility absKVStorageAbility = this.ability;
            return (absKVStorageAbility == null || (currentInfo = absKVStorageAbility.getCurrentInfo(MegaAbilityContext.INSTANCE.create(), kVStorageBizParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : currentInfo;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    @NotNull
    public final Result<KVStorageCurrentInfoAndKeys, ErrorResult> getCurrentInfoAndKeys(@NotNull String bizID) {
        Result<KVStorageCurrentInfoAndKeys, ErrorResult> currentInfoAndKeys;
        Intrinsics.checkNotNullParameter(bizID, "bizID");
        KVStorageBizParam kVStorageBizParamCreateInstanceOrNull = KVStorageBizParam.Companion.createInstanceOrNull(bizID);
        if (kVStorageBizParamCreateInstanceOrNull != null) {
            AbsKVStorageAbility absKVStorageAbility = this.ability;
            return (absKVStorageAbility == null || (currentInfoAndKeys = absKVStorageAbility.getCurrentInfoAndKeys(MegaAbilityContext.INSTANCE.create(), kVStorageBizParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : currentInfoAndKeys;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }
}
