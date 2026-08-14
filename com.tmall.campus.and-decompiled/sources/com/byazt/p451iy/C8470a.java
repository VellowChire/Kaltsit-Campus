package com.byazt.p451iy;

import android.content.Context;
import com.byazt.aju.C6995a;
import com.byazt.enx.C7658t;
import com.byazt.eyk.C7723a;
import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.iy.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 58, 63})
public class C8470a {

    /* JADX INFO: renamed from: a */
    public InterfaceC9639ju f37290a;

    /* JADX INFO: renamed from: dt */
    public File f37291dt;

    /* JADX INFO: renamed from: i */
    public File f37292i;

    /* JADX INFO: renamed from: vf */
    public Context f37295vf;

    /* JADX INFO: renamed from: t */
    public volatile boolean f37294t = false;

    /* JADX INFO: renamed from: w */
    public final List<InterfaceC9635fo.vf> f37296w = new ArrayList();

    /* JADX INFO: renamed from: mj */
    public volatile boolean f37293mj = false;

    public C8470a(Context context, InterfaceC9639ju interfaceC9639ju) {
        this.f37291dt = null;
        this.f37292i = null;
        this.f37295vf = context;
        this.f37290a = interfaceC9639ju;
        this.f37291dt = C7658t.m33241a(interfaceC9639ju.getCacheParentDir(), interfaceC9639ju.getFileNameKey());
        this.f37292i = C7658t.m33242t(interfaceC9639ju.getCacheParentDir(), interfaceC9639ju.getFileNameKey());
    }

    /* JADX INFO: renamed from: vf */
    public void m38774vf(InterfaceC9635fo.vf vfVar) {
        if (this.f37293mj) {
            synchronized (InterfaceC9635fo.vf.class) {
                this.f37296w.add(vfVar);
            }
            return;
        }
        this.f37296w.add(vfVar);
        if (m38759a()) {
            C7723a.m33731vf("VideoPreload", "Cache file is exist");
            this.f37290a.setSourceType(1);
            m38770vf(this.f37290a, 200);
            C8471t.m38777vf(this.f37290a);
            return;
        }
        this.f37293mj = true;
        this.f37290a.setSourceType(0);
        m38764t();
    }

