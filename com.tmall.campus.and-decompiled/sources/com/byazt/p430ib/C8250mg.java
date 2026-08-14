package com.byazt.p430ib;

import com.byazt.p430ib.C8246jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Closeable;

/* JADX INFO: renamed from: com.byazt.ib.mg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1719})
public final class C8250mg implements Closeable {

    /* JADX INFO: renamed from: a */
    public final EnumC8240e f36067a;

    /* JADX INFO: renamed from: dt */
    public final String f36068dt;

    /* JADX INFO: renamed from: fo */
    public final C8250mg f36069fo;

    /* JADX INFO: renamed from: g */
    public final C8250mg f36070g;

    /* JADX INFO: renamed from: i */
    public final C8238cz f36071i;

    /* JADX INFO: renamed from: ju */
    public volatile C8239dt f36072ju;

    /* JADX INFO: renamed from: l */
    public final long f36073l;

    /* JADX INFO: renamed from: mj */
    public final AbstractC8243gn f36074mj;

    /* JADX INFO: renamed from: t */
    public final int f36075t;

    /* JADX INFO: renamed from: vf */
    public final C8263ww f36076vf;

    /* JADX INFO: renamed from: w */
    public final C8246jq f36077w;

    /* JADX INFO: renamed from: y */
    public final C8250mg f36078y;

    /* JADX INFO: renamed from: z */
    public final long f36079z;

    public C8250mg(vf vfVar) {
        this.f36076vf = vfVar.f36088vf;
        this.f36067a = vfVar.f36080a;
        this.f36075t = vfVar.f36087t;
        this.f36068dt = vfVar.f36081dt;
        this.f36071i = vfVar.f36084i;
        this.f36077w = vfVar.f36089w.m37464vf();
        this.f36074mj = vfVar.f36086mj;
        this.f36078y = vfVar.f36090y;
        this.f36070g = vfVar.f36083g;
        this.f36069fo = vfVar.f36082fo;
        this.f36079z = vfVar.f36091z;
        this.f36073l = vfVar.f36085l;
    }

    /* JADX INFO: renamed from: vf */
    public C8263ww m37489vf() {
        return this.f36076vf;
    }

    /* JADX INFO: renamed from: a */
    public EnumC8240e m37478a() {
        return this.f36067a;
    }

    /* JADX INFO: renamed from: t */
    public int m37488t() {
        return this.f36075t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m37479dt() {
        int i = this.f36075t;
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: i */
    public String m37483i() {
        return this.f36068dt;
    }

    /* JADX INFO: renamed from: w */
    public C8238cz m37492w() {
        return this.f36071i;
    }

    /* JADX INFO: renamed from: vf */
    public String m37490vf(String str) {
        return m37491vf(str, null);
    }

    /* JADX INFO: renamed from: vf */
    public String m37491vf(String str, String str2) {
        String strM37457vf = this.f36077w.m37457vf(str);
        return strM37457vf != null ? strM37457vf : str2;
    }

    /* JADX INFO: renamed from: mj */
    public C8246jq m37487mj() {
        return this.f36077w;
    }

    /* JADX INFO: renamed from: y */
    public AbstractC8243gn m37493y() {
        return this.f36074mj;
    }

    /* JADX INFO: renamed from: g */
    public vf m37481g() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: fo */
    public C8250mg m37480fo() {
        return this.f36078y;
    }

    /* JADX INFO: renamed from: z */
    public C8250mg m37494z() {
        return this.f36069fo;
    }

    /* JADX INFO: renamed from: l */
    public C8239dt m37485l() {
        C8239dt c8239dt = this.f36072ju;
        if (c8239dt != null) {
            return c8239dt;
        }
        C8239dt c8239dtM37401vf = C8239dt.m37401vf(this.f36077w);
        this.f36072ju = c8239dtM37401vf;
        return c8239dtM37401vf;
    }

    /* JADX INFO: renamed from: ju */
    public long m37484ju() {
        return this.f36079z;
    }

    /* JADX INFO: renamed from: h */
    public long m37482h() {
        return this.f36073l;
    }

    /* JADX INFO: renamed from: lg */
    public C8265yz m37486lg() {
        C8263ww c8263ww = this.f36076vf;
        if (c8263ww == null) {
            return null;
        }
        return c8263ww.f36251w;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC8243gn abstractC8243gn = this.f36074mj;
        if (abstractC8243gn == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abstractC8243gn.close();
    }

    public String toString() {
        return "Response{protocol=" + this.f36067a + ", code=" + this.f36075t + ", message=" + this.f36068dt + ", url=" + this.f36076vf.m37661vf() + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: com.byazt.ib.mg$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1849})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public EnumC8240e f36080a;

        /* JADX INFO: renamed from: dt */
        public String f36081dt;

        /* JADX INFO: renamed from: fo */
        public C8250mg f36082fo;

        /* JADX INFO: renamed from: g */
        public C8250mg f36083g;

        /* JADX INFO: renamed from: i */
        public C8238cz f36084i;

        /* JADX INFO: renamed from: l */
        public long f36085l;

        /* JADX INFO: renamed from: mj */
        public AbstractC8243gn f36086mj;

        /* JADX INFO: renamed from: t */
        public int f36087t;

        /* JADX INFO: renamed from: vf */
        public C8263ww f36088vf;

        /* JADX INFO: renamed from: w */
        public C8246jq.vf f36089w;

        /* JADX INFO: renamed from: y */
        public C8250mg f36090y;

        /* JADX INFO: renamed from: z */
        public long f36091z;

        public vf() {
            this.f36087t = -1;
            this.f36089w = new C8246jq.vf();
        }

        public vf(C8250mg c8250mg) {
            this.f36087t = -1;
            this.f36088vf = c8250mg.f36076vf;
            this.f36080a = c8250mg.f36067a;
            this.f36087t = c8250mg.f36075t;
            this.f36081dt = c8250mg.f36068dt;
            this.f36084i = c8250mg.f36071i;
            this.f36089w = c8250mg.f36077w.m37451a();
            this.f36086mj = c8250mg.f36074mj;
            this.f36090y = c8250mg.f36078y;
            this.f36083g = c8250mg.f36070g;
            this.f36082fo = c8250mg.f36069fo;
            this.f36091z = c8250mg.f36079z;
            this.f36085l = c8250mg.f36073l;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37507vf(C8263ww c8263ww) {
            this.f36088vf = c8263ww;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37503vf(EnumC8240e enumC8240e) {
            this.f36080a = enumC8240e;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37500vf(int i) {
            this.f36087t = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37508vf(String str) {
            this.f36081dt = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37502vf(C8238cz c8238cz) {
            this.f36084i = c8238cz;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37509vf(String str, String str2) {
            this.f36089w.m37463vf(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37505vf(C8246jq c8246jq) {
            this.f36089w = c8246jq.m37451a();
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37504vf(AbstractC8243gn abstractC8243gn) {
            this.f36086mj = abstractC8243gn;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37506vf(C8250mg c8250mg) {
            if (c8250mg != null) {
                m37496vf("networkResponse", c8250mg);
            }
            this.f36090y = c8250mg;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37498a(C8250mg c8250mg) {
            if (c8250mg != null) {
                m37496vf("cacheResponse", c8250mg);
            }
            this.f36083g = c8250mg;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        private void m37496vf(String str, C8250mg c8250mg) {
            if (c8250mg.f36074mj != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (c8250mg.f36078y != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (c8250mg.f36070g != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (c8250mg.f36069fo == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        /* JADX INFO: renamed from: t */
        public vf m37499t(C8250mg c8250mg) {
            if (c8250mg != null) {
                m37495dt(c8250mg);
            }
            this.f36082fo = c8250mg;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        private void m37495dt(C8250mg c8250mg) {
            if (c8250mg.f36074mj != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* JADX INFO: renamed from: vf */
        public vf m37501vf(long j) {
            this.f36091z = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37497a(long j) {
            this.f36085l = j;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8250mg m37510vf() {
            if (this.f36088vf == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f36080a == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f36087t < 0) {
                throw new IllegalStateException("code < 0: " + this.f36087t);
            }
            if (this.f36081dt == null) {
                throw new IllegalStateException("message == null");
            }
            return new C8250mg(this);
        }
    }
}
