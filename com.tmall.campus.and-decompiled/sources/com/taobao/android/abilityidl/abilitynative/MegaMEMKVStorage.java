package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsMEMKVStorageAbility;
import com.taobao.android.abilityidl.ability.MEMKVStorageReadParam;
import com.taobao.android.abilityidl.ability.MEMKVStorageWriteParam;
import com.taobao.android.abilityidl.ability.MEMKVStorageWriteTTLParam;
import com.taobao.android.abilityidl.callback.IMegaAbilityCallback;
import com.taobao.android.abilityidl.callback.MegaAbilityCallback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaMEMKVStorage.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaMEMKVStorage {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsMEMKVStorageAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaMEMKVStorage createInstance() {
        return Companion.createInstance();
    }

    private MegaMEMKVStorage(AbsMEMKVStorageAbility absMEMKVStorageAbility) {
        this.ability = absMEMKVStorageAbility;
    }

    public /* synthetic */ MegaMEMKVStorage(AbsMEMKVStorageAbility absMEMKVStorageAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absMEMKVStorageAbility);
    }

    /* JADX INFO: compiled from: MegaMEMKVStorage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaMEMKVStorage createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "MEMKVStorage", null, 2, null);
                if (!(objLoad$default instanceof AbsMEMKVStorageAbility)) {
                    objLoad$default = null;
                }
                return new MegaMEMKVStorage((AbsMEMKVStorageAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaMEMKVStorage", "create internal ability error: " + th.getMessage());
                return new MegaMEMKVStorage(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "MEMKVStorage", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setItem(@NotNull String key, @NotNull String value, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        MEMKVStorageWriteParam mEMKVStorageWriteParamCreateInstanceOrNull = MEMKVStorageWriteParam.Companion.createInstanceOrNull(key, value);
        if (mEMKVStorageWriteParamCreateInstanceOrNull != null) {
            AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
            if (absMEMKVStorageAbility != null) {
                absMEMKVStorageAbility.setItem(MegaAbilityContext.INSTANCE.create(), mEMKVStorageWriteParamCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
            } else if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            } else {
                unit = null;
                if (unit != null) {
                    return;
                }
            }
            unit = Unit.INSTANCE;
            if (unit != null) {
            }
        }
        if (iMegaAbilityCallback != null) {
            iMegaAbilityCallback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void setItem(@NotNull MEMKVStorageWriteParam params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
        if (absMEMKVStorageAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absMEMKVStorageAbility.setItem(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }

    @NotNull
    public final Result<String, ErrorResult> getItem(@NotNull String key) {
        Result<String, ErrorResult> item;
        Intrinsics.checkNotNullParameter(key, "key");
        MEMKVStorageReadParam mEMKVStorageReadParamCreateInstanceOrNull = MEMKVStorageReadParam.Companion.createInstanceOrNull(key);
        if (mEMKVStorageReadParamCreateInstanceOrNull != null) {
            AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
            return (absMEMKVStorageAbility == null || (item = absMEMKVStorageAbility.getItem(MegaAbilityContext.INSTANCE.create(), mEMKVStorageReadParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : item;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void removeItem(@NotNull String key, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        MEMKVStorageReadParam mEMKVStorageReadParamCreateInstanceOrNull = MEMKVStorageReadParam.Companion.createInstanceOrNull(key);
        if (mEMKVStorageReadParamCreateInstanceOrNull != null) {
            AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
            if (absMEMKVStorageAbility != null) {
                absMEMKVStorageAbility.removeItem(MegaAbilityContext.INSTANCE.create(), mEMKVStorageReadParamCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
            } else if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            } else {
                unit = null;
                if (unit != null) {
                    return;
                }
            }
            unit = Unit.INSTANCE;
            if (unit != null) {
            }
        }
        if (iMegaAbilityCallback != null) {
            iMegaAbilityCallback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setItemTTL(@NotNull String key, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        MEMKVStorageWriteTTLParam mEMKVStorageWriteTTLParamCreateInstanceOrNull = MEMKVStorageWriteTTLParam.Companion.createInstanceOrNull(key);
        if (mEMKVStorageWriteTTLParamCreateInstanceOrNull != null) {
            AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
            if (absMEMKVStorageAbility != null) {
                absMEMKVStorageAbility.setItemTTL(MegaAbilityContext.INSTANCE.create(), mEMKVStorageWriteTTLParamCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
            } else if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            } else {
                unit = null;
                if (unit != null) {
                    return;
                }
            }
            unit = Unit.INSTANCE;
            if (unit != null) {
            }
        }
        if (iMegaAbilityCallback != null) {
            iMegaAbilityCallback.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void setItemTTL(@NotNull MEMKVStorageWriteTTLParam params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
        if (absMEMKVStorageAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absMEMKVStorageAbility.setItemTTL(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }

    @NotNull
    public final Result<Long, ErrorResult> getItemTTL(@NotNull String key) {
        Result<Long, ErrorResult> itemTTL;
        Intrinsics.checkNotNullParameter(key, "key");
        MEMKVStorageReadParam mEMKVStorageReadParamCreateInstanceOrNull = MEMKVStorageReadParam.Companion.createInstanceOrNull(key);
        if (mEMKVStorageReadParamCreateInstanceOrNull != null) {
            AbsMEMKVStorageAbility absMEMKVStorageAbility = this.ability;
            return (absMEMKVStorageAbility == null || (itemTTL = absMEMKVStorageAbility.getItemTTL(MegaAbilityContext.INSTANCE.create(), mEMKVStorageReadParamCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : itemTTL;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }
}
