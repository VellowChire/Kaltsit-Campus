package org.android.agoo.assist.filter.devicechecker;

import android.content.Context;
import com.heytap.msp.push.HeytapPushManager;
import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.DeviceChecker;
import org.android.agoo.assist.filter.operator.OppoOperator;

/* JADX INFO: loaded from: classes8.dex */
public class OppoDeviceChecker extends DeviceChecker {
    @Override // org.android.agoo.assist.filter.DeviceChecker
    public PhoneType getPhoneType() {
        return new PhoneType("oppo", "OPPO_TOKEN", new OppoOperator());
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByInvoke() {
        try {
            Context context = this.mContext;
            HeytapPushManager.init(context, (context.getApplicationInfo().flags & 2) != 0);
            return HeytapPushManager.isSupportPush();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // org.android.agoo.assist.filter.DeviceChecker
    public boolean checkByBrand() {
        return "oppo".equals(DeviceChecker.mBrand) || "realme".equals(DeviceChecker.mBrand) || "oneplus".equals(DeviceChecker.mBrand);
    }
}
