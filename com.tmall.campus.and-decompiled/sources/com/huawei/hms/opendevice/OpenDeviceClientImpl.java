package com.huawei.hms.opendevice;

import android.app.Activity;
import android.content.Context;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.support.api.entity.opendevice.HuaweiOpendeviceNaming;
import com.huawei.hms.support.api.opendevice.OdidResult;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: loaded from: classes5.dex */
public class OpenDeviceClientImpl extends HuaweiApi<OpenDeviceOptions> implements OpenDeviceClient {

    /* JADX INFO: renamed from: a */
    public static final OpenDeviceHmsClientBuilder f53448a = new OpenDeviceHmsClientBuilder();

    /* JADX INFO: renamed from: b */
    public static final Api<OpenDeviceOptions> f53449b = new Api<>(HuaweiApiAvailability.HMS_API_NAME_OD);

    /* JADX INFO: renamed from: c */
    public static OpenDeviceOptions f53450c = new OpenDeviceOptions();

    public OpenDeviceClientImpl(Activity activity) {
        super(activity, f53449b, f53450c, (AbstractClientBuilder) f53448a);
        super.setKitSdkVersion(50101300);
    }

    @Override // com.huawei.hms.opendevice.OpenDeviceClient
    public Task<OdidResult> getOdid() {
        return doWrite(new OpenDeviceTaskApiCall(HuaweiOpendeviceNaming.getOdid, JsonUtil.createJsonString(null), HiAnalyticsClient.reportEntry(getContext(), HuaweiOpendeviceNaming.getOdid, 50101300)));
    }

    public OpenDeviceClientImpl(Context context) {
        super(context, f53449b, f53450c, f53448a);
        super.setKitSdkVersion(50101300);
    }
}
