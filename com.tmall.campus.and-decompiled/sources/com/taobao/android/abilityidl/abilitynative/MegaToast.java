package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsToastAbility;
import com.taobao.android.abilityidl.ability.ToastShowParams;
import com.taobao.android.abilityidl.callback.IMegaAbilityCallback;
import com.taobao.android.abilityidl.callback.MegaAbilityCallback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaToast.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaToast {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsToastAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaToast createInstance() {
        return Companion.createInstance();
    }

    private MegaToast(AbsToastAbility absToastAbility) {
        this.ability = absToastAbility;
    }

    public /* synthetic */ MegaToast(AbsToastAbility absToastAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absToastAbility);
    }

    /* JADX INFO: compiled from: MegaToast.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaToast createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "toast", null, 2, null);
                if (!(objLoad$default instanceof AbsToastAbility)) {
                    objLoad$default = null;
                }
                return new MegaToast((AbsToastAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaToast", "create internal ability error: " + th.getMessage());
                return new MegaToast(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "toast", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void show(@NotNull String content, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(content, "content");
        ToastShowParams toastShowParamsCreateInstanceOrNull = ToastShowParams.Companion.createInstanceOrNull(content);
        if (toastShowParamsCreateInstanceOrNull != null) {
            AbsToastAbility absToastAbility = this.ability;
            if (absToastAbility != null) {
                absToastAbility.show(MegaAbilityContext.INSTANCE.create(), toastShowParamsCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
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

    public final void show(@NotNull ToastShowParams params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsToastAbility absToastAbility = this.ability;
        if (absToastAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absToastAbility.show(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }
}
