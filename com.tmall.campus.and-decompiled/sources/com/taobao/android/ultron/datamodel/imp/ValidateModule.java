package com.taobao.android.ultron.datamodel.imp;

import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.taobao.android.ultron.common.ValidateResult;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ValidateModule {
    private DMContext mDMContext;

    public ValidateModule(DMContext dMContext) {
        this.mDMContext = dMContext;
    }

    public ValidateResult execute() {
        ValidateResult validateResultValidate;
        Map<String, DMComponent> renderComponentMap = this.mDMContext.getRenderComponentMap();
        if (renderComponentMap != null && renderComponentMap.size() > 0) {
            for (DMComponent dMComponent : renderComponentMap.values()) {
                if (dMComponent.getStatus() != 0 && (validateResultValidate = dMComponent.validate()) != null && !validateResultValidate.getValidateState()) {
                    UmbrellaTracker.commitFailureStability("formValidationFailed", "ValidateModule", "1.0", this.mDMContext.getBizName(), null, null, "errorcode", validateResultValidate.getValidateFailedMsg());
                    return validateResultValidate;
                }
            }
        }
        return new ValidateResult();
    }
}
