package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: classes6.dex */
public class AKAbilityErrorResult extends AKAbilityExecuteResult<AKAbilityError> {
    private boolean isInterrupted;

    @Override // com.taobao.android.abilitykit.AKAbilityExecuteResult
    public boolean hasError() {
        return true;
    }

    public AKAbilityErrorResult(AKAbilityError aKAbilityError) {
        super(aKAbilityError);
    }

    public AKAbilityErrorResult(AKAbilityError aKAbilityError, boolean z) {
        super(aKAbilityError);
        this.isInterrupted = z;
    }

    @Override // com.taobao.android.abilitykit.AKAbilityExecuteResult
    public boolean isInterrupt() {
        return this.isInterrupted;
    }
}
