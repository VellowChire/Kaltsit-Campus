package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.byazt.bfn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 16})
public class C7187vf {

    /* JADX INFO: renamed from: w */
    public static final Logger f30002w = Logger.getLogger(C7187vf.class.getName());

    /* JADX INFO: renamed from: a */
    public final InterfaceC7189y f30003a;

    /* JADX INFO: renamed from: dt */
    public final C7183i f30004dt;

    /* JADX INFO: renamed from: i */
    public vf f30005i;

    /* JADX INFO: renamed from: t */
    public final C7185mj f30006t;

    /* JADX INFO: renamed from: vf */
    public final byte[] f30007vf;

    public C7187vf(byte[] bArr, InterfaceC7189y interfaceC7189y) {
        C7183i c7183i = new C7183i(new ByteArrayInputStream(bArr));
        this.f30004dt = c7183i;
        this.f30006t = new C7185mj(new C7182g(c7183i));
        this.f30007vf = bArr;
        this.f30003a = interfaceC7189y;
    }

    /* JADX INFO: renamed from: vf */
    public void m29472vf() throws IOException {
        m29467t(2);
        int i = this.f30006t.readInt();
        C7184l.m29445vf(this.f30006t);
        m29471z();
        for (int i2 = 0; i2 < i; i2++) {
            m29459a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29459a() throws IOException {
        m29460a(512);
        this.f30006t.readInt();
        this.f30006t.skipBytes(256);
        this.f30006t.m29447vf();
        this.f30006t.m29447vf();
        this.f30006t.m29447vf();
        this.f30006t.m29447vf();
        if (this.f30005i.f30008a == 288 && this.f30006t.readInt() > 0) {
            throw new RuntimeException("don't support");
        }
        C7184l.m29445vf(this.f30006t);
        C7184l.m29445vf(this.f30006t);
        m29471z();
        boolean z = true;
        while (z) {
            short s = this.f30005i.f30012vf;
            if (s == 514) {
                m29461dt();
            } else if (s != 515) {
                z = false;
            } else {
                m29466t();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m29466t() throws IOException {
        m29460a(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_EXACT);
        int i = this.f30006t.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.f30006t.readInt();
            this.f30006t.skipBytes(256);
        }
        while (m29471z().f30012vf == 513) {
            m29461dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m29461dt() throws IOException {
        m29464i();
        short s = m29471z().f30012vf;
        while (s == 514) {
            m29464i();
            s = m29471z().f30012vf;
        }
        while (s == 513) {
            m29469w();
            if (this.f30004dt.m29444vf() < this.f30005i.f30010i) {
                f30002w.warning("Unknown data detected. Skipping: " + (this.f30005i.f30010i - this.f30004dt.m29444vf()) + " byte(s)");
                C7183i c7183i = this.f30004dt;
                c7183i.skip((long) (this.f30005i.f30010i - c7183i.m29444vf()));
            }
            s = m29471z().f30012vf;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m29464i() throws IOException {
        m29460a(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        this.f30006t.readUnsignedByte();
        this.f30006t.skipBytes(3);
        this.f30006t.skipBytes(this.f30006t.readInt() * 4);
    }

    /* JADX INFO: renamed from: w */
    private void m29469w() throws IOException {
        m29460a(513);
        this.f30006t.readUnsignedByte();
        this.f30006t.readByte();
        this.f30006t.skipBytes(2);
        int i = this.f30006t.readInt();
        int i2 = this.f30006t.readInt();
        m29462fo();
        int i3 = (this.f30005i.f30009dt + i2) - (i * 4);
        if (i3 != this.f30004dt.m29444vf()) {
            f30002w.warning("Invalid data detected. Skipping: " + (i3 - this.f30004dt.m29444vf()) + " byte(s)");
            this.f30006t.skipBytes(i3 - this.f30004dt.m29444vf());
        }
        int[] iArrM29451vf = this.f30006t.m29451vf(i);
        HashSet hashSet = new HashSet();
        for (int i4 : iArrM29451vf) {
            if (i4 != -1 && !hashSet.contains(Integer.valueOf(i4))) {
                m29465mj();
                hashSet.add(Integer.valueOf(i4));
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m29465mj() throws IOException {
        if (this.f30006t.readShort() < 0) {
            throw new RuntimeException("Entry size is under 0 bytes.");
        }
        short s = this.f30006t.readShort();
        this.f30006t.readInt();
        if ((s & 1) == 0) {
            m29463g();
        } else {
            m29470y();
        }
    }

    /* JADX INFO: renamed from: y */
    private void m29470y() throws IOException {
        int iM29474vf = C7190z.m29474vf(this.f30006t);
        C7190z.m29475vf(this.f30007vf, this.f30006t.readInt(), iM29474vf, this.f30003a);
        int i = this.f30006t.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            int iM29474vf2 = C7190z.m29474vf(this.f30006t);
            C7190z.m29475vf(this.f30007vf, this.f30006t.readInt(), iM29474vf2, this.f30003a);
            m29463g();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m29463g() throws IOException {
        this.f30006t.m29450vf((short) 8);
        this.f30006t.m29448vf((byte) 0);
        byte b = this.f30006t.readByte();
        int iM29474vf = C7190z.m29474vf(this.f30006t);
        int i = this.f30006t.readInt();
        if (b == 1) {
            C7190z.m29475vf(this.f30007vf, i, iM29474vf, this.f30003a);
        }
        if (b == 2) {
            C7190z.m29475vf(this.f30007vf, i, iM29474vf, this.f30003a);
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m29462fo() throws IOException {
        int i = this.f30006t.readInt();
        int i2 = 28;
        if (i < 28) {
            throw new RuntimeException("Config size < 28");
        }
        this.f30006t.readShort();
        this.f30006t.readShort();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.readUnsignedShort();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.readByte();
        this.f30006t.skipBytes(1);
        this.f30006t.readShort();
        this.f30006t.readShort();
        this.f30006t.readShort();
        this.f30006t.skipBytes(2);
        if (i >= 32) {
            this.f30006t.readByte();
            this.f30006t.readByte();
            this.f30006t.readShort();
            i2 = 32;
        }
        if (i >= 36) {
            this.f30006t.readShort();
            this.f30006t.readShort();
            i2 = 36;
        }
        if (i >= 48) {
            m29468vf(4).toCharArray();
            m29468vf(8).toCharArray();
            i2 = 48;
        }
        if (i >= 52) {
            this.f30006t.readByte();
            this.f30006t.readByte();
            this.f30006t.skipBytes(2);
            i2 = 52;
        }
        if (i >= 56) {
            this.f30006t.skipBytes(4);
            i2 = 56;
        }
        int i3 = i - 56;
        if (i3 > 0) {
            byte[] bArr = new byte[i3];
            i2 += i3;
            this.f30006t.readFully(bArr);
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.equals(BigInteger.ZERO)) {
                f30002w.fine(String.format("Config flags size > %d, but exceeding bytes are all zero, so it should be ok.", 56));
            } else {
                f30002w.warning(String.format("Config flags size > %d. Size = %d. Exceeding bytes: 0x%X.", 56, Integer.valueOf(i), bigInteger));
            }
        }
        int i4 = i - i2;
        if (i4 > 0) {
            this.f30006t.skipBytes(i4);
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m29468vf(int i) throws IOException {
        int i2;
        short s;
        StringBuilder sb = new StringBuilder(16);
        while (true) {
            i2 = i - 1;
            if (i == 0 || this.f30006t.readByte() == 0) {
                break;
            }
            sb.append((char) s);
            i = i2;
        }
        this.f30006t.skipBytes(i2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    private vf m29471z() throws IOException {
        vf vfVarM29473vf = vf.m29473vf(this.f30006t, this.f30004dt);
        this.f30005i = vfVarM29473vf;
        return vfVarM29473vf;
    }

    /* JADX INFO: renamed from: a */
    private void m29460a(int i) {
        if (this.f30005i.f30012vf != i) {
            throw new RuntimeException(String.format("Invalid chunk type: expected=0x%08x, got=0x%08x", Integer.valueOf(i), Short.valueOf(this.f30005i.f30012vf)));
        }
    }

    /* JADX INFO: renamed from: t */
    private void m29467t(int i) throws IOException {
        m29471z();
        m29460a(i);
    }

    /* JADX INFO: renamed from: com.byazt.bfn.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1112, 303})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final int f30008a;

        /* JADX INFO: renamed from: dt */
        public final int f30009dt;

        /* JADX INFO: renamed from: i */
        public final int f30010i;

        /* JADX INFO: renamed from: t */
        public final int f30011t;

        /* JADX INFO: renamed from: vf */
        public final short f30012vf;

        public vf(short s, int i, int i2, int i3) {
            this.f30012vf = s;
            this.f30008a = i;
            this.f30011t = i2;
            this.f30009dt = i3;
            this.f30010i = i3 + i2;
        }

        /* JADX INFO: renamed from: vf */
        public static vf m29473vf(C7185mj c7185mj, C7183i c7183i) throws IOException {
            int iM29444vf = c7183i.m29444vf();
            try {
                return new vf(c7185mj.readShort(), c7185mj.readShort(), c7185mj.readInt(), iM29444vf);
            } catch (EOFException unused) {
                return new vf((short) -1, 0, 0, c7183i.m29444vf());
            }
        }
    }
}
