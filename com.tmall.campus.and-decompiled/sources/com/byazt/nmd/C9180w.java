package com.byazt.nmd;

import com.byazt.bdp.C7165mj;
import com.byazt.p262an.C7022g;
import com.byazt.p262an.C7023i;
import com.byazt.p262an.C7029y;
import com.byazt.p262an.C7030z;
import com.byazt.p262an.InterfaceC7026t;
import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.C8246jq;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p492kw.AbstractC8750y;
import com.byazt.p492kw.C8732c;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import com.taobao.login4android.constants.LoginConstants;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.nmd.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 80})
public final class C9180w implements InterfaceC7026t {

    /* JADX INFO: renamed from: a */
    public static final C8749w f40810a;

    /* JADX INFO: renamed from: dt */
    public static final C8749w f40811dt;

    /* JADX INFO: renamed from: fo */
    public static final List<C8749w> f40812fo;

    /* JADX INFO: renamed from: g */
    public static final C8749w f40813g;

    /* JADX INFO: renamed from: i */
    public static final C8749w f40814i;

    /* JADX INFO: renamed from: mj */
    public static final C8749w f40815mj;

    /* JADX INFO: renamed from: t */
    public static final C8749w f40816t;

    /* JADX INFO: renamed from: w */
    public static final C8749w f40817w;

    /* JADX INFO: renamed from: y */
    public static final C8749w f40818y;

    /* JADX INFO: renamed from: z */
    public static final List<C8749w> f40819z;

    /* JADX INFO: renamed from: h */
    public final C9177mj f40820h;

    /* JADX INFO: renamed from: ju */
    public final InterfaceC8236c.vf f40821ju;

    /* JADX INFO: renamed from: l */
    public final C8254p f40822l;

    /* JADX INFO: renamed from: lg */
    public C9171g f40823lg;

    /* JADX INFO: renamed from: vf */
    public final C7165mj f40824vf;

    static {
        C8749w c8749wM40648vf = C8749w.m40648vf(MUSConnectionModule.NAME);
        f40810a = c8749wM40648vf;
        C8749w c8749wM40648vf2 = C8749w.m40648vf("host");
        f40816t = c8749wM40648vf2;
        C8749w c8749wM40648vf3 = C8749w.m40648vf("keep-alive");
        f40811dt = c8749wM40648vf3;
        C8749w c8749wM40648vf4 = C8749w.m40648vf("proxy-connection");
        f40814i = c8749wM40648vf4;
        C8749w c8749wM40648vf5 = C8749w.m40648vf("transfer-encoding");
        f40817w = c8749wM40648vf5;
        C8749w c8749wM40648vf6 = C8749w.m40648vf("te");
        f40815mj = c8749wM40648vf6;
        C8749w c8749wM40648vf7 = C8749w.m40648vf("encoding");
        f40818y = c8749wM40648vf7;
        C8749w c8749wM40648vf8 = C8749w.m40648vf(LoginConstants.LOGIN_UPGRADE);
        f40813g = c8749wM40648vf8;
        f40812fo = C9649t.m46154vf(c8749wM40648vf, c8749wM40648vf2, c8749wM40648vf3, c8749wM40648vf4, c8749wM40648vf6, c8749wM40648vf5, c8749wM40648vf7, c8749wM40648vf8, C9178t.f40804t, C9178t.f40802dt, C9178t.f40803i, C9178t.f40806w);
        f40819z = C9649t.m46154vf(c8749wM40648vf, c8749wM40648vf2, c8749wM40648vf3, c8749wM40648vf4, c8749wM40648vf6, c8749wM40648vf5, c8749wM40648vf7, c8749wM40648vf8);
    }

