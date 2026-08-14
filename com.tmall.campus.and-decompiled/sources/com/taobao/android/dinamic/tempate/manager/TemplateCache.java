package com.taobao.android.dinamic.tempate.manager;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.taobao.android.dinamic.DRegisterCenter;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.log.DinamicLogThread;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.tempate.p1453db.FileCache;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class TemplateCache {
    private static final int BUFFER_SIZE = 8192;
    public static HttpLoader DEFAULT_HTTP_LOADER = new HttpLoader() { // from class: com.taobao.android.dinamic.tempate.manager.TemplateCache.4
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0079 A[Catch: IOException -> 0x007c, TRY_LEAVE, TryCatch #9 {IOException -> 0x007c, blocks: (B:39:0x0074, B:41:0x0079), top: B:53:0x0074 }] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:65:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
        @Override // com.taobao.android.dinamic.tempate.manager.TemplateCache.HttpLoader
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public byte[] loadUrl(String str) throws Throwable {
            InputStream inputStream;
            ByteArrayOutputStream byteArrayOutputStream;
            Throwable th;
            HttpURLConnection httpURLConnection;
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(12000);
                    httpURLConnection.connect();
                } catch (Exception unused) {
                    inputStream = null;
                    byteArrayOutputStream = inputStream;
                } catch (Throwable th2) {
                    byteArrayOutputStream = 0;
                    th = th2;
                    inputStream = null;
                }
            } catch (Exception unused2) {
                httpURLConnection = null;
                inputStream = null;
            } catch (Throwable th3) {
                inputStream = null;
                byteArrayOutputStream = 0;
                th = th3;
                httpURLConnection = null;
            }
            if (httpURLConnection.getResponseCode() == 200) {
                inputStream = httpURLConnection.getInputStream();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(4096);
                } catch (Exception unused3) {
                    byteArrayOutputStream = 0;
                } catch (Throwable th4) {
                    byteArrayOutputStream = 0;
                    th = th4;
                }
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException unused4) {
                            }
                        }
                    }
                    byteArrayOutputStream.close();
                    inputStream.close();
                } catch (Exception unused5) {
                    if (byteArrayOutputStream != 0) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    if (byteArrayOutputStream != 0) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (byteArrayOutputStream != 0) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException unused6) {
                            if (httpURLConnection == null) {
                                httpURLConnection.disconnect();
                                throw th;
                            }
                            throw th;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection == null) {
                    }
                }
                httpURLConnection.disconnect();
                if (byteArrayOutputStream != 0) {
                    return byteArrayOutputStream.toByteArray();
                }
                return null;
            }
            httpURLConnection.disconnect();
            return null;
            if (byteArrayOutputStream != 0) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused7) {
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            if (byteArrayOutputStream != 0) {
            }
        }
    };
    private static final int MAX_BUFFER_SIZE = 2147483639;
    private static final String TAG = "TemplateCache";
    protected final Context context;
    protected final String dbName;
    protected FileCache fileCache;
    protected final long fileCapacity;
    protected HttpLoader httpLoader;
    protected LruCache<String, byte[]> memCache;
    protected final int memCacheSize;
    private String moduleName;
    protected final File rootDir;
    protected final String rootDirName;
    protected final boolean useTemplateIdAsFileName;

    public interface HttpLoader {
        byte[] loadUrl(String str);
    }

    private TemplateCache(Builder builder) {
        this.httpLoader = DEFAULT_HTTP_LOADER;
        this.rootDirName = builder.rootDirName;
        Context context = builder.context;
        this.context = context;
        String str = builder.dbName;
        this.dbName = str;
        int i = builder.memCacheSize;
        this.memCacheSize = i;
        long j = builder.fileCapacity;
        this.fileCapacity = j;
        this.useTemplateIdAsFileName = builder.useTemplateIdAsFileName;
        this.moduleName = builder.moduleName;
        File fileCreateRootDir = createRootDir();
        this.rootDir = fileCreateRootDir;
        this.memCache = new LruCache<>(i);
        this.fileCache = new FileCache(context, fileCreateRootDir, str, j);
    }

    public void updateMemCacheSize(int i) {
        this.memCache = new LruCache<>(i);
    }

    public byte[] getTemplateById(DinamicTemplate dinamicTemplate, String str, String str2, TemplatePerfInfo templatePerfInfo) {
        byte[] bArrFetchTemplateFromMemory = fetchTemplateFromMemory(str, templatePerfInfo);
        if (bArrFetchTemplateFromMemory != null) {
            return bArrFetchTemplateFromMemory;
        }
        try {
            bArrFetchTemplateFromMemory = fetchTemplateFromDisk(str, templatePerfInfo);
        } catch (IOException unused) {
        }
        return bArrFetchTemplateFromMemory != null ? bArrFetchTemplateFromMemory : fetchTemplateFromRemote(dinamicTemplate, str, str2, templatePerfInfo);
    }

    public synchronized void clearMemCache() {
        this.memCache.evictAll();
    }

    public synchronized void clearFileCache() {
        FileCache.deleteFiles(this.context, this.rootDir, this.dbName);
        this.fileCache = new FileCache(this.context, this.rootDir, this.dbName, this.fileCapacity);
        AppCacheCleaner.deleteCache(this.context);
    }

    public byte[] fetchTemplateFromMemory(String str, TemplatePerfInfo templatePerfInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArr = this.memCache.get(str);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        templatePerfInfo.phase = 1;
        templatePerfInfo.memCostTimeMillis = jCurrentTimeMillis2 - jCurrentTimeMillis;
        Log.d(TAG, "[getTemplateById #" + str + "] get template from memory.");
        return bArr;
    }

    public byte[] fetchTemplateFromDisk(String str, TemplatePerfInfo templatePerfInfo) throws IOException {
        byte[] templateFromFile;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileCache.CacheEntry cacheEntryLookup = this.fileCache.lookup(str);
        if (cacheEntryLookup != null) {
            templateFromFile = readTemplateFromFile(cacheEntryLookup.cacheFile);
            if (templateFromFile != null && templateFromFile.length > 0) {
                Log.d(TAG, "[getTemplateById #" + str + "] get template from file.");
                this.memCache.put(str, templateFromFile);
            }
        } else {
            templateFromFile = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        templatePerfInfo.phase = 2;
        templatePerfInfo.fileCostTimeMillis = jCurrentTimeMillis2 - jCurrentTimeMillis;
        return templateFromFile;
    }

    private byte[] fetchTemplateFromRemote(final DinamicTemplate dinamicTemplate, final String str, final String str2, final TemplatePerfInfo templatePerfInfo) {
        long jNanoTime = System.nanoTime();
        final byte[] bArrLoadUrl = this.httpLoader.loadUrl(str2);
        long jNanoTime2 = System.nanoTime();
        templatePerfInfo.phase = 3;
        templatePerfInfo.networkCostTimeMillis = jNanoTime2 - jNanoTime;
        logDownloadTemplate(templatePerfInfo, dinamicTemplate, bArrLoadUrl != null);
        if (bArrLoadUrl != null) {
            this.memCache.put(str, bArrLoadUrl);
            Log.d(TAG, "[getTemplateById #" + str + "] get template from server.");
            new AsyncTask<Void, Void, Void>() { // from class: com.taobao.android.dinamic.tempate.manager.TemplateCache.1
                @Override // android.os.AsyncTask
                public Void doInBackground(Void... voidArr) {
                    String lastPathSegment;
                    if (TemplateCache.this.useTemplateIdAsFileName) {
                        lastPathSegment = str;
                    } else {
                        lastPathSegment = Uri.parse(Uri.decode(str2)).getLastPathSegment();
                    }
                    synchronized (TemplateCache.class) {
                        File file = new File(TemplateCache.this.rootDir, lastPathSegment);
                        if (file.exists()) {
                            return null;
                        }
                        TemplateCache.this.writeTemplateToFile(bArrLoadUrl, file, dinamicTemplate, templatePerfInfo.module);
                        if (file.isFile() && file.length() > 0) {
                            try {
                                TemplateCache.this.fileCache.store(str, file);
                            } catch (Throwable th) {
                                Log.e(TemplateCache.TAG, "File cache store exception", th);
                            }
                        }
                        return null;
                    }
                }
            }.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
            return bArrLoadUrl;
        }
        Log.d(TAG, "[getTemplateById #" + str + "] template from server is null.");
        return null;
    }

    private void logDownloadTemplate(final TemplatePerfInfo templatePerfInfo, final DinamicTemplate dinamicTemplate, final boolean z) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.tempate.manager.TemplateCache.2
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "download template=" + dinamicTemplate + (templatePerfInfo.networkCostTimeMillis / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackDownloadTemplate(templatePerfInfo.module, dinamicTemplate, z, null, r0.networkCostTimeMillis / 1000000.0d);
            }
        });
    }

    public byte[] readTemplateFromFile(File file) throws IOException {
        return readAllBytes(file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r8 != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        return java.util.Arrays.copyOf(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] readAllBytes(File file) throws IOException {
        int i;
        long length = file.length();
        if (length > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        int iMax = (int) length;
        byte[] bArrCopyOf = new byte[iMax];
        int i2 = 0;
        while (true) {
            int i3 = fileInputStream.read(bArrCopyOf, i2, iMax - i2);
            if (i3 > 0) {
                i2 += i3;
            } else {
                if (i3 < 0 || (i = fileInputStream.read()) < 0) {
                    break;
                }
                if (iMax <= MAX_BUFFER_SIZE - iMax) {
                    iMax = Math.max(iMax << 1, 8192);
                } else {
                    if (iMax == MAX_BUFFER_SIZE) {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                    iMax = MAX_BUFFER_SIZE;
                }
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, iMax);
                bArrCopyOf[i2] = (byte) i;
                i2++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File writeTemplateToFile(byte[] bArr, File file, DinamicTemplate dinamicTemplate, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        File file2 = file;
        long jNanoTime = System.nanoTime();
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                try {
                    bufferedOutputStream.write(bArr);
                    logWriteTemplate(str, dinamicTemplate, true, System.nanoTime() - jNanoTime);
                } catch (Exception unused) {
                    if (file2 != null) {
                        file.delete();
                        file2 = null;
                    }
                    logWriteTemplate(str, dinamicTemplate, false, System.nanoTime() - jNanoTime);
                    if (bufferedOutputStream != null) {
                    }
                    return file2;
                }
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            bufferedOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedOutputStream2 != null) {
            }
            throw th;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException unused4) {
        }
        return file2;
    }

    private void logWriteTemplate(final String str, final DinamicTemplate dinamicTemplate, final boolean z, final long j) {
        if (DRegisterCenter.shareCenter().getPerformMonitor() == null || !DinamicLogThread.checkInit()) {
            return;
        }
        DinamicLogThread.threadHandler.postTask(new Runnable() { // from class: com.taobao.android.dinamic.tempate.manager.TemplateCache.3
            @Override // java.lang.Runnable
            public void run() {
                if (Dinamic.isDebugable()) {
                    DinamicLog.m78462d(Dinamic.TAG, "write template=" + dinamicTemplate + (j / 1000000.0d));
                }
                DRegisterCenter.shareCenter().getPerformMonitor().trackWriteTemplate(str, dinamicTemplate, z, null, j / 1000000.0d);
            }
        });
    }

    private File createRootDir() {
        File availableParentDir;
        if (this.context == null || (availableParentDir = getAvailableParentDir()) == null) {
            return null;
        }
        File file = new File(availableParentDir, this.rootDirName);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public File getRootDir() {
        return this.rootDir;
    }

    private File getAvailableParentDir() {
        File filesDir = this.context.getFilesDir();
        if (filesDir != null && filesDir.canWrite()) {
            return filesDir;
        }
        File cacheDir = this.context.getCacheDir();
        if (cacheDir != null && cacheDir.canWrite()) {
            return cacheDir;
        }
        if (DXConfigCenter.fixSecurity()) {
            DXError dXError = new DXError(this.moduleName);
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ROUTER, DXMonitorConstant.DX_TEMPLATE_CACHE_ERROR, 200017);
            dXErrorInfo.reason = "module " + this.moduleName;
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
        }
        return null;
    }

    public static class AppCacheCleaner {
        private AppCacheCleaner() {
        }

        public static void deleteCache(Context context) {
            try {
                File cacheDir = context.getCacheDir();
                if (cacheDir == null || !cacheDir.isDirectory()) {
                    return;
                }
                deleteDir(cacheDir);
            } catch (Exception unused) {
            }
        }

        private static boolean deleteDir(File file) {
            String[] list;
            if (file != null && file.isDirectory() && (list = file.list()) != null) {
                for (String str : list) {
                    if (!deleteDir(new File(file, str))) {
                        return false;
                    }
                }
            }
            return file != null && file.delete();
        }
    }

    public static final class Builder {
        private Context context;
        private String dbName;
        private String moduleName;
        private String rootDirName;
        private int memCacheSize = 8;
        private long fileCapacity = 4194304;
        private boolean useTemplateIdAsFileName = true;

        public TemplateCache build() {
            if (TextUtils.isEmpty(this.rootDirName) || TextUtils.isEmpty(this.dbName)) {
                throw new IllegalArgumentException();
            }
            return new TemplateCache(this);
        }

        public Builder withContext(Context context) {
            this.context = context;
            return this;
        }

        public Builder withRootDirName(String str) {
            this.rootDirName = str;
            return this;
        }

        public Builder withModuleName(String str) {
            this.moduleName = str;
            return this;
        }

        public Builder withDbName(String str) {
            this.dbName = str;
            return this;
        }

        public Builder withMemCacheSize(int i) {
            this.memCacheSize = i;
            return this;
        }

        public Builder withFileCapacity(long j) {
            this.fileCapacity = j;
            return this;
        }

        public Builder withUseTemplateIdAsFileName(boolean z) {
            this.useTemplateIdAsFileName = z;
            return this;
        }
    }
}
