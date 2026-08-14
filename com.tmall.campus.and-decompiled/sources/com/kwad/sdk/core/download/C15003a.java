package com.kwad.sdk.core.download;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.kwad.sdk.C14444c;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.core.network.C15102r;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.p1146d.C15330a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15552ag;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15581bg;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.zip.GZIPInputStream;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15003a {

    @SuppressLint({"StaticFieldLeak"})
    private static Context mContext;
    private static volatile boolean mHasInit;

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.a$a */
    public interface a {
        /* JADX INFO: renamed from: A */
        void mo68354A(int i, int i2);

        /* JADX INFO: renamed from: B */
        boolean mo68355B(int i, int i2);

        /* JADX INFO: renamed from: C */
        void mo68356C(int i, int i2);
    }

    /* JADX INFO: renamed from: bQ */
    public static synchronized void m68346bQ(Context context) {
        if (context != null) {
            if (!mHasInit) {
                mContext = context;
                C14444c.m66614Ey().init(context);
                C15007b.m68362Lz().init(context);
                mHasInit = true;
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: J */
    public static String m68340J(AdInfo adInfo) {
        return m68349et(DownloadParams.transform(adInfo).mFileUrl);
    }

    /* JADX INFO: renamed from: et */
    private static String m68349et(String str) {
        if (mContext == null) {
            return "";
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C15581bg.m71140ef(mContext) + File.separator + m68350eu(str);
    }

    /* JADX INFO: renamed from: eu */
    private static String m68350eu(String str) {
        return C15559an.md5(str) + ".apk";
    }

    /* JADX INFO: renamed from: K */
    public static void m68341K(@NonNull AdInfo adInfo) {
        m68343a(adInfo, false);
    }

    /* JADX INFO: renamed from: a */
    private static void m68343a(@NonNull AdInfo adInfo, boolean z) {
        try {
            Context context = mContext;
            if (context == null) {
                return;
            }
            if (!C15562aq.isNetworkConnected(context)) {
                Context context2 = mContext;
                C15550ae.m70825V(context2, C15552ag.m70836dk(context2));
                return;
            }
            DownloadParams downloadParamsTransform = DownloadParams.transform(adInfo);
            downloadParamsTransform.requestInstallPermission = false;
            String str = downloadParamsTransform.mFileUrl;
            if (!TextUtils.isEmpty(str) && URLUtil.isNetworkUrl(str)) {
                DownloadTask.DownloadRequest downloadRequest = new DownloadTask.DownloadRequest(downloadParamsTransform.mFileUrl);
                downloadRequest.setDestinationFileName(m68350eu(str));
                downloadRequest.setTag(downloadParamsTransform);
                downloadRequest.setDownloadEnablePause(downloadParamsTransform.downloadEnablePause);
                if (ServiceProvider.getSDKConfig().showNotification && m68347bR(mContext)) {
                    downloadRequest.setNotificationVisibility(3);
                } else {
                    downloadRequest.setNotificationVisibility(0);
                }
                C15330a.m69891a(mContext, downloadParamsTransform.mDownloadid, downloadRequest);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: bR */
    private static boolean m68347bR(Context context) {
        try {
            new NotificationCompat.Builder(context, "");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ev */
    public static void m68351ev(String str) {
        if (mContext == null || TextUtils.isEmpty(str)) {
            return;
        }
        C15330a.m69890H(mContext, str);
    }

    /* JADX INFO: renamed from: ew */
    public static void m68352ew(String str) {
        if (mContext == null) {
            return;
        }
        String strM68349et = m68349et(str);
        C15330a.m69892e(mContext, C15559an.md5(str), strM68349et);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m68348d(String str, File file) {
        try {
            return m68345a(str, file, null, false);
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m68344a(String str, File file, boolean z) {
        m68345a(str, file, null, true);
    }

    /* JADX INFO: renamed from: ex */
    private static URLConnection m68353ex(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        C15102r.wrapHttpURLConnection(uRLConnectionOpenConnection);
        uRLConnectionOpenConnection.setRequestProperty("Accept-Language", "zh-CN");
        uRLConnectionOpenConnection.setConnectTimeout(10000);
        uRLConnectionOpenConnection.setReadTimeout(120000);
        uRLConnectionOpenConnection.setUseCaches(false);
        uRLConnectionOpenConnection.setDoInput(true);
        uRLConnectionOpenConnection.setRequestProperty("Connection", "keep-alive");
        uRLConnectionOpenConnection.setRequestProperty("Charset", "UTF-8");
        return uRLConnectionOpenConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0151 A[EDGE_INSN: B:134:0x0151->B:76:0x0151 BREAK  A[LOOP:1: B:71:0x0141->B:136:0x0141], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073 A[Catch: all -> 0x0110, TRY_ENTER, TryCatch #6 {all -> 0x0110, blocks: (B:22:0x005f, B:30:0x007c, B:34:0x008e, B:29:0x0073), top: B:117:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[Catch: all -> 0x0110, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0110, blocks: (B:22:0x005f, B:30:0x007c, B:34:0x008e, B:29:0x0073), top: B:117:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0147 A[Catch: all -> 0x013b, TryCatch #11 {all -> 0x013b, blocks: (B:62:0x0123, B:70:0x013f, B:71:0x0141, B:73:0x0147, B:75:0x014d, B:77:0x0153), top: B:127:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0153 A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #11 {all -> 0x013b, blocks: (B:62:0x0123, B:70:0x013f, B:71:0x0141, B:73:0x0147, B:75:0x014d, B:77:0x0153), top: B:127:0x0123 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0187 A[Catch: all -> 0x018a, TryCatch #2 {all -> 0x018a, blocks: (B:91:0x0183, B:93:0x0187, B:97:0x01b2, B:96:0x018c), top: B:109:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018c A[Catch: all -> 0x018a, TryCatch #2 {all -> 0x018a, blocks: (B:91:0x0183, B:93:0x0187, B:97:0x01b2, B:96:0x018c), top: B:109:0x0183 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m68345a(String str, File file, a aVar, boolean z) throws IOException {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        File file2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        long length;
        InputStream bufferedInputStream;
        HttpURLConnection httpURLConnection2;
        int contentLength;
        HashMap map;
        BufferedInputStream bufferedInputStream2;
        byte[] bArr;
        int i;
        try {
            HttpURLConnection httpURLConnection3 = (HttpURLConnection) m68353ex(str);
            if (z) {
                try {
                    length = file.length();
                    fileOutputStream2 = new FileOutputStream(file, true);
                    if (length > 0) {
                        try {
                            httpURLConnection3.setRequestProperty("Range", String.format("bytes=%s-%s", Long.valueOf(length), ""));
                            try {
                                C15100p.m68672b(httpURLConnection3);
                                httpURLConnection3.setRequestProperty("Accept-Encoding", "gzip");
                                bufferedInputStream = new BufferedInputStream(httpURLConnection3.getInputStream());
                                try {
                                    contentLength = httpURLConnection3.getContentLength();
                                    if (httpURLConnection3.getHeaderFields() == null) {
                                        try {
                                            map = new HashMap();
                                        } catch (Throwable th) {
                                            th = th;
                                            httpURLConnection = httpURLConnection3;
                                            inputStream = bufferedInputStream;
                                            file2 = null;
                                            fileOutputStream = null;
                                            if (!(th instanceof IOException)) {
                                            }
                                        }
                                    } else {
                                        map = new HashMap(httpURLConnection3.getHeaderFields());
                                    }
                                    bufferedInputStream2 = new BufferedInputStream(httpURLConnection3.getInputStream());
                                    try {
                                        bufferedInputStream = m68342a(map, bufferedInputStream2);
                                        if (contentLength <= 0) {
                                            httpURLConnection2 = httpURLConnection3;
                                            try {
                                                Random random = new Random(System.currentTimeMillis());
                                                File file3 = new File(C15581bg.m71141eg(mContext), random.nextInt() + ".tmp");
                                                try {
                                                    FileOutputStream fileOutputStream3 = new FileOutputStream(file3);
                                                    try {
                                                        byte[] bArr2 = new byte[8192];
                                                        int i2 = 0;
                                                        while (true) {
                                                            int i3 = bufferedInputStream.read(bArr2);
                                                            if (i3 == -1) {
                                                                break;
                                                            }
                                                            i2 += i3;
                                                            fileOutputStream3.write(bArr2, 0, i3);
                                                        }
                                                        C15320b.closeQuietly(bufferedInputStream);
                                                        C15320b.closeQuietly(fileOutputStream3);
                                                        BufferedInputStream bufferedInputStream3 = new BufferedInputStream(new FileInputStream(file3));
                                                        try {
                                                            map.put(Constants.Protocol.CONTENT_LENGTH, Collections.singletonList(String.valueOf(i2)));
                                                            contentLength = i2;
                                                            file2 = file3;
                                                            inputStream = bufferedInputStream3;
                                                            fileOutputStream = fileOutputStream3;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            httpURLConnection = httpURLConnection2;
                                                            file2 = file3;
                                                            inputStream = bufferedInputStream3;
                                                            fileOutputStream = fileOutputStream3;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        httpURLConnection = httpURLConnection2;
                                                        fileOutputStream = fileOutputStream3;
                                                        file2 = file3;
                                                        inputStream = bufferedInputStream;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    httpURLConnection = httpURLConnection2;
                                                    file2 = file3;
                                                    inputStream = bufferedInputStream;
                                                    fileOutputStream = null;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                httpURLConnection = httpURLConnection2;
                                                inputStream = bufferedInputStream;
                                                file2 = null;
                                                fileOutputStream = null;
                                                if (!(th instanceof IOException)) {
                                                }
                                            }
                                        } else {
                                            httpURLConnection2 = httpURLConnection3;
                                            inputStream = bufferedInputStream;
                                            file2 = null;
                                            fileOutputStream = null;
                                        }
                                        int i4 = length > 0 ? (int) length : 0;
                                        int i5 = contentLength + i4;
                                        if (aVar != null) {
                                            try {
                                                if (!aVar.mo68355B(i4, i5)) {
                                                    C15320b.closeQuietly(fileOutputStream2);
                                                    C15320b.closeQuietly(inputStream);
                                                    httpURLConnection2.disconnect();
                                                    C15320b.closeQuietly(fileOutputStream);
                                                    if (file2 != null) {
                                                        file2.delete();
                                                    }
                                                    return false;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                httpURLConnection = httpURLConnection2;
                                            }
                                        }
                                        bArr = new byte[8192];
                                        while (true) {
                                            i = inputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            }
                                            i4 += i;
                                            fileOutputStream2.write(bArr, 0, i);
                                            if (aVar != null) {
                                                aVar.mo68354A(i4, i5);
                                            }
                                        }
                                        if (aVar != null) {
                                            aVar.mo68356C(i5, i5);
                                        }
                                        C15320b.closeQuietly(fileOutputStream2);
                                        C15320b.closeQuietly(inputStream);
                                        httpURLConnection2.disconnect();
                                        C15320b.closeQuietly(fileOutputStream);
                                        if (file2 == null) {
                                            return true;
                                        }
                                        file2.delete();
                                        return true;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        httpURLConnection = httpURLConnection3;
                                        inputStream = bufferedInputStream2;
                                        file2 = null;
                                        fileOutputStream = null;
                                        if (!(th instanceof IOException)) {
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    httpURLConnection2 = httpURLConnection3;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                httpURLConnection = httpURLConnection3;
                                inputStream = null;
                                file2 = null;
                                fileOutputStream = null;
                                if (!(th instanceof IOException)) {
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            httpURLConnection = httpURLConnection3;
                            inputStream = null;
                            file2 = null;
                            fileOutputStream = null;
                            if (!(th instanceof IOException)) {
                            }
                        }
                    } else {
                        C15100p.m68672b(httpURLConnection3);
                        httpURLConnection3.setRequestProperty("Accept-Encoding", "gzip");
                        bufferedInputStream = new BufferedInputStream(httpURLConnection3.getInputStream());
                        contentLength = httpURLConnection3.getContentLength();
                        if (httpURLConnection3.getHeaderFields() == null) {
                        }
                        bufferedInputStream2 = new BufferedInputStream(httpURLConnection3.getInputStream());
                        bufferedInputStream = m68342a(map, bufferedInputStream2);
                        if (contentLength <= 0) {
                        }
                        if (length > 0) {
                        }
                        int i52 = contentLength + i4;
                        if (aVar != null) {
                        }
                        bArr = new byte[8192];
                        while (true) {
                            i = inputStream.read(bArr);
                            if (i == -1) {
                            }
                        }
                        if (aVar != null) {
                        }
                        C15320b.closeQuietly(fileOutputStream2);
                        C15320b.closeQuietly(inputStream);
                        httpURLConnection2.disconnect();
                        C15320b.closeQuietly(fileOutputStream);
                        if (file2 == null) {
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                    httpURLConnection = httpURLConnection3;
                    inputStream = null;
                    file2 = null;
                    fileOutputStream = null;
                    fileOutputStream2 = null;
                }
            } else {
                try {
                    fileOutputStream2 = new FileOutputStream(file, false);
                    length = -1;
                    C15100p.m68672b(httpURLConnection3);
                    httpURLConnection3.setRequestProperty("Accept-Encoding", "gzip");
                    bufferedInputStream = new BufferedInputStream(httpURLConnection3.getInputStream());
                    contentLength = httpURLConnection3.getContentLength();
                    if (httpURLConnection3.getHeaderFields() == null) {
                    }
                    bufferedInputStream2 = new BufferedInputStream(httpURLConnection3.getInputStream());
                    bufferedInputStream = m68342a(map, bufferedInputStream2);
                    if (contentLength <= 0) {
                    }
                    if (length > 0) {
                    }
                    int i522 = contentLength + i4;
                    if (aVar != null) {
                    }
                    bArr = new byte[8192];
                    while (true) {
                        i = inputStream.read(bArr);
                        if (i == -1) {
                        }
                    }
                    if (aVar != null) {
                    }
                    C15320b.closeQuietly(fileOutputStream2);
                    C15320b.closeQuietly(inputStream);
                    httpURLConnection2.disconnect();
                    C15320b.closeQuietly(fileOutputStream);
                    if (file2 == null) {
                    }
                } catch (Throwable th12) {
                    th = th12;
                    httpURLConnection = httpURLConnection3;
                    inputStream = null;
                    file2 = null;
                    fileOutputStream = null;
                    fileOutputStream2 = null;
                }
            }
        } catch (Throwable th13) {
            th = th13;
            httpURLConnection = null;
        }
        try {
            if (!(th instanceof IOException)) {
                throw th;
            }
            throw new IOException(th.getClass().getName() + SymbolExpUtil.SYMBOL_COLON + th.getMessage(), th);
        } finally {
            C15320b.closeQuietly(fileOutputStream2);
            C15320b.closeQuietly(inputStream);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            C15320b.closeQuietly(fileOutputStream);
            if (file2 != null) {
                file2.delete();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0008, code lost:
    
        continue;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static InputStream m68342a(Map<String, List<String>> map, InputStream inputStream) {
        List<String> value;
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (Constants.Protocol.CONTENT_ENCODING.equalsIgnoreCase(entry.getKey()) && (value = entry.getValue()) != null && !value.isEmpty()) {
                Iterator<String> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if ("gzip".equalsIgnoreCase(it.next())) {
                            try {
                                return new GZIPInputStream(inputStream);
                            } catch (IOException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
        }
        return inputStream;
    }
}
