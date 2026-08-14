package com.taobao.accs.utl;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.net.NetworkInfo;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1450ta.utdid2.device.UTDevice;
import com.taobao.accs.IDevice;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.aranger.utils.IPCUtils;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.huawei.HuaWeiRegister;

/* JADX INFO: loaded from: classes6.dex */
public class AdapterUtilityImpl {
    public static String BACK_APP_KEY = "";
    private static final String TAG = "AdapterUtilityImpl";
    public static final String channelService = "com.taobao.accs.ChannelService";
    public static IDevice iDevice = null;
    private static Boolean isChannelProcess = null;
    private static Boolean isMainProcess = null;
    private static Boolean isTB = null;
    public static String mAgooAppSecret = null;
    public static final String msgService = "com.taobao.accs.data.MsgDistributeService";

    public static boolean isTaobao(Context context) {
        if (isTB == null) {
            try {
                isTB = Boolean.valueOf("com.taobao.taobao".equals(context.getPackageName()));
                ALog.m78456e(TAG, "isTaobao=" + isTB, new Object[0]);
            } catch (Exception e) {
                ALog.m78455e(TAG, "isTaobao err", e, new Object[0]);
                return true;
            }
        }
        return isTB.booleanValue();
    }

    public static boolean isMainProcess(Context context) {
        Boolean bool = isMainProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = context.getPackageName().equals(IPCUtils.getCurrentProcessName());
        isMainProcess = Boolean.valueOf(zEquals);
        return zEquals;
    }

    public static boolean isChannelProcess(Context context) {
        Boolean bool = isChannelProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = UtilityImpl.getChannelProcessName(context).equals(IPCUtils.getCurrentProcessName());
        isChannelProcess = Boolean.valueOf(zEquals);
        return zEquals;
    }

    public static long getUsableSpace() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null) {
                return -1L;
            }
            return dataDirectory.getUsableSpace();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getUsableSpace", th, new Object[0]);
            return -1L;
        }
    }

    public static String getStackMsg(Throwable th) {
        return getStackMsg(th.getStackTrace());
    }

    public static String getStackMsg(StackTraceElement[] stackTraceElementArr) {
        StringBuffer stringBuffer = new StringBuffer();
        if (stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length > 0) {
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        stringBuffer.append(stackTraceElement.toString());
                        stringBuffer.append("\n");
                    }
                }
            } catch (Exception unused) {
            }
        }
        return stringBuffer.toString();
    }

    public static String getDeviceId(Context context) {
        IDevice iDevice2 = iDevice;
        if (iDevice2 == null) {
            return UTDevice.getUtdid(context);
        }
        return iDevice2.getDeviceId(context);
    }

    public static boolean isNetworkConnected(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = GlobalClientInfo.getInstance(context).getConnectivityManager().getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static final boolean checkIsWritable(String str, int i) {
        if (str == null) {
            return false;
        }
        StatFs statFs = new StatFs(str);
        int blockSize = statFs.getBlockSize();
        long availableBlocks = statFs.getAvailableBlocks();
        StringBuilder sb = new StringBuilder();
        sb.append("st.getAvailableBlocks()=");
        sb.append(statFs.getAvailableBlocks());
        sb.append(",st.getAvailableBlocks() * blockSize=");
        long j = blockSize;
        sb.append(((long) statFs.getAvailableBlocks()) * j);
        Log.d("FileCheckUtils", sb.toString());
        return statFs.getAvailableBlocks() > 10 && availableBlocks * j > ((long) i);
    }

    public static String isNotificationEnabled(Context context) {
        try {
            return String.valueOf(((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)).areNotificationsEnabled());
        } catch (Throwable th) {
            ALog.m78455e(TAG, "Android above 7.0 isNotificationEnabled", th, new Object[0]);
            return "unknown";
        }
    }

    public static boolean checkFloatPermission(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            if (appOpsManager == null) {
                return false;
            }
            boolean z = Settings.canDrawOverlays(context) || appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), context.getPackageName()) == 0;
            ALog.m78454d(TAG, "LinkUtils === checkFloatPermission === 大于26版本，返回" + z, new Object[0]);
            return z;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "checkFloatPermission", th, new Object[0]);
            return false;
        }
    }

    public static boolean isForeground(Context context) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String packageName = GlobalClientInfo.getInstance(context).getActivityManager().getRunningTasks(1).get(0).topActivity.getPackageName();
            if (!TextUtils.isEmpty(packageName) && packageName.equals(context.getPackageName())) {
                return true;
            }
            ALog.m78457i(TAG, "isForeground time " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return false;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isForeground error ", null, th);
            return true;
        }
    }

    public static boolean isProcessAlive(Context context, String str) {
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = GlobalClientInfo.getInstance(context).getActivityManager().getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return false;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().processName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            ALog.m78455e(TAG, "isProcessAlive error ", e, new Object[0]);
            return false;
        }
    }

    public static boolean isSupportHMS(Context context) {
        try {
            boolean z = HuaWeiRegister.isChannelRegister;
            Method declaredMethod = HuaWeiRegister.class.getDeclaredMethod("isSupport", Context.class);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(null, context)).booleanValue();
        } catch (Throwable th) {
            ALog.m78455e(TAG, "isSupportHMS err", th, new Object[0]);
            return false;
        }
    }
}
