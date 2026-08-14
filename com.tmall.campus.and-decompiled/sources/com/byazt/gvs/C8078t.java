package com.byazt.gvs;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.ajc.C6988dt;
import com.byazt.ajc.C6991t;
import com.byazt.nmf.C9185t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.byazt.gvs.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 885, 15})
public class C8078t extends AbstractC8079vf {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap<String, File> f34865a = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: dt */
    public final ReentrantReadWriteLock.ReadLock f34866dt;

    /* JADX INFO: renamed from: fo */
    public final Runnable f34867fo;

    /* JADX INFO: renamed from: g */
    public final a f34868g;

    /* JADX INFO: renamed from: i */
    public final ReentrantReadWriteLock.WriteLock f34869i;

    /* JADX INFO: renamed from: mj */
    public volatile long f34870mj;

    /* JADX INFO: renamed from: t */
    public final ReentrantReadWriteLock f34871t;

    /* JADX INFO: renamed from: vf */
    public final File f34872vf;

    /* JADX INFO: renamed from: w */
    public final Set<vf> f34873w;

    /* JADX INFO: renamed from: y */
    public volatile float f34874y;

    /* JADX INFO: renamed from: z */
    public final Handler f34875z;

    /* JADX INFO: renamed from: com.byazt.gvs.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo26842vf(String str);

        /* JADX INFO: renamed from: vf */
        void mo26843vf(Set<String> set);
    }

    /* JADX INFO: renamed from: vf */
    public void m36236vf(vf vfVar) {
        if (vfVar != null) {
            this.f34873w.add(vfVar);
        }
    }

    public C8078t(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f34871t = reentrantReadWriteLock;
        this.f34866dt = reentrantReadWriteLock.readLock();
        this.f34869i = reentrantReadWriteLock.writeLock();
        this.f34873w = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f34870mj = 104857600L;
        this.f34874y = 0.5f;
        this.f34868g = new a();
        this.f34867fo = new Runnable() { // from class: com.byazt.gvs.t.1
            @Override // java.lang.Runnable
            public void run() {
                ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeNormalTask(new Runnable() { // from class: com.byazt.gvs.t.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8078t c8078t = C8078t.this;
                        c8078t.m36227a(c8078t.f34870mj);
                    }
                });
            }
        };
        this.f34875z = new Handler(Looper.getMainLooper());
        if (file == null || !file.exists() || !file.isDirectory() || !file.canRead() || !file.canWrite()) {
            if (file == null) {
                str = " dir null";
            } else {
                str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
            }
            throw new IOException("dir error!  ".concat(String.valueOf(str)));
        }
        this.f34872vf = file;
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.gvs.t.2
            @Override // java.lang.Runnable
            public void run() {
                C8078t.this.m36226a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36226a() {
        this.f34869i.lock();
        try {
            File[] fileArrListFiles = this.f34872vf.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                final HashMap map = new HashMap(fileArrListFiles.length);
                ArrayList<File> arrayList = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        map.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.byazt.gvs.t.3
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long jLongValue = ((Long) map.get(file2)).longValue() - ((Long) map.get(file3)).longValue();
                        if (jLongValue < 0) {
                            return -1;
                        }
                        return jLongValue > 0 ? 1 : 0;
                    }
                });
                for (File file2 : arrayList) {
                    this.f34865a.put(m36231vf(file2), file2);
                }
            }
            this.f34869i.unlock();
            m36229t();
        } catch (Throwable th) {
            this.f34869i.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36235vf(long j) {
        this.f34870mj = j;
        m36229t();
    }

    /* JADX INFO: renamed from: t */
    private void m36229t() {
        this.f34875z.removeCallbacks(this.f34867fo);
        this.f34875z.postDelayed(this.f34867fo, 10000L);
    }

    /* JADX INFO: renamed from: vf */
    public void m36234vf() {
        C6991t.m26849vf().m26851a();
        Context context = C6988dt.getContext();
        if (context != null) {
            C9185t.m43249vf(context).m43250vf(0);
        }
        this.f34875z.removeCallbacks(this.f34867fo);
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeNormalTask(new Runnable() { // from class: com.byazt.gvs.t.4
            @Override // java.lang.Runnable
            public void run() {
                C8078t.this.m36227a(0L);
            }
        });
    }

    @Override // com.byazt.gvs.AbstractC8079vf
    /* JADX INFO: renamed from: vf */
    public void mo36237vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f34868g.m36241vf(str);
    }

    @Override // com.byazt.gvs.AbstractC8079vf
    /* JADX INFO: renamed from: a */
    public void mo36233a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f34868g.m36239a(str);
    }

    @Override // com.byazt.gvs.AbstractC8079vf
    /* JADX INFO: renamed from: t */
    public File mo36224t(String str) {
        this.f34866dt.lock();
        File file = this.f34865a.get(str);
        this.f34866dt.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.f34872vf, str);
        this.f34869i.lock();
        this.f34865a.put(str, file2);
        this.f34869i.unlock();
        Iterator<vf> it = this.f34873w.iterator();
        while (it.hasNext()) {
            it.next().mo26842vf(str);
        }
        m36229t();
        return file2;
    }

    @Override // com.byazt.gvs.AbstractC8079vf
    /* JADX INFO: renamed from: dt */
    public File mo36222dt(String str) {
        if (!this.f34866dt.tryLock()) {
            return null;
        }
        File file = this.f34865a.get(str);
        this.f34866dt.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5 A[LOOP:3: B:42:0x00df->B:44:0x00e5, LOOP_END] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m36227a(long j) {
        HashSet hashSet;
        Iterator<vf> it;
        long length;
        final HashSet hashSet2 = new HashSet();
        this.f34869i.lock();
        HashSet hashSet3 = null;
        try {
            Iterator<Map.Entry<String, File>> it2 = this.f34865a.entrySet().iterator();
            length = 0;
            while (it2.hasNext()) {
                length += it2.next().getValue().length();
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (length <= j) {
                return;
            }
            long j2 = (long) (j * this.f34874y);
            hashSet = new HashSet();
            try {
                for (Map.Entry<String, File> entry : this.f34865a.entrySet()) {
                    File value = entry.getValue();
                    if (value == null || !value.exists()) {
                        hashSet.add(entry.getKey());
                    } else if (!this.f34868g.m36240t(m36231vf(value))) {
                        long length2 = value.length();
                        File file = new File(value.getAbsolutePath() + "-tmp");
                        if (value.renameTo(file)) {
                            hashSet2.add(file);
                            length -= length2;
                            hashSet.add(entry.getKey());
                        }
                    }
                    if (length <= j2) {
                        break;
                    }
                }
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    this.f34865a.remove((String) it3.next());
                }
            } catch (Throwable th2) {
                th = th2;
                hashSet3 = hashSet;
                C8826qa.m41139vf(th);
                this.f34869i.unlock();
                hashSet = hashSet3;
            }
            it = this.f34873w.iterator();
            while (it.hasNext()) {
                it.next().mo26843vf(hashSet);
            }
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.gvs.t.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        try {
                            ((File) it4.next()).delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            C8826qa.m41139vf(th);
            this.f34869i.unlock();
            hashSet = hashSet3;
            it = this.f34873w.iterator();
            while (it.hasNext()) {
            }
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.gvs.t.5
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        try {
                            ((File) it4.next()).delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } finally {
            this.f34869i.unlock();
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m36231vf(File file) {
        return file.getName();
    }

    /* JADX INFO: renamed from: com.byazt.gvs.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 885, 228})
    public static final class a {

        /* JADX INFO: renamed from: vf */
        public final Map<String, Integer> f34884vf;

        private a() {
            this.f34884vf = new HashMap();
        }

        /* JADX INFO: renamed from: vf */
        public synchronized void m36241vf(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.f34884vf.get(str);
                if (num == null) {
                    this.f34884vf.put(str, 1);
                    return;
                }
                this.f34884vf.put(str, Integer.valueOf(num.intValue() + 1));
            }
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m36239a(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.f34884vf.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.f34884vf.remove(str);
                    return;
                }
                this.f34884vf.put(str, Integer.valueOf(num.intValue() - 1));
            }
        }

        /* JADX INFO: renamed from: t */
        public synchronized boolean m36240t(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f34884vf.containsKey(str);
        }
    }
}
