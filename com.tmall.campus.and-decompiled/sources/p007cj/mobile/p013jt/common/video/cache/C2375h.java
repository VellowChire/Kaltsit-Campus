package p007cj.mobile.p013jt.common.video.cache;

import android.content.Context;
import android.os.StatFs;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p007cj.mobile.p013jt.common.cryptor.C2149e;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.AbstractC2338o;
import p007cj.mobile.p013jt.common.utils.C2340p;
import p007cj.mobile.p013jt.common.utils.C2356x;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.cache.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2375h {

    /* JADX INFO: renamed from: e */
    public static final C2372e f3382e = new C2372e();

    /* JADX INFO: renamed from: a */
    public final File f3383a;

    /* JADX INFO: renamed from: b */
    public long f3384b;

    /* JADX INFO: renamed from: c */
    public final int f3385c;

    /* JADX INFO: renamed from: d */
    public final long f3386d;

    public C2375h(Context context, long j, int i, long j2) {
        this.f3385c = i;
        this.f3386d = j2;
        this.f3384b = Math.max(j, 52428800L);
        try {
            File fileM1551a = C2356x.m1551a(context);
            if (fileM1551a != null) {
                this.f3383a = new File(fileM1551a, "jt_video_cache");
            }
        } catch (Exception e) {
            C2168a.m1337a("VideoDiskCache", "Error initializing cache", e);
        }
        m1581c();
    }

    /* JADX INFO: renamed from: a */
    public static long m1573a(C2375h c2375h, File file, long j) {
        c2375h.getClass();
        try {
            long availableBytes = new StatFs(file.getAbsolutePath()).getAvailableBytes();
            long j2 = (long) (availableBytes * 0.075f);
            long jMax = Math.max(52428800L, Math.min(104857600L, j2));
            if (j > 0 && j < jMax) {
                jMax = j;
            }
            C2168a.m1336a("VideoDiskCache", String.format("Dynamic cache size calculated: availableSpace=%dMB, calculated=%dMB, configured=%dMB, final=%dMB", Long.valueOf((availableBytes / 1024) / 1024), Long.valueOf((j2 / 1024) / 1024), Long.valueOf((j / 1024) / 1024), Long.valueOf((jMax / 1024) / 1024)));
            return jMax;
        } catch (Exception e) {
            C2168a.m1337a("VideoDiskCache", "Failed to calculate dynamic cache size, using configured value", e);
            if (j > 0) {
                return j;
            }
            return 52428800L;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m1580b() {
        File[] fileArrListFiles;
        C2374g c2374gM1574a;
        ArrayList arrayList = new ArrayList();
        File file = this.f3383a;
        if (file == null || !file.exists() || (fileArrListFiles = this.f3383a.listFiles()) == null) {
            return arrayList;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(".info")) {
                File file3 = new File(this.f3383a, file2.getName().replace(".info", "") + PictureMimeType.MP4);
                if (file3.exists() && (c2374gM1574a = m1574a(file2)) != null) {
                    arrayList.add(new C2373f(file3, file2, c2374gM1574a.f3380c, c2374gM1574a.f3381d));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final void m1581c() {
        int i = C2340p.f3319b;
        C2340p c2340p = AbstractC2338o.f3314a;
        c2340p.f3322a.execute(new RunnableC2371d(this));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1579a(String str, ByteArrayInputStream byteArrayInputStream) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        if (this.f3383a != null && str != null) {
            String strM1317a = C2149e.m1317a(str);
            File file = new File(this.f3383a, strM1317a + PictureMimeType.MP4);
            File file2 = new File(this.f3383a, strM1317a + ".info");
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                byte[] bArr = new byte[8192];
                long j = 0;
                while (true) {
                    int i = byteArrayInputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                        j += (long) i;
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        m1576a(file2, new C2374g(str, System.currentTimeMillis(), j));
                        C2168a.m1336a("VideoDiskCache", "Saved to disk cache: " + strM1317a + ", size: " + (j / 1024) + "KB");
                        m1578a();
                        return true;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                C2168a.m1337a("VideoDiskCache", "Failed to save to disk cache: " + strM1317a, e);
                if (file.exists()) {
                    file.delete();
                }
                if (file2.exists()) {
                    file2.delete();
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e3) {
                        C2168a.m1337a("VideoDiskCache", "Failed to close file output stream", e3);
                    }
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (IOException e4) {
                        C2168a.m1337a("VideoDiskCache", "Failed to close file output stream", e4);
                        throw th;
                    }
                }
                throw th;
            }
        } else {
            C2168a.m1341c("VideoDiskCache", "Invalid parameters for disk cache put");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m1577a(String str) {
        if (this.f3383a != null && str != null) {
            String strM1317a = C2149e.m1317a(str);
            File file = new File(this.f3383a, strM1317a + PictureMimeType.MP4);
            File file2 = new File(this.f3383a, strM1317a + ".info");
            if (file.exists() && file2.exists()) {
                C2374g c2374gM1574a = m1574a(file2);
                if (c2374gM1574a == null || System.currentTimeMillis() - c2374gM1574a.f3379b <= this.f3386d) {
                    if (c2374gM1574a != null) {
                        c2374gM1574a.f3380c = System.currentTimeMillis();
                        m1576a(file2, c2374gM1574a);
                    }
                    return file;
                }
                C2168a.m1336a("VideoDiskCache", "Disk cache expired: " + strM1317a);
                file.delete();
                file2.delete();
                return null;
            }
            C2168a.m1336a("VideoDiskCache", "Disk cache miss: " + strM1317a);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m1575a(C2375h c2375h) {
        File[] fileArrListFiles;
        C2374g c2374gM1574a;
        File file = c2375h.f3383a;
        if (file == null || !file.exists() || (fileArrListFiles = c2375h.f3383a.listFiles()) == null) {
            return;
        }
        int i = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(".info") && (c2374gM1574a = m1574a(file2)) != null && System.currentTimeMillis() - c2374gM1574a.f3379b > c2375h.f3386d) {
                file2.delete();
                File file3 = new File(c2375h.f3383a, file2.getName().replace(".info", "") + PictureMimeType.MP4);
                if (file3.exists()) {
                    file3.delete();
                }
                i++;
            }
        }
        if (i > 0) {
            C2168a.m1336a("VideoDiskCache", "Cleaned " + i + " expired cache files");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1578a() {
        long length;
        File[] fileArrListFiles;
        File file = this.f3383a;
        if (file == null || !file.exists()) {
            return;
        }
        ArrayList arrayListM1580b = m1580b();
        int i = 0;
        if (arrayListM1580b.size() > this.f3385c) {
            Collections.sort(arrayListM1580b, f3382e);
            int size = arrayListM1580b.size() - this.f3385c;
            for (int i2 = 0; i2 < size; i2++) {
                C2373f c2373f = (C2373f) arrayListM1580b.get(i2);
                c2373f.f3374a.delete();
                c2373f.f3375b.delete();
            }
            C2168a.m1336a("VideoDiskCache", "Deleted " + size + " files due to file count limit");
        }
        File file2 = this.f3383a;
        long j = 0;
        if (file2 == null || !file2.exists() || (fileArrListFiles = this.f3383a.listFiles()) == null) {
            length = 0;
        } else {
            length = 0;
            for (File file3 : fileArrListFiles) {
                if (file3.isFile()) {
                    length += file3.length();
                }
            }
        }
        if (length > this.f3384b) {
            ArrayList<C2373f> arrayListM1580b2 = m1580b();
            Collections.sort(arrayListM1580b2, f3382e);
            for (C2373f c2373f2 : arrayListM1580b2) {
                if (length - j <= this.f3384b) {
                    break;
                }
                j += c2373f2.f3377d;
                c2373f2.f3374a.delete();
                c2373f2.f3375b.delete();
                i++;
            }
            C2168a.m1336a("VideoDiskCache", "Deleted " + i + " files (" + ((j / 1024) / 1024) + "MB) due to size limit");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1576a(File file, C2374g c2374g) {
        try {
            C2356x.m1552a(file, c2374g.f3378a + "\n" + c2374g.f3379b + "\n" + c2374g.f3380c + "\n" + c2374g.f3381d);
        } catch (Exception e) {
            C2168a.m1337a("VideoDiskCache", "Failed to save cache info", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C2374g m1574a(File file) {
        String str = "";
        try {
            int i = C2356x.f3344a;
            try {
                if (!file.exists()) {
                    C2356x.m1552a(file, "");
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                String str2 = new String(bArr);
                fileInputStream.close();
                str = str2;
            } catch (Exception unused) {
            }
            if (str.trim().isEmpty()) {
                return null;
            }
            String[] strArrSplit = str.split("\n");
            if (strArrSplit.length < 4) {
                return null;
            }
            String str3 = strArrSplit[0];
            long j = Long.parseLong(strArrSplit[1]);
            long j2 = Long.parseLong(strArrSplit[2]);
            C2374g c2374g = new C2374g(str3, j, Long.parseLong(strArrSplit[3]));
            c2374g.f3380c = j2;
            return c2374g;
        } catch (Exception e) {
            C2168a.m1337a("VideoDiskCache", "Failed to load cache info", e);
            return null;
        }
    }
}
