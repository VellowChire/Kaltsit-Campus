package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C4014hv;
import com.amap.api.col.p0933l.InterfaceC3857by;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.MapsInitializer;
import com.taobao.android.sopatch.common.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.amap.api.col.3l.bs */
/* JADX INFO: compiled from: NetFileFetch.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3851bs implements C4014hv.a {

    /* JADX INFO: renamed from: a */
    public C3852bt f6076a;

    /* JADX INFO: renamed from: d */
    public long f6079d;

    /* JADX INFO: renamed from: f */
    public C3846bn f6081f;

    /* JADX INFO: renamed from: h */
    public a f6083h;

    /* JADX INFO: renamed from: i */
    public Context f6084i;

    /* JADX INFO: renamed from: j */
    public InterfaceC3857by f6085j;

    /* JADX INFO: renamed from: k */
    public String f6086k;

    /* JADX INFO: renamed from: l */
    public C4022ic f6087l;

    /* JADX INFO: renamed from: m */
    public C3847bo f6088m;

    /* JADX INFO: renamed from: b */
    public long f6077b = 0;

    /* JADX INFO: renamed from: c */
    public long f6078c = 0;

    /* JADX INFO: renamed from: e */
    public boolean f6080e = true;

    /* JADX INFO: renamed from: g */
    public long f6082g = 0;

    /* JADX INFO: renamed from: n */
    public boolean f6089n = false;

    /* JADX INFO: renamed from: com.amap.api.col.3l.bs$a */
    /* JADX INFO: compiled from: NetFileFetch.java */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo3520c();
    }

    public C3851bs(C3852bt c3852bt, String str, Context context, InterfaceC3857by interfaceC3857by) throws IOException {
        this.f6076a = null;
        this.f6081f = C3846bn.m3561a(context.getApplicationContext());
        this.f6076a = c3852bt;
        this.f6084i = context;
        this.f6086k = str;
        this.f6085j = interfaceC3857by;
        m3584d();
    }

    /* JADX INFO: renamed from: c */
    public final void m3583c() throws IOException {
        C3858bz c3858bz = new C3858bz(this.f6086k);
        c3858bz.setConnectionTimeout(30000);
        c3858bz.setSoTimeout(30000);
        this.f6087l = new C4022ic(c3858bz, this.f6077b, this.f6078c, MapsInitializer.getProtocol() == 2);
        this.f6088m = new C3847bo(this.f6076a.m3591b() + File.separator + this.f6076a.m3592c(), this.f6077b);
    }

    /* JADX INFO: renamed from: d */
    public final void m3584d() {
        File file = new File(this.f6076a.m3591b() + this.f6076a.m3592c());
        if (file.exists()) {
            this.f6080e = false;
            this.f6077b = file.length();
            try {
                long jM3587g = m3587g();
                this.f6079d = jM3587g;
                this.f6078c = jM3587g;
                return;
            } catch (IOException unused) {
                InterfaceC3857by interfaceC3857by = this.f6085j;
                if (interfaceC3857by != null) {
                    interfaceC3857by.mo3395a(InterfaceC3857by.a.file_io_exception);
                    return;
                }
                return;
            }
        }
        this.f6077b = 0L;
        this.f6078c = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m3579a() {
        try {
            if (C3908dx.m3982d(this.f6084i)) {
                m3586f();
                if (C3946fh.f6694a != 1) {
                    InterfaceC3857by interfaceC3857by = this.f6085j;
                    if (interfaceC3857by != null) {
                        interfaceC3857by.mo3395a(InterfaceC3857by.a.amap_exception);
                        return;
                    }
                    return;
                }
                if (!m3585e()) {
                    this.f6080e = true;
                }
                if (this.f6080e) {
                    long jM3587g = m3587g();
                    this.f6079d = jM3587g;
                    if (jM3587g != -1 && jM3587g != -2) {
                        this.f6078c = jM3587g;
                    }
                    this.f6077b = 0L;
                }
                InterfaceC3857by interfaceC3857by2 = this.f6085j;
                if (interfaceC3857by2 != null) {
                    interfaceC3857by2.mo3411m();
                }
                if (this.f6077b >= this.f6078c) {
                    onFinish();
                    return;
                } else {
                    m3583c();
                    this.f6087l.m4983a(this);
                    return;
                }
            }
            InterfaceC3857by interfaceC3857by3 = this.f6085j;
            if (interfaceC3857by3 != null) {
                interfaceC3857by3.mo3395a(InterfaceC3857by.a.network_exception);
            }
        } catch (AMapException e) {
            C3987gv.m4789b(e, "SiteFileFetch", Constants.Stage.DOWNLOAD);
            InterfaceC3857by interfaceC3857by4 = this.f6085j;
            if (interfaceC3857by4 != null) {
                interfaceC3857by4.mo3395a(InterfaceC3857by.a.amap_exception);
            }
        } catch (IOException unused) {
            InterfaceC3857by interfaceC3857by5 = this.f6085j;
            if (interfaceC3857by5 != null) {
                interfaceC3857by5.mo3395a(InterfaceC3857by.a.file_io_exception);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3585e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6076a.m3591b());
        sb.append(File.separator);
        sb.append(this.f6076a.m3592c());
        return new File(sb.toString()).length() >= 10;
    }

    /* JADX INFO: renamed from: f */
    public final void m3586f() throws AMapException {
        if (C3946fh.f6694a != 1) {
            for (int i = 0; i < 3; i++) {
                try {
                    C3946fh.m4298a(this.f6084i, C3908dx.m3941a(), "", (Map<String, String>) null);
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "SiteFileFetch", "authOffLineDownLoad");
                    th.printStackTrace();
                }
                if (C3946fh.f6694a == 1) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.bs$b */
    /* JADX INFO: compiled from: NetFileFetch.java */
    public static class b extends AbstractC3887db {

        /* JADX INFO: renamed from: a */
        public final String f6090a;

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final Map<String, String> getRequestHead() {
            return null;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final boolean isSupportIPV6() {
            return false;
        }

        public b(String str) {
            this.f6090a = str;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            return this.f6090a;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getIPV6URL() {
            return getURL();
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m3587g() throws IOException {
        Map<String, String> mapM5053d;
        if (C3953fo.m4472a(this.f6084i, C3908dx.m3941a()).f6884a != C3953fo.c.SuccessCode) {
            return -1L;
        }
        String strM3590a = this.f6076a.m3590a();
        try {
            C4018hz.m5050b();
            mapM5053d = C4018hz.m5053d((AbstractC4020ia) new b(strM3590a), MapsInitializer.getProtocol() == 2);
        } catch (C3944ff e) {
            e.printStackTrace();
            mapM5053d = null;
        }
        int i = -1;
        if (mapM5053d != null) {
            for (String str : mapM5053d.keySet()) {
                if (Constants.Protocol.CONTENT_LENGTH.equalsIgnoreCase(str)) {
                    i = Integer.parseInt(mapM5053d.get(str));
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: h */
    public final void m3588h() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f6076a == null || jCurrentTimeMillis - this.f6082g <= 500) {
            return;
        }
        m3589i();
        this.f6082g = jCurrentTimeMillis;
        m3580a(this.f6077b);
    }

    /* JADX INFO: renamed from: i */
    public final void m3589i() {
        this.f6081f.m3568a(this.f6076a.m3594e(), this.f6076a.m3593d(), this.f6079d, this.f6077b, this.f6078c);
    }

    /* JADX INFO: renamed from: a */
    public final void m3580a(long j) {
        InterfaceC3857by interfaceC3857by;
        long j2 = this.f6079d;
        if (j2 <= 0 || (interfaceC3857by = this.f6085j) == null) {
            return;
        }
        interfaceC3857by.mo3394a(j2, j);
        this.f6082g = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public final void m3582b() {
        C4022ic c4022ic = this.f6087l;
        if (c4022ic != null) {
            c4022ic.m4982a();
        }
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onStop() {
        if (this.f6089n) {
            return;
        }
        InterfaceC3857by interfaceC3857by = this.f6085j;
        if (interfaceC3857by != null) {
            interfaceC3857by.mo3413o();
        }
        m3589i();
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onFinish() {
        m3588h();
        InterfaceC3857by interfaceC3857by = this.f6085j;
        if (interfaceC3857by != null) {
            interfaceC3857by.mo3412n();
        }
        C3847bo c3847bo = this.f6088m;
        if (c3847bo != null) {
            c3847bo.m3576a();
        }
        a aVar = this.f6083h;
        if (aVar != null) {
            aVar.mo3520c();
        }
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onException(Throwable th) {
        C3847bo c3847bo;
        this.f6089n = true;
        m3582b();
        InterfaceC3857by interfaceC3857by = this.f6085j;
        if (interfaceC3857by != null) {
            interfaceC3857by.mo3395a(InterfaceC3857by.a.network_exception);
        }
        if ((th instanceof IOException) || (c3847bo = this.f6088m) == null) {
            return;
        }
        c3847bo.m3576a();
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public final void onDownload(byte[] bArr, long j) {
        try {
            this.f6088m.m3575a(bArr);
            this.f6077b = j;
            m3588h();
        } catch (IOException e) {
            e.printStackTrace();
            C3987gv.m4789b(e, "fileAccessI", "fileAccessI.write(byte[] data)");
            InterfaceC3857by interfaceC3857by = this.f6085j;
            if (interfaceC3857by != null) {
                interfaceC3857by.mo3395a(InterfaceC3857by.a.file_io_exception);
            }
            C4022ic c4022ic = this.f6087l;
            if (c4022ic != null) {
                c4022ic.m4982a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3581a(a aVar) {
        this.f6083h = aVar;
    }
}
