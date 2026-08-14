package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsGeneralSettingAbility;
import com.taobao.android.abilityidl.ability.GeneralSettingParams;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaGeneralSetting.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaGeneralSetting {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsGeneralSettingAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaGeneralSetting createInstance() {
        return Companion.createInstance();
    }

    private MegaGeneralSetting(AbsGeneralSettingAbility absGeneralSettingAbility) {
        this.ability = absGeneralSettingAbility;
    }

    public /* synthetic */ MegaGeneralSetting(AbsGeneralSettingAbility absGeneralSettingAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absGeneralSettingAbility);
    }

    /* JADX INFO: compiled from: MegaGeneralSetting.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaGeneralSetting createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "GeneralSetting", null, 2, null);
                if (!(objLoad$default instanceof AbsGeneralSettingAbility)) {
                    objLoad$default = null;
                }
                return new MegaGeneralSetting((AbsGeneralSettingAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaGeneralSetting", "create internal ability error: " + th.getMessage());
                return new MegaGeneralSetting(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "GeneralSetting", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    @NotNull
    public final Result<String, ErrorResult> get(@NotNull String key) {
        Result<String, ErrorResult> result;
        Intrinsics.checkNotNullParameter(key, "key");
        GeneralSettingParams generalSettingParamsCreateInstanceOrNull = GeneralSettingParams.Companion.createInstanceOrNull(key);
        if (generalSettingParamsCreateInstanceOrNull != null) {
            AbsGeneralSettingAbility absGeneralSettingAbility = this.ability;
            return (absGeneralSettingAbility == null || (result = absGeneralSettingAbility.get(MegaAbilityContext.INSTANCE.create(), generalSettingParamsCreateInstanceOrNull)) == null) ? new Result<>(null, Companion.getInternalAbilityErrorResult()) : result;
        }
        return new Result<>(null, ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setChangeListener(@NotNull String key, @Nullable IMegaGeneralSettingChangeListenerEvents iMegaGeneralSettingChangeListenerEvents) {
        Unit unit;
        Intrinsics.checkNotNullParameter(key, "key");
        GeneralSettingParams generalSettingParamsCreateInstanceOrNull = GeneralSettingParams.Companion.createInstanceOrNull(key);
        if (generalSettingParamsCreateInstanceOrNull != null) {
            AbsGeneralSettingAbility absGeneralSettingAbility = this.ability;
            if (absGeneralSettingAbility != null) {
                absGeneralSettingAbility.setChangeListener(MegaAbilityContext.INSTANCE.create(), generalSettingParamsCreateInstanceOrNull, iMegaGeneralSettingChangeListenerEvents != null ? iMegaGeneralSettingChangeListenerEvents : new MegaGeneralSettingChangeListenerEvents());
            } else if (iMegaGeneralSettingChangeListenerEvents != null) {
                iMegaGeneralSettingChangeListenerEvents.onError(Companion.getInternalAbilityErrorResult());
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
        if (iMegaGeneralSettingChangeListenerEvents != null) {
            iMegaGeneralSettingChangeListenerEvents.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void unsetChangeListener(@NotNull String key) {
        AbsGeneralSettingAbility absGeneralSettingAbility;
        Intrinsics.checkNotNullParameter(key, "key");
        GeneralSettingParams generalSettingParamsCreateInstanceOrNull = GeneralSettingParams.Companion.createInstanceOrNull(key);
        if (generalSettingParamsCreateInstanceOrNull == null || (absGeneralSettingAbility = this.ability) == null) {
            return;
        }
        absGeneralSettingAbility.unsetChangeListener(MegaAbilityContext.INSTANCE.create(), generalSettingParamsCreateInstanceOrNull);
    }
}
