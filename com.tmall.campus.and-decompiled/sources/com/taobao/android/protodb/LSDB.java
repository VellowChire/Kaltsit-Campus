package com.taobao.android.protodb;

import android.app.Application;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.alivfsadapter.utils.AVFSApplicationUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class LSDB extends NativeBridgedObject {
    private static final long MIN_AVAILABLE_STORAGE = 1073741824;
    private static final int SIZE_OF_BOOL = 1;
    private static final int SIZE_OF_DOUBLE = 8;
    private static final int SIZE_OF_FLOAT = 4;
    private static final int SIZE_OF_INT = 4;
    private static final int SIZE_OF_LONG = 8;
    private static final String TO_BE_CLEAR_TAG = ".clear";
    private final String path;
    private final int sdkVersion;
    private final String tag;
    private static final ConcurrentLinkedQueue<LSDB> sLSDBInstances = new ConcurrentLinkedQueue<>();
    private static volatile int loadedSdkVersion = -1;
    public static int COMPACT_LEVEL_MINOR = 0;
    public static int COMPACT_LEVEL_NORMAL = 1;
    public static int COMPACT_LEVEL_AGGRESSIVE = 2;

    @Keep
    private native boolean nativeClose();

    @Keep
    private native boolean nativeCompact();

    @Keep
    private native boolean nativeContains(String str);

    @Keep
    private native boolean nativeDelete(String str);

    @Keep
    private native byte[] nativeGetBinary(String str);

    @Keep
    private native boolean nativeGetBinaryToBuffer(String str, byte[] bArr, int i);

    @Keep
    private native int nativeGetDataSize(String str);

    @Keep
    private native boolean nativeInsert(String str, int i, byte[] bArr, int i2);

    @Keep
    private native String[] nativeKeyIterator(String str, String str2);

    @Keep
    private static native long nativeOpen(String str, Config config);

    public static LSDB open(String str, Config config) {
        Application application = AVFSApplicationUtils.getApplication();
        if (application == null) {
            throw new RuntimeException("Failed to get android context!");
        }
        return open(application, str, config);
    }

    public static LSDB open(Context context, String str, Config config) {
        int iTryLoadNativeLibrary = tryLoadNativeLibrary();
        if (iTryLoadNativeLibrary < 0) {
            return new LSDBDefaultImpl(context);
        }
        if (config == null) {
            config = new Config();
        }
        LSDB lsdbOpenInternal = openInternal(context.getFilesDir() + File.separator + "lsdb-" + str, config, iTryLoadNativeLibrary);
        return lsdbOpenInternal != null ? lsdbOpenInternal : new LSDBDefaultImpl(context);
    }

    public static void removeDB(String str) {
        Application application = AVFSApplicationUtils.getApplication();
        if (application == null) {
            throw new RuntimeException("Failed to get android context!");
        }
        File[] fileArrListFiles = new File(application.getFilesDir() + File.separator + "lsdb-" + str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
    }

    public static int tryLoadNativeLibrary() {
        if (loadedSdkVersion < 0 && NativeBridgedObject.loadNativeLibraryV4()) {
            loadedSdkVersion = 4;
        }
        return loadedSdkVersion;
    }

    public static void compactAll(int i) {
        java.util.Iterator<LSDB> it = sLSDBInstances.iterator();
        while (it.hasNext()) {
            it.next().forceCompact(i);
        }
    }

    public static void compactAll() {
        for (LSDB lsdb : sLSDBInstances) {
            File file = new File(lsdb.path);
            if (file.exists()) {
                long availableInternalMemorySize = getAvailableInternalMemorySize();
                long folderDirectFileSize = getFolderDirectFileSize(file);
                if (availableInternalMemorySize < 1073741824 && folderDirectFileSize > HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE) {
                    lsdb.forceCompact(COMPACT_LEVEL_AGGRESSIVE);
                } else if (folderDirectFileSize > 1073741824) {
                    lsdb.forceCompact(COMPACT_LEVEL_AGGRESSIVE);
                } else {
                    lsdb.forceCompact(COMPACT_LEVEL_NORMAL);
                }
            }
        }
    }

    public static long getAvailableInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    private static long getFolderDirectFileSize(File file) {
        long length = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                length += file2.length();
            }
        }
        return length;
    }

    private static LSDB openInternal(String str, Config config, int i) {
        File[] fileArrListFiles;
        if (new File(str, TO_BE_CLEAR_TAG).exists() && (fileArrListFiles = new File(str).listFiles()) != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        long jNativeOpen = nativeOpen(str, config);
        if (jNativeOpen == 0) {
            return null;
        }
        LSDB lsdb = new LSDB(jNativeOpen, str, i);
        sLSDBInstances.add(lsdb);
        return lsdb;
    }

    public LSDB(long j, String str, int i) {
        super(j);
        this.tag = "ProtoDB";
        this.path = str;
        this.sdkVersion = i;
    }

    public int getSdkVersion() {
        return this.sdkVersion;
    }

    public boolean contains(@NonNull Key key) {
        return nativeContains(key.getStringKey());
    }

    public int getDataSize(@NonNull Key key) {
        return nativeGetDataSize(key.getStringKey());
    }

    public Iterator<Key> keyIterator() {
        return new KeyIterator(nativeKeyIterator(null, null));
    }

    public Iterator<Key> keyIterator(@NonNull Key key, @NonNull Key key2) {
        return new KeyIterator(nativeKeyIterator(key.getStringKey(), key2.getStringKey()));
    }

    public String getString(@NonNull Key key) {
        byte[] bArrNativeGetBinary = nativeGetBinary(key.getStringKey());
        if (bArrNativeGetBinary == null || bArrNativeGetBinary.length <= 0) {
            return null;
        }
        return new String(bArrNativeGetBinary, Charset.forName("UTF-8"));
    }

    public int getInt(@NonNull Key key) {
        byte[] bArr = new byte[4];
        if (nativeGetBinaryToBuffer(key.getStringKey(), bArr, 4)) {
            return ByteBuffer.wrap(bArr).getInt();
        }
        return 0;
    }

    public long getLong(@NonNull Key key) {
        byte[] bArr = new byte[8];
        if (nativeGetBinaryToBuffer(key.getStringKey(), bArr, 8)) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return 0L;
    }

    public float getFloat(@NonNull Key key) {
        byte[] bArr = new byte[4];
        if (nativeGetBinaryToBuffer(key.getStringKey(), bArr, 4)) {
            return ByteBuffer.wrap(bArr).getFloat();
        }
        return 0.0f;
    }

    public double getDouble(@NonNull Key key) {
        byte[] bArr = new byte[8];
        if (nativeGetBinaryToBuffer(key.getStringKey(), bArr, 8)) {
            return ByteBuffer.wrap(bArr).getDouble();
        }
        return 0.0d;
    }

    public boolean getBool(@NonNull Key key) {
        byte[] bArr = new byte[1];
        return nativeGetBinaryToBuffer(key.getStringKey(), bArr, 1) && ByteBuffer.wrap(bArr).get() != 0;
    }

    public byte[] getBinary(@NonNull Key key) {
        return nativeGetBinary(key.getStringKey());
    }

    public boolean getBinaryToBuffer(@NonNull Key key, byte[] bArr) {
        return nativeGetBinaryToBuffer(key.getStringKey(), bArr, bArr.length);
    }

    public boolean insertString(@NonNull Key key, @NonNull String str) {
        if (str == null) {
            return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, null, 0);
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, bytes, bytes.length);
    }

    public boolean insertInt(@NonNull Key key, int i) {
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(4).putInt(i).array(), 4);
    }

    public boolean insertLong(@NonNull Key key, long j) {
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(8).putLong(j).array(), 8);
    }

    public boolean insertFloat(@NonNull Key key, float f) {
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(4).putFloat(f).array(), 4);
    }

    public boolean insertDouble(@NonNull Key key, double d) {
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(8).putDouble(d).array(), 8);
    }

    public boolean insertBool(@NonNull Key key, boolean z) {
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, new byte[]{z ? (byte) 1 : (byte) 0}, 1);
    }

    public boolean insertBinary(@NonNull Key key, byte[] bArr) {
        return nativeInsert(key.getStringKey(), Integer.MAX_VALUE, bArr, bArr != null ? bArr.length : 0);
    }

    public boolean insertBinary(@NonNull Key key, int i, byte[] bArr) {
        return nativeInsert(key.getStringKey(), i, bArr, bArr != null ? bArr.length : 0);
    }

    public boolean insertStream(@NonNull Key key, int i, InputStream inputStream) {
        if (inputStream != null) {
            try {
                int iAvailable = inputStream.available();
                byte[] bArr = new byte[iAvailable];
                if (inputStream.read(bArr, 0, inputStream.available()) == iAvailable) {
                    return insertBinary(key, i, bArr);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public boolean delete(@NonNull Key key) {
        return nativeDelete(key.getStringKey());
    }

    public boolean close() {
        sLSDBInstances.remove(this);
        return nativeClose();
    }

    public boolean forceCompact(int i) {
        if (i == COMPACT_LEVEL_NORMAL) {
            return nativeCompact();
        }
        if (i != COMPACT_LEVEL_AGGRESSIVE) {
            return true;
        }
        try {
            return new File(this.path, TO_BE_CLEAR_TAG).createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean downgradeOn32Bit(Context context) {
        if (Process.is64Bit()) {
            return false;
        }
        return Objects.equals(context.getSharedPreferences("BadTokenOrangeCommand", 0).getString("downgradeOn32Bit", "false"), "true");
    }
}
