package com.ali.user.mobile.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ubixnow.ooooo.oOO000o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public class FileUtil {
    public static String getExtensionName(String str) {
        int iLastIndexOf;
        return (str == null || str.length() <= 0 || (iLastIndexOf = str.lastIndexOf(46)) <= -1 || iLastIndexOf >= str.length() + (-1)) ? str : str.substring(iLastIndexOf + 1);
    }

    public static void deleteFile(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void writeFileData(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        Exception e;
        try {
            fileOutputStream = new FileOutputStream(new File(str));
            try {
                try {
                    fileOutputStream.write(str2.getBytes(Charset.forName("UTF-8")));
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (fileOutputStream == null) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            fileOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
            if (fileOutputStream != null) {
            }
            throw th;
        }
        try {
            fileOutputStream.close();
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readFileData(Context context, String str) throws Throwable {
        Exception e;
        FileInputStream fileInputStream;
        String str2 = "";
        ?? r0 = 0;
        try {
            try {
                fileInputStream = new FileInputStream(new File((String) str));
                try {
                    int iAvailable = fileInputStream.available();
                    str = fileInputStream;
                    if (iAvailable > 0) {
                        byte[] bArr = new byte[iAvailable];
                        fileInputStream.read(bArr);
                        str2 = new String(bArr, "UTF-8");
                        str = fileInputStream;
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    str = fileInputStream;
                    if (fileInputStream != null) {
                    }
                    return str2;
                }
            } catch (Throwable th) {
                th = th;
                r0 = str;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
            }
            throw th;
        }
        try {
            str.close();
        } catch (Exception unused2) {
        }
        return str2;
    }

    public static void writeSdcardFile(String str, String str2) throws Throwable {
        Context applicationContext = DataProviderFactory.getApplicationContext();
        String str3 = DataProviderFactory.getApplicationContext().getFilesDir().getPath() + "/device/";
        File file = new File(str3);
        if (!file.exists()) {
            file.mkdirs();
        }
        writeFileData(applicationContext, str3 + str, str2);
    }

    public static String getSdcardFile(String str) {
        String str2 = DataProviderFactory.getApplicationContext().getFilesDir().getPath() + "/device/";
        if (!new File(str2).exists()) {
            return "";
        }
        return readFileData(DataProviderFactory.getApplicationContext(), str2 + str);
    }

    public static String getEaDeviceId() {
        String str;
        if (DataProviderFactory.getDataProvider().getEnvType() == 3) {
            str = "ONLINE";
        } else if (DataProviderFactory.getDataProvider().getEnvType() == 2) {
            str = "PRE";
        } else {
            str = "TEST";
        }
        return DataProviderFactory.getApplicationContext().getSharedPreferences("onesdk_device", 0).getString(str + "_sdkDeviceId", null);
    }

    public static int getLaunchTimes() {
        SharedPreferences sharedPreferences = DataProviderFactory.getApplicationContext().getSharedPreferences("aliuser_bootcount", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(oOO000o.OooO00o);
        if (!sharedPreferences.getString("todaytime", "").equals(simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())))) {
            editorEdit.putString("todaytime", simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
        }
        int i = sharedPreferences.getInt("bootcountnum", 0);
        int i2 = 1;
        if (i >= 1) {
            i2 = 1 + i;
            editorEdit.putInt("bootcountnum", i2);
        } else {
            editorEdit.putInt("bootcountnum", 1);
        }
        editorEdit.apply();
        return i2;
    }
}
