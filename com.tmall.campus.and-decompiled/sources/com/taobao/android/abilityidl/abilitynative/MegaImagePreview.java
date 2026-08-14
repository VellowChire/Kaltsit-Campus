package com.taobao.android.abilityidl.abilitynative;

import com.alibaba.ability.MegaAbilityContext;
import com.alibaba.ability.MegaNativeAbilityLoader;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilityidl.ability.AbsImagePreviewAbility;
import com.taobao.android.abilityidl.ability.ImagePreviewRemoveParams;
import com.taobao.android.abilityidl.ability.ImagePreviewShowParam;
import com.taobao.android.abilityidl.ability.ImagePreviewSourceParam;
import com.taobao.android.abilityidl.callback.IMegaAbilityCallback;
import com.taobao.android.abilityidl.callback.MegaAbilityCallback;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaImagePreview.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaImagePreview {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AbsImagePreviewAbility ability;

    @JvmStatic
    @NotNull
    public static final MegaImagePreview createInstance() {
        return Companion.createInstance();
    }

    private MegaImagePreview(AbsImagePreviewAbility absImagePreviewAbility) {
        this.ability = absImagePreviewAbility;
    }

    public /* synthetic */ MegaImagePreview(AbsImagePreviewAbility absImagePreviewAbility, DefaultConstructorMarker defaultConstructorMarker) {
        this(absImagePreviewAbility);
    }

    /* JADX INFO: compiled from: MegaImagePreview.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        @NotNull
        public final MegaImagePreview createInstance() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            try {
                Object objLoad$default = MegaNativeAbilityLoader.load$default(MegaNativeAbilityLoader.INSTANCE, "ImagePreview", null, 2, null);
                if (!(objLoad$default instanceof AbsImagePreviewAbility)) {
                    objLoad$default = null;
                }
                return new MegaImagePreview((AbsImagePreviewAbility) objLoad$default, defaultConstructorMarker);
            } catch (Throwable th) {
                LoggingUtils.INSTANCE.logE("MegaImagePreview", "create internal ability error: " + th.getMessage());
                return new MegaImagePreview(objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ErrorResult getInternalAbilityErrorResult() {
            return new ErrorResult("500", "internal ability is null, please check if the class '" + MegaNativeAbilityLoader.getClsName$default(MegaNativeAbilityLoader.INSTANCE, "ImagePreview", null, 2, null) + "' exists", (Map) null, 4, (DefaultConstructorMarker) null);
        }
    }

    public final void show(@NotNull List<ImagePreviewSourceParam> sources, @Nullable IMegaImagePreviewShowEvents iMegaImagePreviewShowEvents) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        ImagePreviewShowParam imagePreviewShowParamCreateInstanceOrNull = ImagePreviewShowParam.Companion.createInstanceOrNull(sources);
        if (imagePreviewShowParamCreateInstanceOrNull != null) {
            show(imagePreviewShowParamCreateInstanceOrNull, null, iMegaImagePreviewShowEvents);
        } else if (iMegaImagePreviewShowEvents != null) {
            iMegaImagePreviewShowEvents.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("params is null"));
        }
    }

    public static /* synthetic */ void show$default(MegaImagePreview megaImagePreview, ImagePreviewShowParam imagePreviewShowParam, ImagePreviewExtraNativeParams imagePreviewExtraNativeParams, IMegaImagePreviewShowEvents iMegaImagePreviewShowEvents, int i, Object obj) {
        if ((i & 2) != 0) {
            imagePreviewExtraNativeParams = null;
        }
        megaImagePreview.show(imagePreviewShowParam, imagePreviewExtraNativeParams, iMegaImagePreviewShowEvents);
    }

    public final void show(@NotNull ImagePreviewShowParam params, @Nullable ImagePreviewExtraNativeParams imagePreviewExtraNativeParams, @Nullable IMegaImagePreviewShowEvents iMegaImagePreviewShowEvents) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
        if (imagePreviewExtraNativeParams != null) {
            abilityContextCreate.withUserData("__mega_native__", imagePreviewExtraNativeParams);
        }
        AbsImagePreviewAbility absImagePreviewAbility = this.ability;
        if (absImagePreviewAbility != null) {
            if (iMegaImagePreviewShowEvents == null) {
                iMegaImagePreviewShowEvents = new MegaImagePreviewShowEvents();
            }
            absImagePreviewAbility.show(abilityContextCreate, params, iMegaImagePreviewShowEvents);
        } else if (iMegaImagePreviewShowEvents != null) {
            iMegaImagePreviewShowEvents.onError(Companion.getInternalAbilityErrorResult());
        }
    }

    public final void remove(@NotNull ImagePreviewRemoveParams params, @Nullable IMegaAbilityCallback iMegaAbilityCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbsImagePreviewAbility absImagePreviewAbility = this.ability;
        if (absImagePreviewAbility == null) {
            if (iMegaAbilityCallback != null) {
                iMegaAbilityCallback.onError(Companion.getInternalAbilityErrorResult());
            }
        } else {
            AbilityContext abilityContextCreate = MegaAbilityContext.INSTANCE.create();
            if (iMegaAbilityCallback == null) {
                iMegaAbilityCallback = new MegaAbilityCallback();
            }
            absImagePreviewAbility.remove(abilityContextCreate, params, iMegaAbilityCallback);
        }
    }
}
