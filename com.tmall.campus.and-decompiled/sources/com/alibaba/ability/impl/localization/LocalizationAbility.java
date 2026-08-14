package com.alibaba.ability.impl.localization;

import android.content.Context;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.localization.Localization;
import com.alibaba.ability.localization.constants.Language;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.Result;
import com.taobao.android.abilityidl.ability.AbsLocalizationAbility;
import com.taobao.android.abilityidl.ability.ILocalizationSetLocaleEvents;
import com.taobao.android.abilityidl.ability.LocalizationSetLocaleParams;
import com.taobao.android.editionswitcher.EditionPositionSwitcher;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalizationAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalizationAbility extends AbsLocalizationAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsLocalizationAbility
    @NotNull
    public Result<String, ErrorResult> getLanguage(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Language language = Localization.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "Localization.getLanguage()");
        return new Result<>(language.getTag(), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLocalizationAbility
    @NotNull
    public Result<String, ErrorResult> getLocation(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        return new Result<>(Localization.getLocation(), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLocalizationAbility
    public void setLocale(@NotNull IAbilityContext abilityContext, @NotNull LocalizationSetLocaleParams params, @NotNull ILocalizationSetLocaleEvents events) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(events, "events");
        Context context = abilityContext.getAbilityEnv().getContext();
        if (context == null) {
            events.onError(new ErrorResult("500", "env.getContext is null", (Map) null, 4, (DefaultConstructorMarker) null));
            return;
        }
        Language languageCast2Enum = Language.cast2Enum(params.language);
        if (languageCast2Enum == null) {
            events.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("param language: " + params.language + " invalid"));
            return;
        }
        Intrinsics.checkNotNullExpressionValue(languageCast2Enum, "Language.cast2Enum(param…         return\n        }");
        String str = params.location;
        if (str.length() <= 0 || !EditionPositionSwitcher.editionCodeExist(str)) {
            str = null;
        }
        if (str == null) {
            events.onError(ErrorResult.StandardError.INSTANCE.paramsInvalid("param location: " + params.location + " invalid"));
            return;
        }
        Localization.setLocale(languageCast2Enum, str);
        EditionPositionSwitcher.saveSelectedPosition(context, params.location);
        events.onSuccess();
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLocalizationAbility
    @NotNull
    public Result<Boolean, ErrorResult> isCnSite(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        return new Result<>(Boolean.valueOf(Localization.isCnSite()), null, 2, null);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsLocalizationAbility
    @NotNull
    public Result<Boolean, ErrorResult> isI18nEdition(@NotNull IAbilityContext abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        return new Result<>(Boolean.valueOf(Localization.isI18nEdition()), null, 2, null);
    }
}
