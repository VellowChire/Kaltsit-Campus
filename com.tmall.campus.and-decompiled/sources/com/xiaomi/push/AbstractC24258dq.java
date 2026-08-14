package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.service.C24457ar;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.xiaomi.push.dq */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24258dq extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public int f76328a;

    /* JADX INFO: renamed from: a */
    public Context f76329a;

    public AbstractC24258dq(Context context, int i) {
        this.f76328a = i;
        this.f76329a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m84445a(Context context, C24359hn c24359hn) {
        InterfaceC24251dj interfaceC24251djM84431a = C24252dk.m84430a().m84431a();
        String strMo83991a = interfaceC24251djM84431a == null ? "" : interfaceC24251djM84431a.mo83991a();
        if (TextUtils.isEmpty(strMo83991a) || TextUtils.isEmpty(c24359hn.m85193a())) {
            return;
        }
        m84446a(context, c24359hn, strMo83991a);
    }

    /* JADX INFO: renamed from: a */
    public static void m84446a(Context context, C24359hn c24359hn, String str) {
        BufferedOutputStream bufferedOutputStream;
        RandomAccessFile randomAccessFile;
        byte[] bArrM84437b = C24254dm.m84437b(str, C24388ip.m85766a(c24359hn));
        if (bArrM84437b == null || bArrM84437b.length == 0) {
            return;
        }
        synchronized (C24255dn.f76322a) {
            FileLock fileLock = null;
            try {
                File file = new File(context.getExternalFilesDir(null), "push_cdata.lock");
                C24532z.m86374a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    FileLock fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(context.getExternalFilesDir(null), "push_cdata.data"), true));
                        try {
                            bufferedOutputStream.write(C24167ad.m84020a(bArrM84437b.length));
                            bufferedOutputStream.write(bArrM84437b);
                            bufferedOutputStream.flush();
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused) {
                                }
                            }
                            C24532z.m86369a(bufferedOutputStream);
                        } catch (IOException e) {
                            e = e;
                            fileLock = fileLockLock;
                            try {
                                e.printStackTrace();
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                C24532z.m86369a(bufferedOutputStream);
                            } catch (Throwable th) {
                                th = th;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                C24532z.m86369a(bufferedOutputStream);
                                C24532z.m86369a(randomAccessFile);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileLock = fileLockLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            C24532z.m86369a(bufferedOutputStream);
                            C24532z.m86369a(randomAccessFile);
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bufferedOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = null;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bufferedOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = null;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                randomAccessFile = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedOutputStream = null;
                randomAccessFile = null;
            }
            C24532z.m86369a(randomAccessFile);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract EnumC24353hh mo84447a();

    /* JADX INFO: renamed from: a */
    public boolean m84448a() {
        return C24254dm.m84435a(this.f76329a, String.valueOf(mo83747a()), this.f76328a);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo84449b();

    /* JADX INFO: renamed from: b */
    public boolean m84450b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final String m84451c() {
        return "dc_job_result_time_" + mo83747a();
    }

    /* JADX INFO: renamed from: c */
    public boolean m84452c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final String m84453d() {
        return "dc_job_result_" + mo83747a();
    }

    @Override // java.lang.Runnable
    public void run() {
        String strMo84449b = mo84449b();
        if (TextUtils.isEmpty(strMo84449b)) {
            return;
        }
        if (m84448a()) {
            AbstractC24090b.m83710a("DC run job mutual: " + mo83747a());
            return;
        }
        InterfaceC24251dj interfaceC24251djM84431a = C24252dk.m84430a().m84431a();
        String strMo83991a = interfaceC24251djM84431a == null ? "" : interfaceC24251djM84431a.mo83991a();
        if (!TextUtils.isEmpty(strMo83991a) && m84450b()) {
            if (m84452c()) {
                SharedPreferences sharedPreferences = this.f76329a.getSharedPreferences("mipush_extra", 0);
                if (C24204bn.m84194a(strMo84449b).equals(sharedPreferences.getString(m84453d(), null))) {
                    long j = sharedPreferences.getLong(m84451c(), 0L);
                    int iM86100a = C24457ar.m86099a(this.f76329a).m86100a(EnumC24356hk.DCJobUploadRepeatedInterval.m85185a(), 604800);
                    if ((System.currentTimeMillis() - j) / 1000 < this.f76328a) {
                        return;
                    }
                    if ((System.currentTimeMillis() - j) / 1000 < iM86100a) {
                        strMo84449b = "same_" + j;
                    }
                }
            }
            C24359hn c24359hn = new C24359hn();
            c24359hn.m85192a(strMo84449b);
            c24359hn.m85190a(System.currentTimeMillis());
            c24359hn.m85191a(mo84447a());
            m84446a(this.f76329a, c24359hn, strMo83991a);
        }
    }
}
