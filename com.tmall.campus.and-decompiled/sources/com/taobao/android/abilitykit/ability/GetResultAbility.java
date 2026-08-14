package com.taobao.android.abilitykit.ability;

import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GetResultAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class GetResultAbility extends AKBaseAbility<AKAbilityRuntimeContext> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String GETABILITYRESULT = "3025288866970454173";

    /* JADX INFO: compiled from: GetResultAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @NotNull
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData aKBaseAbilityData, @Nullable AKAbilityRuntimeContext aKAbilityRuntimeContext, @Nullable AKIAbilityCallback aKIAbilityCallback) {
        return new AKAbilityFinishedResult(aKBaseAbilityData != null ? aKBaseAbilityData.getParams() : null);
    }
}
