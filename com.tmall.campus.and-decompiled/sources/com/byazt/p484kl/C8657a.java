package com.byazt.p484kl;

import android.content.Context;
import com.byazt.aju.C6995a;
import com.byazt.enx.C7658t;
import com.byazt.eyk.C7723a;
import com.byazt.eyk.C7724vf;
import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1161, 63})
public class C8657a implements InterfaceC8658t {

    /* JADX INFO: renamed from: vf */
    public static final HashMap<String, C8657a> f38298vf = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public volatile long f38299a;

    /* JADX INFO: renamed from: dt */
    public File f38300dt;

    /* JADX INFO: renamed from: fo */
    public RandomAccessFile f38301fo;

    /* JADX INFO: renamed from: i */
    public File f38304i;

    /* JADX INFO: renamed from: ju */
    public InterfaceC8191a f38305ju;

    /* JADX INFO: renamed from: l */
    public C8657a f38306l;

    /* JADX INFO: renamed from: w */
    public long f38309w;

    /* JADX INFO: renamed from: z */
    public final C8196w f38311z;

    /* JADX INFO: renamed from: t */
    public final Object f38308t = new Object();

    /* JADX INFO: renamed from: mj */
    public volatile long f38307mj = -1;

    /* JADX INFO: renamed from: y */
    public volatile boolean f38310y = false;

    /* JADX INFO: renamed from: g */
    public volatile boolean f38302g = false;

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f38303h = new AtomicBoolean(false);

