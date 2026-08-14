package com.taobao.login4android.utils;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class FileUtils {
    public static void writeFileData(Context context, String str, String str2) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
            fileOutputStreamOpenFileOutput.write(str2.getBytes(Charset.forName("UTF-8")));
            fileOutputStreamOpenFileOutput.flush();
        } catch (Exception unused) {
            if (fileOutputStreamOpenFileOutput == null) {
                return;
            }
        } catch (Throwable th) {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        try {
            fileOutputStreamOpenFileOutput.close();
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|2|(3:23|3|(2:5|6))|19|9|16|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readFileData(Context context, String str) {
        String str2 = "";
        FileInputStream fileInputStreamOpenFileInput = null;
        try {
            fileInputStreamOpenFileInput = context.openFileInput(str);
            int iAvailable = fileInputStreamOpenFileInput.available();
            if (iAvailable > 0) {
                byte[] bArr = new byte[iAvailable];
                fileInputStreamOpenFileInput.read(bArr);
                str2 = new String(bArr, "UTF-8");
            }
        } catch (Exception unused) {
            if (fileInputStreamOpenFileInput != null) {
            }
            return str2;
        } catch (Throwable th) {
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        fileInputStreamOpenFileInput.close();
        return str2;
    }

    public static String readThreadStack() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString());
                sb.append("\n");
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
