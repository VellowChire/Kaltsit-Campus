package org.android.agoo.assist.filter;

import android.content.Context;
import android.util.Pair;
import org.android.agoo.assist.common.PhoneType;
import org.android.agoo.assist.util.DeviceUtil;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DeviceChecker {
    public static String mBrand = DeviceUtil.brand;
    public Context mContext;
    public DeviceChecker mPrev;

    public abstract boolean checkByBrand();

    public abstract boolean checkByInvoke();

    public boolean checkByRom() {
        return false;
    }

    public abstract PhoneType getPhoneType();

    public Pair<Boolean, PhoneType> check(Context context) {
        this.mContext = context;
        DeviceChecker deviceChecker = this.mPrev;
        if (deviceChecker != null) {
            Pair<Boolean, PhoneType> pairCheck = deviceChecker.check(context);
            if (((Boolean) pairCheck.first).booleanValue()) {
                return pairCheck;
            }
        }
        if (checkByInvoke() || checkByBrand() || checkByRom()) {
            return Pair.create(Boolean.TRUE, getPhoneType());
        }
        return Pair.create(Boolean.FALSE, null);
    }

    public DeviceChecker setAndGetPrev(DeviceChecker deviceChecker) {
        this.mPrev = deviceChecker;
        return deviceChecker;
    }
}
