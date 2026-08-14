package com.p1450ta.audid.upload;

import android.content.Context;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import com.p1450ta.audid.Variables;
import com.p1450ta.audid.permission.PermissionUtils;
import com.p1450ta.audid.utils.FileUtils;
import com.p1450ta.audid.utils.UtdidLogger;
import com.p1450ta.utdid2.android.utils.PhoneInfoUtils;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class UtdidKeyFile {
    public static final String AUDID_FILE_DIR = ".UTSystemConfig" + File.separator + "Global";

    public static String getAudidFilePath() {
        if (!PermissionUtils.checkStoragePermissionGranted(Variables.getInstance().getContext())) {
            return null;
        }
        return getUtdidSdcardRootFileDir() + File.separator + "cec06585501c9775";
    }

    public static String readAudidFile() throws Throwable {
        try {
            String audidFilePath = getAudidFilePath();
            if (!TextUtils.isEmpty(audidFilePath)) {
                String file = FileUtils.readFile(audidFilePath);
                if (!TextUtils.isEmpty(file) && file.length() != 32) {
                    if (file.length() != 36) {
                        return null;
                    }
                }
                return file;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static void writeAudidFile(String str) throws Throwable {
        try {
            UtdidLogger.m78451sd("", "audid:" + str);
            String audidFilePath = getAudidFilePath();
            if (TextUtils.isEmpty(audidFilePath)) {
                return;
            }
            if (TextUtils.isEmpty(str) || str.length() == 32 || str.length() == 36) {
                FileUtils.saveFile(audidFilePath, str);
            }
        } catch (Exception unused) {
        }
    }

    public static String getAppUtdidFilePath() {
        String str = getUtdidAppRootFileDir(Variables.getInstance().getContext()) + File.separator + "4635b664f789000d";
        UtdidLogger.m78451sd("", str);
        return str;
    }

    public static String getFileLockPath() {
        return getUtdidAppRootFileDir(Variables.getInstance().getContext()) + File.separator + "9983c160aa044115";
    }

    public static String getSyncUtdidFileLockPath() {
        return getUtdidAppRootFileDir(Variables.getInstance().getContext()) + File.separator + "a325712a39bd320a";
    }

    public static String readAppUtdidFile() {
        try {
            return FileUtils.readFile(getAppUtdidFilePath());
        } catch (Exception unused) {
            return null;
        }
    }

    public static void writeAppUtdidFile(String str) {
        try {
            UtdidLogger.m78448d();
            FileUtils.saveFile(getAppUtdidFilePath(), str);
        } catch (Throwable unused) {
        }
    }

    public static String getUtdidSdcardRootFileDir() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + AUDID_FILE_DIR;
        UtdidLogger.m78451sd("", "SdcardRoot dir:" + str);
        FileUtils.isDirExist(str);
        return str;
    }

    public static String getUtdidAppRootFileDir(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + File.separator + ".7934039a7252be16";
        UtdidLogger.m78451sd("", "UtdidAppRoot dir:" + str);
        FileUtils.isDirExist(str);
        return str;
    }

    public static String getEcdidUtdidPath() {
        return getUtdidAppRootFileDir(Variables.getInstance().getContext()) + File.separator + "d48d3759078396c6";
    }

    public static boolean enableUpload(Context context) {
        try {
            return !context.getFileStreamPath("3c9b584e65e6c983").exists();
        } catch (Exception unused) {
            return true;
        }
    }

    public static void writeUtdidToSettings(Context context, String str) {
        String string;
        if (PhoneInfoUtils.isPrivacyMode()) {
            return;
        }
        try {
            string = Settings.System.getString(context.getContentResolver(), "7934039a7252be16");
        } catch (Exception unused) {
            string = null;
        }
        if (str.equals(string)) {
            return;
        }
        try {
            Settings.System.putString(context.getContentResolver(), "7934039a7252be16", str);
        } catch (Exception unused2) {
        }
    }

    public static String getUtdidFromSettings(Context context) {
        if (PhoneInfoUtils.isPrivacyMode()) {
            return "";
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "7934039a7252be16");
        } catch (Exception unused) {
            return null;
        }
    }

    public static String readSdcardUtdidFile() {
        try {
            String sdcardUtdidFilePath = getSdcardUtdidFilePath();
            if (TextUtils.isEmpty(sdcardUtdidFilePath)) {
                return null;
            }
            return FileUtils.readFile(sdcardUtdidFilePath);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void writeSdcardUtdidFile(String str) {
        try {
            String sdcardUtdidFilePath = getSdcardUtdidFilePath();
            if (TextUtils.isEmpty(sdcardUtdidFilePath)) {
                return;
            }
            FileUtils.saveFile(sdcardUtdidFilePath, str);
        } catch (Exception unused) {
        }
    }

    public static String getSdcardUtdidFilePath() {
        if (!PermissionUtils.checkStoragePermissionGranted(Variables.getInstance().getContext())) {
            return null;
        }
        return getUtdidSdcardRootFileDir() + File.separator + "7934039a7252be16";
    }
}
