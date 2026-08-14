package com.taobao.android.abilitykit.ability;

import android.content.Context;
import android.os.Handler;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DelayAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class DelayAbility extends AKBaseAbility<AKAbilityRuntimeContext> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String DELAY = "17315434034580";

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    @Nullable
    public AKAbilityExecuteResult<?> onExecuteWithData(@Nullable AKBaseAbilityData aKBaseAbilityData, @NotNull final AKAbilityRuntimeContext akAbilityRuntimeContext, @Nullable final AKIAbilityCallback aKIAbilityCallback) {
        String string;
        Intrinsics.checkNotNullParameter(akAbilityRuntimeContext, "akAbilityRuntimeContext");
        if (aKBaseAbilityData != null) {
            Context context = akAbilityRuntimeContext.getContext();
            if (context == null) {
                return new AKAbilityErrorResult(new AKAbilityError(10016, "context is null"), false);
            }
            try {
                string = aKBaseAbilityData.getString("duration");
            } catch (NumberFormatException unused) {
            }
            long j = string != null ? Long.parseLong(string) : 0L;
            new Handler(context.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.android.abilitykit.ability.DelayAbility$onExecuteWithData$$inlined$let$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    AKIAbilityCallback aKIAbilityCallback2 = aKIAbilityCallback;
                    if (aKIAbilityCallback2 != null) {
                        aKIAbilityCallback2.callback("onComplete", new AKAbilityFinishedResult());
                    }
                }
            }, j);
        }
        return new AKAbilityFinishedResult();
    }

    /* JADX INFO: compiled from: DelayAbility.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
