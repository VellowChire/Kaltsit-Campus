package p007cj.mobile.adsdk.lib.utils.p011ot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Process;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile._ib;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public class LruDiskUtils {
    public static final String CACHE_CONFIG_KEY = "fw_sdk_config_for_policy";
    private static final int MAX_COUNT = Integer.MAX_VALUE;
    private static final int MAX_SIZE = 50000000;
    public static final int TIME_DAY = 86400;
    public static final int TIME_HOUR = 3600;
    private static final String TMP_FILE = ".tmp";
    private static final Map<String, LruDiskUtils> mInstanceMap = new HashMap();
    private C1977_a mCache;
    private final Map<String, C1978_b> transactionMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils.ot.LruDiskUtils$_a */
    public class C1977_a {

        /* JADX INFO: renamed from: _a */
        public final AtomicLong f2675_a;

        /* JADX INFO: renamed from: _b */
        public final AtomicInteger f2676_b;

        /* JADX INFO: renamed from: _c */
        public final long f2677_c;

        /* JADX INFO: renamed from: _d */
        public final int f2678_d;

        /* JADX INFO: renamed from: _e */
        public final Map<File, Long> f2679_e;

        /* JADX INFO: renamed from: _f */
        public File f2680_f;

        /* JADX INFO: renamed from: _g */
        public AtomicBoolean f2681_g;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils.ot.LruDiskUtils$_a$_a */
        public class _a implements Runnable {
            public _a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                File[] fileArrListFiles = C1977_a.this.f2680_f.listFiles();
                if (fileArrListFiles != null) {
                    int length = 0;
                    int i = 0;
                    for (File file : fileArrListFiles) {
                        if (file.getName().endsWith(".tmp")) {
                            file.delete();
                        } else {
                            C1977_a.this.getClass();
                            length = (int) (file.length() + ((long) length));
                            i++;
                            C1977_a.this.f2679_e.put(file, Long.valueOf(file.lastModified()));
                        }
                    }
                    C1977_a.this.f2675_a.set(length);
                    C1977_a.this.f2676_b.set(i);
                }
                try {
                    C1977_a.this.f2681_g.set(true);
                } catch (Exception unused) {
                }
            }
        }

        public C1977_a(File file, long j, int i) {
            this.f2679_e = Collections.synchronizedMap(new HashMap());
            this.f2681_g = new AtomicBoolean();
            this.f2680_f = file;
            this.f2677_c = j;
            this.f2678_d = i;
            this.f2675_a = new AtomicLong();
            this.f2676_b = new AtomicInteger();
            m1233_a();
        }

        public /* synthetic */ C1977_a(File file, long j, int i, int i2) {
            this(file, j, i);
        }

        /* JADX INFO: renamed from: _a */
        public static void m1232_a(C1977_a c1977_a, File file) {
            int iAddAndGet = c1977_a.f2676_b.get();
            while (iAddAndGet + 1 > c1977_a.f2678_d) {
                c1977_a.f2675_a.addAndGet(-c1977_a.m1234_b());
                iAddAndGet = c1977_a.f2676_b.addAndGet(-1);
            }
            c1977_a.f2676_b.addAndGet(1);
            long length = file.length();
            long jAddAndGet = c1977_a.f2675_a.get();
            while (jAddAndGet + length > c1977_a.f2677_c) {
                jAddAndGet = c1977_a.f2675_a.addAndGet(-c1977_a.m1234_b());
            }
            c1977_a.f2675_a.addAndGet(length);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            file.setLastModified(jCurrentTimeMillis);
            c1977_a.f2679_e.put(file, lValueOf);
        }

        /* JADX INFO: renamed from: _a */
        public final void m1233_a() {
            C1976_d.m1230_b(new _a());
        }

        /* JADX INFO: renamed from: _b */
        public final long m1234_b() {
            File key;
            if (this.f2679_e.isEmpty()) {
                return 0L;
            }
            Set<Map.Entry<File, Long>> setEntrySet = this.f2679_e.entrySet();
            synchronized (this.f2679_e) {
                try {
                    key = null;
                    Long value = null;
                    for (Map.Entry<File, Long> entry : setEntrySet) {
                        if (key == null) {
                            key = entry.getKey();
                            value = entry.getValue();
                        } else {
                            Long value2 = entry.getValue();
                            if (value2.longValue() < value.longValue()) {
                                key = entry.getKey();
                                value = value2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            long length = key.length();
            if (key.delete()) {
                this.f2679_e.remove(key);
            }
            return length;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils.ot.LruDiskUtils$_b */
    public class C1978_b {

        /* JADX INFO: renamed from: _a */
        public File f2683_a;

        /* JADX INFO: renamed from: _b */
        public File f2684_b;

        /* JADX INFO: renamed from: _c */
        public boolean f2685_c;

        /* JADX INFO: renamed from: _d */
        public boolean f2686_d = false;

        public C1978_b(String str) {
            this.f2685_c = false;
            File file = new File(LruDiskUtils.this.mCache.f2680_f, str + ".tmp");
            this.f2683_a = file;
            if (file.exists()) {
                this.f2685_c = true;
            }
            this.f2684_b = new File(LruDiskUtils.this.mCache.f2680_f, str);
        }

        /* JADX INFO: renamed from: _a */
        public final File m1235_a() {
            synchronized (LruDiskUtils.this.transactionMap) {
                try {
                    if (this.f2686_d || this.f2685_c || this.f2684_b.exists() || !this.f2683_a.renameTo(this.f2684_b) || !this.f2684_b.exists()) {
                        LruDiskUtils.this.transactionMap.remove(this.f2684_b.getAbsolutePath());
                        return null;
                    }
                    this.f2686_d = true;
                    C1977_a.m1232_a(LruDiskUtils.this.mCache, this.f2684_b);
                    return this.f2684_b;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: _b */
        public final void m1236_b() {
            synchronized (LruDiskUtils.this.transactionMap) {
                try {
                    if (!this.f2685_c) {
                        this.f2683_a.deleteOnExit();
                        if (!this.f2686_d) {
                            this.f2684_b.deleteOnExit();
                        }
                    }
                    LruDiskUtils.this.transactionMap.remove(this.f2684_b.getAbsolutePath());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils.ot.LruDiskUtils$_c */
    public static class C1979_c {
        /* JADX INFO: renamed from: _a */
        public static boolean m1237_a(byte[] bArr) {
            String[] strArr;
            if (bArr == null || bArr.length <= 15 || bArr[13] != 45) {
                strArr = null;
            } else {
                int i = 0;
                while (true) {
                    if (i >= bArr.length) {
                        break;
                    }
                    if (bArr[i] != 32) {
                        i++;
                    } else if (i > 14) {
                        String str = new String(m1238_a(bArr, 0, 13));
                        int i2 = 0;
                        while (true) {
                            if (i2 >= bArr.length) {
                                i2 = -1;
                                break;
                            }
                            if (bArr[i2] == 32) {
                                break;
                            }
                            i2++;
                        }
                        strArr = new String[]{str, new String(m1238_a(bArr, 14, i2))};
                    }
                }
                strArr = null;
            }
            if (strArr != null && strArr.length == 2) {
                String strSubstring = strArr[0];
                while (strSubstring.startsWith("0")) {
                    strSubstring = strSubstring.substring(1, strSubstring.length());
                }
                if (System.currentTimeMillis() > (Long.valueOf(strArr[1]).longValue() * 1000) + Long.valueOf(strSubstring).longValue()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: _a */
        public static byte[] m1238_a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }
    }

    private LruDiskUtils(File file, long j, int i) {
        ensureDirWritable(file);
        this.mCache = new C1977_a(file, j, i, 0);
    }

    private static File buildSafeCacheDir(Context context, String str) {
        File cacheDir = context != null ? context.getCacheDir() : null;
        File filesDir = context != null ? context.getFilesDir() : null;
        File file = cacheDir != null ? new File(cacheDir, str) : null;
        if (ensureDirWritable(file)) {
            return file;
        }
        File file2 = filesDir != null ? new File(filesDir, str) : null;
        return ensureDirWritable(file2) ? file2 : file != null ? file : file2 != null ? file2 : new File(str);
    }

    private static boolean ensureDirWritable(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            if (file.isDirectory()) {
                return file.canWrite();
            }
            if (!file.delete()) {
                return false;
            }
        }
        return file.mkdirs() || (file.exists() && file.isDirectory() && file.canWrite());
    }

    public static LruDiskUtils get(Context context) {
        return get(context, "fw_ad_cache");
    }

    public static LruDiskUtils get(Context context, long j, int i) {
        return get(buildSafeCacheDir(context, "fw_ad_cache"), j, i);
    }

    public static LruDiskUtils get(Context context, String str) {
        return get(buildSafeCacheDir(context, str), 50000000L, Integer.MAX_VALUE);
    }

    public static LruDiskUtils get(File file) {
        return get(file, 50000000L, Integer.MAX_VALUE);
    }

    public static LruDiskUtils get(File file, long j, int i) {
        Map<String, LruDiskUtils> map = mInstanceMap;
        LruDiskUtils lruDiskUtils = map.get(file.getAbsoluteFile() + myPid());
        if (lruDiskUtils != null && file.exists()) {
            return lruDiskUtils;
        }
        LruDiskUtils lruDiskUtils2 = new LruDiskUtils(file, j, i);
        map.put(file.getAbsolutePath() + myPid(), lruDiskUtils2);
        return lruDiskUtils2;
    }

    private static String myPid() {
        StringBuilder sbM779_a = _ib.m779_a("_");
        sbM779_a.append(Process.myPid());
        return sbM779_a.toString();
    }

    public Set<String> allKey() {
        C1977_a c1977_a = this.mCache;
        while (!c1977_a.f2681_g.get()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
        HashSet hashSet = new HashSet();
        synchronized (c1977_a.f2679_e) {
            hashSet.addAll(c1977_a.f2679_e.keySet());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            hashSet2.add(((File) it.next()).getName());
        }
        return hashSet2;
    }

    public void clear() {
        C1977_a c1977_a = this.mCache;
        c1977_a.f2679_e.clear();
        c1977_a.f2675_a.set(0L);
        File[] fileArrListFiles = c1977_a.f2680_f.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
    }

    public File commit(File file) {
        synchronized (this.transactionMap) {
            try {
                String absolutePath = file.getAbsolutePath();
                String string = absolutePath.endsWith(".tmp") ? absolutePath.subSequence(0, absolutePath.indexOf(".tmp")).toString() : null;
                if (this.transactionMap.containsKey(string)) {
                    return this.transactionMap.get(string).m1235_a();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void fail(File file) {
        synchronized (this.transactionMap) {
            try {
                String absolutePath = file.getAbsolutePath();
                String string = absolutePath.endsWith(".tmp") ? absolutePath.subSequence(0, absolutePath.indexOf(".tmp")).toString() : null;
                if (this.transactionMap.containsKey(string)) {
                    this.transactionMap.get(string).m1236_b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public File file(String str) {
        C1977_a c1977_a = this.mCache;
        c1977_a.getClass();
        File file = new File(c1977_a.f2680_f, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r4 <= 14) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r8 >= r2) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r3[r8] != 32) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        r8 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        r3 = p007cj.mobile.adsdk.lib.utils.p011ot.LruDiskUtils.C1979_c.m1238_a(r3, r8 + 1, r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] getAsBinary(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        File file;
        RandomAccessFile randomAccessFile2 = null;
        try {
            C1977_a c1977_a = this.mCache;
            c1977_a.getClass();
            file = new File(c1977_a.f2680_f, str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            file.setLastModified(jCurrentTimeMillis);
            c1977_a.f2679_e.put(file, lValueOf);
        } catch (Exception e) {
            e = e;
            randomAccessFile = null;
        } catch (Throwable th) {
            th = th;
        }
        if (!file.exists()) {
            return null;
        }
        randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
        try {
            try {
                int length = (int) randomAccessFile.length();
                byte[] bArrM1238_a = new byte[length];
                randomAccessFile.read(bArrM1238_a);
                if (C1979_c.m1237_a(bArrM1238_a)) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    remove(str);
                    return null;
                }
                if (length > 15 && bArrM1238_a[13] == 45) {
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (bArrM1238_a[i2] == 32) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return bArrM1238_a;
            } catch (Exception e4) {
                e = e4;
                e.printStackTrace();
                if (randomAccessFile != null) {
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
        }
        th = th2;
        randomAccessFile2 = randomAccessFile;
        if (randomAccessFile2 != null) {
            try {
                randomAccessFile2.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        throw th;
        e.printStackTrace();
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }

    public Bitmap getAsBitmap(String str) throws Throwable {
        byte[] asBinary = getAsBinary(str);
        if (asBinary == null || asBinary.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(asBinary, 0, asBinary.length);
    }

    public JSONArray getAsJSONArray(String str) {
        try {
            return new JSONArray(getAsString(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject getAsJSONObject(String str) {
        try {
            return new JSONObject(getAsString(str));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAsObject(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        Throwable th2;
        byte[] asBinary = getAsBinary(str);
        ObjectInputStream objectInputStream2 = null;
        if (asBinary == null) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(asBinary);
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    try {
                        Object object = objectInputStream.readObject();
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return object;
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    Throwable th4 = th;
                    objectInputStream2 = objectInputStream;
                    th2 = th4;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (objectInputStream2 == null) {
                        throw th2;
                    }
                    try {
                        objectInputStream2.close();
                        throw th2;
                    } catch (IOException e7) {
                        e7.printStackTrace();
                        throw th2;
                    }
                }
            } catch (Exception e8) {
                e = e8;
                objectInputStream = null;
            } catch (Throwable th5) {
                th2 = th5;
                if (byteArrayInputStream != null) {
                }
                if (objectInputStream2 == null) {
                }
            }
        } catch (Exception e9) {
            e = e9;
            objectInputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th6) {
            byteArrayInputStream = null;
            th = th6;
            objectInputStream = null;
            Throwable th42 = th;
            objectInputStream2 = objectInputStream;
            th2 = th42;
            if (byteArrayInputStream != null) {
            }
            if (objectInputStream2 == null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        if (r3 <= 14) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r1 = r1.substring(r1.indexOf(32) + 1, r1.length());
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getAsString(String str) throws Throwable {
        BufferedReader bufferedReader;
        C1977_a c1977_a = this.mCache;
        c1977_a.getClass();
        File file = new File(c1977_a.f2680_f, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        file.setLastModified(jCurrentTimeMillis);
        c1977_a.f2679_e.put(file, lValueOf);
        BufferedReader bufferedReader2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            String strSubstring = "";
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    strSubstring = strSubstring + line;
                } catch (IOException e) {
                    e = e;
                    try {
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
            }
            if (C1979_c.m1237_a(strSubstring.getBytes())) {
                try {
                    bufferedReader.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                remove(str);
                return null;
            }
            byte[] bytes = strSubstring.getBytes();
            if (bytes != null && bytes.length > 15 && bytes[13] == 45) {
                int i = 0;
                while (true) {
                    if (i < bytes.length) {
                        if (bytes[i] == 32) {
                            break;
                        }
                        i++;
                    }
                }
            }
            try {
                bufferedReader.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return strSubstring;
        } catch (IOException e6) {
            e = e6;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = bufferedReader2;
            if (bufferedReader != null) {
            }
            throw th;
        }
    }

    public void put(String str, Bitmap bitmap) {
        byte[] byteArray;
        if (bitmap == null) {
            byteArray = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        put(str, byteArray);
    }

    public void put(String str, Serializable serializable) throws Throwable {
        put(str, serializable, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public void put(String str, Serializable serializable, int i) throws Throwable {
        ?? r2;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ?? r0 = 0;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                    r2 = r0;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                objectOutputStream.writeObject(serializable);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                r0 = -1;
                if (i != -1) {
                    put(str, byteArray, i);
                } else {
                    put(str, byteArray);
                }
                objectOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                objectOutputStream2 = objectOutputStream;
                e.printStackTrace();
                objectOutputStream2.close();
                r0 = objectOutputStream2;
            } catch (Throwable th2) {
                th = th2;
                r2 = objectOutputStream;
                try {
                    r2.close();
                } catch (IOException unused) {
                }
                throw th;
            }
        } catch (IOException unused2) {
        }
    }

    public void put(String str, JSONArray jSONArray) {
        put(str, jSONArray.toString());
    }

    public void put(String str, JSONArray jSONArray, int i) {
        put(str, jSONArray.toString(), i);
    }

    public void put(String str, JSONObject jSONObject) {
        put(str, jSONObject.toString());
    }

    public void put(String str, JSONObject jSONObject, int i) {
        put(str, jSONObject.toString(), i);
    }

    public boolean remove(String str) {
        C1977_a c1977_a = this.mCache;
        c1977_a.getClass();
        File file = new File(c1977_a.f2680_f, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        file.setLastModified(jCurrentTimeMillis);
        c1977_a.f2679_e.put(file, lValueOf);
        return file.delete();
    }

    public C1978_b transaction(String str) {
        C1978_b c1978_b;
        synchronized (this.transactionMap) {
            try {
                c1978_b = new C1978_b(str);
                String absolutePath = c1978_b.f2684_b.getAbsolutePath();
                if (this.transactionMap.get(absolutePath) == null) {
                    this.transactionMap.put(absolutePath, c1978_b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1978_b;
    }

    public void put(String str, Bitmap bitmap, int i) {
        byte[] byteArray;
        if (bitmap == null) {
            byteArray = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        }
        put(str, byteArray, i);
    }

    public void put(String str, Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            bitmap = null;
        } else {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            bitmap = bitmapCreateBitmap;
        }
        put(str, bitmap);
    }

    public void put(String str, Drawable drawable, int i) {
        Bitmap bitmap;
        if (drawable == null) {
            bitmap = null;
        } else {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            bitmap = bitmapCreateBitmap;
        }
        put(str, bitmap, i);
    }

    public void put(String str, String str2) {
        BufferedWriter bufferedWriter;
        C1977_a c1977_a = this.mCache;
        c1977_a.getClass();
        File file = new File(c1977_a.f2680_f, str);
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file), 1024);
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                bufferedWriter.write(str2);
                bufferedWriter.flush();
            } finally {
                try {
                    bufferedWriter.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            C1977_a.m1232_a(this.mCache, file);
        }
    }

    public void put(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        String str3 = System.currentTimeMillis() + "";
        while (str3.length() < 13) {
            str3 = "0" + str3;
        }
        sb.append(str3 + "-" + i + ' ');
        sb.append(str2);
        put(str, sb.toString());
    }

    public void put(String str, byte[] bArr) {
        FileOutputStream fileOutputStream;
        C1977_a c1977_a = this.mCache;
        c1977_a.getClass();
        File file = new File(c1977_a.f2680_f, str);
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            C1977_a.m1232_a(this.mCache, file);
        }
    }

    public void put(String str, byte[] bArr, int i) {
        String str2 = System.currentTimeMillis() + "";
        while (str2.length() < 13) {
            str2 = "0" + str2;
        }
        byte[] bytes = (str2 + "-" + i + ' ').getBytes();
        byte[] bArr2 = new byte[bytes.length + bArr.length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
        put(str, bArr2);
    }
}
