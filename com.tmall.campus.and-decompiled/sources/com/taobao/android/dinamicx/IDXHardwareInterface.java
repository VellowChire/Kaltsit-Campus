package com.taobao.android.dinamicx;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXHardwareInterface {
    public static final int LEVEL_HIGH = 0;
    public static final int LEVEL_LOW = 2;
    public static final int LEVEL_MEDIUM = 1;
    public static final int LEVEL_UNKNOWN = -1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DeviceLevel {
    }

    int getDeviceLevel();
}
