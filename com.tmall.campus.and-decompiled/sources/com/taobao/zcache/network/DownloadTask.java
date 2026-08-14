package com.taobao.zcache.network;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.Error;
import com.taobao.zcache.IZCacheNetworkService;
import com.taobao.zcache.NetworkAdaptor;
import com.taobao.zcache.NetworkRequest;
import com.taobao.zcache.PackUpdateProgressCallback;
import com.taobao.zcache.ZCache;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DownloadTask implements Runnable, Comparable<DownloadTask> {
    public final String bizId;
    public final DownloadFinishedCallback callback;
    public File fileCache;
    public RandomAccessFile fileCacheAccess;
    public final HashMap<String, String> header;
    public ByteArrayOutputStream memoryCache;
    public final PackUpdateProgressCallback progressCallback;
    public final String tempFilePath;
    public final int timeout;
    public final String traceId;
    public final String url;
    public static final PriorityBlockingQueue<DownloadTask> waitingTasks = new PriorityBlockingQueue<>();
    public static final ExecutorService taskQueue = new ThreadPoolExecutor(1, 5, 3, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.taobao.zcache.network.DownloadTask.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ZCache.Download_" + runnable.hashCode());
        }
    }, new RejectedExecutionHandler() { // from class: com.taobao.zcache.network.DownloadTask.2
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            DownloadTask.waitingTasks.put((DownloadTask) runnable);
        }
    });
    public static boolean useCustomBizId = true;
    public static IZCacheNetworkService networkService = new DefaultNetworkService();
    public int retryCount = 0;
    public long bytesExpected = 0;

    public DownloadTask(String str, int i, String str2, HashMap<String, String> map, String str3, String str4, PackUpdateProgressCallback packUpdateProgressCallback, DownloadFinishedCallback downloadFinishedCallback) {
        this.url = str;
        this.timeout = i;
        this.tempFilePath = str2;
        this.header = map == null ? new HashMap<>() : map;
        this.traceId = str3;
        this.bizId = str4;
        this.progressCallback = packUpdateProgressCallback;
        this.callback = downloadFinishedCallback;
    }

    public static void sendRequest(@NonNull DownloadTask downloadTask) {
        taskQueue.execute(downloadTask);
    }

    public static String getCacheFile(@NonNull String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(ZCache.getContext().getCacheDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("ZCache");
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        String strMd5 = md5(str.getBytes());
        if (strMd5 == null) {
            strMd5 = "TEMP_FILE_" + System.currentTimeMillis();
        }
        return file + str2 + strMd5;
    }

    public static String md5(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append('0');
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(DownloadTask downloadTask) {
        return (this.tempFilePath == null ? 0 : 1) - (downloadTask.tempFilePath == null ? 0 : 1);
    }

    @Override // java.lang.Runnable
    public void run() {
        for (DownloadTask downloadTaskPoll = this; downloadTaskPoll != null; downloadTaskPoll = waitingTasks.poll()) {
            downloadTaskPoll.sendRequest();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0195 A[Catch: Exception -> 0x0198, PHI: r0
  0x0195: PHI (r0v10 java.io.ByteArrayOutputStream) = (r0v9 java.io.ByteArrayOutputStream), (r0v12 java.io.ByteArrayOutputStream) binds: [B:90:0x01a5, B:84:0x0193] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x0198, blocks: (B:83:0x018e, B:85:0x0195, B:89:0x01a0, B:46:0x00d4, B:47:0x00db, B:49:0x00e2, B:51:0x00e6, B:59:0x00f8, B:63:0x0102, B:58:0x00f5, B:66:0x0112, B:68:0x0117, B:70:0x0133, B:74:0x0170, B:73:0x013d, B:76:0x0177), top: B:118:0x00d4, inners: #4, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b5 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sendRequest() {
        long jAdjustContentRange;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        int statusCode;
        Error error;
        String str;
        int i = 8192;
        String str2 = "\" failed: ";
        if (this.tempFilePath != null) {
            String cacheFile = getCacheFile(this.url);
            try {
                prepareFileCache(cacheFile);
            } catch (IOException e) {
                closeFileCache();
                this.callback.onDownloadFinished(0, 0L, null, new Error(1002, "request prepare file cache \"" + cacheFile + "\" failed: " + e.toString()), null);
                return;
            }
        } else {
            this.memoryCache = new ByteArrayOutputStream(8192);
        }
        int i2 = 0;
        try {
            NetworkAdaptor networkAdaptorSendRequest = networkService.sendRequest(new NetworkRequest(this.url, this.timeout, this.header, this.traceId, this.bizId));
            int statusCode2 = networkAdaptorSendRequest.getStatusCode();
            Error error2 = networkAdaptorSendRequest.error;
            if (error2 != null) {
                requestFinished(0, null, error2, null);
                return;
            }
            String headerField = networkAdaptorSendRequest.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
            if (headerField != null) {
                try {
                    this.bytesExpected = Long.parseLong(headerField);
                } catch (NumberFormatException unused) {
                }
            }
            if (statusCode2 != 206 || this.fileCacheAccess == null) {
                if (statusCode2 == 416) {
                    closeFileCache();
                    File file = this.fileCache;
                    if (file != null) {
                        file.delete();
                    }
                    int i3 = this.retryCount + 1;
                    this.retryCount = i3;
                    if (i3 < 3) {
                        run();
                        return;
                    }
                } else if (statusCode2 != 200) {
                    requestFinished(statusCode2, null, null, null);
                    return;
                }
                jAdjustContentRange = 0;
            } else {
                jAdjustContentRange = adjustContentRange(networkAdaptorSendRequest.getHeaderField("Content-Range"));
            }
            InputStream inputStream = networkAdaptorSendRequest.getInputStream();
            Error error3 = networkAdaptorSendRequest.error;
            if (error3 != null) {
                requestFinished(statusCode2, null, error3, null);
                return;
            }
            if (inputStream == null) {
                requestFinished(statusCode2, null, new Error(-5, "Input stream null"), null);
                return;
            }
            byte[] bArr = new byte[8192];
            try {
                try {
                    try {
                        try {
                            long j = this.bytesExpected / 100;
                            long j2 = jAdjustContentRange + j;
                            while (true) {
                                int i4 = inputStream.read(bArr, i2, i);
                                if (i4 == -1) {
                                    break;
                                }
                                ByteArrayOutputStream byteArrayOutputStream2 = this.memoryCache;
                                if (byteArrayOutputStream2 == null) {
                                    this.fileCacheAccess.write(bArr, i2, i4);
                                } else {
                                    byteArrayOutputStream2.write(bArr, i2, i4);
                                }
                                jAdjustContentRange += (long) i4;
                                PackUpdateProgressCallback packUpdateProgressCallback = this.progressCallback;
                                if (packUpdateProgressCallback == null || jAdjustContentRange < j2) {
                                    str = str2;
                                } else {
                                    j2 = jAdjustContentRange + j;
                                    str = str2;
                                    packUpdateProgressCallback.progress(jAdjustContentRange, this.bytesExpected);
                                }
                                str2 = str;
                                i = 8192;
                                i2 = 0;
                            }
                            String str3 = str2;
                            ByteArrayOutputStream byteArrayOutputStream3 = this.memoryCache;
                            if (byteArrayOutputStream3 == null) {
                                closeFileCache();
                                File file2 = new File(this.tempFilePath);
                                file2.delete();
                                file2.getParentFile().mkdirs();
                                if (!this.fileCache.renameTo(file2)) {
                                    try {
                                        file2.createNewFile();
                                        copyFile(this.fileCache, file2);
                                    } catch (IOException e2) {
                                        networkAdaptorSendRequest.error = new Error(-8, "Rename \"" + this.fileCache.getPath() + "\" to \"" + this.tempFilePath + str3 + e2.toString());
                                    }
                                    this.fileCache.delete();
                                }
                                byteArray = null;
                            } else {
                                byteArray = byteArrayOutputStream3.toByteArray();
                            }
                        } catch (Exception unused2) {
                            networkAdaptorSendRequest.close();
                            byteArray = null;
                            Map<String, String> headerFields = networkAdaptorSendRequest.getHeaderFields();
                            statusCode = networkAdaptorSendRequest.getStatusCode();
                            error = networkAdaptorSendRequest.error;
                            if (error == null) {
                            }
                            requestFinished(statusCode, null, error, null);
                        }
                    } catch (OutOfMemoryError e3) {
                        networkAdaptorSendRequest.setExceptionError(-9, e3);
                        inputStream.close();
                        byteArrayOutputStream = this.memoryCache;
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        networkAdaptorSendRequest.close();
                        byteArray = null;
                        Map<String, String> headerFields2 = networkAdaptorSendRequest.getHeaderFields();
                        statusCode = networkAdaptorSendRequest.getStatusCode();
                        error = networkAdaptorSendRequest.error;
                        if (error == null) {
                        }
                        requestFinished(statusCode, null, error, null);
                    }
                } catch (Exception e4) {
                    networkAdaptorSendRequest.setExceptionError(-7, e4);
                    inputStream.close();
                    byteArrayOutputStream = this.memoryCache;
                    if (byteArrayOutputStream != null) {
                    }
                    networkAdaptorSendRequest.close();
                    byteArray = null;
                    Map<String, String> headerFields22 = networkAdaptorSendRequest.getHeaderFields();
                    statusCode = networkAdaptorSendRequest.getStatusCode();
                    error = networkAdaptorSendRequest.error;
                    if (error == null) {
                    }
                    requestFinished(statusCode, null, error, null);
                }
                Map<String, String> headerFields222 = networkAdaptorSendRequest.getHeaderFields();
                statusCode = networkAdaptorSendRequest.getStatusCode();
                error = networkAdaptorSendRequest.error;
                if (error == null || statusCode < 200 || statusCode >= 300) {
                    requestFinished(statusCode, null, error, null);
                } else {
                    requestFinished(statusCode, headerFields222, null, byteArray);
                }
            } finally {
                try {
                    inputStream.close();
                    ByteArrayOutputStream byteArrayOutputStream4 = this.memoryCache;
                    if (byteArrayOutputStream4 != null) {
                        byteArrayOutputStream4.close();
                    }
                } catch (Exception unused3) {
                }
                networkAdaptorSendRequest.close();
            }
        } catch (Exception e5) {
            requestFinished(0, null, new Error(-3, e5.toString()), null);
        }
    }

    public final void prepareFileCache(String str) throws IOException {
        File file = new File(str);
        this.fileCache = file;
        if (file.isDirectory()) {
            this.fileCache.delete();
        }
        if (!this.fileCache.exists()) {
            this.fileCache.createNewFile();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.fileCache, "rwd");
        this.fileCacheAccess = randomAccessFile;
        long length = randomAccessFile.length();
        if (length > 0) {
            this.fileCacheAccess.seek(length);
            this.header.put("Range", "bytes=" + length + "-");
        }
    }

    public final void requestFinished(int i, Map<String, String> map, Error error, byte[] bArr) {
        Error error2;
        closeFileCache();
        if (error != null) {
            error2 = new Error(1003, "request \"" + this.url + "\" failed: " + error.getCode() + ", " + error.getMessage());
        } else {
            error2 = error;
        }
        this.callback.onDownloadFinished(i, this.bytesExpected, map, error2, bArr);
    }

    public final long adjustContentRange(String str) {
        if (str == null || !str.startsWith("bytes")) {
            return 0L;
        }
        String[] strArrSplit = str.split("[ -/]]");
        if (strArrSplit.length != 4) {
            return 0L;
        }
        try {
            long j = Long.parseLong(strArrSplit[1]);
            this.fileCacheAccess.seek(j);
            return j;
        } catch (IOException unused) {
            return 0L;
        }
    }

    public final void copyFile(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    return;
                } else {
                    fileOutputStream.write(bArr, 0, i);
                }
            }
        } finally {
            fileInputStream.close();
            fileOutputStream.close();
        }
    }

    public final void closeFileCache() {
        RandomAccessFile randomAccessFile = this.fileCacheAccess;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
            this.fileCacheAccess = null;
        }
    }
}
