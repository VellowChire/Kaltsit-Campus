package com.taobao.android.abilitykit;

import android.os.SystemClock;
import com.alibaba.ability.MegaUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoAbilitySpan;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.abilitykit.utils.JsonUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AKBaseAbility<T extends AKAbilityRuntimeContext> {
    public static final String CALLBACK_FAILURE = "failure";
    public static final String CALLBACK_SUCCESS = "success";
    private FalcoAbilitySpan abilitySpan;

    public boolean isMainThread() {
        return true;
    }

    public abstract AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, T t, AKIAbilityCallback aKIAbilityCallback);

    public boolean shouldFinishAbilitySpan() {
        return true;
    }

    public AKAbilityExecuteResult executeWithData(JSONObject jSONObject, T t, AKIAbilityCallback aKIAbilityCallback) {
        if (jSONObject == null) {
            AKAbilityErrorResult aKAbilityErrorResult = new AKAbilityErrorResult(new AKAbilityError(10002, "NULL"), true);
            AppMonitorUtils.alarmFail(t, (AKBaseAbilityData) null, aKAbilityErrorResult);
            return aKAbilityErrorResult;
        }
        return executeWithData(new AKBaseAbilityData(jSONObject), t, aKIAbilityCallback);
    }

    public AKAbilityExecuteResult executeWithData(final AKBaseAbilityData aKBaseAbilityData, final T t, final AKIAbilityCallback aKIAbilityCallback) {
        AKAbilityExecuteResult aKAbilityExecutingResult;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final AKIAbilityCallback aKIAbilityCallback2 = new AKIAbilityCallback() { // from class: com.taobao.android.abilitykit.AKBaseAbility.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
                AKIAbilityCallback aKIAbilityCallback3 = aKIAbilityCallback;
                if (aKIAbilityCallback3 != null) {
                    aKIAbilityCallback3.callback(str, aKAbilityExecuteResult);
                }
                if (aKAbilityExecuteResult instanceof AKAbilityErrorResult) {
                    AppMonitorUtils.alarmFail(t, aKBaseAbilityData, (AKAbilityErrorResult) aKAbilityExecuteResult);
                }
            }
        };
        if (JsonUtil.getBoolean(aKBaseAbilityData != null ? aKBaseAbilityData.getInputJson() : null, AKConst.KEY_IS_MAIN, true) && isMainThread()) {
            aKAbilityExecutingResult = onExecuteWithData(aKBaseAbilityData, t, aKIAbilityCallback2);
            if (aKAbilityExecutingResult instanceof AKAbilityErrorResult) {
                AppMonitorUtils.alarmFail(t, aKBaseAbilityData, (AKAbilityErrorResult) aKAbilityExecutingResult);
            }
        } else {
            MegaUtils.runOnNonMain(new Runnable() { // from class: com.taobao.android.abilitykit.AKBaseAbility.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    final AKAbilityExecuteResult aKAbilityExecuteResultOnExecuteWithData = AKBaseAbility.this.onExecuteWithData(aKBaseAbilityData, t, aKIAbilityCallback2);
                    if (aKAbilityExecuteResultOnExecuteWithData == null || (aKAbilityExecuteResultOnExecuteWithData instanceof AKAbilityExecutingResult)) {
                        return;
                    }
                    MegaUtils.runOnMain(new Runnable() { // from class: com.taobao.android.abilitykit.AKBaseAbility.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aKIAbilityCallback2.callback("_onResult", aKAbilityExecuteResultOnExecuteWithData);
                        }
                    }, 0L);
                }
            });
            aKAbilityExecutingResult = new AKAbilityExecutingResult();
        }
        AppMonitorUtils.abilityCounter(t, aKBaseAbilityData, SystemClock.elapsedRealtime() - jElapsedRealtime);
        return aKAbilityExecutingResult;
    }

    public AKAbilityErrorResult createErrorResult(int i, String str, boolean z) {
        return new AKAbilityErrorResult(new AKAbilityError(i, str), z);
    }

    public FalcoAbilitySpan getAbilitySpan() {
        return this.abilitySpan;
    }

    public void setAbilitySpan(FalcoAbilitySpan falcoAbilitySpan) {
        this.abilitySpan = falcoAbilitySpan;
    }
}
