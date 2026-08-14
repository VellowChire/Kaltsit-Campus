package com.vivo.push.util;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: renamed from: com.vivo.push.util.u */
/* JADX INFO: compiled from: SdcardCache.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24083u implements InterfaceC24066d {

    /* JADX INFO: renamed from: a */
    private static final String f75838a;

    /* JADX INFO: renamed from: b */
    private static final String f75839b;

    /* JADX INFO: renamed from: c */
    private static String f75840c;

    /* JADX INFO: renamed from: d */
    private File f75841d;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(".vivo/pushsdk/config");
        String string = sb.toString();
        f75838a = string;
        f75839b = string + str + "config.txt";
        f75840c = "SdcardCache";
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final boolean mo83601a(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return false;
        }
        File file = new File(f75838a);
        boolean zMkdirs = !file.exists() ? file.mkdirs() : true;
        if (zMkdirs) {
            File file2 = new File(f75839b);
            this.f75841d = file2;
            if (!file2.exists()) {
                try {
                    this.f75841d.createNewFile();
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        }
        return zMkdirs;
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final String mo83600a(String str, String str2) {
        return m83668a().getProperty(str, str2);
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: b */
    public final void mo83602b(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Properties propertiesM83668a = m83668a();
        String str3 = f75839b;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                propertiesM83668a.setProperty(str, str2);
                fileOutputStream = new FileOutputStream(str3);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            propertiesM83668a.store(fileOutputStream, (String) null);
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (Exception unused) {
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused2) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Properties m83668a() throws Throwable {
        BufferedInputStream bufferedInputStream;
        Exception e;
        Properties properties = new Properties();
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(f75839b));
            try {
                try {
                    properties.load(bufferedInputStream);
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (bufferedInputStream != null) {
                    }
                    return properties;
                }
            } catch (Throwable th) {
                th = th;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            bufferedInputStream = null;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedInputStream2 != null) {
            }
            throw th;
        }
        try {
            bufferedInputStream.close();
        } catch (IOException unused2) {
        }
        return properties;
    }
}
