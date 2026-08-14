package com.alibaba.android.request;

import com.alibaba.android.ultron.trade.data.request.ApiSetting;
import com.alibaba.android.ultron.trade.data.request.Request;

/* JADX INFO: loaded from: classes2.dex */
public class DataSetting {
    public ApiSetting mApiSettings;

    public static DataSetting newInstance() {
        return new DataSetting();
    }

    public DataSetting() {
        initDefaultApi();
    }

    public final void initDefaultApi() {
        Request apiVersion = Request.newInstance().setApiName("mtop.cashierplatform.ultron.postCashierConsult").setApiVersion("1.0");
        Request apiVersion2 = Request.newInstance().setApiName("mtop.cashierplatform.ultron.asyncCashier").setApiVersion("1.0");
        Request apiVersion3 = Request.newInstance().setApiName("mtop.cashierplatform.ultron.submitPay").setApiVersion("1.0");
        ApiSetting apiSettingNewInstance = ApiSetting.newInstance();
        apiSettingNewInstance.setBuildOrder(apiVersion);
        apiSettingNewInstance.setAdjustOrder(apiVersion2);
        apiSettingNewInstance.setCreateOrder(apiVersion3);
        this.mApiSettings = apiSettingNewInstance;
    }

    public void mergeApiSettings(ApiSetting apiSetting) {
        ApiSetting apiSetting2 = this.mApiSettings;
        if (apiSetting2 == null || apiSetting == null) {
            return;
        }
        mergeApi(apiSetting2.getBuildOrder(), apiSetting.getBuildOrder());
        mergeApi(this.mApiSettings.getAdjustOrder(), apiSetting.getAdjustOrder());
        mergeApi(this.mApiSettings.getCreateOrder(), apiSetting.getCreateOrder());
    }

    public final void mergeApi(Request request, Request request2) {
        if (request != null) {
            request.mergeRequest(request2);
        }
    }

    public ApiSetting getApiSettings() {
        return this.mApiSettings;
    }
}
