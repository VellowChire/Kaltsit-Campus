package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsOpenContainerAbility;
import com.taobao.android.abilityidl.ability.OpenContainerAppInfoModel;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaOpenContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaOpenContainer {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsOpenContainerAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaOpenContainer createInstance() {
        return Companion.createInstance();
    }

    private MegaOpenContainer(AbsOpenContainerAbility absOpenContainerAbility) {
        this.ability = absOpenContainerAbility;
    }

    public /* synthetic */ MegaOpenContainer(AbsOpenContainerAbility absOpenContainerAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absOpenContainerAbility);
    }

    /* JADX INFO: compiled from: MegaOpenContainer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaOpenContainer createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "OpenContainer", null, 2, null);
                if (!(objLoad$default instanceof AbsOpenContainerAbility)) {
                    objLoad$default = null;
                }
                return new MegaOpenContainer((AbsOpenContainerAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaOpenContainer", "create internal ability error: " + th.getMessage());
                return new MegaOpenContainer(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "OpenContainer", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void preLoadAppInfo(@NotNull OpenContainerAppInfoModel params, @Nullable IMegaOpenContainerLoadAppInfoCallbackEvents iMegaOpenContainerLoadAppInfoCallbackEvents) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsOpenContainerAbility absOpenContainerAbility = this.ability;
        if (absOpenContainerAbility == null) {
            if (iMegaOpenContainerLoadAppInfoCallbackEvents != null) {
                iMegaOpenContainerLoadAppInfoCallbackEvents.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaOpenContainerLoadAppInfoCallbackEvents == null) {
                iMegaOpenContainerLoadAppInfoCallbackEvents = new MegaOpenContainerLoadAppInfoCallbackEvents();
            }
            absOpenContainerAbility.preLoadAppInfo(abilityContextCreate, params, iMegaOpenContainerLoadAppInfoCallbackEvents);
        }
    }
}
