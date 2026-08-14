package com.alipay.camera.compatible;

import android.hardware.Camera;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.taobao.android.dinamic.property.DAttrConstant;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseCompatibleSupplements {
    public static final String TAG = "BaseCompatibleSupplements";
    public boolean mOpenZsl;
    protected Camera.Parameters mParameters;

    public BaseCompatibleSupplements(Camera.Parameters parameters) {
        this.mParameters = parameters;
    }

    public BaseCompatibleSupplements adjustZsl() {
        if (this.mParameters == null) {
            return this;
        }
        String str = Build.HARDWARE;
        if (TextUtils.equals(str, "qcom")) {
            return adjustQcomZsl();
        }
        return (str == null || !str.startsWith("mt")) ? this : adjustMtkZsd();
    }

    private BaseCompatibleSupplements adjustQcomZsl() {
        String str = this.mParameters.get("zsl-values");
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        MPaasLogger.m2337d(TAG, "adjustQcomZsl: zsl-values=" + str);
        String bestValues = getBestValues(DAttrConstant.VIEW_EVENT_FLAG, str.split(SymbolExpUtil.SYMBOL_COMMA));
        if (bestValues != null) {
            this.mParameters.set("zsl", bestValues);
            this.mOpenZsl = true;
        }
        return this;
    }

    private BaseCompatibleSupplements adjustMtkZsd() {
        String str = this.mParameters.get("zsd-mode-values");
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        MPaasLogger.m2337d(TAG, "adjustMtkZsd: zsd-values=" + str);
        String bestValues = getBestValues(DAttrConstant.VIEW_EVENT_FLAG, str.split(SymbolExpUtil.SYMBOL_COMMA));
        String str2 = this.mParameters.get("mtk-cam-mode");
        MPaasLogger.m2337d(TAG, "adjustMtkZsd: mtk-cam-mode=" + str2);
        if (bestValues != null && str2 != null) {
            this.mParameters.set("zsd-mode", bestValues);
            this.mParameters.set("mtk-cam-mode", 1);
            this.mOpenZsl = true;
        }
        return this;
    }

    public String getBestValues(String str, String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (TextUtils.equals(str2, str)) {
                    return str;
                }
            }
        }
        return null;
    }

    public boolean getWhetherOpenZsl() {
        return this.mOpenZsl;
    }
}
