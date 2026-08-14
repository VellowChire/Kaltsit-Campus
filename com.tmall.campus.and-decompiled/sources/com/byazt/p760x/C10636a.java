package com.byazt.p760x;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import java.net.DatagramPacket;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.x.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1291, 63})
public class C10636a implements InterfaceC10639t {

    /* JADX INFO: renamed from: a */
    public volatile DatagramPacket f48474a;

    /* JADX INFO: renamed from: vf */
    public final byte[] f48475vf = new byte[48];

    /* JADX INFO: renamed from: a */
    public static final long m51857a(byte b) {
        return b & 255;
    }

    /* JADX INFO: renamed from: vf */
    public static final int m51864vf(byte b) {
        return b & 255;
    }

    /* JADX INFO: renamed from: vf */
    public int m51877vf() {
        return m51864vf(this.f48475vf[0]) & 7;
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: vf */
    public void mo51878vf(int i) {
        byte[] bArr = this.f48475vf;
        bArr[0] = (byte) ((i & 7) | (bArr[0] & 248));
    }

    /* JADX INFO: renamed from: a */
    public int m51866a() {
        return this.f48475vf[2];
    }

    /* JADX INFO: renamed from: t */
    public int m51876t() {
        return this.f48475vf[3];
    }

    /* JADX INFO: renamed from: dt */
    public int m51868dt() {
        return (m51864vf(this.f48475vf[0]) >> 3) & 7;
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: a */
    public void mo51867a(int i) {
        byte[] bArr = this.f48475vf;
        bArr[0] = (byte) (((i & 7) << 3) | (bArr[0] & 199));
    }

    /* JADX INFO: renamed from: i */
    public int m51872i() {
        return m51864vf(this.f48475vf[1]);
    }

    /* JADX INFO: renamed from: w */
    public int m51880w() {
        return m51863t(4);
    }

    /* JADX INFO: renamed from: mj */
    public int m51875mj() {
        return m51863t(8);
    }

    /* JADX INFO: renamed from: y */
    public double m51881y() {
        return ((double) m51875mj()) / 65.536d;
    }

    /* JADX INFO: renamed from: g */
    public int m51870g() {
        return m51863t(12);
    }

    /* JADX INFO: renamed from: fo */
    public String m51869fo() {
        int iM51868dt = m51868dt();
        int iM51872i = m51872i();
        if (iM51868dt == 3 || iM51868dt == 4) {
            if (iM51872i == 0 || iM51872i == 1) {
                return m51862qa();
            }
            if (iM51868dt == 4) {
                return m51858cz();
            }
        }
        if (iM51872i >= 2) {
            return m51861lg();
        }
        return m51858cz();
    }

    /* JADX INFO: renamed from: lg */
    private String m51861lg() {
        return m51864vf(this.f48475vf[12]) + "." + m51864vf(this.f48475vf[13]) + "." + m51864vf(this.f48475vf[14]) + "." + m51864vf(this.f48475vf[15]);
    }

    /* JADX INFO: renamed from: qa */
    private String m51862qa() {
        char c;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= 3 && (c = (char) this.f48475vf[i + 12]) != 0; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: cz */
    private String m51858cz() {
        return Integer.toHexString(m51870g());
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: z */
    public C10638i mo51882z() {
        return m51859dt(40);
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: vf */
    public void mo51879vf(C10638i c10638i) {
        m51865vf(40, c10638i);
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: l */
    public C10638i mo51874l() {
        return m51859dt(24);
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: ju */
    public C10638i mo51873ju() {
        return m51859dt(32);
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    public String getType() {
        return "NTP";
    }

    /* JADX INFO: renamed from: t */
    private int m51863t(int i) {
        return m51864vf(this.f48475vf[i + 3]) | (m51864vf(this.f48475vf[i]) << 24) | (m51864vf(this.f48475vf[i + 1]) << 16) | (m51864vf(this.f48475vf[i + 2]) << 8);
    }

    /* JADX INFO: renamed from: dt */
    private C10638i m51859dt(int i) {
        return new C10638i(m51860i(i));
    }

    /* JADX INFO: renamed from: i */
    private long m51860i(int i) {
        return (m51857a(this.f48475vf[i]) << 56) | (m51857a(this.f48475vf[i + 1]) << 48) | (m51857a(this.f48475vf[i + 2]) << 40) | (m51857a(this.f48475vf[i + 3]) << 32) | (m51857a(this.f48475vf[i + 4]) << 24) | (m51857a(this.f48475vf[i + 5]) << 16) | (m51857a(this.f48475vf[i + 6]) << 8) | m51857a(this.f48475vf[i + 7]);
    }

    /* JADX INFO: renamed from: vf */
    private void m51865vf(int i, C10638i c10638i) {
        long jM51895vf = c10638i == null ? 0L : c10638i.m51895vf();
        for (int i2 = 7; i2 >= 0; i2--) {
            this.f48475vf[i + i2] = (byte) (255 & jM51895vf);
            jM51895vf >>>= 8;
        }
    }

    @Override // com.byazt.p760x.InterfaceC10639t
    /* JADX INFO: renamed from: h */
    public synchronized DatagramPacket mo51871h() {
        try {
            if (this.f48474a == null) {
                byte[] bArr = this.f48475vf;
                this.f48474a = new DatagramPacket(bArr, bArr.length);
                this.f48474a.setPort(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f48474a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f48475vf, ((C10636a) obj).f48475vf);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f48475vf);
    }

    public String toString() {
        return "[version:" + m51868dt() + ", mode:" + m51877vf() + ", poll:" + m51866a() + ", precision:" + m51876t() + ", delay:" + m51880w() + ", dispersion(ms):" + m51881y() + ", id:" + m51869fo() + ", xmitTime:" + mo51882z().m51892i() + " ]";
    }
}