    public C9180w(C8254p c8254p, InterfaceC8236c.vf vfVar, C7165mj c7165mj, C9177mj c9177mj) {
        this.f40822l = c8254p;
        this.f40821ju = vfVar;
        this.f40824vf = c7165mj;
        this.f40820h = c9177mj;
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8739jq mo27019vf(C8263ww c8263ww, long j) {
        return this.f40823lg.m43156y();
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public void mo27021vf(C8263ww c8263ww) throws IOException {
        if (this.f40823lg != null) {
            return;
        }
        C9171g c9171gM43195vf = this.f40820h.m43195vf(m43219a(c8263ww), c8263ww.m37657dt() != null);
        this.f40823lg = c9171gM43195vf;
        C8732c c8732cM43145i = c9171gM43195vf.m43145i();
        long jMo27009t = this.f40821ju.mo27009t();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c8732cM43145i.mo40515vf(jMo27009t, timeUnit);
        this.f40823lg.m43155w().mo40515vf(this.f40821ju.mo27006dt(), timeUnit);
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public void mo27020vf() throws IOException {
        this.f40820h.m43185a();
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: a */
    public void mo27015a() throws IOException {
        this.f40823lg.m43156y().close();
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public C8250mg.vf mo27018vf(boolean z) throws IOException {
        C8250mg.vf vfVarM43220vf = m43220vf(this.f40823lg.m43142dt());
        if (z && AbstractC9650vf.f43308vf.mo37556vf(vfVarM43220vf) == 100) {
            return null;
        }
        return vfVarM43220vf;
    }

    /* JADX INFO: renamed from: a */
    public static List<C9178t> m43219a(C8263ww c8263ww) {
        C8246jq c8246jqM37660t = c8263ww.m37660t();
        ArrayList arrayList = new ArrayList(c8246jqM37660t.m37455vf() + 4);
        arrayList.add(new C9178t(C9178t.f40804t, c8263ww.m37656a()));
        arrayList.add(new C9178t(C9178t.f40802dt, C7022g.m26992vf(c8263ww.m37661vf())));
        String strM37662vf = c8263ww.m37662vf("Host");
        if (strM37662vf != null) {
            arrayList.add(new C9178t(C9178t.f40806w, strM37662vf));
        }
        arrayList.add(new C9178t(C9178t.f40803i, c8263ww.m37661vf().m37617t()));
        int iM37455vf = c8246jqM37660t.m37455vf();
        for (int i = 0; i < iM37455vf; i++) {
            C8749w c8749wM40648vf = C8749w.m40648vf(c8246jqM37660t.m37456vf(i).toLowerCase(Locale.US));
            if (!f40812fo.contains(c8749wM40648vf)) {
                arrayList.add(new C9178t(c8749wM40648vf, c8246jqM37660t.m37452a(i)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static C8250mg.vf m43220vf(List<C9178t> list) throws IOException {
        C8246jq.vf vfVar = new C8246jq.vf();
        int size = list.size();
        C7030z c7030zM27031vf = null;
        for (int i = 0; i < size; i++) {
            C9178t c9178t = list.get(i);
            if (c9178t == null) {
                if (c7030zM27031vf != null && c7030zM27031vf.f28530a == 100) {
                    vfVar = new C8246jq.vf();
                    c7030zM27031vf = null;
                }
            } else {
                C8749w c8749w = c9178t.f40808mj;
                String strMo40526vf = c9178t.f40809y.mo40526vf();
                if (c8749w.equals(C9178t.f40801a)) {
                    c7030zM27031vf = C7030z.m27031vf("HTTP/1.1 ".concat(String.valueOf(strMo40526vf)));
                } else if (!f40819z.contains(c8749w)) {
                    AbstractC9650vf.f43308vf.mo37561vf(vfVar, c8749w.mo40526vf(), strMo40526vf);
                }
            }
        }
        if (c7030zM27031vf == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new C8250mg.vf().m37503vf(EnumC8240e.HTTP_2).m37500vf(c7030zM27031vf.f28530a).m37508vf(c7030zM27031vf.f28531t).m37505vf(vfVar.m37464vf());
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: vf */
    public AbstractC8243gn mo27017vf(C8250mg c8250mg) throws IOException {
        return new C7029y(c8250mg.m37490vf("Content-Type"), C7023i.m27001vf(c8250mg), C8741l.m40578vf(new vf(this.f40823lg.m43147mj())));
    }

    @Override // com.byazt.p262an.InterfaceC7026t
    /* JADX INFO: renamed from: t */
    public void mo27016t() {
        C9171g c9171g = this.f40823lg;
        if (c9171g != null) {
            c9171g.m43140a(EnumC9168a.CANCEL);
        }
    }

    /* JADX INFO: renamed from: com.byazt.nmd.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 480})
    public class vf extends AbstractC8750y {

        /* JADX INFO: renamed from: a */
        public long f40825a;

        /* JADX INFO: renamed from: vf */
        public boolean f40827vf;

        public vf(InterfaceC8747tn interfaceC8747tn) {
            super(interfaceC8747tn);
            this.f40827vf = false;
            this.f40825a = 0L;
        }

        @Override // com.byazt.p492kw.AbstractC8750y, com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            try {
                long jMo35050vf = m40652a().mo35050vf(c8746t, j);
                if (jMo35050vf > 0) {
                    this.f40825a += jMo35050vf;
                }
                return jMo35050vf;
            } catch (IOException e) {
                m43221vf(e);
                throw e;
            }
        }

        @Override // com.byazt.p492kw.AbstractC8750y, com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            m43221vf(null);
        }

        /* JADX INFO: renamed from: vf */
        private void m43221vf(IOException iOException) {
            if (this.f40827vf) {
                return;
            }
            this.f40827vf = true;
            C9180w c9180w = C9180w.this;
            c9180w.f40824vf.m29323vf(false, (InterfaceC7026t) c9180w, this.f40825a, iOException);
        }
    }
}
