package com.meishu.sdk.core.bquery;

import android.content.Context;
import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.g */
/* JADX INFO: compiled from: BQUtility.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15948g {

    /* JADX INFO: renamed from: a */
    public static File f59813a;

    /* JADX INFO: renamed from: b */
    public static ScheduledExecutorService f59814b;

    /* JADX INFO: renamed from: a */
    public static File m71673a(File file, String str, String str2) {
        if (str == null) {
            return null;
        }
        String strM71679b = m71679b(str);
        if (!TextUtils.isEmpty(str2)) {
            strM71679b = strM71679b + "_" + str2;
        }
        return new File(file, strM71679b);
    }

    /* JADX INFO: renamed from: b */
    public static String m71679b(String str) {
        byte[] bArrDigest;
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            bArrDigest = messageDigest.digest();
        } catch (Exception unused) {
            bArrDigest = null;
        }
        return new BigInteger(bArrDigest).abs().toString(36);
    }

    /* JADX INFO: renamed from: a */
    public static void m71676a(File file, byte[] bArr) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return;
                }
                try {
                    file.createNewFile();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } catch (Exception e2) {
                try {
                    e2.printStackTrace();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static File m71678b(Context context) {
        if (f59813a == null) {
            File file = new File(context.getCacheDir(), "bquery");
            f59813a = file;
            file.mkdirs();
        }
        return f59813a;
    }

    /* JADX INFO: renamed from: a */
    public static void m71675a(Context context) {
        try {
            File fileM71678b = m71678b(context);
            if (f59814b == null) {
                f59814b = Executors.newSingleThreadScheduledExecutor();
            }
            f59814b.schedule(new C15947f(fileM71678b, 86400000L), 0L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m71674a(String str, String str2) {
        return m71673a(m71678b(AdSdk.getContext()), str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m71677a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        byte[] byteArray = new byte[0];
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bArr = new byte[1024];
                } finally {
                }
            } finally {
            }
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            fileInputStream.close();
        } catch (Throwable unused) {
        }
        return byteArray;
    }
}
