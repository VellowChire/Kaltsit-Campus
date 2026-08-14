package org.android.agoo.assist.filter.devicechecker;

import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.DeviceChecker;
import org.android.agoo.assist.filter.operator.XiaomiOperator;

/* JADX INFO: loaded from: classes8.dex */
public class XiaomiDeviceChecker extends DeviceChecker {
    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByInvoke() {
        return false;
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public PhoneType getPhoneType() {
        return new PhoneType("xiaomi", "MI_TOKEN", new XiaomiOperator());
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByBrand() {
        return "xiaomi".equals(DeviceChecker.mBrand) || "redmi".equals(DeviceChecker.mBrand) || "blackshark".equals(DeviceChecker.mBrand);
    }
}
