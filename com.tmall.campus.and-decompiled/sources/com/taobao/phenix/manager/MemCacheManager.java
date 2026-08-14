package com.taobao.phenix.manager;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.anythink.china.p097a.C4422c;
import com.taobao.phenix.common.UnitedLog;

/* JADX INFO: loaded from: classes6.dex */
public class MemCacheManager {
    public static int getMaxAvailableSize(Context context) {
        return getMaxAvailableSize(context, 52428800, 5);
    }

    public static int getMaxAvailableSize(Context context, int i, int i2) {
        int i3;
        long jMin = Math.min(Runtime.getRuntime().maxMemory(), ((ActivityManager) context.getSystemService("activity")) != null ? r4.getMemoryClass() * 1048576 : 0L);
        if (jMin < C4422c.f10210z) {
            i3 = 6291456;
        } else {
            i3 = jMin < C4422c.f10182A ? 10485760 : (int) (jMin / ((long) i2));
        }
        if (Process.is64Bit()) {
            int iMin = Math.min(i, i3);
            UnitedLog.m78573e("MemCacheBuilder", "maxValue: " + iMin, new Object[0]);
            return iMin;
        }
        return Math.min(36700160, i3);
    }
}
