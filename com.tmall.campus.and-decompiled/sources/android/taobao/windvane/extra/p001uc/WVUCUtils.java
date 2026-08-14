package android.taobao.windvane.extra.p001uc;

import android.os.Build;
import android.os.Process;
import android.taobao.windvane.util.TaoLog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class WVUCUtils {
    public static String sAbi;
    public static String sAbi2;
    public static String[] sAbiList;
    public static String sArch;
    public static String sCpuAbi;
    public static String[] sSupportedABIs;

    public static boolean isArchContains(String str) {
        String str2;
        String fromSystemProp;
        String str3;
        if (sArch == null) {
            sArch = System.getProperty("os.arch");
        }
        String str4 = sArch;
        if (str4 != null && str4.toLowerCase().contains(str)) {
            return true;
        }
        if (sAbi == null) {
            try {
                sAbi = Build.CPU_ABI;
                sAbi2 = Build.CPU_ABI2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String str5 = sAbi;
        if (str5 != null && str5.toLowerCase().contains(str)) {
            return true;
        }
        if (sSupportedABIs == null) {
            try {
                sSupportedABIs = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        String[] strArr = sSupportedABIs;
        if (strArr != null && strArr.length > 0 && (str3 = strArr[0]) != null && str3.toLowerCase().contains(str)) {
            return true;
        }
        if (sCpuAbi == null) {
            sCpuAbi = getFromSystemProp("ro.product.cpu.abi");
        }
        String str6 = sCpuAbi;
        if (str6 != null && str6.toLowerCase().contains(str)) {
            return true;
        }
        if (sAbiList == null && (fromSystemProp = getFromSystemProp("ro.product.cpu.abilist")) != null && fromSystemProp.length() != 0) {
            sAbiList = fromSystemProp.split(SymbolExpUtil.SYMBOL_COMMA);
        }
        String[] strArr2 = sAbiList;
        return strArr2 != null && strArr2.length > 0 && (str2 = strArr2[0]) != null && str2.toLowerCase().contains(str);
    }

    public static boolean is64Bit() {
        boolean zIs64Bit = Process.is64Bit();
        TaoLog.m22i("WVUCUtils", "is 64 bit = [" + zIs64Bit + "]");
        return zIs64Bit;
    }

    public static String getFromSystemProp(String str) {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        try {
            fileInputStream = new FileInputStream(new File("/system/build.prop"));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.contains(str)) {
                                String[] strArrSplit = line.split("=");
                                if (strArrSplit.length == 2 && strArrSplit[0].trim().equals(str)) {
                                    return strArrSplit[1].trim();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                th.printStackTrace();
                                return null;
                            } finally {
                                close(bufferedReader);
                                close(inputStreamReader);
                                close(fileInputStream);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        }
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
