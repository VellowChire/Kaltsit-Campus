package org.android.agoo.assist.filter.devicechecker;

import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.DeviceChecker;
import org.android.agoo.assist.filter.operator.HuaweiOperator;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes8.dex */
public class HuaweiDeviceChecker extends DeviceChecker {
    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByInvoke() {
        return false;
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public PhoneType getPhoneType() {
        return new PhoneType(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI, "HW_TOKEN", new HuaweiOperator());
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByBrand() {
        return DeviceChecker.mBrand.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || DeviceChecker.mBrand.equalsIgnoreCase("honor");
    }
}
