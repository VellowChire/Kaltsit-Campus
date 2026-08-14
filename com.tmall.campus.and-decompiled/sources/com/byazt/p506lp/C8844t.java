package com.byazt.p506lp;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.EnumC7897ju;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: renamed from: com.byazt.lp.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, 15})
public class C8844t extends AbstractC8256qa {

    /* JADX INFO: renamed from: a */
    public InterfaceC8845vf f39211a;

    public C8844t(InterfaceC8845vf interfaceC8845vf) {
        this.f39211a = interfaceC8845vf;
    }

    @Override // com.byazt.p430ib.AbstractC8256qa
    /* JADX INFO: renamed from: vf */
    public void mo37580vf(InterfaceC8245i interfaceC8245i, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC8240e enumC8240e, IOException iOException) {
        super.mo37580vf(interfaceC8245i, inetSocketAddress, proxy, enumC8240e, iOException);
        InterfaceC8845vf interfaceC8845vf = this.f39211a;
        if (interfaceC8845vf != null) {
            interfaceC8845vf.mo41200vf(new vf(interfaceC8245i), inetSocketAddress, proxy, m41202vf(enumC8240e), iOException);
        }
    }

    @Override // com.byazt.p430ib.AbstractC8256qa
    /* JADX INFO: renamed from: vf */
    public void mo37579vf(InterfaceC8245i interfaceC8245i, IOException iOException) {
        super.mo37579vf(interfaceC8245i, iOException);
        InterfaceC8845vf interfaceC8845vf = this.f39211a;
        if (interfaceC8845vf != null) {
            interfaceC8845vf.mo41199vf(new vf(interfaceC8245i), iOException);
        }
    }

    /* JADX INFO: renamed from: com.byazt.lp.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1475, 77})
    public static class vf implements InterfaceC7889a {

        /* JADX INFO: renamed from: vf */
        public InterfaceC8245i f39212vf;

        @Override // com.byazt.p378fv.InterfaceC7889a
        /* JADX INFO: renamed from: a */
        public AbstractC7901qa mo34890a() throws IOException {
            return null;
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public InterfaceC7889a clone() {
            return null;
        }

        @Override // com.byazt.p378fv.InterfaceC7889a
        /* JADX INFO: renamed from: vf */
        public void mo34894vf(InterfaceC7902t interfaceC7902t) {
        }

        public vf(InterfaceC8245i interfaceC8245i) {
            this.f39212vf = interfaceC8245i;
        }

        @Override // com.byazt.p378fv.InterfaceC7889a
        /* JADX INFO: renamed from: vf */
        public AbstractC7894h mo34893vf() {
            return new C8847y(this.f39212vf.mo37447vf());
        }

        @Override // com.byazt.p378fv.InterfaceC7889a
        /* JADX INFO: renamed from: t */
        public void mo34892t() {
            this.f39212vf.mo37446t();
        }

        @Override // com.byazt.p378fv.InterfaceC7889a
        /* JADX INFO: renamed from: dt */
        public boolean mo34891dt() {
            return this.f39212vf.mo37444dt();
        }
    }

    /* JADX INFO: renamed from: vf */
    private EnumC7897ju m41202vf(EnumC8240e enumC8240e) {
        if (enumC8240e != null) {
            try {
                return EnumC7897ju.m34932vf(enumC8240e.toString());
            } catch (IOException unused) {
            }
        }
        return null;
    }
}
