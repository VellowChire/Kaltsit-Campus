package p007cj.mobile;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile._dt;

/* JADX INFO: loaded from: classes.dex */
public abstract class _fs implements _cc {

    /* JADX INFO: renamed from: _a */
    public static final C1536_b f1038_a = new C1536_b(TimeUnit.SECONDS, new LinkedBlockingQueue(30), new ThreadFactoryC1535_a(), new ThreadPoolExecutor.DiscardOldestPolicy());

    /* JADX INFO: renamed from: cj.mobile._fs$_a */
    public class ThreadFactoryC1535_a implements ThreadFactory {

        /* JADX INFO: renamed from: _a */
        public final AtomicInteger f1039_a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sbM779_a = _ib.m779_a("WorkerThread-");
            sbM779_a.append(this.f1039_a.getAndIncrement());
            return new Thread(runnable, sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._fs$_b */
    public class C1536_b extends ThreadPoolExecutor {
        public C1536_b(TimeUnit timeUnit, LinkedBlockingQueue linkedBlockingQueue, ThreadFactoryC1535_a threadFactoryC1535_a, ThreadPoolExecutor.DiscardOldestPolicy discardOldestPolicy) {
            super(4, 8, 60L, timeUnit, linkedBlockingQueue, threadFactoryC1535_a, discardOldestPolicy);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            allowCoreThreadTimeOut(true);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._fs$_c */
    public class CallableC1537_c implements Callable<Void> {

        /* JADX INFO: renamed from: _a */
        public final File f1040_a;

        public CallableC1537_c(File file) {
            this.f1040_a = file;
        }

        @Override // java.util.concurrent.Callable
        public final Void call() throws IOException {
            _fs _fsVar = _fs.this;
            File file = this.f1040_a;
            _fsVar.getClass();
            long length = 0;
            if (file.exists()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!file.setLastModified(jCurrentTimeMillis)) {
                    long length2 = file.length();
                    if (length2 != 0) {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
                        long j = length2 - 1;
                        randomAccessFile.seek(j);
                        byte b = randomAccessFile.readByte();
                        randomAccessFile.seek(j);
                        randomAccessFile.write(b);
                        randomAccessFile.close();
                    } else if (!file.delete() || !file.createNewFile()) {
                        throw new IOException("Error recreate zero-size file " + file);
                    }
                    if (file.lastModified() < jCurrentTimeMillis) {
                        String.format("Last modified date %s is not set for file %s", new Date(file.lastModified()), file.getAbsolutePath());
                    }
                }
            }
            File parentFile = file.getParentFile();
            List<File> linkedList = new LinkedList();
            File[] fileArrListFiles = parentFile.listFiles();
            if (fileArrListFiles != null) {
                linkedList = Arrays.asList(fileArrListFiles);
                Collections.sort(linkedList, new _dt.C1503_a());
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                length += ((File) it.next()).length();
            }
            linkedList.size();
            for (File file2 : linkedList) {
                if (length > ((_og) _fsVar).f2254_b) {
                    long length3 = file2.length();
                    if (file2.delete()) {
                        length -= length3;
                    }
                    file2.toString();
                }
            }
            return null;
        }
    }
}
