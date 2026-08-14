package com.taobao.android.dinamicx.eventchain;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainResult {
    public static final int FAILURE = 1;
    public static final int FINISH = 0;
    public static final int INTERRUPT = 2;
    private int state = 0;
    private JSONObject resultData = null;
    private DXAtomicEventError errorInfo = null;

    public int getState() {
        return this.state;
    }

    public DXAtomicEventError getErrorInfo() {
        return this.errorInfo;
    }

    public JSONObject getResultData() {
        return this.resultData;
    }

    public static DXEventChainResult createResult(AKAbilityExecuteResult aKAbilityExecuteResult) {
        if (aKAbilityExecuteResult == null) {
            return createErrorResult(DXEventChainErrorInfo.EVENT_CHAIN_ERROR_ABILITY_EXEC_RESULT_IS_NULL);
        }
        if (aKAbilityExecuteResult.hasError() && (aKAbilityExecuteResult instanceof AKAbilityErrorResult)) {
            AKAbilityErrorResult aKAbilityErrorResult = (AKAbilityErrorResult) aKAbilityExecuteResult;
            if (aKAbilityExecuteResult.isInterrupt()) {
                return createInterruptResult(aKAbilityErrorResult.getResult().getErrorId(), aKAbilityErrorResult.getResult().getErrorMsg());
            }
            return createErrorResult(aKAbilityErrorResult.getResult().getErrorId(), aKAbilityErrorResult.getResult().getErrorMsg());
        }
        if (aKAbilityExecuteResult instanceof AKAbilityFinishedResult) {
            return createFinishResult(((AKAbilityFinishedResult) aKAbilityExecuteResult).getResult());
        }
        if (!(aKAbilityExecuteResult instanceof MegaAbilityFinishResult)) {
            return null;
        }
        if (aKAbilityExecuteResult.getResult() != null) {
            MegaAbilityFinishResult megaAbilityFinishResult = (MegaAbilityFinishResult) aKAbilityExecuteResult;
            if (megaAbilityFinishResult.getResult().getData() != null) {
                return createFinishResult(new JSONObject(megaAbilityFinishResult.getResult().getData()));
            }
        }
        return createFinishResult(new JSONObject());
    }

    public static DXEventChainResult createFinishResult(JSONObject jSONObject) {
        DXEventChainResult dXEventChainResult = new DXEventChainResult();
        dXEventChainResult.state = 0;
        dXEventChainResult.resultData = jSONObject;
        return dXEventChainResult;
    }

    public static DXEventChainResult createErrorResult(int i, String str) {
        DXEventChainResult dXEventChainResult = new DXEventChainResult();
        dXEventChainResult.state = 1;
        dXEventChainResult.errorInfo = new DXAtomicEventError(i, str);
        return dXEventChainResult;
    }

    public static DXEventChainResult createErrorResult(DXEventChainErrorInfo dXEventChainErrorInfo) {
        DXEventChainResult dXEventChainResult = new DXEventChainResult();
        dXEventChainResult.state = 1;
        dXEventChainResult.errorInfo = new DXAtomicEventError(dXEventChainErrorInfo.errorCode, dXEventChainErrorInfo.errorMsg);
        return dXEventChainResult;
    }

    public static DXEventChainResult createInterruptResult(int i, String str) {
        DXEventChainResult dXEventChainResult = new DXEventChainResult();
        dXEventChainResult.state = 2;
        dXEventChainResult.errorInfo = new DXAtomicEventError(i, str);
        return dXEventChainResult;
    }

    public static class DXAtomicEventError {
        public int errorCode;
        public String errorMsg;

        public DXAtomicEventError(int i, String str) {
            this.errorCode = i;
            this.errorMsg = str;
        }

        public String toString() {
            return "DXAtomicEventError{errorCode=" + this.errorCode + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }
}
