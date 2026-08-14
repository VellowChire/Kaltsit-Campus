package com.byazt.p430ib;

import com.byazt.p262an.C7023i;
import com.byazt.p262an.C7030z;
import com.byazt.p379fx.C7911dt;
import com.byazt.p379fx.InterfaceC7915w;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.byazt.ib.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 15})
public final class C8258t implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    public final C7911dt f36188a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC7915w f36189vf;

    public void update(C8250mg c8250mg, C8250mg c8250mg2) {
        C7911dt.vf vfVarM35034vf;
        a aVar = new a(c8250mg2);
        try {
            vfVarM35034vf = ((vf) c8250mg.m37493y()).f36205vf.m35034vf();
            if (vfVarM35034vf != null) {
                try {
                    aVar.m37588vf(vfVarM35034vf);
                    vfVarM35034vf.m35035a();
                } catch (IOException unused) {
                    m37585vf(vfVarM35034vf);
                }
            }
        } catch (IOException unused2) {
            vfVarM35034vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m37585vf(C7911dt.vf vfVar) {
        if (vfVar != null) {
            try {
                vfVar.m35036t();
            } catch (IOException unused) {
            }
        }
    }

    public void delete() throws IOException {
        this.f36188a.delete();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f36188a.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f36188a.close();
    }

    /* JADX INFO: renamed from: com.byazt.ib.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 228})
    public static final class a {

        /* JADX INFO: renamed from: dt */
        public final C8246jq f36192dt;

        /* JADX INFO: renamed from: fo */
        public final C8238cz f36193fo;

        /* JADX INFO: renamed from: g */
        public final C8246jq f36194g;

        /* JADX INFO: renamed from: i */
        public final String f36195i;

        /* JADX INFO: renamed from: l */
        public final long f36196l;

        /* JADX INFO: renamed from: mj */
        public final int f36197mj;

        /* JADX INFO: renamed from: t */
        public final String f36198t;

        /* JADX INFO: renamed from: w */
        public final EnumC8240e f36199w;

        /* JADX INFO: renamed from: y */
        public final String f36200y;

        /* JADX INFO: renamed from: z */
        public final long f36201z;

        /* JADX INFO: renamed from: vf */
        public static final String f36191vf = C10744i.m52748a().m52755t() + "-Sent-Millis";

        /* JADX INFO: renamed from: a */
        public static final String f36190a = C10744i.m52748a().m52755t() + "-Received-Millis";

        public a(C8250mg c8250mg) {
            this.f36198t = c8250mg.m37489vf().m37661vf().toString();
            this.f36192dt = C7023i.m26995a(c8250mg);
            this.f36195i = c8250mg.m37489vf().m37656a();
            this.f36199w = c8250mg.m37478a();
            this.f36197mj = c8250mg.m37488t();
            this.f36200y = c8250mg.m37483i();
            this.f36194g = c8250mg.m37487mj();
            this.f36193fo = c8250mg.m37492w();
            this.f36201z = c8250mg.m37484ju();
            this.f36196l = c8250mg.m37482h();
        }

        /* JADX INFO: renamed from: vf */
        public void m37588vf(C7911dt.vf vfVar) throws IOException {
            InterfaceC8734dt interfaceC8734dtM40577vf = C8741l.m40577vf(vfVar.m35037vf(0));
            interfaceC8734dtM40577vf.mo40533a(this.f36198t).mo40534g(10);
            interfaceC8734dtM40577vf.mo40533a(this.f36195i).mo40534g(10);
            interfaceC8734dtM40577vf.mo40535l(this.f36192dt.m37455vf()).mo40534g(10);
            int iM37455vf = this.f36192dt.m37455vf();
            for (int i = 0; i < iM37455vf; i++) {
                interfaceC8734dtM40577vf.mo40533a(this.f36192dt.m37456vf(i)).mo40533a(ResponseProtocolType.COMMENT).mo40533a(this.f36192dt.m37452a(i)).mo40534g(10);
            }
            interfaceC8734dtM40577vf.mo40533a(new C7030z(this.f36199w, this.f36197mj, this.f36200y).toString()).mo40534g(10);
            interfaceC8734dtM40577vf.mo40535l(this.f36194g.m37455vf() + 2).mo40534g(10);
            int iM37455vf2 = this.f36194g.m37455vf();
            for (int i2 = 0; i2 < iM37455vf2; i2++) {
                interfaceC8734dtM40577vf.mo40533a(this.f36194g.m37456vf(i2)).mo40533a(ResponseProtocolType.COMMENT).mo40533a(this.f36194g.m37452a(i2)).mo40534g(10);
            }
            interfaceC8734dtM40577vf.mo40533a(f36191vf).mo40533a(ResponseProtocolType.COMMENT).mo40535l(this.f36201z).mo40534g(10);
            interfaceC8734dtM40577vf.mo40533a(f36190a).mo40533a(ResponseProtocolType.COMMENT).mo40535l(this.f36196l).mo40534g(10);
            if (m37587vf()) {
                interfaceC8734dtM40577vf.mo40534g(10);
                interfaceC8734dtM40577vf.mo40533a(this.f36193fo.m37397a().m37679vf()).mo40534g(10);
                m37586vf(interfaceC8734dtM40577vf, this.f36193fo.m37399t());
                m37586vf(interfaceC8734dtM40577vf, this.f36193fo.m37398dt());
                interfaceC8734dtM40577vf.mo40533a(this.f36193fo.m37400vf().m37584vf()).mo40534g(10);
            }
            interfaceC8734dtM40577vf.close();
        }

        /* JADX INFO: renamed from: vf */
        private boolean m37587vf() {
            return this.f36198t.startsWith("https://");
        }

        /* JADX INFO: renamed from: vf */
        private void m37586vf(InterfaceC8734dt interfaceC8734dt, List<Certificate> list) throws IOException {
            try {
                interfaceC8734dt.mo40535l(list.size()).mo40534g(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    interfaceC8734dt.mo40533a(C8749w.m40649vf(list.get(i).getEncoded()).mo40519a()).mo40534g(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.ib.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 77})
    public static class vf extends AbstractC8243gn {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8738i f36202a;

        /* JADX INFO: renamed from: dt */
        public final String f36203dt;

        /* JADX INFO: renamed from: t */
        public final String f36204t;

        /* JADX INFO: renamed from: vf */
        public final C7911dt.t f36205vf;

        @Override // com.byazt.p430ib.AbstractC8243gn
        /* JADX INFO: renamed from: vf */
        public C8253ot mo27030vf() {
            String str = this.f36204t;
            if (str != null) {
                return C8253ot.m37523vf(str);
            }
            return null;
        }

        @Override // com.byazt.p430ib.AbstractC8243gn
        /* JADX INFO: renamed from: a */
        public long mo27028a() {
            try {
                String str = this.f36203dt;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.byazt.p430ib.AbstractC8243gn
        /* JADX INFO: renamed from: t */
        public InterfaceC8738i mo27029t() {
            return this.f36202a;
        }
    }
}
