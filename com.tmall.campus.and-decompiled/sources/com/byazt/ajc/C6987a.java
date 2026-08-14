package com.byazt.ajc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ajc.C6989i;
import com.byazt.ajc.C6993w;
import com.byazt.ajc.C6994y;
import com.byazt.fvh.C7907a;
import com.byazt.fvh.C7908t;
import com.byazt.fvh.C7909vf;
import com.byazt.gvs.AbstractC8079vf;
import com.byazt.njz.C9150vf;
import com.byazt.nmf.C9185t;
import com.byazt.nmf.C9186vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p546nm.AbstractC9166vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ajc.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 63})
public class C6987a extends AbstractC6992vf {

    /* JADX INFO: renamed from: h */
    public final int f28311h;

    /* JADX INFO: renamed from: ju */
    public final Object f28312ju;

    /* JADX INFO: renamed from: l */
    public final Object f28313l;

    /* JADX INFO: renamed from: lg */
    public final a f28314lg;

    /* JADX INFO: renamed from: com.byazt.ajc.a$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo26825vf(C6987a c6987a);
    }

    public C6987a(vf vfVar) {
        super(vfVar.f28316dt, vfVar.f28318i);
        this.f28311h = vfVar.f28319mj;
        this.f28314lg = vfVar.f28323y;
        this.f28313l = this;
        this.f28371mj = vfVar.f28321vf;
        this.f28375y = vfVar.f28315a;
        this.f28374w = vfVar.f28322w;
        this.f28367g = vfVar.f28320t;
        this.f28312ju = vfVar.f28317g;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f28373vf.mo36237vf(this.f28375y);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            m26823mj();
        } catch (Throwable unused) {
        }
        this.f28365dt.set(SystemClock.elapsedRealtime() - jElapsedRealtime);
        this.f28373vf.mo36233a(this.f28375y);
        a aVar = this.f28314lg;
        if (aVar != null) {
            aVar.mo26825vf(this);
        }
    }

    /* JADX INFO: renamed from: mj */
    private boolean m26823mj() throws C7909vf {
        while (this.f28367g.m26872vf()) {
            m26862dt();
            C6994y.vf vfVarM26871a = this.f28367g.m26871a();
            try {
                m26824vf(vfVarM26871a);
                return true;
            } catch (C6989i.vf unused) {
                m26868w();
                return false;
            } catch (C7908t unused2) {
                vfVarM26871a.m26874vf();
                m26868w();
            } catch (IOException e) {
                if (e instanceof SocketTimeoutException) {
                    vfVarM26871a.m26873a();
                }
                if (!m26861a()) {
                    m26868w();
                }
            } catch (Throwable unused3) {
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x015f, code lost:
    
        r0 = com.byazt.ajc.C6988dt.f28328i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0161, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0163, code lost:
    
        com.byazt.p505ln.C8826qa.m41121a("TAG_PROXY_DownloadTask", "download, more data received, currentCacheFileSize: " + r10 + ", max: " + r16.f28311h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x017c, code lost:
    
        com.byazt.njz.C9150vf.m42938vf(r11.mo43088dt());
        r12.m26844vf();
        m26866vf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0189, code lost:
    
        if (r0 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x018b, code lost:
    
        com.byazt.p505ln.C8826qa.m41121a("TAG_PROXY_DownloadTask", "cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x018e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0193, code lost:
    
        m26864t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0198, code lost:
    
        if (com.byazt.ajc.C6988dt.f28328i == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x019a, code lost:
    
        com.byazt.p505ln.C8826qa.m41136vf("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a4, code lost:
    
        com.byazt.njz.C9150vf.m42938vf(r11.mo43088dt());
        r12.m26844vf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ae, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m26824vf(C6994y.vf vfVar) throws Throwable {
        boolean z;
        String strM42934vf;
        byte[] bArr;
        File fileMo36224t = this.f28373vf.mo36224t(this.f28375y);
        long length = fileMo36224t.length();
        int i = this.f28311h;
        if (i > 0 && length >= i) {
            C8826qa.m41136vf("TAG_PROXY_DownloadTask", "no necessary to download for " + this.f28375y + ", cache file size: " + length + ", max: " + this.f28311h);
            return;
        }
        int iM26863i = m26863i();
        C9186vf c9186vfQuery = this.f28364a.query(this.f28375y, iM26863i);
        if (c9186vfQuery != null && length >= c9186vfQuery.f40861t) {
            if (C6988dt.f28328i) {
                C8826qa.m41136vf("TAG_PROXY_DownloadTask", "file download complete, key: " + this.f28375y);
                return;
            }
            return;
        }
        m26862dt();
        int i2 = (int) length;
        AbstractC9166vf abstractC9166vfM26865vf = m26865vf(vfVar, i2, this.f28311h, "GET");
        if (abstractC9166vfM26865vf == null) {
            return;
        }
        C6989i c6989i = null;
        try {
            m26862dt();
            strM42934vf = C9150vf.m42934vf(abstractC9166vfM26865vf, C6988dt.f28329mj, true);
        } catch (Throwable th) {
            th = th;
        }
        if (strM42934vf != null) {
            throw new C7908t(strM42934vf + ", rawKey: " + this.f28371mj + ", url: " + vfVar);
        }
        int iM42930vf = C9150vf.m42930vf(abstractC9166vfM26865vf);
        if (c9186vfQuery != null && c9186vfQuery.f40861t != iM42930vf) {
            if (C6988dt.f28328i) {
                C8826qa.m41125dt("TAG_PROXY_DownloadTask", "Content-Length not match, old: " + c9186vfQuery.f40861t + ", " + iM42930vf + ", key: " + this.f28375y);
            }
            throw new C7907a("Content-Length not match, old length: " + c9186vfQuery.f40861t + ", new length: " + iM42930vf + ", rawKey: " + this.f28371mj + ", currentUrl: " + vfVar + ", previousInfo: " + c9186vfQuery.f40860i);
        }
        C9150vf.m42932vf(abstractC9166vfM26865vf, this.f28364a, this.f28375y, iM26863i);
        C9186vf c9186vfQuery2 = this.f28364a.query(this.f28375y, iM26863i);
        int i3 = c9186vfQuery2 == null ? 0 : c9186vfQuery2.f40861t;
        InputStream inputStreamMo43088dt = abstractC9166vfM26865vf.mo43088dt();
        C6989i c6989i2 = new C6989i(fileMo36224t, C6988dt.f28332w ? "rwd" : "rw");
        try {
            c6989i2.m26845vf(length);
            if (C6988dt.f28328i) {
                C8826qa.m41136vf("TAG_PROXY_DownloadTask", "preload start from: ".concat(String.valueOf(length)));
            }
            bArr = new byte[8192];
        } catch (Throwable th2) {
            th = th2;
            c6989i = c6989i2;
            z = true;
        }
        while (true) {
            int i4 = inputStreamMo43088dt.read(bArr);
            if (i4 >= 0) {
                m26862dt();
                if (i4 > 0) {
                    c6989i2.m26846vf(bArr, 0, i4);
                    i2 += i4;
                    this.f28372t.addAndGet(i4);
                    m26867vf(i3, i2);
                }
                int i5 = this.f28311h;
                if (i5 > 0 && i2 >= i5) {
                    break;
                } else {
                    m26862dt();
                }
            } else {
                try {
                    break;
                } catch (Throwable th3) {
                    th = th3;
                    c6989i = c6989i2;
                    z = false;
                }
            }
            C9150vf.m42938vf(abstractC9166vfM26865vf.mo43088dt());
            if (c6989i != null) {
                c6989i.m26844vf();
            }
            if (z) {
                m26866vf();
                if (C6988dt.f28328i) {
                    C8826qa.m41121a("TAG_PROXY_DownloadTask", "cancel call");
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ajc.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, 108})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public String f28315a;

        /* JADX INFO: renamed from: dt */
        public AbstractC8079vf f28316dt;

        /* JADX INFO: renamed from: g */
        public Object f28317g;

        /* JADX INFO: renamed from: i */
        public C9185t f28318i;

        /* JADX INFO: renamed from: mj */
        public int f28319mj;

        /* JADX INFO: renamed from: t */
        public C6994y f28320t;

        /* JADX INFO: renamed from: vf */
        public String f28321vf;

        /* JADX INFO: renamed from: w */
        public List<C6993w.a> f28322w;

        /* JADX INFO: renamed from: y */
        public a f28323y;

        /* JADX INFO: renamed from: vf */
        public vf m26833vf(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.f28321vf = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26826a(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.f28315a = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26829vf(C6994y c6994y) {
            if (c6994y == null) {
                throw new IllegalArgumentException("urls is empty");
            }
            this.f28320t = c6994y;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26830vf(AbstractC8079vf abstractC8079vf) {
            if (abstractC8079vf == null) {
                throw new IllegalArgumentException("cache == null");
            }
            this.f28316dt = abstractC8079vf;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26831vf(C9185t c9185t) {
            if (c9185t == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.f28318i = c9185t;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26834vf(List<C6993w.a> list) {
            this.f28322w = list;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26827vf(int i) {
            this.f28319mj = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26828vf(a aVar) {
            this.f28323y = aVar;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m26832vf(Object obj) {
            this.f28317g = obj;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C6987a m26835vf() {
            if (this.f28316dt == null || this.f28318i == null || TextUtils.isEmpty(this.f28321vf) || TextUtils.isEmpty(this.f28315a) || this.f28320t == null) {
                throw new IllegalArgumentException();
            }
            return new C6987a(this);
        }
    }
}
