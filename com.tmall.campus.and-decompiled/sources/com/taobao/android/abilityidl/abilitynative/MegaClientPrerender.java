package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsClientPrerenderAbility;
import com.taobao.android.abilityidl.ability.ClientPrerenderReportPrerenderStatusParams;
import com.taobao.android.abilityidl.callback.IMegaAbilityCallback;
import com.taobao.android.abilityidl.callback.MegaAbilityCallback;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaClientPrerender.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaClientPrerender {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsClientPrerenderAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaClientPrerender createInstance() {
        return Companion.createInstance();
    }

    private MegaClientPrerender(AbsClientPrerenderAbility absClientPrerenderAbility) {
        this.ability = absClientPrerenderAbility;
    }

    public /* synthetic */ MegaClientPrerender(AbsClientPrerenderAbility absClientPrerenderAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absClientPrerenderAbility);
    }

    /* JADX INFO: compiled from: MegaClientPrerender.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaClientPrerender createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "ClientPrerender", null, 2, null);
                if (!(objLoad$default instanceof AbsClientPrerenderAbility)) {
                    objLoad$default = null;
                }
                return new MegaClientPrerender((AbsClientPrerenderAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaClientPrerender", "create internal ability error: " + th.getMessage());
                return new MegaClientPrerender(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "ClientPrerender", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void start(@Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        AbsClientPrerenderAbility absClientPrerenderAbility = this.ability;
        if (absClientPrerenderAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absClientPrerenderAbility.start(abilityContextCreate, iMegaAbilityCallback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void reportPrerenderStatus(boolean z, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        ClientPrerenderReportPrerenderStatusParams clientPrerenderReportPrerenderStatusParamsCreateInstanceOrNull = ClientPrerenderReportPrerenderStatusParams.Companion.createInstanceOrNull(z);
        if (clientPrerenderReportPrerenderStatusParamsCreateInstanceOrNull != null) {
            AbsClientPrerenderAbility absClientPrerenderAbility = this.ability;
            if (absClientPrerenderAbility != null) {
                absClientPrerenderAbility.reportPrerenderStatus(MegaAbilityContext.INSTANCE.create(), clientPrerenderReportPrerenderStatusParamsCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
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

    public final void addPrerenderAttachEventListener(@Nullable IMegaClientPrerenderAddPrerenderAttachEvents iMegaClientPrerenderAddPrerenderAttachEvents) {
        AbsClientPrerenderAbility absClientPrerenderAbility = this.ability;
        if (absClientPrerenderAbility == null) {
            if (iMegaClientPrerenderAddPrerenderAttachEvents != null) {
                iMegaClientPrerenderAddPrerenderAttachEvents.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaClientPrerenderAddPrerenderAttachEvents == null) {
                iMegaClientPrerenderAddPrerenderAttachEvents = new MegaClientPrerenderAddPrerenderAttachEvents();
            }
            absClientPrerenderAbility.addPrerenderAttachEventListener(abilityContextCreate, iMegaClientPrerenderAddPrerenderAttachEvents);
        }
    }

    public final void removePrerenderAttachEventListener(@Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        AbsClientPrerenderAbility absClientPrerenderAbility = this.ability;
        if (absClientPrerenderAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absClientPrerenderAbility.removePrerenderAttachEventListener(abilityContextCreate, iMegaAbilityCallback);
        }
    }
}
