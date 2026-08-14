package com.taobao.android.abilityidl.abilitynative;

import android.app.Activity;
import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsAlertAbility;
import com.taobao.android.abilityidl.ability.AlertParams;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaAlert.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaAlert {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsAlertAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaAlert createInstance() {
        return Companion.createInstance();
    }

    private MegaAlert(AbsAlertAbility absAlertAbility) {
        this.ability = absAlertAbility;
    }

    public /* synthetic */ MegaAlert(AbsAlertAbility absAlertAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absAlertAbility);
    }

    /* JADX INFO: compiled from: MegaAlert.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaAlert createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "Alert", null, 2, null);
                if (!(objLoad$default instanceof AbsAlertAbility)) {
                    objLoad$default = null;
                }
                return new MegaAlert((AbsAlertAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaAlert", "create internal ability error: " + th.getMessage());
                return new MegaAlert(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "Alert", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void show(@NotNull Activity activity, @NotNull AlertParams params, @Nullable IMegaAlertEvents iMegaAlertEvents) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        AbsAlertAbility absAlertAbility = this.ability;
        if (absAlertAbility == null) {
            if (iMegaAlertEvents != null) {
                iMegaAlertEvents.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create(activity);
            if (iMegaAlertEvents == null) {
                iMegaAlertEvents = new MegaAlertEvents();
            }
            absAlertAbility.show(abilityContextCreate, params, iMegaAlertEvents);
        }
    }
}
