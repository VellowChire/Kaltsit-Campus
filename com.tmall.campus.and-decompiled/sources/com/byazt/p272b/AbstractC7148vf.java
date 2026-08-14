package com.byazt.p272b;

import com.byazt.p675tg.InterfaceC10114vf;
import java.net.DatagramSocket;
import java.net.SocketException;

/* JADX INFO: renamed from: com.byazt.b.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 545, 16})
public abstract class AbstractC7148vf {

    /* JADX INFO: renamed from: i */
    public static final InterfaceC7146a f29808i = new C7147t();

    /* JADX INFO: renamed from: a */
    public DatagramSocket f29809a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC7146a f29810dt;

    /* JADX INFO: renamed from: t */
    public boolean f29811t;

    /* JADX INFO: renamed from: vf */
    public int f29812vf;

    /* JADX INFO: renamed from: vf */
    public void m29227vf() throws SocketException {
        DatagramSocket datagramSocketMo29225vf = this.f29810dt.mo29225vf();
        this.f29809a = datagramSocketMo29225vf;
        datagramSocketMo29225vf.setSoTimeout(this.f29812vf);
        this.f29811t = true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m29226a() {
        return this.f29811t;
    }
}