    /* JADX INFO: renamed from: a */
    private boolean m38759a() {
        if (this.f37292i.exists()) {
            return true;
        }
        if (!this.f37290a.isPreloadAll()) {
            if (this.f37291dt.length() >= this.f37290a.getPreloadSize()) {
                return true;
            }
            if (this.f37290a.getPitayaCacheSize() > 0 && this.f37291dt.length() >= this.f37290a.getPitayaCacheSize()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private void m38764t() {
        C7898l.vf vfVar;
        if (C6995a.m26878t() != null) {
            vfVar = C6995a.m26878t().m34933a();
        } else {
            vfVar = new C7898l.vf("v_preload");
        }
        long connectTimeOutMills = this.f37290a.getConnectTimeOutMills();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vfVar.m34938vf(connectTimeOutMills, timeUnit).m34936a(this.f37290a.getReadTimeOutMills(), timeUnit).m34937t(this.f37290a.getWriteTimeOutMills(), timeUnit);
        C7898l c7898lM34944vf = vfVar.m34944vf();
        AbstractC7894h.vf vfVar2 = new AbstractC7894h.vf();
        final long length = this.f37291dt.length();
        int preloadSize = this.f37290a.getPreloadSize();
        boolean zIsPreloadAll = this.f37290a.isPreloadAll();
        int pitayaCacheSize = this.f37290a.getPitayaCacheSize();
        if (pitayaCacheSize > 0) {
            if (pitayaCacheSize >= this.f37290a.getVideoSize()) {
                zIsPreloadAll = true;
            } else {
                preloadSize = pitayaCacheSize;
            }
        }
        if (zIsPreloadAll) {
            vfVar2.m34929vf("RANGE", "bytes=" + length + "-").m34927vf(this.f37290a.getUrl()).m34921vf().m34920a();
        } else {
            vfVar2.m34929vf("RANGE", "bytes=" + length + "-" + preloadSize).m34927vf(this.f37290a.getUrl()).m34921vf().m34920a();
        }
        c7898lM34944vf.mo34934vf(vfVar2.m34920a()).mo34894vf(new InterfaceC7902t() { // from class: com.byazt.iy.a.1
            @Override // com.byazt.p378fv.InterfaceC7902t
            public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                C8470a c8470a = C8470a.this;
                c8470a.m38771vf(c8470a.f37290a, 601, iOException.getMessage());
                C8471t.m38777vf(C8470a.this.f37290a);
            }

            /* JADX WARN: Removed duplicated region for block: B:69:0x01f5 A[Catch: all -> 0x01fa, TryCatch #6 {all -> 0x01fa, blocks: (B:67:0x01e5, B:69:0x01f5, B:72:0x01fc), top: B:87:0x01e5 }] */
            @Override // com.byazt.p378fv.InterfaceC7902t
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws IOException {
                Closeable closeable;
                int iMo34993t;
                boolean zMo34990dt;
                InputStream inputStreamMo34898t;
                AbstractC7890cz abstractC7890czMo34997w;
                long jMo34899vf;
                RandomAccessFile randomAccessFile;
                C8470a c8470a;
                long j = length;
                AbstractC7890cz abstractC7890cz = null;
                try {
                    if (abstractC7901qa == null) {
                        try {
                            c8470a = C8470a.this;
                            iMo34993t = 601;
                        } catch (Throwable th) {
                            th = th;
                            iMo34993t = 601;
                        }
                        try {
                            c8470a.m38771vf(c8470a.f37290a, 601, "Network link failed.");
                            randomAccessFile = null;
                            abstractC7890czMo34997w = null;
                            inputStreamMo34898t = null;
                            C8470a.this.m38772vf(randomAccessFile);
                            C8470a.this.m38772vf(inputStreamMo34898t);
                            C8470a.this.m38772vf(abstractC7890czMo34997w);
                            C8470a.this.m38772vf(abstractC7901qa);
                            C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = null;
                            abstractC7890cz = null;
                            inputStreamMo34898t = null;
                            C8826qa.m41139vf(th);
                            C8470a.this.m38760dt();
                            C8470a c8470a2 = C8470a.this;
                            InterfaceC9639ju interfaceC9639ju = c8470a2.f37290a;
                            if (abstractC7901qa != null) {
                            }
                            c8470a2.m38771vf(interfaceC9639ju, iMo34993t, th.getMessage());
                            C8470a.this.m38772vf(closeable);
                            C8470a.this.m38772vf(inputStreamMo34898t);
                            C8470a.this.m38772vf(abstractC7890cz);
                            C8470a.this.m38772vf(abstractC7901qa);
                            C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                        }
                        C8471t.m38777vf(C8470a.this.f37290a);
                    }
                    try {
                        zMo34990dt = abstractC7901qa.mo34990dt();
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = null;
                        iMo34993t = 601;
                        abstractC7890cz = null;
                        inputStreamMo34898t = null;
                        C8826qa.m41139vf(th);
                        C8470a.this.m38760dt();
                        C8470a c8470a22 = C8470a.this;
                        InterfaceC9639ju interfaceC9639ju2 = c8470a22.f37290a;
                        if (abstractC7901qa != null) {
                        }
                        c8470a22.m38771vf(interfaceC9639ju2, iMo34993t, th.getMessage());
                        C8470a.this.m38772vf(closeable);
                        C8470a.this.m38772vf(inputStreamMo34898t);
                        C8470a.this.m38772vf(abstractC7890cz);
                        C8470a.this.m38772vf(abstractC7901qa);
                        C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                        C8471t.m38777vf(C8470a.this.f37290a);
                    }
                    if (!zMo34990dt) {
                        try {
                            C8470a c8470a3 = C8470a.this;
                            c8470a3.m38771vf(c8470a3.f37290a, abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i());
                            C8470a.this.m38772vf((Closeable) null);
                            C8470a.this.m38772vf((Closeable) null);
                            C8470a.this.m38772vf((Closeable) null);
                            C8470a.this.m38772vf(abstractC7901qa);
                            C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                        } catch (Throwable th4) {
                            th = th4;
                            closeable = null;
                            inputStreamMo34898t = null;
                            iMo34993t = 601;
                            C8826qa.m41139vf(th);
                            C8470a.this.m38760dt();
                            C8470a c8470a222 = C8470a.this;
                            InterfaceC9639ju interfaceC9639ju22 = c8470a222.f37290a;
                            if (abstractC7901qa != null) {
                            }
                            c8470a222.m38771vf(interfaceC9639ju22, iMo34993t, th.getMessage());
                            C8470a.this.m38772vf(closeable);
                            C8470a.this.m38772vf(inputStreamMo34898t);
                            C8470a.this.m38772vf(abstractC7890cz);
                            C8470a.this.m38772vf(abstractC7901qa);
                            C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                        }
                        C8471t.m38777vf(C8470a.this.f37290a);
                    }
                    AbstractC7890cz abstractC7890czMo34997w2 = abstractC7901qa.mo34997w();
                    try {
                        abstractC7890czMo34997w = abstractC7901qa.mo34997w();
                        if (!zMo34990dt || abstractC7890czMo34997w == null) {
                            inputStreamMo34898t = null;
                            jMo34899vf = 0;
                        } else {
                            try {
                                jMo34899vf = length + abstractC7890czMo34997w.mo34899vf();
                                inputStreamMo34898t = abstractC7890czMo34997w.mo34898t();
                            } catch (Throwable th5) {
                                th = th5;
                                closeable = null;
                                inputStreamMo34898t = null;
                                abstractC7890cz = abstractC7890czMo34997w;
                                iMo34993t = 601;
                                C8826qa.m41139vf(th);
                                C8470a.this.m38760dt();
                                C8470a c8470a2222 = C8470a.this;
                                InterfaceC9639ju interfaceC9639ju222 = c8470a2222.f37290a;
                                if (abstractC7901qa != null) {
                                }
                                c8470a2222.m38771vf(interfaceC9639ju222, iMo34993t, th.getMessage());
                                C8470a.this.m38772vf(closeable);
                                C8470a.this.m38772vf(inputStreamMo34898t);
                                C8470a.this.m38772vf(abstractC7890cz);
                                C8470a.this.m38772vf(abstractC7901qa);
                                C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                                C8471t.m38777vf(C8470a.this.f37290a);
                            }
                        }
                        try {
                            if (inputStreamMo34898t == null) {
                                C8470a c8470a4 = C8470a.this;
                                c8470a4.m38771vf(c8470a4.f37290a, abstractC7901qa.mo34993t(), abstractC7901qa.mo34991i());
                                C8470a.this.m38772vf((Closeable) null);
                                C8470a.this.m38772vf(inputStreamMo34898t);
                                C8470a.this.m38772vf(abstractC7890czMo34997w);
                                C8470a.this.m38772vf(abstractC7901qa);
                                C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                            } else {
                                try {
                                    randomAccessFile = new RandomAccessFile(C8470a.this.f37291dt, "rw");
                                    byte[] bArr = new byte[8192];
                                    int i = 0;
                                    long j2 = 0;
                                    while (true) {
                                        int i2 = inputStreamMo34898t.read(bArr, i, 8192 - i);
                                        if (i2 == -1) {
                                            if (C8470a.this.f37290a.isPreloadAll() && jMo34899vf == C8470a.this.f37291dt.length()) {
                                                C8470a.this.m38762i();
                                            }
                                            C8470a c8470a5 = C8470a.this;
                                            c8470a5.m38770vf(c8470a5.f37290a, abstractC7901qa.mo34993t());
                                        } else {
                                            if (C8470a.this.f37294t) {
                                                C8470a c8470a6 = C8470a.this;
                                                c8470a6.m38758a(c8470a6.f37290a, abstractC7901qa.mo34993t());
                                                C8470a.this.m38772vf(randomAccessFile);
                                                C8470a.this.m38772vf(inputStreamMo34898t);
                                                C8470a.this.m38772vf(abstractC7890czMo34997w);
                                                C8470a.this.m38772vf(abstractC7901qa);
                                                C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                                                break;
                                            }
                                            i += i2;
                                            j2 += (long) i2;
                                            if (j2 % 8192 == 0 || j2 == jMo34899vf - length) {
                                                C7658t.m33244vf(randomAccessFile, bArr, j, i);
                                                j += (long) i;
                                                i = 0;
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    abstractC7890cz = abstractC7890czMo34997w;
                                    closeable = null;
                                    iMo34993t = 601;
                                    C8826qa.m41139vf(th);
                                    C8470a.this.m38760dt();
                                    C8470a c8470a22222 = C8470a.this;
                                    InterfaceC9639ju interfaceC9639ju2222 = c8470a22222.f37290a;
                                    if (abstractC7901qa != null) {
                                    }
                                    c8470a22222.m38771vf(interfaceC9639ju2222, iMo34993t, th.getMessage());
                                    C8470a.this.m38772vf(closeable);
                                    C8470a.this.m38772vf(inputStreamMo34898t);
                                    C8470a.this.m38772vf(abstractC7890cz);
                                    C8470a.this.m38772vf(abstractC7901qa);
                                    C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            closeable = null;
                            abstractC7890cz = abstractC7890czMo34997w;
                            iMo34993t = 601;
                            C8826qa.m41139vf(th);
                            C8470a.this.m38760dt();
                            C8470a c8470a222222 = C8470a.this;
                            InterfaceC9639ju interfaceC9639ju22222 = c8470a222222.f37290a;
                            if (abstractC7901qa != null) {
                            }
                            c8470a222222.m38771vf(interfaceC9639ju22222, iMo34993t, th.getMessage());
                            C8470a.this.m38772vf(closeable);
                            C8470a.this.m38772vf(inputStreamMo34898t);
                            C8470a.this.m38772vf(abstractC7890cz);
                            C8470a.this.m38772vf(abstractC7901qa);
                            C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                            C8471t.m38777vf(C8470a.this.f37290a);
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        abstractC7890cz = abstractC7890czMo34997w2;
                        closeable = null;
                        iMo34993t = 601;
                        inputStreamMo34898t = null;
                        C8826qa.m41139vf(th);
                        C8470a.this.m38760dt();
                        C8470a c8470a2222222 = C8470a.this;
                        InterfaceC9639ju interfaceC9639ju222222 = c8470a2222222.f37290a;
                        if (abstractC7901qa != null) {
                        }
                        c8470a2222222.m38771vf(interfaceC9639ju222222, iMo34993t, th.getMessage());
                        C8470a.this.m38772vf(closeable);
                        C8470a.this.m38772vf(inputStreamMo34898t);
                        C8470a.this.m38772vf(abstractC7890cz);
                        C8470a.this.m38772vf(abstractC7901qa);
                        C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                    }
                    C8471t.m38777vf(C8470a.this.f37290a);
                    C8826qa.m41139vf(th);
                    C8470a.this.m38760dt();
                    C8470a c8470a22222222 = C8470a.this;
                    InterfaceC9639ju interfaceC9639ju2222222 = c8470a22222222.f37290a;
                    if (abstractC7901qa != null) {
                        iMo34993t = abstractC7901qa.mo34993t();
                    }
                    c8470a22222222.m38771vf(interfaceC9639ju2222222, iMo34993t, th.getMessage());
                    C8470a.this.m38772vf(closeable);
                    C8470a.this.m38772vf(inputStreamMo34898t);
                    C8470a.this.m38772vf(abstractC7890cz);
                    C8470a.this.m38772vf(abstractC7901qa);
                    C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                    C8471t.m38777vf(C8470a.this.f37290a);
                } catch (Throwable th9) {
                    C8470a.this.m38772vf(closeable);
                    C8470a.this.m38772vf(inputStreamMo34898t);
                    C8470a.this.m38772vf(abstractC7890cz);
                    C8470a.this.m38772vf(abstractC7901qa);
                    C7723a.m33733vf("VideoPreload", "Pre finally ", C8470a.this.f37290a.getUrl(), " Preload size=", Integer.valueOf(C8470a.this.f37290a.getPreloadSize()));
                    C8471t.m38777vf(C8470a.this.f37290a);
                    throw th9;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38772vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9639ju m38773vf() {
        return this.f37290a;
    }

    /* JADX INFO: renamed from: vf */
    public void m38775vf(boolean z) {
        this.f37294t = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38770vf(InterfaceC9639ju interfaceC9639ju, int i) {
        synchronized (InterfaceC9635fo.vf.class) {
            try {
                for (InterfaceC9635fo.vf vfVar : this.f37296w) {
                    if (vfVar != null) {
                        vfVar.onVideoPreloadSuccess(interfaceC9639ju, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38771vf(InterfaceC9639ju interfaceC9639ju, int i, String str) {
        synchronized (InterfaceC9635fo.vf.class) {
            try {
                for (InterfaceC9635fo.vf vfVar : this.f37296w) {
                    if (vfVar != null) {
                        vfVar.onVideoPreloadFail(interfaceC9639ju, i, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38758a(InterfaceC9639ju interfaceC9639ju, int i) {
        synchronized (InterfaceC9635fo.vf.class) {
            try {
                for (InterfaceC9635fo.vf vfVar : this.f37296w) {
                    if (vfVar != null) {
                        vfVar.cancel(interfaceC9639ju, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m38760dt() {
        try {
            this.f37292i.delete();
            this.f37291dt.delete();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m38762i() {
        try {
            if (this.f37291dt.renameTo(this.f37292i)) {
                return;
            }
            throw new IOException("Error renaming file " + this.f37291dt + " to " + this.f37292i + " for completion!");
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            C7723a.m33731vf("VideoPreload", th.getMessage());
        }
    }
}
