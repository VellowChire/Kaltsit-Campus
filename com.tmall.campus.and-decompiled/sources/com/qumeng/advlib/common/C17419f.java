package com.qumeng.advlib.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.alipay.sdk.p048m.p075n.C3734a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.qumeng.advlib.common.f */
/* JADX INFO: loaded from: classes6.dex */
public class C17419f {

    /* JADX INFO: renamed from: a */
    private static boolean f64902a = true;

    /* JADX INFO: renamed from: b */
    private static String f64903b;

    /* JADX INFO: renamed from: c */
    private static int f64904c;

    /* JADX INFO: renamed from: a */
    public static String m76360a(File file) {
        FileInputStream fileInputStream;
        if (file == null) {
            Log.e("byteMD5", "getFileMd5 cannot proceed null!");
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            String strM76361a = m76361a(fileInputStream, 0, -1);
            try {
                fileInputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return strM76361a;
        } catch (Throwable th2) {
            th = th2;
            try {
                th.printStackTrace();
                return null;
            } finally {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m76367b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return j;
            }
            while (i < 512) {
                bArr[i] = (byte) (bArr[i] - 1);
                i++;
            }
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m76369c(Context context) {
        try {
            return (String) C17417d.m76327g("android.app.ActivityThread").m76335b("currentProcessName").m76338c();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.common.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private MessageDigest f64905a;

        public a() {
            try {
                this.f64905a = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public void m76371a(byte[] bArr, int i) {
            MessageDigest messageDigest = this.f64905a;
            if (messageDigest != null) {
                messageDigest.update(bArr, 0, i);
            }
        }

        /* JADX INFO: renamed from: a */
        public String m76370a() {
            MessageDigest messageDigest = this.f64905a;
            if (messageDigest == null) {
                return null;
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76368b(Context context) {
        if (!TextUtils.isEmpty(f64903b)) {
            return f64903b;
        }
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                PackageInfo packageInfo = packageManager == null ? null : packageManager.getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    String str = packageInfo.versionName;
                    if (str == null) {
                        str = "";
                    }
                    f64903b = str;
                    return str;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m76361a(InputStream inputStream, int i, int i2) {
        int i3;
        if (inputStream == null) {
            Log.e("byteMD5", "byteMD5 cannot proceed null!");
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[1024];
            try {
                if (i2 == -1) {
                    while (true) {
                        int i4 = inputStream.read(bArr);
                        if (i4 <= -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i4);
                    }
                } else {
                    while (i2 > 0) {
                        if (i2 < 1024) {
                            i3 = inputStream.read(bArr, 0, i2);
                        } else {
                            i3 = inputStream.read(bArr);
                        }
                        if (i3 <= 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i3);
                        i2 -= i3;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76362a(String str, String str2) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                if (str2 != null) {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(str2.getBytes());
                    outputStream.close();
                } else {
                    httpURLConnection.setRequestMethod("GET");
                }
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        }
                        String string = sb.toString();
                        try {
                            bufferedReader2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        httpURLConnection.disconnect();
                        return string;
                    } catch (Throwable th2) {
                        bufferedReader = bufferedReader2;
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                            throw th;
                        }
                        throw th;
                    }
                }
                throw new IOException("Unexpected response code: " + responseCode);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m76359a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76363a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!z) {
                sb.append('?');
                z = true;
            } else if (z) {
                sb.append(Typography.amp);
            }
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                sb.append(key);
                sb.append(C3734a.f5362h);
                try {
                    sb.append(URLEncoder.encode(value, "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    sb.append("none");
                    e.printStackTrace();
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m76358a(Context context) {
        int i = f64904c;
        if (i > 0) {
            return i;
        }
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                PackageInfo packageInfo = packageManager == null ? null : packageManager.getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    int i2 = packageInfo.versionCode;
                    f64904c = i2;
                    return i2;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76366a() {
        try {
            int i = AppCompatActivity.$r8$clinit;
            return f64902a;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76364a(boolean z) {
        f64902a = z;
    }

    /* JADX INFO: renamed from: a */
    public static void m76365a(byte[] bArr, int i, int[] iArr) {
        int i2 = iArr[0];
        if (i2 < 512) {
            int iMin = Math.min(i, 512 - i2);
            for (int i3 = 0; i3 < iMin; i3++) {
                bArr[i3] = (byte) (bArr[i3] - 1);
            }
            iArr[0] = iArr[0] + iMin;
        }
    }
}
