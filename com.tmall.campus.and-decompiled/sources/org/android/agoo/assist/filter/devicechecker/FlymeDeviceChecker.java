package org.android.agoo.assist.filter.devicechecker;

import android.os.Build;
import android.text.TextUtils;
import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.DeviceChecker;
import org.android.agoo.assist.filter.operator.FlymeOperator;
import org.android.agoo.assist.util.SystemProperties;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes8.dex */
public class FlymeDeviceChecker extends DeviceChecker {
    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByInvoke() {
        return false;
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public PhoneType getPhoneType() {
        return new PhoneType(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU, "MZ_TOKEN", new FlymeOperator());
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByBrand() {
        return AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU.equals(DeviceChecker.mBrand) || "22c4185e".equals(DeviceChecker.mBrand);
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByRom() {
        if (!TextUtils.isEmpty(SystemProperties.get("ro.meizu.product.model"))) {
            return true;
        }
        try {
            Build.class.getMethod("hasSmartBar", new Class[0]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
