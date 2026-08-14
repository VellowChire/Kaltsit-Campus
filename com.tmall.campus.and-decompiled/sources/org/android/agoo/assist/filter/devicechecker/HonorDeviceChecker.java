package org.android.agoo.assist.filter.devicechecker;

import com.hihonor.push.sdk.HonorPushClient;
import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.DeviceChecker;
import org.android.agoo.assist.filter.operator.HonorOperator;

/* JADX INFO: loaded from: classes8.dex */
public class HonorDeviceChecker extends DeviceChecker {
    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByBrand() {
        return false;
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public PhoneType getPhoneType() {
        return new PhoneType("honor", "HONOR_TOKEN", new HonorOperator());
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByInvoke() {
        return HonorPushClient.getInstance().checkSupportHonorPush(this.mContext);
    }
}
