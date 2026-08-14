package android.taobao.windvane.cache;

import android.os.Process;
import android.taobao.windvane.file.FileAccesser;
import android.taobao.windvane.file.NotEnoughSpace;
import android.taobao.windvane.util.TaoLog;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class WVFileCache {
    public static String TAG = "WVFileCache";
    public String baseDirPath;
    public FileChannel fInfoChannel;
    public RandomAccessFile fInfoOs;
    public String infoDirPath;
    public int maxCapacity;
    public boolean sdcard;
    public Map<String, WVFileInfo> storedFile = Collections.synchronizedMap(new FixedSizeLinkedHashMap());
    public boolean isNoSpaceClear = true;
    public boolean isInit = false;

    public WVFileCache(String str, String str2, int i, boolean z) {
        this.baseDirPath = str;
        this.infoDirPath = str2;
        this.maxCapacity = i;
        this.sdcard = z;
    }

    public String getDirPath() {
        return this.baseDirPath;
    }

    public final void setCapacity(int i) {
        if (this.storedFile.size() > i) {
            onFileOverflow();
        }
    }

    public void finalize() throws Throwable {
        RandomAccessFile randomAccessFile = this.fInfoOs;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        FileChannel fileChannel = this.fInfoChannel;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        super.finalize();
    }

    public synchronized boolean init() {
        if (!this.isInit) {
            File file = new File(this.infoDirPath, "wv_web_info.dat");
            if (!file.exists()) {
                new File(this.infoDirPath).mkdirs();
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    TaoLog.m19e(TAG, "init createNewFile:" + e.getMessage());
                    return false;
                }
            }
            new File(this.baseDirPath).mkdirs();
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file.getAbsolutePath(), "rw");
                this.fInfoOs = randomAccessFile;
                if (this.fInfoChannel == null) {
                    this.fInfoChannel = randomAccessFile.getChannel();
                }
                if (TaoLog.getLogStatus()) {
                    TaoLog.m17d(TAG, "lock success process is " + Process.myPid());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!collectFiles()) {
                    return false;
                }
                if (TaoLog.getLogStatus()) {
                    TaoLog.m17d(TAG, "init time cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                this.isInit = true;
                setCapacity(this.maxCapacity);
                if (this.storedFile.size() == 0) {
                    clear();
                }
            } catch (Exception e2) {
                TaoLog.m19e(TAG, "init fInfoOs RandomAccessFile:" + e2.getMessage());
                return false;
            }
        }
        return true;
    }

    public boolean write(WVFileInfo wVFileInfo, ByteBuffer byteBuffer) throws Throwable {
        String str;
        boolean zWrite;
        if (wVFileInfo != null && (str = wVFileInfo.fileName) != null) {
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d(TAG, "write:" + str);
            }
            if (this.isInit) {
                File file = new File(this.baseDirPath, str);
                try {
                    zWrite = FileAccesser.write(file, byteBuffer);
                } catch (NotEnoughSpace e) {
                    TaoLog.m19e(TAG, "write error. fileName=" + str + ". NotEnoughSpace: " + e.getMessage());
                    if (this.isNoSpaceClear) {
                        clear();
                        try {
                            zWrite = FileAccesser.write(file, byteBuffer);
                        } catch (NotEnoughSpace e2) {
                            e2.printStackTrace();
                        }
                    }
                    return false;
                }
                if (zWrite) {
                    WVFileInfo wVFileInfo2 = this.storedFile.get(str);
                    if (wVFileInfo2 != null) {
                        TaoLog.m17d(TAG, "writed success, file exist");
                        wVFileInfo.pos = wVFileInfo2.pos;
                        this.storedFile.put(str, WVFileInfoParser.updateFileInfo(2, wVFileInfo, this.fInfoChannel).convertToFileInfo());
                        return true;
                    }
                    TaoLog.m17d(TAG, "writed success, file do not exist");
                    this.storedFile.put(str, WVFileInfoParser.updateFileInfo(4, wVFileInfo, this.fInfoChannel).convertToFileInfo());
                    return true;
                }
            }
        }
        return false;
    }

    public boolean delete(String str) {
        WVFileInfo wVFileInfo;
        if (this.isInit && str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(this.baseDirPath, str);
            zDelete = file.isFile() ? file.delete() : false;
            if ((zDelete || !file.exists()) && (wVFileInfo = this.storedFile.get(str)) != null) {
                TaoLog.m17d(TAG, "delete success");
                WVFileInfoParser.updateFileInfo(3, wVFileInfo, this.fInfoChannel);
                this.storedFile.remove(str);
                if (!TaoLog.getLogStatus()) {
                    return true;
                }
                TaoLog.m17d(TAG, "delete time cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return true;
            }
        }
        return zDelete;
    }

    public boolean clear() {
        String[] list;
        if (!this.isInit || (list = new File(this.baseDirPath).list()) == null) {
            return false;
        }
        boolean zDelete = true;
        for (String str : list) {
            zDelete &= delete(str);
        }
        return zDelete;
    }

    public final void onFileOverflow() {
        TaoLog.m17d(TAG, "onFileOverflow");
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<String, WVFileInfo>> setEntrySet = this.storedFile.entrySet();
        int size = this.storedFile.size();
        for (Map.Entry<String, WVFileInfo> entry : setEntrySet) {
            if (size < this.maxCapacity) {
                break;
            }
            WVFileInfo value = entry.getValue();
            if (value != null) {
                arrayList.add(value);
            }
            size--;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            delete(((WVFileInfo) it.next()).fileName);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean collectFiles() {
        byte[] bArrArray;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) this.fInfoChannel.size());
            this.fInfoChannel.read(byteBufferAllocate);
            bArrArray = byteBufferAllocate.array();
        } catch (IOException e) {
            TaoLog.m19e(TAG, "collectFiles fInfoChannel.read error:" + e.getMessage());
            bArrArray = null;
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d(TAG, "collectFiles read fileinfo:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (bArrArray == null) {
            return false;
        }
        TaoLog.m17d("collectFiles", "read fileinfo success");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 60;
        boolean z = false;
        int i2 = 0;
        while (i < bArrArray.length) {
            if (bArrArray[i] == 10) {
                int i3 = i - i2;
                WVFileInfo fileInfo = WVFileInfoParser.getFileInfo(bArrArray, i2, i3);
                if (fileInfo != null) {
                    String str = fileInfo.fileName;
                    if (this.storedFile.containsKey(str)) {
                        z = true;
                    } else {
                        fileInfo.pos = byteArrayOutputStream.size();
                        this.storedFile.put(str, fileInfo);
                        byteArrayOutputStream.write(bArrArray, i2, i3 + 1);
                    }
                    i2 = i + 1;
                    i += 60;
                }
            }
            i++;
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d(TAG, "parse fileinfo:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (z) {
            try {
                this.fInfoChannel.truncate(0L);
                this.fInfoChannel.position(0L);
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                byteBufferWrap.position(0);
                this.fInfoChannel.write(byteBufferWrap);
            } catch (IOException e2) {
                TaoLog.m19e(TAG, "collectFiles fInfoChannel.write error:" + e2.getMessage());
            }
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d(TAG, "write fileinfo:" + (System.currentTimeMillis() - jCurrentTimeMillis3));
        }
        return true;
    }

    public class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
        private static final long serialVersionUID = 1;

        public FixedSizeLinkedHashMap() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            if (size() <= WVFileCache.this.maxCapacity) {
                return false;
            }
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d(WVFileCache.TAG, "removeEldestEntry, size:" + size() + TextNode.PADDING_TEXT + entry.getKey());
            }
            V value = entry.getValue();
            if (!(value instanceof WVFileInfo)) {
                return true;
            }
            WVFileInfo wVFileInfo = (WVFileInfo) value;
            if (!FileAccesser.deleteFile(new File(WVFileCache.this.baseDirPath, wVFileInfo.fileName))) {
                return true;
            }
            WVFileInfoParser.updateFileInfo(3, wVFileInfo, WVFileCache.this.fInfoChannel);
            return true;
        }
    }
}
