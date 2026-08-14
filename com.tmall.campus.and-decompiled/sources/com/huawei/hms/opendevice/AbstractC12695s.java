package com.huawei.hms.opendevice;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.util.IOUtil;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.s */
/* JADX INFO: compiled from: StreamUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12695s {
    /* JADX INFO: renamed from: a */
    public static void m57150a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                HMSLog.m57340w("StreamUtil", "close IOException");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57152a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused) {
                HMSLog.m57340w("StreamUtil", "close HttpURLConnection Exception");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m57148a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = inputStream.read();
        while (-1 != i) {
            byteArrayOutputStream.write(i);
            i = inputStream.read();
        }
        String string = byteArrayOutputStream.toString("UTF-8");
        m57150a((Closeable) inputStream);
        IOUtil.closeSecure((OutputStream) byteArrayOutputStream);
        return string;
    }

    /* JADX INFO: renamed from: a */
    public static void m57151a(File file) throws IOException {
        if (file.exists()) {
            return;
        }
        if (file.getParentFile() != null) {
            if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                HMSLog.m57337e("StreamUtil", "make parent dirs failed.");
                throw new IOException("make parent dirs failed");
            }
            if (file.createNewFile()) {
                return;
            }
            HMSLog.m57337e("StreamUtil", "create file failed.");
            throw new IOException("create file failed");
        }
        HMSLog.m57337e("StreamUtil", "parent file is null.");
        throw new IOException("parent file is null");
    }

    /* JADX INFO: renamed from: a */
    public static String m57149a(String str) throws Throwable {
        InputStreamReader inputStreamReader;
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream(file), "UTF-8");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (FileNotFoundException unused) {
                            bufferedReader = bufferedReader2;
                            HMSLog.m57337e("StreamUtil", "file not exist.");
                            IOUtils.closeQuietly((Reader) inputStreamReader);
                            IOUtils.closeQuietly((Reader) bufferedReader);
                        } catch (IOException unused2) {
                            bufferedReader = bufferedReader2;
                            HMSLog.m57337e("StreamUtil", "read value IOException.");
                            IOUtils.closeQuietly((Reader) inputStreamReader);
                            IOUtils.closeQuietly((Reader) bufferedReader);
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            IOUtils.closeQuietly((Reader) inputStreamReader);
                            IOUtils.closeQuietly((Reader) bufferedReader);
                            throw th;
                        }
                    }
                    IOUtils.closeQuietly((Reader) inputStreamReader);
                    IOUtils.closeQuietly((Reader) bufferedReader2);
                } catch (FileNotFoundException unused3) {
                } catch (IOException unused4) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused5) {
            inputStreamReader = null;
        } catch (IOException unused6) {
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
        return sb.toString();
    }
}
