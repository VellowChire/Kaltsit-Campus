package com.taobao.themis.ability.basic.rum;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.ability.AbsRUMAbility;
import com.taobao.android.abilityidl.ability.IRUMResultEvents;
import com.taobao.android.abilityidl.ability.RUMDataResult;
import com.taobao.android.abilityidl.ability.RUMPropertyParams;
import com.taobao.android.abilityidl.ability.RUMResultCallbackParams;
import com.taobao.android.abilityidl.ability.RUMStageParams;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.extension.page.rum.IRUMPageExtension;
import com.taobao.themis.kernel.extension.page.rum.TMSRumTarget;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSRUMAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\"\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u0018"}, m86443d2 = {"Lcom/taobao/themis/ability/basic/rum/TMSRUMAbility;", "Lcom/taobao/android/abilityidl/ability/AbsRUMAbility;", "()V", "addContainerProperty", "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/taobao/android/abilityidl/ability/RUMPropertyParams;", "callback", "Lcom/taobao/android/abilityidl/ability/IRUMResultEvents;", "addContainerStage", "Lcom/taobao/android/abilityidl/ability/RUMStageParams;", "addCustomProperty", "addCustomStage", "addStandardProperty", "addStandardStage", "getCurrentPageData", "Lcom/alibaba/ability/result/Result;", "Lcom/taobao/android/abilityidl/ability/RUMDataResult;", "Lcom/alibaba/ability/result/ErrorResult;", "getPropertyRumExtension", "Lcom/taobao/themis/kernel/extension/page/rum/IRUMPageExtension;", "getStageRumExtension", "themis_ability_basic_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSRUMAbility extends AbsRUMAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    public void addStandardStage(@NotNull IAbilityContext context, @NotNull RUMStageParams params, @NotNull IRUMResultEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IRUMPageExtension stageRumExtension = getStageRumExtension(context, params, callback);
        if (stageRumExtension == null) {
            return;
        }
        stageRumExtension.addStage(params.key, (long) params.value, TMSRumTarget.STANDARD);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    public void addStandardProperty(@NotNull IAbilityContext context, @NotNull RUMPropertyParams params, @NotNull IRUMResultEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IRUMPageExtension propertyRumExtension = getPropertyRumExtension(context, params, callback);
        if (propertyRumExtension == null) {
            return;
        }
        propertyRumExtension.addProperty(params.key, params.value, TMSRumTarget.STANDARD);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    public void addCustomStage(@NotNull IAbilityContext context, @NotNull RUMStageParams params, @NotNull IRUMResultEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSPage(context) == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IRUMPageExtension stageRumExtension = getStageRumExtension(context, params, callback);
        if (stageRumExtension == null) {
            return;
        }
        stageRumExtension.addStage(params.key, (long) params.value, TMSRumTarget.CUSTOM);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    public void addContainerProperty(@NotNull IAbilityContext context, @NotNull RUMPropertyParams params, @NotNull IRUMResultEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSPage(context) == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IRUMPageExtension propertyRumExtension = getPropertyRumExtension(context, params, callback);
        if (propertyRumExtension == null) {
            return;
        }
        propertyRumExtension.addProperty(params.key, params.value, TMSRumTarget.CONTAINER);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    public void addContainerStage(@NotNull IAbilityContext context, @NotNull RUMStageParams params, @NotNull IRUMResultEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSPage(context) == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IRUMPageExtension stageRumExtension = getStageRumExtension(context, params, callback);
        if (stageRumExtension == null) {
            return;
        }
        stageRumExtension.addStage(params.key, (long) params.value, TMSRumTarget.CONTAINER);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    public void addCustomProperty(@NotNull IAbilityContext context, @NotNull RUMPropertyParams params, @NotNull IRUMResultEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSPage(context) == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        IRUMPageExtension propertyRumExtension = getPropertyRumExtension(context, params, callback);
        if (propertyRumExtension == null) {
            return;
        }
        propertyRumExtension.addProperty(params.key, params.value, TMSRumTarget.CUSTOM);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsRUMAbility
    @NotNull
    public Result<RUMDataResult, ErrorResult> getCurrentPageData(@NotNull IAbilityContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (CommonExtKt.getTMSInstance(context) == null) {
            return new Result<>(null, ErrorResult.StandardError.containerPageNotFound(null));
        }
        if (CommonExtKt.getTMSPage(context) == null) {
            return new Result<>(null, ErrorResult.StandardError.containerPageNotFound(null));
        }
        return new Result<>(null, ErrorResult.StandardError.containerPageNotFound(null));
    }

    public final IRUMPageExtension getPropertyRumExtension(IAbilityContext context, RUMPropertyParams params, IRUMResultEvents callback) {
        if (params.key.length() == 0 || params.value.length() == 0) {
            callback.onResult(new RUMResultCallbackParams());
            return null;
        }
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound(null));
            return null;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return null;
        }
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) tMSPage.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension != null) {
            return iRUMPageExtension;
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
        return null;
    }

    public final IRUMPageExtension getStageRumExtension(IAbilityContext context, RUMStageParams params, IRUMResultEvents callback) {
        if (params.key.length() == 0) {
            callback.onResult(new RUMResultCallbackParams());
            return null;
        }
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound(null));
            return null;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return null;
        }
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) tMSPage.getExtension(IRUMPageExtension.class);
        if (iRUMPageExtension != null) {
            return iRUMPageExtension;
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
        return null;
    }
}
