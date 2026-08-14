package com.byazt.p760x;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p272b.AbstractC7148vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;

/* JADX INFO: renamed from: com.byazt.x.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1291, 16})
public final class C10640vf extends AbstractC7148vf {

    /* JADX INFO: renamed from: i */
    public int f48484i;

    /* JADX INFO: renamed from: vf */
    public C10637dt m51897vf(InetAddress inetAddress, int i) throws IOException {
        if (!m29226a()) {
            m29227vf();
        }
        C10636a c10636a = new C10636a();
        c10636a.mo51878vf(3);
        c10636a.mo51867a(this.f48484i);
        DatagramPacket datagramPacketMo51871h = c10636a.mo51871h();
        datagramPacketMo51871h.setAddress(inetAddress);
        datagramPacketMo51871h.setPort(i);
        C10636a c10636a2 = new C10636a();
        DatagramPacket datagramPacketMo51871h2 = c10636a2.mo51871h();
        c10636a.mo51879vf(C10638i.m51886dt());
        this.f29809a.send(datagramPacketMo51871h);
        this.f29809a.receive(datagramPacketMo51871h2);
        return new C10637dt(c10636a2, System.currentTimeMillis(), false);
    }

    /* JADX INFO: renamed from: vf */
    public C10637dt m51896vf(InetAddress inetAddress) throws IOException {
        return m51897vf(inetAddress, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
    }
}
