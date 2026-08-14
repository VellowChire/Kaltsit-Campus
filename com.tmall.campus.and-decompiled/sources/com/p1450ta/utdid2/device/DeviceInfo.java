package com.p1450ta.utdid2.device;

import android.content.Context;
import com.p1450ta.utdid2.android.utils.PhoneInfoUtils;
import com.p1450ta.utdid2.android.utils.StringUtils;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class DeviceInfo {
    static final Object CREATE_DEVICE_METADATA_LOCK = new Object();
    private static Device mDevice;

    public static long getMetadataCheckSum(Device device) {
        if (device == null) {
            return 0L;
        }
        String str = String.format("%s%s%s%s%s", device.getUtdid(), device.getDeviceId(), Long.valueOf(device.getCreateTimestamp()), device.getImsi(), device.getImei());
        if (StringUtils.isEmpty(str)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(str.getBytes());
        return adler32.getValue();
    }

    private static Device initDeviceMetadata(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (CREATE_DEVICE_METADATA_LOCK) {
            try {
                String value = UTUtdid.instance(context).getValue();
                if (StringUtils.isEmpty(value)) {
                    return null;
                }
                if (value.endsWith("\n")) {
                    value = value.substring(0, value.length() - 1);
                }
                Device device = new Device();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String imei = PhoneInfoUtils.getImei(context);
                String imsi = PhoneInfoUtils.getImsi(context);
                device.setDeviceId(imei);
                device.setImei(imei);
                device.setCreateTimestamp(jCurrentTimeMillis);
                device.setImsi(imsi);
                device.setUtdid(value);
                device.setCheckSum(getMetadataCheckSum(device));
                return device;
            } finally {
            }
        }
    }

    public static synchronized Device getDevice(Context context) {
        Device device = mDevice;
        if (device != null) {
            return device;
        }
        if (context == null) {
            return null;
        }
        Device deviceInitDeviceMetadata = initDeviceMetadata(context);
        mDevice = deviceInitDeviceMetadata;
        return deviceInitDeviceMetadata;
    }
}
