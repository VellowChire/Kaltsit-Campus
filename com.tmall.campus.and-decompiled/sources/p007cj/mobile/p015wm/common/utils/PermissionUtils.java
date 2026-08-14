package p007cj.mobile.p015wm.common.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.provider.Settings;
import java.util.Arrays;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class PermissionUtils {
    public static final String TAG = dexc.dexa("QfsnjttjpoVujmt");
    public static int hasQueryAllPackagesPermissionStatus = -1;
    public static int hasGetInstalledAppsPermissionStatus = -1;
    public static int vivoSupportedRuntimeGIAPStatus = -1;
    public static int oppoSupportedRuntimeGIAPStatus = -1;
    public static int xiaomiSupportedRuntimeGIAPStatus = -1;
    public static int huaweiSupportedRuntimeGIAPStatus = -1;

    public static boolean checkConfigPermission(Context context, String str) {
        try {
            boolean zContains = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions).contains(str);
            if (!zContains) {
                DebugLog.common_w(str + dexc.dexa("!qfsnjttjpo!efojfe"));
            }
            return zContains;
        } catch (Throwable th) {
            DebugLog.common_w(dexc.dexa("difdlDpogjhQfsnjttjpo!gbjm!") + th);
            return false;
        }
    }

    @Deprecated
    public static boolean checkPermission(Context context, String str) {
        return checkConfigPermission(context, str) && checkRuntimePermission(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean hasConfigQueryAllPackagesPermission(Context context) {
        boolean zCheckConfigPermission;
        int i;
        boolean z = false;
        try {
            i = hasQueryAllPackagesPermissionStatus;
        } catch (Throwable th) {
            th = th;
            zCheckConfigPermission = false;
        }
        if (i != -1) {
            if (i == 1) {
                z = true;
            }
            if (!z) {
            }
            return z;
        }
        zCheckConfigPermission = checkConfigPermission(context, dexc.dexa("boespje/qfsnjttjpo/RVFSZ`BMM`QBDLBHFT"));
        try {
            if (zCheckConfigPermission) {
                hasQueryAllPackagesPermissionStatus = 1;
            } else {
                hasQueryAllPackagesPermissionStatus = 0;
            }
        } catch (Throwable th2) {
            th = th2;
            hasQueryAllPackagesPermissionStatus = 0;
            DebugLog.common_w(dexc.dexa("RVFSZ`BMM`QBDLBHFT!gbjm") + th);
        }
        z = zCheckConfigPermission;
        if (!z) {
            DebugLog.common_w(dexc.dexa("RVFSZ`BMM`QBDLBHFT!qfsnjttjpo!efojfe"));
        }
        return z;
        hasQueryAllPackagesPermissionStatus = 0;
        DebugLog.common_w(dexc.dexa("RVFSZ`BMM`QBDLBHFT!gbjm") + th);
        z = zCheckConfigPermission;
        if (!z) {
        }
        return z;
    }

    public static boolean hasGetInstalledAppsPermissionFromHonor(Context context) {
        return !isSupportRuntimeGIAPByHonor(context) || checkRuntimePermission(context, dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"));
    }

    public static boolean hasGetInstalledAppsPermissionFromHuawei(Context context) {
        Object[] objArrIsSupportRuntimeGIAPByHuawei = isSupportRuntimeGIAPByHuawei(context);
        return objArrIsSupportRuntimeGIAPByHuawei == null || objArrIsSupportRuntimeGIAPByHuawei.length != 2 || !((Boolean) objArrIsSupportRuntimeGIAPByHuawei[0]).booleanValue() || checkRuntimePermission(context, (String) objArrIsSupportRuntimeGIAPByHuawei[1]);
    }

    public static boolean hasGetInstalledAppsPermissionFromOppo(Context context) {
        return !isSupportRuntimeGIAPByOppo(context) || checkRuntimePermission(context, dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"));
    }

    public static boolean hasGetInstalledAppsPermissionFromVivo(Context context) {
        return !isSupportRuntimeGIAPByVivo(context) || checkRuntimePermission(context, dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"));
    }

    public static boolean hasGetInstalledAppsPermissionFromXiaomi(Context context) {
        return !isSupportRuntimeGIAPByXiaomi(context) || checkRuntimePermission(context, dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean hasRuntimeGetInstalledAppsPermission(Context context, String str) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -1706170181:
                    b = !str.equals(dexc.dexa("YJBPNJ")) ? (byte) -1 : (byte) 2;
                    break;
                case 2432928:
                    if (str.equals(dexc.dexa("PQQP"))) {
                        b = 1;
                        break;
                    }
                    break;
                case 2634924:
                    if (str.equals(dexc.dexa("WJWP"))) {
                        b = 0;
                        break;
                    }
                    break;
                case 68924490:
                    if (str.equals(dexc.dexa("IPOPS"))) {
                        b = 4;
                        break;
                    }
                    break;
                case 2141820391:
                    if (str.equals(dexc.dexa("IVBXFJ"))) {
                        b = 3;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (b == 0) {
                return hasGetInstalledAppsPermissionFromVivo(context);
            }
            if (b == 1) {
                return hasGetInstalledAppsPermissionFromOppo(context);
            }
            if (b == 2) {
                return hasGetInstalledAppsPermissionFromXiaomi(context);
            }
            if (b == 3) {
                return hasGetInstalledAppsPermissionFromHuawei(context);
            }
            if (b != 4) {
                return false;
            }
            return hasGetInstalledAppsPermissionFromHonor(context);
        } catch (Throwable th) {
            DebugLog.common_w(dexc.dexa("ibtSvoujnfHfuJotubmmfeBqqtQfsnjttjpo!gbjm!") + th);
            return false;
        }
    }

    public static boolean isSupportRuntimeGIAPByHonor(Context context) {
        boolean z;
        int i;
        boolean z2 = false;
        try {
            i = oppoSupportedRuntimeGIAPStatus;
            z = true;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (i == -1) {
            if (context.getPackageManager().getPermissionInfo(dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"), 0) != null) {
                try {
                    oppoSupportedRuntimeGIAPStatus = 1;
                } catch (Throwable th2) {
                    th = th2;
                    oppoSupportedRuntimeGIAPStatus = 0;
                    DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)ipops*!") + th);
                }
                z2 = z;
            } else {
                oppoSupportedRuntimeGIAPStatus = 0;
            }
            oppoSupportedRuntimeGIAPStatus = 0;
            DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)ipops*!") + th);
            z2 = z;
        } else if (i == 1) {
            z2 = z;
        }
        if (!z2) {
            DebugLog.common_w(dexc.dexa("votvqqpsufe!hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo)ipops*"));
        }
        return z2;
    }

    public static Object[] isSupportRuntimeGIAPByHuawei(Context context) {
        boolean z;
        int i;
        String str = "";
        boolean z2 = false;
        try {
            i = huaweiSupportedRuntimeGIAPStatus;
            z = true;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (i == -1) {
            String[] strArr = {dexc.dexa("dpn/ivbxfj/qfsnjttjpo/JOTUBMMFE`BQQT"), dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT")};
            PackageManager packageManager = context.getPackageManager();
            PermissionInfo permissionInfo = null;
            int i2 = 0;
            while (true) {
                if (i2 >= 2) {
                    break;
                }
                String str2 = strArr[i2];
                try {
                    permissionInfo = packageManager.getPermissionInfo(str2, 0);
                } catch (Throwable unused) {
                }
                if (permissionInfo != null) {
                    str = str2;
                    break;
                }
                i2++;
            }
            if (permissionInfo != null) {
                try {
                    huaweiSupportedRuntimeGIAPStatus = 1;
                } catch (Throwable th2) {
                    th = th2;
                    huaweiSupportedRuntimeGIAPStatus = 0;
                    DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)ivbxfj*!") + th);
                }
                z2 = z;
            } else {
                huaweiSupportedRuntimeGIAPStatus = 0;
            }
            huaweiSupportedRuntimeGIAPStatus = 0;
            DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)ivbxfj*!") + th);
            z2 = z;
        } else if (i == 1) {
            z2 = z;
        }
        if (!z2) {
            DebugLog.common_w(dexc.dexa("votvqqpsufe!hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo)ivbxfj*"));
        }
        return new Object[]{Boolean.valueOf(z2), str};
    }

    public static boolean isSupportRuntimeGIAPByOppo(Context context) {
        boolean z;
        int i;
        boolean z2 = false;
        try {
            i = oppoSupportedRuntimeGIAPStatus;
            z = true;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (i == -1) {
            if (context.getPackageManager().getPermissionInfo(dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"), 0) != null) {
                try {
                    oppoSupportedRuntimeGIAPStatus = 1;
                } catch (Throwable th2) {
                    th = th2;
                    oppoSupportedRuntimeGIAPStatus = 0;
                    DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)pqqp*!") + th);
                }
                z2 = z;
            } else {
                oppoSupportedRuntimeGIAPStatus = 0;
            }
            oppoSupportedRuntimeGIAPStatus = 0;
            DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)pqqp*!") + th);
            z2 = z;
        } else if (i == 1) {
            z2 = z;
        }
        if (!z2) {
            DebugLog.common_w(dexc.dexa("votvqqpsufe!hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo)pqqp*"));
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isSupportRuntimeGIAPByVivo(Context context) {
        Object th;
        boolean z;
        int i;
        boolean z2 = false;
        try {
            i = vivoSupportedRuntimeGIAPStatus;
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        if (i != -1) {
            if (i == 1) {
                z2 = true;
            }
            if (!z2) {
            }
            return z2;
        }
        z = Settings.Secure.getInt(context.getContentResolver(), dexc.dexa("pfn`jotubmmfe`bqqt`svoujnf`qfsnjttjpo`fobcmf"), 0) > 0;
        try {
            if (z) {
                vivoSupportedRuntimeGIAPStatus = 1;
            } else {
                vivoSupportedRuntimeGIAPStatus = 0;
            }
        } catch (Throwable th3) {
            th = th3;
            vivoSupportedRuntimeGIAPStatus = 0;
            DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)wjwp*!") + th);
        }
        z2 = z;
        if (!z2) {
            DebugLog.common_w(dexc.dexa("votvqqpsufe!hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo)wjwp*"));
        }
        return z2;
        vivoSupportedRuntimeGIAPStatus = 0;
        DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)wjwp*!") + th);
        z2 = z;
        if (!z2) {
        }
        return z2;
    }

    public static boolean isSupportRuntimeGIAPByXiaomi(Context context) {
        boolean z;
        int i;
        boolean z2 = false;
        try {
            i = xiaomiSupportedRuntimeGIAPStatus;
            z = true;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        if (i == -1) {
            PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo(dexc.dexa("dpn/boespje/qfsnjttjpo/HFU`JOTUBMMFE`BQQT"), 0);
            if (permissionInfo == null || !permissionInfo.packageName.equals(dexc.dexa("dpn/mcf/tfdvsjuz/njvj"))) {
                xiaomiSupportedRuntimeGIAPStatus = 0;
            } else {
                try {
                    xiaomiSupportedRuntimeGIAPStatus = 1;
                } catch (Throwable th2) {
                    th = th2;
                    xiaomiSupportedRuntimeGIAPStatus = 0;
                    DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)yjbpnj*!") + th);
                }
                z2 = z;
            }
            xiaomiSupportedRuntimeGIAPStatus = 0;
            DebugLog.common_w(dexc.dexa("hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo!tubuvt!gbjm)yjbpnj*!") + th);
            z2 = z;
        } else if (i == 1) {
            z2 = z;
        }
        if (!z2) {
            DebugLog.common_w(dexc.dexa("votvqqpsufe!hfu!jotubmmfe!bqqt!svoujnf!qfsnjttjpo)yjbpnj*"));
        }
        return z2;
    }

    public static void reportErrorInfo(Context context, String str, Throwable th) {
        ReportUtils.exReport(context, ErrorInfo.Code.WM_900025, dexc.dexa("滕蕩苷灂礁砦楲鵦"), str + (th != null ? th.toString() : ""));
    }

    public static boolean checkRuntimePermission(Context context, String str) {
        boolean z = context.checkSelfPermission(str) == 0;
        if (!z) {
            DebugLog.common_w(str + dexc.dexa("!svoujnf!qfsnjttjpo!efojfe"));
        }
        return z;
    }
}
