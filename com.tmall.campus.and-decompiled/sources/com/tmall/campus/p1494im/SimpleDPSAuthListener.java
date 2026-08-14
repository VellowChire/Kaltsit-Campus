package com.tmall.campus.p1494im;

import com.alibaba.dingpaas.base.DPSAuthListener;
import com.alibaba.dingpaas.base.DPSConnectionStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SimpleDPSAuthListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J(\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/im/SimpleDPSAuthListener;", "Lcom/alibaba/dingpaas/base/DPSAuthListener;", "()V", "onConnectionStatusChanged", "", "dpsConnectionStatus", "Lcom/alibaba/dingpaas/base/DPSConnectionStatus;", "onDeviceStatus", "type", "", "deviceType", "status", "time", "", "onGetAuthCodeFailed", "i", "s", "", "onKickout", "onLocalLogin", "onMainServerCookieRefresh", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class SimpleDPSAuthListener implements DPSAuthListener {
    @Override // com.alibaba.dingpaas.base.DPSAuthListener
    public void onConnectionStatusChanged(@NotNull DPSConnectionStatus dpsConnectionStatus) {
        Intrinsics.checkNotNullParameter(dpsConnectionStatus, "dpsConnectionStatus");
        IMLogger.INSTANCE.m78656d("onConnectionStatusChanged: " + dpsConnectionStatus);
    }

    @Override // com.alibaba.dingpaas.base.DPSAuthListener
    public void onGetAuthCodeFailed(int i, @NotNull String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        IMLogger.INSTANCE.m78656d("onGetAuthCodeFailed: " + i + ", " + s);
    }

    @Override // com.alibaba.dingpaas.base.DPSAuthListener
    public void onLocalLogin() {
        IMLogger.INSTANCE.m78656d("onLocalLogin");
    }

    @Override // com.alibaba.dingpaas.base.DPSAuthListener
    public void onKickout(@NotNull String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        IMLogger.INSTANCE.m78656d("onKickOut: " + s);
    }

    @Override // com.alibaba.dingpaas.base.DPSAuthListener
    public void onDeviceStatus(int type, int deviceType, int status, long time) {
        IMLogger.INSTANCE.m78656d("onDeviceStatus: " + type + ", " + deviceType + ", " + status + ", " + time);
    }

    @Override // com.alibaba.dingpaas.base.DPSAuthListener
    public void onMainServerCookieRefresh(@NotNull String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        IMLogger.INSTANCE.m78656d("onMainServerCookieRefresh: " + s);
    }
}
