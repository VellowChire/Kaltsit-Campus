package org.android.agoo.assist.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.utl.ALog;
import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.filter.DeviceChecker;
import org.android.agoo.assist.filter.Operator;
import org.android.agoo.assist.filter.devicechecker.FlymeDeviceChecker;
import org.android.agoo.assist.filter.devicechecker.HonorDeviceChecker;
import org.android.agoo.assist.filter.devicechecker.HuaweiDeviceChecker;
import org.android.agoo.assist.filter.devicechecker.OppoDeviceChecker;
import org.android.agoo.assist.filter.devicechecker.VivoDeviceChecker;
import org.android.agoo.assist.filter.devicechecker.XiaomiDeviceChecker;

/* JADX INFO: loaded from: classes8.dex */
public class DeviceUtil {
    public static final String brand;
    public static DeviceChecker deviceChecker;
    public static PhoneType phoneType;

    static {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            str = Build.MANUFACTURER;
        }
        brand = str == null ? "" : str.toLowerCase();
    }

    public static PhoneType checkDevice(Context context) {
        PhoneType phoneType2 = phoneType;
        if (phoneType2 != null) {
            return phoneType2;
        }
        if (deviceChecker == null) {
            FlymeDeviceChecker flymeDeviceChecker = new FlymeDeviceChecker();
            deviceChecker = flymeDeviceChecker;
            flymeDeviceChecker.setAndGetPrev(new VivoDeviceChecker()).setAndGetPrev(new OppoDeviceChecker()).setAndGetPrev(new XiaomiDeviceChecker()).setAndGetPrev(new HuaweiDeviceChecker()).setAndGetPrev(new HonorDeviceChecker());
        }
        Pair<Boolean, PhoneType> pairCheck = deviceChecker.check(context);
        PhoneType phoneType3 = ((Boolean) pairCheck.first).booleanValue() ? (PhoneType) pairCheck.second : new PhoneType(null, null, Operator.empty);
        phoneType = phoneType3;
        phoneType3.init(context);
        ALog.m78454d("DeviceUtil", "checkDevice:", HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, phoneType.getMsgSource());
        return phoneType;
    }
}
