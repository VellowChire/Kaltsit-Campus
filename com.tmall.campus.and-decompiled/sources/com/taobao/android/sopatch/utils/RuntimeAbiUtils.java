package com.taobao.android.sopatch.utils;

import android.os.Build;
import com.taobao.android.sopatch.common.Global;
import com.taobao.update.utils.CpuArchUtils;

/* JADX INFO: loaded from: classes6.dex */
public class RuntimeAbiUtils {
    private static String RUNTIME_ABI;

    static {
        RUNTIME_ABI = Build.CPU_ABI;
        if (CpuArchUtils.getCurrentRuntimeCpuArchValue(Global.instance().context()) == 8) {
            String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
            if (strArr.length > 0) {
                RUNTIME_ABI = strArr[0];
                return;
            }
        }
        String[] strArr2 = Build.SUPPORTED_32_BIT_ABIS;
        if (strArr2.length > 0) {
            RUNTIME_ABI = strArr2[0];
        }
    }

    public static String getRuntimeAbi() {
        return RUNTIME_ABI;
    }
}
