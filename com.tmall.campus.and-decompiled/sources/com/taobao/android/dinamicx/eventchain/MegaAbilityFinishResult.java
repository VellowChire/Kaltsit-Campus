package com.taobao.android.dinamicx.eventchain;

import com.alibaba.ability.result.ExecuteResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;

/* JADX INFO: loaded from: classes6.dex */
public class MegaAbilityFinishResult extends AKAbilityExecuteResult<ExecuteResult> {
    public MegaAbilityFinishResult(ExecuteResult executeResult) {
        super(executeResult);
    }

    @Override // com.taobao.android.abilitykit.AKAbilityExecuteResult
    public boolean hasError() {
        return getResult() != null && getResult().getMStatusCode() > 99;
    }
}
