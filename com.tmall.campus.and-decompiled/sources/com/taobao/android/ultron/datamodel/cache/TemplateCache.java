package com.taobao.android.ultron.datamodel.cache;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.ultron.datamodel.cache.p1466db.FileCache;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TemplateCache {
    private static final int BUFFER_SIZE = 8192;
    private static final int MAX_BUFFER_SIZE = 2147483639;
    private static final String TAG = "TemplateCache";
    protected final Context context;
    protected final String dbName;
    protected FileCache fileCache;
    protected final long fileCapacity;
    protected final int memCacheSize;
    protected final File rootDir;
    protected final String rootDirName;
    protected final boolean useTemplateIdAsFileName;

    private TemplateCache(Builder builder) {
        this.rootDirName = builder.rootDirName;
        Context context = builder.context;
        this.context = context;
        String str = builder.dbName;
        this.dbName = str;
        this.memCacheSize = builder.memCacheSize;
        long j = builder.fileCapacity;
        this.fileCapacity = j;
        this.useTemplateIdAsFileName = builder.useTemplateIdAsFileName;
        File fileCreateRootDir = createRootDir();
        this.rootDir = fileCreateRootDir;
        this.fileCache = new FileCache(context, fileCreateRootDir, str, j);
    }

    public List<String> getTemplateIds() {
        ArrayList arrayList = new ArrayList();
        List<FileCache.CacheEntry> all = this.fileCache.getAll();
        if (all != null && all.size() != 0) {
            Iterator<FileCache.CacheEntry> it = all.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().tag);
            }
        }
        return arrayList;
    }

    public synchronized void delTemplateById(String str) {
        this.fileCache.del(str);
    }

    public byte[] fetchTemplate(String str) {
        FileCache.CacheEntry cacheEntryLookup = this.fileCache.lookup(str);
        if (cacheEntryLookup == null) {
            return null;
        }
        byte[] templateFromFile = readTemplateFromFile(cacheEntryLookup.cacheFile);
        if (templateFromFile == null || templateFromFile.length <= 0) {
            return templateFromFile;
        }
        Log.d(TAG, "[getTemplateById #" + str + "] get template from file.");
        return templateFromFile;
    }

    public byte[] readTemplateFromFile(File file) {
        try {
            return readAllBytes(file);
        } catch (IOException e) {
            Log.e(TAG, "Read all bytes exception:", e);
            return null;
        }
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

    public void saveTemplate(final String str, final byte[] bArr) {
        if (bArr == null) {
            Log.d(TAG, "[getTemplateById #" + str + "] template from server is null.");
            return;
        }
        new AsyncTask<Void, Void, Void>() { // from class: com.taobao.android.ultron.datamodel.cache.TemplateCache.1
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                String str2 = str;
                synchronized (TemplateCache.class) {
                    File file = new File(TemplateCache.this.rootDir, str2);
                    if (file.exists()) {
                        return null;
                    }
                    TemplateCache.this.writeTemplateToFile(bArr, file);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0013: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:8:0x0013 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File writeTemplateToFile(byte[] bArr, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        OutputStream outputStream;
        OutputStream outputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bufferedOutputStream.write(bArr);
                } catch (Exception unused) {
                    if (file != null) {
                        file.delete();
                        file = null;
                    }
                    if (bufferedOutputStream != null) {
                    }
                    return file;
                }
            } catch (Throwable th) {
                th = th;
                outputStream2 = outputStream;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            bufferedOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (outputStream2 != null) {
            }
            throw th;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException unused4) {
        }
        return file;
    }

    private File createRootDir() {
        File availableParentDir = getAvailableParentDir();
        if (availableParentDir == null) {
            return null;
        }
        File file = new File(availableParentDir, this.rootDirName);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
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
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                File externalFilesDir = this.context.getExternalFilesDir(null);
                if (externalFilesDir != null && externalFilesDir.canWrite()) {
                    return externalFilesDir;
                }
                File externalCacheDir = this.context.getExternalCacheDir();
                if (externalCacheDir != null) {
                    if (externalCacheDir.canWrite()) {
                        return externalCacheDir;
                    }
                }
            } catch (Exception e) {
                Log.e(TAG, "get external files dir exception", e);
            }
        }
        return null;
    }

    public static final class Builder {
        private Context context;
        private String dbName;
        private String rootDirName;
        private int memCacheSize = 8;
        private long fileCapacity = 4194304;
        private boolean useTemplateIdAsFileName = true;

        public TemplateCache build() {
            if (this.context == null || TextUtils.isEmpty(this.rootDirName) || TextUtils.isEmpty(this.dbName)) {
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
