package com.beizi.fusion;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.beizi.fusion.c8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6108c8 {
    /* JADX INFO: renamed from: a */
    public static boolean m20425a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return context.getPackageManager().getApplicationInfo(str, 0) != null;
    }

    /* JADX INFO: renamed from: b */
    public static void m20429b(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
                context.startActivity(launchIntentForPackage);
            }
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, "启动失败:" + str, 1).show();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final File m20433f(Context context) {
        File fileM20431d = m20431d(context);
        if (fileM20431d == null) {
            return null;
        }
        File file = new File(fileM20431d.getPath() + "/Beizi/download/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: d */
    public static File m20431d(Context context) {
        if (context == null) {
            return null;
        }
        try {
            File externalFilesDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalFilesDir(null) : null;
            return externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
        } catch (Exception unused) {
            return context.getFilesDir();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20424a(String str) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: a */
    public static void m20422a(Context context, int i) {
        File[] fileArrListFiles;
        if (context == null) {
            return;
        }
        try {
            File fileM20432e = m20432e(context);
            if (fileM20432e == null || !fileM20432e.exists() || (fileArrListFiles = fileM20432e.listFiles()) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (86400000 * i));
            try {
                int i2 = 0;
                for (File file : fileArrListFiles) {
                    if (file.isFile() && file.exists()) {
                        if (i2 > 100) {
                            return;
                        }
                        if (file.lastModified() < jCurrentTimeMillis) {
                            file.delete();
                            i2++;
                        }
                    }
                }
                if (i != 5 || fileM20432e.listFiles().length <= 400) {
                    return;
                }
                m20422a(context, 2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static File m20427b(Context context) {
        File file = new File(context.getCacheDir().getPath() + "/beizi/ad/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: c */
    public static File m20430c(Context context) {
        try {
            return context.getCacheDir();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static File m20432e(Context context) {
        try {
            File file = new File(context.getCacheDir().getPath() + "/beizi/material/");
            if (file.exists()) {
                return file;
            }
            file.mkdirs();
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m20428b(Context context, String str, String str2) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                File file = new File(m20427b(context).getPath() + "/" + str + "/", str2);
                if (!file.exists()) {
                    return null;
                }
                fileReader = new FileReader(file);
                try {
                    if (!fileReader.ready()) {
                        try {
                            fileReader.close();
                        } catch (Throwable unused) {
                        }
                        return null;
                    }
                    bufferedReader = new BufferedReader(fileReader);
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        }
                        String string = sb.toString();
                        try {
                            bufferedReader.close();
                            fileReader.close();
                        } catch (Throwable unused2) {
                        }
                        return string;
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    bufferedReader = null;
                }
            } catch (Throwable unused5) {
                fileReader = null;
                bufferedReader = null;
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused6) {
                }
            }
            if (fileReader != null) {
                fileReader.close();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m20426a(Context context, String str, String str2, String str3) {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            BufferedWriter bufferedWriter2 = null;
            try {
                File file = new File(m20427b(context).getPath() + "/" + str + "/");
                if (!file.exists()) {
                    file.mkdirs();
                }
                fileWriter = new FileWriter(new File(file, str2), false);
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                fileWriter = null;
            }
            try {
                bufferedWriter.write(str3);
                try {
                    bufferedWriter.close();
                    fileWriter.close();
                } catch (Throwable unused3) {
                }
                return true;
            } catch (Throwable unused4) {
                bufferedWriter2 = bufferedWriter;
                if (bufferedWriter2 != null) {
                    try {
                        bufferedWriter2.close();
                    } catch (Throwable unused5) {
                    }
                }
                if (fileWriter != null) {
                    fileWriter.close();
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m20421a(Context context) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        if (context == null) {
            return;
        }
        try {
            File fileM20427b = m20427b(context);
            if (fileM20427b.exists() && fileM20427b.isDirectory() && (fileArrListFiles = fileM20427b.listFiles()) != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date date = new Date(System.currentTimeMillis() - 86400000);
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && (fileArrListFiles2 = file.listFiles()) != null) {
                        try {
                            for (File file2 : fileArrListFiles2) {
                                if (file2.isFile() && simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(file2.lastModified()))).before(date)) {
                                    file2.delete();
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20423a(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            File fileM20427b = m20427b(context);
            if (fileM20427b.exists() && fileM20427b.isDirectory()) {
                File file = new File(fileM20427b.getPath() + "/" + str + "/", str2);
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
