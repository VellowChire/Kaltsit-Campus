package com.anythink.china.p099c;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.anythink.china.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4427a {

    /* JADX INFO: renamed from: a */
    private static final String f10237a = "anythink" + File.separator + "pl";

    /* JADX INFO: renamed from: a */
    private static File m7184a(Context context) {
        try {
            File file = new File(context.getFilesDir(), f10237a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m7185a(Context context, String str) {
        try {
            File fileM7184a = m7184a(context);
            if (fileM7184a == null) {
                return null;
            }
            File file = new File(fileM7184a.getAbsolutePath(), str);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m7191b(Context context, String str) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(context.getAssets().list(f10237a + File.separator + str)));
            if (!arrayList.isEmpty()) {
                String str2 = (String) arrayList.get(0);
                return !TextUtils.isEmpty(str2) ? str2 : "";
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0089 A[Catch: Exception -> 0x005a, IOException -> 0x0085, TRY_LEAVE, TryCatch #2 {IOException -> 0x0085, blocks: (B:45:0x0081, B:49:0x0089), top: B:57:0x0081, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File m7186a(Context context, String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        try {
            File fileM7185a = m7185a(context, str);
            if (fileM7185a != null && !TextUtils.isEmpty(str2)) {
                AssetManager assets = context.getAssets();
                File file = new File(fileM7185a.getAbsolutePath(), str2);
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(f10237a);
                    String str3 = File.separator;
                    sb.append(str3);
                    sb.append(str);
                    sb.append(str3);
                    sb.append(str2);
                    inputStreamOpen = assets.open(sb.toString());
                    try {
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStreamOpen.read(bArr);
                                    if (i > 0) {
                                        fileOutputStream.write(bArr, 0, i);
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException e) {
                                            e = e;
                                            e.printStackTrace();
                                        }
                                    }
                                }
                                fileOutputStream.close();
                                inputStreamOpen.close();
                            } catch (IOException e2) {
                                e = e2;
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e3) {
                                        e = e3;
                                        e.printStackTrace();
                                    }
                                }
                                if (inputStreamOpen != null) {
                                    inputStreamOpen.close();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    throw th;
                                }
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        fileOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                        if (fileOutputStream != null) {
                        }
                        if (inputStreamOpen != null) {
                        }
                        throw th;
                    }
                } catch (IOException e6) {
                    e = e6;
                    inputStreamOpen = null;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamOpen = null;
                    fileOutputStream = null;
                }
                return file;
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:3:0x0001, B:6:0x0008, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:20:0x002e, B:22:0x0039, B:25:0x003f, B:27:0x0042, B:30:0x0063, B:31:0x0066, B:17:0x0028), top: B:36:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a A[RETURN] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File m7190b(Context context, String str, final String str2) {
        File file;
        File[] fileArrListFiles;
        File file2;
        try {
            File fileM7184a = m7184a(context);
            if (fileM7184a == null) {
                return null;
            }
            File[] fileArrListFiles2 = fileM7184a.listFiles();
            if (fileArrListFiles2 != null) {
                int length = fileArrListFiles2.length;
                for (int i = 0; i < length; i++) {
                    file = fileArrListFiles2[i];
                    if (file.isDirectory() && file.getName().equals(str)) {
                        break;
                    }
                }
                file = null;
                if (file != null && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.anythink.china.c.a.1
                    @Override // java.io.FileFilter
                    public final boolean accept(File file3) {
                        return file3 != null && file3.getName().startsWith(str2) && file3.getName().endsWith(".jar");
                    }
                })) != null && fileArrListFiles.length > 0) {
                    long j = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < fileArrListFiles.length; i3++) {
                        long j2 = Long.parseLong(fileArrListFiles[i3].getName().replaceAll(".jar", "").split("-")[2]);
                        if (j2 >= j) {
                            i2 = i3;
                            j = j2;
                        }
                    }
                    file2 = fileArrListFiles[i2];
                    if (file2 == null) {
                        return file2;
                    }
                }
            } else {
                file = null;
                if (file != null) {
                    long j3 = 0;
                    int i22 = 0;
                    while (i3 < fileArrListFiles.length) {
                    }
                    file2 = fileArrListFiles[i22];
                    if (file2 == null) {
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m7189a(Context context, String str, File file) {
        File[] fileArrListFiles;
        try {
            File fileM7185a = m7185a(context, str);
            if (fileM7185a == null || !fileM7185a.isDirectory() || (fileArrListFiles = fileM7185a.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (!file2.getName().equals(file.getName())) {
                    file2.delete();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m7187a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return m7188a(messageDigest.digest());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m7188a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
