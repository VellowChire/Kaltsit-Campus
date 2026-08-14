package anet.channel.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.monitor.BandWidthSampler;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.ProcessStatistic;
import anet.channel.status.NetworkStatusHelper;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.anythink.core.common.p115b.C4541e;
import com.p1450ta.utdid2.device.UTDevice;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static Context context;
    public static String harmonyVersion;
    public static Boolean isHarmony;

    public static String getDeviceId(Context context2) {
        return UTDevice.getUtdid(context2);
    }

    public static String getMainProcessName(Context context2) {
        if (context2 == null) {
            return "";
        }
        try {
            return context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).applicationInfo.processName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getProcessNameNormal(Context context2) {
        ProcessStatistic processStatistic = new ProcessStatistic();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (AwcnConfig.isProcessNameUpdateEnable()) {
                processStatistic.isProcessNameUpdateEnable = true;
                String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
                if (processName != null && !processName.isEmpty() && !"".equals(processName)) {
                    processStatistic.costTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    processStatistic.ret = 1;
                    processStatistic.newRet = 1;
                    AppMonitor.getInstance().commitStat(processStatistic);
                    ALog.m356e("awcn.Utils", "ProcessStatistic =" + processStatistic.toString(), null, new Object[0]);
                    return processName;
                }
                Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                String str = (String) declaredMethod.invoke(null, new Object[0]);
                if (str != null && !str.isEmpty() && !"".equals(str)) {
                    processStatistic.costTime = System.currentTimeMillis() - jCurrentTimeMillis;
                    processStatistic.ret = 1;
                    processStatistic.newRet = 1;
                    AppMonitor.getInstance().commitStat(processStatistic);
                    ALog.m356e("awcn.Utils", "ProcessStatistic =" + processStatistic.toString(), null, new Object[0]);
                    return str;
                }
                processStatistic.newRet = 0;
            } else {
                processStatistic.isProcessNameUpdateEnable = false;
            }
            return getProcessName(context2, Process.myPid(), processStatistic, jCurrentTimeMillis);
        } catch (Throwable th) {
            ALog.m356e("awcn.Utils", "getProcessNameNormal ", null, C4541e.f11120a, th);
            return getProcessName(context2, Process.myPid(), processStatistic, jCurrentTimeMillis);
        }
    }

    public static String getProcessName(Context context2, int i, ProcessStatistic processStatistic, long j) throws Throwable {
        String processNameNew;
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context2.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(-108, ErrorConstant.formatMsg(-108, "BuildVersion=" + String.valueOf(Build.VERSION.SDK_INT)), "rt"));
            } else {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == i) {
                        processNameNew = runningAppProcessInfo.processName;
                        break;
                    }
                }
            }
        } catch (Exception e) {
            AppMonitor.getInstance().commitStat(new ExceptionStatistic(-108, e.toString(), "rt"));
        }
        processNameNew = "";
        if (TextUtils.isEmpty(processNameNew)) {
            processNameNew = getProcessNameNew(i);
        }
        if (processStatistic != null) {
            processStatistic.costTime = System.currentTimeMillis() - j;
            if (processNameNew != null && !processNameNew.isEmpty() && !"".equals(processNameNew)) {
                processStatistic.ret = 1;
            }
            AppMonitor.getInstance().commitStat(processStatistic);
            ALog.m356e("awcn.Utils", "ProcessStatistic =" + processStatistic.toString(), null, new Object[0]);
        }
        return processNameNew;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0089, code lost:
    
        r10 = r3[8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008d, code lost:
    
        r7.close();
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0094, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
    
        anet.channel.util.ALog.m355e("awcn.Utils", "getProcessNameNew ", null, r0, new java.lang.Object[0]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getProcessNameNew(int i) throws Throwable {
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream;
        String str;
        String str2 = "ps  |  grep  " + i;
        try {
            Process processExec = Runtime.getRuntime().exec("sh");
            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            try {
                dataOutputStream = new DataOutputStream(processExec.getOutputStream());
                try {
                    try {
                        dataOutputStream.writeBytes(str2 + "  &\n");
                        dataOutputStream.flush();
                        dataOutputStream.writeBytes("exit\n");
                        processExec.waitFor();
                    } catch (Exception e) {
                        e = e;
                        ALog.m355e("awcn.Utils", "getProcessNameNew ", null, e, new Object[0]);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                ALog.m355e("awcn.Utils", "getProcessNameNew ", null, e2, new Object[0]);
                                return "";
                            }
                        }
                        if (dataOutputStream == null) {
                            return "";
                        }
                        dataOutputStream.close();
                        return "";
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e3) {
                e = e3;
                dataOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = null;
            dataOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            dataOutputStream = null;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                try {
                    bufferedReader.close();
                    dataOutputStream.close();
                    return "";
                } catch (IOException e5) {
                    ALog.m355e("awcn.Utils", "getProcessNameNew ", null, e5, new Object[0]);
                    return "";
                }
            }
            String[] strArrSplit = line.replaceAll("\\s+", "  ").split("  ");
            if (strArrSplit.length >= 9 && !TextUtils.isEmpty(strArrSplit[1]) && strArrSplit[1].trim().equals(String.valueOf(i))) {
                break;
            }
            th = th;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e6) {
                    ALog.m355e("awcn.Utils", "getProcessNameNew ", null, e6, new Object[0]);
                }
            }
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
            throw th;
        }
        return str;
    }

    public static Context getAppContext() {
        Context context2 = context;
        if (context2 != null) {
            return context2;
        }
        synchronized (Utils.class) {
            Context context3 = context;
            if (context3 != null) {
                return context3;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                context = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e) {
                ALog.m358w("awcn.Utils", "getAppContext", null, e, new Object[0]);
            }
            return context;
        }
    }

    public static Object invokeStaticMethodThrowException(String str, String str2, Class<?>[] clsArr, Object... objArr) throws Exception {
        Method declaredMethod;
        if (str == null || str2 == null) {
            return null;
        }
        Class<?> cls = Class.forName(str);
        if (clsArr != null) {
            declaredMethod = cls.getDeclaredMethod(str2, clsArr);
        } else {
            declaredMethod = cls.getDeclaredMethod(str2, new Class[0]);
        }
        if (declaredMethod == null) {
            return null;
        }
        declaredMethod.setAccessible(true);
        if (objArr != null) {
            return declaredMethod.invoke(cls, objArr);
        }
        return declaredMethod.invoke(cls, new Object[0]);
    }

    public static float getNetworkTimeFactor() {
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        float f = (status == NetworkStatusHelper.NetworkStatus.G4 || status == NetworkStatusHelper.NetworkStatus.G5 || status == NetworkStatusHelper.NetworkStatus.WIFI) ? 0.8f : 1.0f;
        return BandWidthSampler.getInstance().getNetworkSpeed() == NetworkSpeed.Fast.getCode() ? f * 0.75f : f;
    }

    public static String getAbStrategy() {
        return "";
    }

    public static boolean isHarmonyOS() {
        Boolean bool = isHarmony;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = false;
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            zEquals = "harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Throwable unused) {
        }
        Boolean bool2 = new Boolean(zEquals);
        isHarmony = bool2;
        return bool2.booleanValue();
    }

    public static String getHarmonyVersion() {
        String str;
        String str2 = harmonyVersion;
        if (str2 != null) {
            return str2;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, C3657a.f4933b);
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        harmonyVersion = str;
        return str;
    }
}
