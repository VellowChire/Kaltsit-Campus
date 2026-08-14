package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ac */
/* JADX INFO: loaded from: classes5.dex */
public class C12899ac {
    /* JADX INFO: renamed from: a */
    public boolean m58051a() {
        return Process.myUid() / 100000 != 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m58052a(Context context) {
        try {
            return new File(context.getFilesDir().getParentFile().getAbsolutePath() + File.separator + "..").canRead();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m58053b(Context context) {
        try {
            return context.getFilesDir().getParentFile().getAbsolutePath();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public String m58054c(Context context) {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = objInvoke.getClass().getDeclaredField("mPackages");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map != null && map.size() > 0) {
                for (Object obj : map.keySet()) {
                    if (obj.toString().length() > 1 && !obj.toString().equals(context.getPackageName())) {
                        File file = new File("/data/data" + File.separator + obj.toString());
                        if (file.exists() && file.canWrite()) {
                            return obj.toString();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:52|3)|(5:54|4|(2:5|(1:58)(3:7|(1:79)(3:64|19|(3:21|22|(3:68|29|(1:82)(3:72|35|83))(3:69|28|84))(1:65))|73))|36|(4:38|56|39|40))|50|41|46|(1:(0))) */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray m58055d(Context context) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            HashSet hashSet = new HashSet();
            String packageName = context.getPackageName();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (!line.contains("@Hw") && !line.contains(".apk@classes.dex") && !line.contains("WebViewGoogle") && !line.contains("FeatureFramework") && !line.contains("framework@oppo") && !line.contains("framework@mediatek")) {
                        if (hashSet.size() > 15) {
                            break;
                        }
                        if (!line.contains(packageName) && line.contains("/data/") && line.contains(".so")) {
                            hashSet.add(line.substring(line.indexOf("/data/"), line.indexOf(".so") + 3));
                        } else if (!line.contains(packageName) && line.contains("/data/") && line.contains(".dex")) {
                            hashSet.add(line.substring(line.indexOf("/data/"), line.indexOf(".dex") + 4));
                        }
                    }
                } else {
                    break;
                }
            }
            if (hashSet.size() > 0) {
                JSONArray jSONArray = new JSONArray((Collection<?>) hashSet);
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                return jSONArray;
            }
        } catch (Throwable unused3) {
            if (bufferedReader != null) {
            }
            return null;
        }
        bufferedReader.close();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public int m58056e(Context context) {
        FileOutputStream fileOutputStream;
        String str;
        String str2;
        try {
            String absolutePath = context.getFilesDir().getParentFile().getAbsolutePath();
            str = "fk_w_" + System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            sb.append(absolutePath);
            str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            fileOutputStream = new FileOutputStream(sb.toString());
        } catch (Throwable unused) {
            fileOutputStream = null;
        }
        try {
            FileDescriptor fd = fileOutputStream.getFD();
            Field declaredField = fd.getClass().getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.get(fd);
            Integer num = (Integer) declaredField.get(fd);
            num.intValue();
            String absolutePath2 = Files.readSymbolicLink(Paths.get(String.format("/proc/self/fd/%d", num), new String[0])).toFile().getAbsolutePath();
            if (absolutePath2.substring(absolutePath2.lastIndexOf(str2)).equals(str2 + str)) {
                boolean zCanRead = new File(absolutePath2.replace(str, "")).getParentFile().canRead();
                File file = new File(absolutePath2);
                if (file.exists()) {
                    file.delete();
                }
                if (zCanRead) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused2) {
                    }
                    return 1;
                }
                try {
                    fileOutputStream.close();
                } catch (Exception unused3) {
                }
                return 0;
            }
            try {
                fileOutputStream.close();
            } catch (Exception unused4) {
            }
            return 1;
        } catch (Throwable unused5) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Exception unused6) {
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m58050a(int i, int i2) {
        if (i2 < 26) {
            return "u:r:untrusted_app";
        }
        if (i >= i2) {
            return "u:r:untrusted_app:s0";
        }
        if (i >= 26) {
            if (i2 == 27) {
                if (i >= 26) {
                    return "u:r:untrusted_app:s0";
                }
            } else if (i2 == 28 || i2 == 29) {
                if (i >= 26) {
                    return "u:r:untrusted_app_27:s0";
                }
            } else if (i2 == 30) {
                if (i >= 29) {
                    return "u:r:untrusted_app_29:s0";
                }
                return "u:r:untrusted_app_27:s0";
            }
            return "u:r:untrusted_app";
        }
        return "u:r:untrusted_app_25:s0";
    }

    /* JADX INFO: renamed from: f */
    public boolean m58057f(Context context) {
        try {
            int i = context.getApplicationInfo().targetSdkVersion;
            Class<?> cls = Class.forName("android.os.SELinux");
            String str = (String) cls.getDeclaredMethod("getContext", new Class[0]).invoke(cls, new Object[0]);
            String strM58050a = m58050a(i, Build.VERSION.SDK_INT);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return !str.startsWith(strM58050a);
        } catch (Exception unused) {
            return false;
        }
    }
}
