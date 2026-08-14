package com.byazt.p430ib;

import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.byazt.ib.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public final class C8266z {

    /* JADX INFO: renamed from: a */
    public static final C8266z f36283a;

    /* JADX INFO: renamed from: t */
    public static final C8266z f36284t;

    /* JADX INFO: renamed from: vf */
    public static final C8266z f36285vf;

    /* JADX INFO: renamed from: y */
    public static final C8264y[] f36286y;

    /* JADX INFO: renamed from: dt */
    public final boolean f36287dt;

    /* JADX INFO: renamed from: i */
    public final boolean f36288i;

    /* JADX INFO: renamed from: mj */
    public final String[] f36289mj;

    /* JADX INFO: renamed from: w */
    public final String[] f36290w;

    static {
        C8264y[] c8264yArr = {C8264y.f36274z, C8264y.f36265ju, C8264y.f36266l, C8264y.f36262h, C8264y.f36269qa, C8264y.f36267lg, C8264y.f36268mj, C8264y.f36261g, C8264y.f36273y, C8264y.f36260fo, C8264y.f36263i, C8264y.f36272w, C8264y.f36270t, C8264y.f36259dt, C8264y.f36258a};
        f36286y = c8264yArr;
        vf vfVarM37704vf = new vf(true).m37704vf(c8264yArr);
        EnumC8257r enumC8257r = EnumC8257r.TLS_1_3;
        EnumC8257r enumC8257r2 = EnumC8257r.TLS_1_2;
        EnumC8257r enumC8257r3 = EnumC8257r.TLS_1_1;
        EnumC8257r enumC8257r4 = EnumC8257r.TLS_1_0;
        C8266z c8266zM37706vf = vfVarM37704vf.m37703vf(enumC8257r, enumC8257r2, enumC8257r3, enumC8257r4).m37702vf(true).m37706vf();
        f36285vf = c8266zM37706vf;
        f36283a = new vf(c8266zM37706vf).m37703vf(enumC8257r4).m37702vf(true).m37706vf();
        f36284t = new vf(false).m37706vf();
    }

    public C8266z(vf vfVar) {
        this.f36287dt = vfVar.f36294vf;
        this.f36290w = vfVar.f36291a;
        this.f36289mj = vfVar.f36293t;
        this.f36288i = vfVar.f36292dt;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37699vf() {
        return this.f36287dt;
    }

    /* JADX INFO: renamed from: a */
    public List<C8264y> m37695a() {
        String[] strArr = this.f36290w;
        if (strArr != null) {
            return C8264y.m37678vf(strArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public List<EnumC8257r> m37697t() {
        String[] strArr = this.f36289mj;
        if (strArr != null) {
            return EnumC8257r.m37583vf(strArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m37696dt() {
        return this.f36288i;
    }

    /* JADX INFO: renamed from: vf */
    public void m37698vf(SSLSocket sSLSocket, boolean z) {
        C8266z c8266zM37694a = m37694a(sSLSocket, z);
        String[] strArr = c8266zM37694a.f36289mj;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = c8266zM37694a.f36290w;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    /* JADX INFO: renamed from: a */
    private C8266z m37694a(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.f36290w != null) {
            enabledCipherSuites = C9649t.m46163vf(C8264y.f36271vf, sSLSocket.getEnabledCipherSuites(), this.f36290w);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f36289mj != null) {
            enabledProtocols = C9649t.m46163vf(C9649t.f43304y, sSLSocket.getEnabledProtocols(), this.f36289mj);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iM46146vf = C9649t.m46146vf(C8264y.f36271vf, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iM46146vf != -1) {
            enabledCipherSuites = C9649t.m46164vf(enabledCipherSuites, supportedCipherSuites[iM46146vf]);
        }
        return new vf(this).m37705vf(enabledCipherSuites).m37701a(enabledProtocols).m37706vf();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37700vf(SSLSocket sSLSocket) {
        if (!this.f36287dt) {
            return false;
        }
        String[] strArr = this.f36289mj;
        if (strArr != null && !C9649t.m46137a(C9649t.f43304y, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f36290w;
        return strArr2 == null || C9649t.m46137a(C8264y.f36271vf, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8266z)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C8266z c8266z = (C8266z) obj;
        boolean z = this.f36287dt;
        if (z != c8266z.f36287dt) {
            return false;
        }
        return !z || (Arrays.equals(this.f36290w, c8266z.f36290w) && Arrays.equals(this.f36289mj, c8266z.f36289mj) && this.f36288i == c8266z.f36288i);
    }

    public int hashCode() {
        if (this.f36287dt) {
            return ((((Arrays.hashCode(this.f36290w) + 527) * 31) + Arrays.hashCode(this.f36289mj)) * 31) + (!this.f36288i ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f36287dt) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.f36290w != null ? m37695a().toString() : "[all enabled]") + ", tlsVersions=" + (this.f36289mj != null ? m37697t().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.f36288i + ")";
    }

    /* JADX INFO: renamed from: com.byazt.ib.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public String[] f36291a;

        /* JADX INFO: renamed from: dt */
        public boolean f36292dt;

        /* JADX INFO: renamed from: t */
        public String[] f36293t;

        /* JADX INFO: renamed from: vf */
        public boolean f36294vf;

        public vf(boolean z) {
            this.f36294vf = z;
        }

        public vf(C8266z c8266z) {
            this.f36294vf = c8266z.f36287dt;
            this.f36291a = c8266z.f36290w;
            this.f36293t = c8266z.f36289mj;
            this.f36292dt = c8266z.f36288i;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37704vf(C8264y... c8264yArr) {
            if (!this.f36294vf) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[c8264yArr.length];
            for (int i = 0; i < c8264yArr.length; i++) {
                strArr[i] = c8264yArr[i].f36275cz;
            }
            return m37705vf(strArr);
        }

        /* JADX INFO: renamed from: vf */
        public vf m37705vf(String... strArr) {
            if (!this.f36294vf) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f36291a = (String[]) strArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37703vf(EnumC8257r... enumC8257rArr) {
            if (!this.f36294vf) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[enumC8257rArr.length];
            for (int i = 0; i < enumC8257rArr.length; i++) {
                strArr[i] = enumC8257rArr[i].f36187w;
            }
            return m37701a(strArr);
        }

        /* JADX INFO: renamed from: a */
        public vf m37701a(String... strArr) {
            if (!this.f36294vf) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f36293t = (String[]) strArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37702vf(boolean z) {
            if (!this.f36294vf) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f36292dt = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8266z m37706vf() {
            return new C8266z(this);
        }
    }
}
