package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.internal.ResponseErrorCode;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.q */
/* JADX INFO: compiled from: PushBiUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class C12693q {
    /* JADX INFO: renamed from: a */
    public static String m57143a(Context context, String str) {
        return HiAnalyticsClient.reportEntry(context, str, 50101300);
    }

    /* JADX INFO: renamed from: a */
    public static void m57144a(Context context, String str, ResponseErrorCode responseErrorCode) {
        HiAnalyticsClient.reportExit(context, str, responseErrorCode.getTransactionId(), responseErrorCode.getStatusCode(), responseErrorCode.getErrorCode(), 50101300);
    }

    /* JADX INFO: renamed from: a */
    public static void m57146a(Context context, String str, String str2, ErrorEnum errorEnum) {
        HiAnalyticsClient.reportExit(context, str, str2, Status.SUCCESS.getStatusCode(), errorEnum.getExternalCode(), 50101300);
    }

    /* JADX INFO: renamed from: a */
    public static void m57145a(Context context, String str, String str2, int i) {
        HiAnalyticsClient.reportExit(context, str, str2, Status.SUCCESS.getStatusCode(), i, 50101300);
    }
}