    public C8657a(Context context, InterfaceC8191a interfaceC8191a, C8196w c8196w) {
        this.f38299a = -2147483648L;
        this.f38309w = 0L;
        this.f38301fo = null;
        this.f38311z = c8196w;
        this.f38305ju = interfaceC8191a;
        try {
            this.f38300dt = C7658t.m33241a(c8196w.getCacheParentDir(), c8196w.getFileNameKey());
            this.f38304i = C7658t.m33242t(c8196w.getCacheParentDir(), c8196w.getFileNameKey());
            if (m40055mj()) {
                this.f38301fo = new RandomAccessFile(this.f38304i, C13009t.f54750k);
            } else {
                this.f38301fo = new RandomAccessFile(this.f38300dt, "rw");
            }
            if (m40055mj()) {
                return;
            }
            long length = this.f38300dt.length();
            this.f38309w = length;
            if (length == c8196w.getVideoSize() && this.f38309w != 0) {
                boolean zM33738vf = C7724vf.m33738vf(C7724vf.m33734vf(this.f38300dt), c8196w.getFileNameKey());
                c8196w.getFileNameKey();
                if (zM33738vf) {
                    m40059vf(this.f38309w);
                    this.f38299a = this.f38309w;
                    return;
                }
            }
            if (!m40050dt()) {
                C7723a.m33720a("CSJ_MediaDLPlay", "no process lock, no download " + m40054i());
                return;
            }
            synchronized (C8657a.class) {
                try {
                    if (m40065w()) {
                        m40067y();
                    } else {
                        C8657a c8657a = this.f38306l;
                        if (c8657a != null) {
                            this.f38299a = c8657a.m40071vf();
                        }
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
            C7723a.m33722a("CSJ_MediaDLPlay", "Error using file ", c8196w.getUrl(), " as disc cache");
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m40050dt() {
        RandomAccessFile randomAccessFile = this.f38301fo;
        if (randomAccessFile == null) {
            return false;
        }
        try {
            FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
            if (fileLockTryLock == null) {
                if (fileLockTryLock != null) {
                    try {
                        fileLockTryLock.close();
                    } catch (IOException unused) {
                    }
                }
                return false;
            }
            try {
                fileLockTryLock.close();
                return true;
            } catch (IOException unused2) {
                return true;
            }
        } catch (IOException unused3) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private String m40054i() {
        C8196w c8196w = this.f38311z;
        if (c8196w == null) {
            return "";
        }
        return c8196w.getFileNameKey();
    }

    /* JADX INFO: renamed from: w */
    private boolean m40065w() {
        String strM40054i = m40054i();
        synchronized (C8657a.class) {
            try {
                HashMap<String, C8657a> map = f38298vf;
                C8657a c8657a = map.get(strM40054i);
                this.f38306l = c8657a;
                if (c8657a != null) {
                    return false;
                }
                map.put(strM40054i, this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40061vf(boolean z) {
        String strM40054i = m40054i();
        synchronized (C8657a.class) {
            try {
                if (z) {
                    f38298vf.remove(strM40054i);
                } else {
                    HashMap<String, C8657a> map = f38298vf;
                    if (map.get(strM40054i) == this) {
                        map.remove(strM40054i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public long m40071vf() {
        return this.f38299a;
    }

    /* JADX INFO: renamed from: mj */
    private boolean m40055mj() {
        return this.f38304i.exists() && this.f38304i.length() > 0;
    }

    /* JADX INFO: renamed from: y */
    private void m40067y() {
        C7898l.vf vfVar;
        if (C6995a.m26878t() != null) {
            vfVar = C6995a.m26878t().m34933a();
        } else {
            vfVar = new C7898l.vf("v_cache");
        }
        long connectTimeOutMills = this.f38311z.getConnectTimeOutMills();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vfVar.m34938vf(connectTimeOutMills, timeUnit).m34936a(this.f38311z.getReadTimeOutMills(), timeUnit).m34937t(this.f38311z.getWriteTimeOutMills(), timeUnit);
        C7898l c7898lM34944vf = vfVar.m34944vf();
        this.f38311z.getFileNameKey();
        c7898lM34944vf.mo34934vf(new AbstractC7894h.vf().m34929vf("RANGE", "bytes=" + this.f38309w + "-").m34927vf(this.f38311z.getUrl()).m34921vf().m34920a()).mo34894vf(new InterfaceC7902t() { // from class: com.byazt.kl.a.1
            @Override // com.byazt.p378fv.InterfaceC7902t
            public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                C8657a.this.f38302g = false;
                C8657a.this.f38299a = -1L;
                C8657a.this.m40061vf(true);
            }

            /* JADX WARN: Code restructure failed: missing block: B:108:0x023f, code lost:
            
                r3.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:109:0x0242, code lost:
            
                if (r6 == null) goto L113;
             */
            /* JADX WARN: Code restructure failed: missing block: B:110:0x0244, code lost:
            
                r6.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:111:0x0248, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:113:0x024a, code lost:
            
                r20.close();
                r2 = r18.f38312vf.f38300dt.length();
             */
            /* JADX WARN: Code restructure failed: missing block: B:114:0x025d, code lost:
            
                if (r18.f38312vf.f38302g == false) goto L215;
             */
            /* JADX WARN: Code restructure failed: missing block: B:116:0x0267, code lost:
            
                if (r2 != r18.f38312vf.f38299a) goto L216;
             */
            /* JADX WARN: Code restructure failed: missing block: B:118:0x026b, code lost:
            
                if (r2 <= 0) goto L217;
             */
            /* JADX WARN: Code restructure failed: missing block: B:119:0x026d, code lost:
            
                r0 = r18.f38312vf;
                r0.m40059vf(r0.f38299a);
             */
            /* JADX WARN: Code restructure failed: missing block: B:120:0x0276, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:121:0x0277, code lost:
            
                com.byazt.eyk.C7723a.m33721a("CSJ_MediaDLPlay", "close stream error", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:122:0x027e, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:215:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:217:?, code lost:
            
                return;
             */
            @Override // com.byazt.p378fv.InterfaceC7902t
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws IOException {
                AbstractC7890cz abstractC7890czMo34997w;
                if (abstractC7901qa != null) {
                    InputStream inputStreamMo34898t = null;
                    try {
                        try {
                            C8657a.this.f38302g = abstractC7901qa.mo34990dt();
                            if (C8657a.this.f38302g) {
                                abstractC7890czMo34997w = abstractC7901qa.mo34997w();
                                try {
                                    if (C8657a.this.f38302g && abstractC7890czMo34997w != null) {
                                        C8657a.this.f38299a = abstractC7890czMo34997w.mo34899vf() + C8657a.this.f38309w;
                                        inputStreamMo34898t = abstractC7890czMo34997w.mo34898t();
                                    }
                                    if (inputStreamMo34898t == null) {
                                        if (inputStreamMo34898t != null) {
                                            try {
                                                inputStreamMo34898t.close();
                                            } catch (Throwable th) {
                                                C7723a.m33721a("CSJ_MediaDLPlay", "close stream error", th);
                                                return;
                                            }
                                        }
                                        if (abstractC7890czMo34997w != null) {
                                            abstractC7890czMo34997w.close();
                                        }
                                        abstractC7901qa.close();
                                        long length = C8657a.this.f38300dt.length();
                                        if (C8657a.this.f38302g && length == C8657a.this.f38299a && length > 0) {
                                            C8657a c8657a = C8657a.this;
                                            c8657a.m40059vf(c8657a.f38299a);
                                            return;
                                        }
                                        return;
                                    }
                                    byte[] bArr = new byte[8192];
                                    long j = C8657a.this.f38309w;
                                    FileChannel channel = C8657a.this.f38301fo.getChannel();
                                    FileDescriptor fd = C8657a.this.f38301fo.getFD();
                                    if (!fd.valid()) {
                                        C7723a.m33720a("CSJ_MediaDLPlay", "fd not valid" + C8657a.this.f38311z.getFileNameKey());
                                        try {
                                            inputStreamMo34898t.close();
                                            if (abstractC7890czMo34997w != null) {
                                                abstractC7890czMo34997w.close();
                                            }
                                            abstractC7901qa.close();
                                            long length2 = C8657a.this.f38300dt.length();
                                            if (C8657a.this.f38302g && length2 == C8657a.this.f38299a && length2 > 0) {
                                                C8657a c8657a2 = C8657a.this;
                                                c8657a2.m40059vf(c8657a2.f38299a);
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th2) {
                                            C7723a.m33721a("CSJ_MediaDLPlay", "close stream error", th2);
                                            return;
                                        }
                                    }
                                    if (!channel.isOpen()) {
                                        C7723a.m33720a("CSJ_MediaDLPlay", "channel is closed");
                                        try {
                                            inputStreamMo34898t.close();
                                            if (abstractC7890czMo34997w != null) {
                                                abstractC7890czMo34997w.close();
                                            }
                                            abstractC7901qa.close();
                                            long length3 = C8657a.this.f38300dt.length();
                                            if (C8657a.this.f38302g && length3 == C8657a.this.f38299a && length3 > 0) {
                                                C8657a c8657a3 = C8657a.this;
                                                c8657a3.m40059vf(c8657a3.f38299a);
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th3) {
                                            C7723a.m33721a("CSJ_MediaDLPlay", "close stream error", th3);
                                            return;
                                        }
                                    }
                                    long j2 = 0;
                                    loop0: while (true) {
                                        int i = 0;
                                        do {
                                            int i2 = inputStreamMo34898t.read(bArr, i, 8192 - i);
                                            if (i2 == -1) {
                                                long unused = C8657a.this.f38309w;
                                                long unused2 = C8657a.this.f38299a;
                                                long unused3 = C8657a.this.f38299a;
                                                long unused4 = C8657a.this.f38309w;
                                                C8657a.this.f38311z.getUrl();
                                                break loop0;
                                            }
                                            i += i2;
                                            j2 += (long) i2;
                                            if (j2 % 8192 == 0) {
                                                break;
                                            }
                                        } while (j2 != C8657a.this.f38299a - C8657a.this.f38309w);
                                        synchronized (C8657a.this.f38308t) {
                                            if (C8657a.this.f38310y) {
                                                C7723a.m33720a("CSJ_MediaDLPlay", "close stream " + C8657a.this.f38311z.getFileNameKey());
                                            } else if (C7658t.m33244vf(C8657a.this.f38301fo, bArr, j, i)) {
                                                j += (long) i;
                                            } else {
                                                C8826qa.m41121a("CSJ_MediaDLPlay", "append error, try again：" + j + "  offset = " + i + " key= " + C8657a.this.f38311z.getFileNameKey() + " fb: " + fd.valid() + " channel " + channel.isOpen());
                                            }
                                        }
                                        try {
                                            inputStreamMo34898t.close();
                                            if (abstractC7890czMo34997w != null) {
                                                abstractC7890czMo34997w.close();
                                            }
                                            abstractC7901qa.close();
                                            long length4 = C8657a.this.f38300dt.length();
                                            if (C8657a.this.f38302g && length4 == C8657a.this.f38299a && length4 > 0) {
                                                C8657a c8657a4 = C8657a.this;
                                                c8657a4.m40059vf(c8657a4.f38299a);
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th4) {
                                            C7723a.m33721a("CSJ_MediaDLPlay", "close stream error", th4);
                                            return;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    try {
                                        C8657a.this.f38302g = false;
                                        C8657a c8657a5 = C8657a.this;
                                        c8657a5.f38299a = c8657a5.f38307mj;
                                        C7723a.m33721a("CSJ_MediaDLPlay", "io error", th);
                                        if (inputStreamMo34898t != null) {
                                            inputStreamMo34898t.close();
                                        }
                                        if (abstractC7890czMo34997w != null) {
                                            abstractC7890czMo34997w.close();
                                        }
                                        abstractC7901qa.close();
                                        long length5 = C8657a.this.f38300dt.length();
                                        if (C8657a.this.f38302g && length5 == C8657a.this.f38299a && length5 > 0) {
                                            C8657a c8657a6 = C8657a.this;
                                            c8657a6.m40059vf(c8657a6.f38299a);
                                        }
                                        C8657a.this.m40061vf(true);
                                    } finally {
                                    }
                                }
                            } else {
                                C8657a.this.f38302g = false;
                                C8657a c8657a7 = C8657a.this;
                                c8657a7.f38299a = c8657a7.f38307mj;
                                abstractC7890czMo34997w = null;
                            }
                            if (inputStreamMo34898t != null) {
                                inputStreamMo34898t.close();
                            }
                            if (abstractC7890czMo34997w != null) {
                                abstractC7890czMo34997w.close();
                            }
                            abstractC7901qa.close();
                            long length6 = C8657a.this.f38300dt.length();
                            if (C8657a.this.f38302g && length6 == C8657a.this.f38299a && length6 > 0) {
                                C8657a c8657a8 = C8657a.this;
                                c8657a8.m40059vf(c8657a8.f38299a);
                            }
                        } catch (Throwable th6) {
                            C7723a.m33721a("CSJ_MediaDLPlay", "close stream error", th6);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        abstractC7890czMo34997w = null;
                    }
                } else {
                    C8657a.this.f38302g = false;
                    C8657a c8657a9 = C8657a.this;
                    c8657a9.f38299a = c8657a9.f38307mj;
                }
                C8657a.this.m40061vf(true);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m40060vf(long j, long j2, long j3, long j4, boolean z, long j5) {
        InterfaceC9813lg interfaceC9813lg;
        if ((z || this.f38303h.compareAndSet(false, true)) && (interfaceC9813lg = (InterfaceC9813lg) C9619dt.getService("event")) != null) {
            JSONObject jSONObject = new JSONObject();
            InterfaceC8191a interfaceC8191a = this.f38305ju;
            if (interfaceC8191a != null) {
                jSONObject = interfaceC8191a.mo37186vf();
            }
            try {
                jSONObject.put("totalLength", j);
                jSONObject.put("position", j2);
                jSONObject.put("cacheLength", j3);
                jSONObject.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, j4);
                C8196w c8196w = this.f38311z;
                if (c8196w != null) {
                    jSONObject.put("videoUrl", c8196w.getUrl());
                }
                jSONObject.put("startSaveLength", j5);
            } catch (Exception unused) {
            }
            interfaceC9813lg.onExceptionEvent("video_wait", jSONObject, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:? -> B:26:0x0070). Please report as a decompilation issue!!! */
    @Override // com.byazt.p484kl.InterfaceC8658t
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo40070vf(long j, byte[] bArr, int i, int i2) throws IOException {
        Object obj;
        try {
            if (j == this.f38299a) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            long j2 = -1;
            while (!this.f38310y) {
                Object obj2 = this.f38308t;
                synchronized (obj2) {
                    try {
                        long jM40051g = m40051g();
                        long j3 = j2 == -1 ? jM40051g : j2;
                        if (j < jM40051g) {
                            this.f38301fo.seek(j);
                            i4 = this.f38301fo.read(bArr, i, i2);
                        } else {
                            i3 += 33;
                            this.f38308t.wait(33L);
                            if (i3 >= 4000) {
                                obj = obj2;
                                try {
                                    m40060vf(this.f38299a, j, jM40051g, i3, false, j3);
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            }
                            if (i4 <= 0) {
                                return i4;
                            }
                            if (i3 >= 10000) {
                                m40060vf(this.f38299a, j, m40051g(), i3, true, j3);
                                throw new SocketTimeoutException();
                            }
                            j2 = j3;
                        }
                        obj = obj2;
                        if (i4 <= 0) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                        throw th;
                    }
                }
            }
            return -1;
        } catch (Throwable th3) {
            if (th3 instanceof IOException) {
                throw th3;
            }
            throw new IOException();
        }
    }

    @Override // com.byazt.p484kl.InterfaceC8658t
    /* JADX INFO: renamed from: a */
    public void mo40068a() {
        try {
            if (!this.f38310y) {
                this.f38301fo.close();
            }
            File file = this.f38300dt;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.f38304i;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } finally {
            try {
            } finally {
            }
        }
        synchronized (this.f38308t) {
            this.f38310y = true;
        }
    }

    /* JADX INFO: renamed from: g */
    private long m40051g() {
        if (m40055mj()) {
            return this.f38304i.length();
        }
        return this.f38300dt.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40059vf(long j) throws IOException {
        synchronized (this.f38308t) {
            if (this.f38304i.exists() && this.f38304i.length() >= j) {
                this.f38311z.getUrl();
                this.f38311z.getFileNameKey();
                return;
            }
            try {
            } finally {
            }
            if (!this.f38300dt.renameTo(this.f38304i)) {
                throw new IOException("Error renaming file " + this.f38300dt + " to " + this.f38304i + " for completion!");
            }
            RandomAccessFile randomAccessFile = this.f38301fo;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            if (!this.f38310y) {
                this.f38301fo = new RandomAccessFile(this.f38304i, "rw");
            }
            this.f38311z.getFileNameKey();
            this.f38311z.getUrl();
        }
    }

    @Override // com.byazt.p484kl.InterfaceC8658t
    /* JADX INFO: renamed from: t */
    public long mo40069t() throws IOException {
        if (m40055mj()) {
            this.f38299a = this.f38304i.length();
        } else {
            synchronized (this.f38308t) {
                int i = 0;
                do {
                    try {
                        if (this.f38299a == -2147483648L) {
                            try {
                                C8657a c8657a = this.f38306l;
                                if (c8657a != null) {
                                    this.f38299a = c8657a.m40071vf();
                                }
                                i += 15;
                                this.f38308t.wait(5L);
                            } catch (InterruptedException e) {
                                C8826qa.m41139vf(e);
                                throw new IOException("total length InterruptException");
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } while (i <= 10000);
                return -1L;
            }
        }
        C7723a.m33733vf("CSJ_MediaDLPlay", "totalLength= ", Long.valueOf(this.f38299a));
        return this.f38299a;
    }
}
