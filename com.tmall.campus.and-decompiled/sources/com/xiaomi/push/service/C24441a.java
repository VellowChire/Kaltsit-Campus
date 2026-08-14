package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24532z;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.xiaomi.push.service.a */
/* JADX INFO: loaded from: classes8.dex */
public class C24441a {

    /* JADX INFO: renamed from: a */
    public static volatile C24441a f77869a;

    /* JADX INFO: renamed from: a */
    public Context f77870a;

    /* JADX INFO: renamed from: e */
    public volatile String f77877e;

    /* JADX INFO: renamed from: f */
    public volatile String f77878f;

    /* JADX INFO: renamed from: a */
    public final Object f77871a = new Object();

    /* JADX INFO: renamed from: b */
    public final Object f77873b = new Object();

    /* JADX INFO: renamed from: a */
    public final String f77872a = "mipush_region";

    /* JADX INFO: renamed from: b */
    public final String f77874b = "mipush_country_code";

    /* JADX INFO: renamed from: c */
    public final String f77875c = "mipush_region.lock";

    /* JADX INFO: renamed from: d */
    public final String f77876d = "mipush_country_code.lock";

    public C24441a(Context context) {
        this.f77870a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24441a m85951a(Context context) {
        if (f77869a == null) {
            synchronized (C24441a.class) {
                try {
                    if (f77869a == null) {
                        f77869a = new C24441a(context);
                    }
                } finally {
                }
            }
        }
        return f77869a;
    }

    /* JADX INFO: renamed from: a */
    public String m85952a() {
        if (TextUtils.isEmpty(this.f77877e)) {
            this.f77877e = m85953a(this.f77870a, "mipush_region", "mipush_region.lock", this.f77871a);
        }
        return this.f77877e;
    }

    /* JADX INFO: renamed from: a */
    public final String m85953a(Context context, String str, String str2, Object obj) {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        File file = new File(context.getFilesDir(), str);
        FileLock fileLock = null;
        if (!file.exists()) {
            AbstractC24090b.m83710a("No ready file to get data from " + str);
            return null;
        }
        synchronized (obj) {
            try {
                File file2 = new File(context.getFilesDir(), str2);
                C24532z.m86374a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        try {
                            String strM86368a = C24532z.m86368a(file);
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e) {
                                    AbstractC24090b.m83713a(e);
                                }
                            }
                            C24532z.m86369a(randomAccessFile);
                            return strM86368a;
                        } catch (Exception e2) {
                            e = e2;
                            AbstractC24090b.m83713a(e);
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e3) {
                                    AbstractC24090b.m83713a(e3);
                                }
                            }
                            C24532z.m86369a(randomAccessFile);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileLock = fileLockLock;
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e4) {
                                AbstractC24090b.m83713a(e4);
                            }
                        }
                        C24532z.m86369a(randomAccessFile);
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    fileLockLock = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    C24532z.m86369a(randomAccessFile);
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                randomAccessFile = null;
                fileLockLock = null;
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m85954a(Context context, String str, String str2, String str3, Object obj) {
        RandomAccessFile randomAccessFile;
        synchronized (obj) {
            FileLock fileLockLock = null;
            try {
                File file = new File(context.getFilesDir(), str3);
                C24532z.m86374a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                        C24532z.m86372a(new File(context.getFilesDir(), str2), str);
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException e) {
                                AbstractC24090b.m83713a(e);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC24090b.m83713a(e);
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException e3) {
                                AbstractC24090b.m83713a(e3);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e4) {
                            AbstractC24090b.m83713a(e4);
                        }
                    }
                    C24532z.m86369a(randomAccessFile);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                randomAccessFile = null;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                C24532z.m86369a(randomAccessFile);
                throw th;
            }
            C24532z.m86369a(randomAccessFile);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85955a(String str) {
        if (TextUtils.equals(str, this.f77877e)) {
            return;
        }
        this.f77877e = str;
        m85954a(this.f77870a, this.f77877e, "mipush_region", "mipush_region.lock", this.f77871a);
    }

    /* JADX INFO: renamed from: b */
    public String m85956b() {
        if (TextUtils.isEmpty(this.f77878f)) {
            this.f77878f = m85953a(this.f77870a, "mipush_country_code", "mipush_country_code.lock", this.f77873b);
        }
        return this.f77878f;
    }

    /* JADX INFO: renamed from: b */
    public void m85957b(String str) {
        if (TextUtils.equals(str, this.f77878f)) {
            return;
        }
        this.f77878f = str;
        m85954a(this.f77870a, this.f77878f, "mipush_country_code", "mipush_country_code.lock", this.f77873b);
    }
}
