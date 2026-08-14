package com.kwad.sdk.core.imageloader.cache.disc.impl.ext;

import android.graphics.Bitmap;
import com.kwad.sdk.core.diskcache.p1109a.C14998a;
import com.kwad.sdk.core.imageloader.cache.disc.DiskCache;
import com.kwad.sdk.core.imageloader.cache.disc.naming.FileNameGenerator;
import com.kwad.sdk.core.imageloader.utils.C15063L;
import com.kwad.sdk.core.imageloader.utils.IoUtils;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public class LruDiskCache implements DiskCache {
    public static final int DEFAULT_BUFFER_SIZE = 32768;
    public static final Bitmap.CompressFormat DEFAULT_COMPRESS_FORMAT = Bitmap.CompressFormat.PNG;
    public static final int DEFAULT_COMPRESS_QUALITY = 100;
    private static final String ERROR_ARG_NEGATIVE = " argument must be positive number";
    private static final String ERROR_ARG_NULL = " argument must be not null";
    protected int bufferSize;
    protected C14998a cache;
    protected Bitmap.CompressFormat compressFormat;
    protected int compressQuality;
    protected final FileNameGenerator fileNameGenerator;
    private File reserveCacheDir;

    public LruDiskCache(File file, FileNameGenerator fileNameGenerator, long j) {
        this(file, null, fileNameGenerator, j, 0);
    }

    public LruDiskCache(File file, File file2, FileNameGenerator fileNameGenerator, long j, int i) throws IOException {
        this.bufferSize = 32768;
        this.compressFormat = DEFAULT_COMPRESS_FORMAT;
        this.compressQuality = 100;
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("cacheMaxSize argument must be positive number");
        }
        if (i < 0) {
            throw new IllegalArgumentException("cacheMaxFileCount argument must be positive number");
        }
        if (fileNameGenerator == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        long j2 = j == 0 ? LongCompanionObject.MAX_VALUE : j;
        i = i == 0 ? Integer.MAX_VALUE : i;
        this.reserveCacheDir = file2;
        this.fileNameGenerator = fileNameGenerator;
        initCache(file, file2, j2, i);
    }

    private void initCache(File file, File file2, long j, int i) throws IOException {
        try {
            this.cache = C14998a.m68287a(file, 1, 1, j, i);
        } catch (IOException e) {
            C15063L.m68545e(e);
            if (file2 != null) {
                initCache(file2, null, j, i);
            }
            if (this.cache == null) {
                throw e;
            }
        }
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public File getDirectory() {
        return this.cache.getDirectory();
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public File get(String str) throws Throwable {
        Throwable th;
        C14998a.c cVarM68303en;
        File fileM68324ev = null;
        try {
            cVarM68303en = this.cache.m68303en(getKey(str));
            if (cVarM68303en != null) {
                try {
                    try {
                        fileM68324ev = cVarM68303en.m68324ev(0);
                    } catch (IOException e) {
                        e = e;
                        C15063L.m68545e(e);
                        C15320b.closeQuietly(cVarM68303en);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly(cVarM68303en);
                    throw th;
                }
            }
            C15320b.closeQuietly(cVarM68303en);
            return fileM68324ev;
        } catch (IOException e2) {
            e = e2;
            cVarM68303en = null;
        } catch (Throwable th3) {
            th = th3;
            cVarM68303en = null;
            C15320b.closeQuietly(cVarM68303en);
            throw th;
        }
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public boolean save(String str, InputStream inputStream, IoUtils.CopyListener copyListener) {
        C14998a.a aVarM68304eo = this.cache.m68304eo(getKey(str));
        if (aVarM68304eo == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(aVarM68304eo.m68309es(0), this.bufferSize);
        try {
            boolean zCopyStream = IoUtils.copyStream(inputStream, bufferedOutputStream, copyListener, this.bufferSize);
            C15320b.closeQuietly(bufferedOutputStream);
            if (zCopyStream) {
                aVarM68304eo.commit();
            } else {
                aVarM68304eo.abort();
            }
            return zCopyStream;
        } catch (Throwable th) {
            C15320b.closeQuietly(bufferedOutputStream);
            aVarM68304eo.abort();
            throw th;
        }
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public boolean save(String str, Bitmap bitmap) {
        C14998a.a aVarM68304eo = this.cache.m68304eo(getKey(str));
        if (aVarM68304eo == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(aVarM68304eo.m68309es(0), this.bufferSize);
        try {
            boolean zCompress = bitmap.compress(this.compressFormat, this.compressQuality, bufferedOutputStream);
            if (zCompress) {
                aVarM68304eo.commit();
            } else {
                aVarM68304eo.abort();
            }
            return zCompress;
        } finally {
            C15320b.closeQuietly(bufferedOutputStream);
        }
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public boolean remove(String str) {
        try {
            return this.cache.remove(getKey(str));
        } catch (IOException e) {
            C15063L.m68545e(e);
            return false;
        }
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public void close() {
        C15320b.closeQuietly(this.cache);
        this.cache = null;
    }

    @Override // com.kwad.sdk.core.imageloader.cache.disc.DiskCache
    public void clear() {
        try {
            this.cache.delete();
        } catch (IOException e) {
            C15063L.m68545e(e);
        }
        try {
            initCache(this.cache.getDirectory(), this.reserveCacheDir, this.cache.getMaxSize(), this.cache.m68302Lr());
        } catch (IOException e2) {
            C15063L.m68545e(e2);
        }
    }

    private String getKey(String str) {
        return this.fileNameGenerator.generate(str);
    }

    public void setBufferSize(int i) {
        this.bufferSize = i;
    }

    public void setCompressFormat(Bitmap.CompressFormat compressFormat) {
        this.compressFormat = compressFormat;
    }

    public void setCompressQuality(int i) {
        this.compressQuality = i;
    }
}
