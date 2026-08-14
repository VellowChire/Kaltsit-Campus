package com.taobao.android.abilitykit.ability;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.FinishResult;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EngineMsgAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class EngineMsgAbility implements IAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String UNSUBSCRIBE = "unsubscribeMsg";

    @NotNull
    public static final String UNSUBSCRIBE_ = "unsubscribe";

    /* JADX INFO: compiled from: EngineMsgAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        AKAbilityEngine abilityEngine;
        AbilityMsgCenter abilityMsgCenter;
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((!Intrinsics.areEqual(api, UNSUBSCRIBE)) && (!Intrinsics.areEqual(api, UNSUBSCRIBE_))) {
            return new ErrorResult("501", (String) null, (Map) null, 6, (DefaultConstructorMarker) null);
        }
        String stringValue = MegaUtils.getStringValue(params, "action", null);
        if (stringValue == null) {
            return new ErrorResult("400", "no action", (Map) null, 4, (DefaultConstructorMarker) null);
        }
        Object userContext = context.getUserContext();
        if (!(userContext instanceof AKAbilityRuntimeContext)) {
            userContext = null;
        }
        AKAbilityRuntimeContext aKAbilityRuntimeContext = (AKAbilityRuntimeContext) userContext;
        if (aKAbilityRuntimeContext == null || (abilityEngine = aKAbilityRuntimeContext.getAbilityEngine()) == null || (abilityMsgCenter = abilityEngine.getAbilityMsgCenter()) == null) {
            return new ErrorResult("400", "can not find ak engine", (Map) null, 4, (DefaultConstructorMarker) null);
        }
        abilityMsgCenter.unregisterReceiver(stringValue);
        return new FinishResult(null, null, 3, null);
    }
}
