package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsBroadcastAbility;
import com.taobao.android.abilityidl.ability.BroadcastAddEventListenerParams;
import com.taobao.android.abilityidl.ability.BroadcastDispatchEventParams;
import com.taobao.android.abilityidl.ability.BroadcastRemoveEventParams;
import com.taobao.android.abilityidl.callback.IMegaAbilityCallback;
import com.taobao.android.abilityidl.callback.MegaAbilityCallback;
import com.taobao.android.weex_ability.WXBroadcastModule;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaBroadcast.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaBroadcast {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsBroadcastAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaBroadcast createInstance() {
        return Companion.createInstance();
    }

    private MegaBroadcast(AbsBroadcastAbility absBroadcastAbility) {
        this.ability = absBroadcastAbility;
    }

    public /* synthetic */ MegaBroadcast(AbsBroadcastAbility absBroadcastAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absBroadcastAbility);
    }

    /* JADX INFO: compiled from: MegaBroadcast.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaBroadcast createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, WXBroadcastModule.NAME, null, 2, null);
                if (!(objLoad$default instanceof AbsBroadcastAbility)) {
                    objLoad$default = null;
                }
                return new MegaBroadcast((AbsBroadcastAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaBroadcast", "create internal ability error: " + th.getMessage());
                return new MegaBroadcast(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, WXBroadcastModule.NAME, null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addEventListener(@NotNull String eventName, @Nullable IMegaBroadcastEvents iMegaBroadcastEvents) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BroadcastAddEventListenerParams broadcastAddEventListenerParamsCreateInstanceOrNull = BroadcastAddEventListenerParams.Companion.createInstanceOrNull(eventName);
        if (broadcastAddEventListenerParamsCreateInstanceOrNull != null) {
            AbsBroadcastAbility absBroadcastAbility = this.ability;
            if (absBroadcastAbility != null) {
                absBroadcastAbility.addEventListener(MegaAbilityContext.INSTANCE.create(), broadcastAddEventListenerParamsCreateInstanceOrNull, iMegaBroadcastEvents != null ? iMegaBroadcastEvents : new MegaBroadcastEvents());
            } else if (iMegaBroadcastEvents != null) {
                iMegaBroadcastEvents.onError(Companion.getInternalAbilityErrorResult());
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
        if (iMegaBroadcastEvents != null) {
            iMegaBroadcastEvents.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("params invalid"));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void addEventListener(@NotNull BroadcastAddEventListenerParams params, @Nullable IMegaBroadcastEvents iMegaBroadcastEvents) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsBroadcastAbility absBroadcastAbility = this.ability;
        if (absBroadcastAbility == null) {
            if (iMegaBroadcastEvents != null) {
                iMegaBroadcastEvents.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaBroadcastEvents == null) {
                iMegaBroadcastEvents = new MegaBroadcastEvents();
            }
            absBroadcastAbility.addEventListener(abilityContextCreate, params, iMegaBroadcastEvents);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchEvent(@NotNull String eventName, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BroadcastDispatchEventParams broadcastDispatchEventParamsCreateInstanceOrNull = BroadcastDispatchEventParams.Companion.createInstanceOrNull(eventName);
        if (broadcastDispatchEventParamsCreateInstanceOrNull != null) {
            AbsBroadcastAbility absBroadcastAbility = this.ability;
            if (absBroadcastAbility != null) {
                absBroadcastAbility.dispatchEvent(MegaAbilityContext.INSTANCE.create(), broadcastDispatchEventParamsCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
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

    public final void dispatchEvent(@NotNull BroadcastDispatchEventParams params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsBroadcastAbility absBroadcastAbility = this.ability;
        if (absBroadcastAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absBroadcastAbility.dispatchEvent(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void removeEventListener(@NotNull String eventName, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BroadcastRemoveEventParams broadcastRemoveEventParamsCreateInstanceOrNull = BroadcastRemoveEventParams.Companion.createInstanceOrNull(eventName);
        if (broadcastRemoveEventParamsCreateInstanceOrNull != null) {
            AbsBroadcastAbility absBroadcastAbility = this.ability;
            if (absBroadcastAbility != null) {
                absBroadcastAbility.removeEventListener(MegaAbilityContext.INSTANCE.create(), broadcastRemoveEventParamsCreateInstanceOrNull, iMegaAbilityCallback != null ? iMegaAbilityCallback : new MegaAbilityCallback());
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

    public final void removeEventListener(@NotNull BroadcastRemoveEventParams params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsBroadcastAbility absBroadcastAbility = this.ability;
        if (absBroadcastAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absBroadcastAbility.removeEventListener(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }
}
