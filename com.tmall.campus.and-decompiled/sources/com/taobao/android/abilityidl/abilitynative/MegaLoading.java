package com.taobao.android.abilityidl.abilitynative;

import android.app.Activity;
import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsLoadingAbility;
import com.taobao.android.abilityidl.ability.LoadingParams;
import com.taobao.android.abilityidl.callback.IMegaAbilityCallback;
import com.taobao.android.abilityidl.callback.MegaAbilityCallback;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaLoading.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaLoading {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsLoadingAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaLoading createInstance() {
        return Companion.createInstance();
    }

    private MegaLoading(AbsLoadingAbility absLoadingAbility) {
        this.ability = absLoadingAbility;
    }

    public /* synthetic */ MegaLoading(AbsLoadingAbility absLoadingAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absLoadingAbility);
    }

    /* JADX INFO: compiled from: MegaLoading.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaLoading createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, DXRecyclerLayout.LOAD_MORE_LOADING_STRING, null, 2, null);
                if (!(objLoad$default instanceof AbsLoadingAbility)) {
                    objLoad$default = null;
                }
                return new MegaLoading((AbsLoadingAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaLoading", "create internal ability error: " + th.getMessage());
                return new MegaLoading(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, DXRecyclerLayout.LOAD_MORE_LOADING_STRING, null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void show(@NotNull Activity activity, @NotNull LoadingParams params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        AbsLoadingAbility absLoadingAbility = this.ability;
        if (absLoadingAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create(activity);
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absLoadingAbility.show(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }

    public final void hide(@Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        AbsLoadingAbility absLoadingAbility = this.ability;
        if (absLoadingAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absLoadingAbility.hide(abilityContextCreate, iMegaAbilityCallback);
        }
    }
}
