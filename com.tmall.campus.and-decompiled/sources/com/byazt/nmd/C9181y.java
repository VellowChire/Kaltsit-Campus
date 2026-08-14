package com.byazt.nmd;

import com.byazt.nmd.C9169dt;
import com.byazt.p492kw.C8732c;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.byazt.nmd.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C9181y implements Closeable {

    /* JADX INFO: renamed from: vf */
    public static final Logger f40828vf = Logger.getLogger(C9173i.class.getName());

    /* JADX INFO: renamed from: a */
    public final C9169dt.vf f40829a;

    /* JADX INFO: renamed from: dt */
    public final vf f40830dt;

    /* JADX INFO: renamed from: i */
    public final boolean f40831i;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8738i f40832t;

    /* JADX INFO: renamed from: com.byazt.nmd.y$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo43208vf(int i, int i2, List<C9178t> list) throws IOException;

        /* JADX INFO: renamed from: vf */
        void mo43209vf(int i, long j);

        /* JADX INFO: renamed from: vf */
        void mo43210vf(int i, EnumC9168a enumC9168a);

        /* JADX INFO: renamed from: vf */
        void mo43211vf(int i, EnumC9168a enumC9168a, C8749w c8749w);

        /* JADX INFO: renamed from: vf */
        void mo43212vf(boolean z, int i, int i2);

        /* JADX INFO: renamed from: vf */
        void mo43213vf(boolean z, int i, int i2, List<C9178t> list);

        /* JADX INFO: renamed from: vf */
        void mo43214vf(boolean z, int i, InterfaceC8738i interfaceC8738i, int i2) throws IOException;

        /* JADX INFO: renamed from: vf */
        void mo43215vf(boolean z, C9172h c9172h);
    }

    public C9181y(InterfaceC8738i interfaceC8738i, boolean z) {
        this.f40832t = interfaceC8738i;
        this.f40831i = z;
        vf vfVar = new vf(interfaceC8738i);
        this.f40830dt = vfVar;
        this.f40829a = new C9169dt.vf(4096, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public void m43235vf(a aVar) throws IOException {
        if (this.f40831i) {
            if (!m43236vf(true, aVar)) {
                throw C9173i.m43173a("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        InterfaceC8738i interfaceC8738i = this.f40832t;
        C8749w c8749w = C9173i.f40732vf;
        C8749w c8749wMo40560t = interfaceC8738i.mo40560t(c8749w.mo40522mj());
        Logger logger = f40828vf;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(C9649t.m46150vf("<< CONNECTION %s", c8749wMo40560t.mo40521i()));
        }
        if (!c8749w.equals(c8749wMo40560t)) {
            throw C9173i.m43173a("Expected a connection header but was %s", c8749wMo40560t.mo40526vf());
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43236vf(boolean z, a aVar) throws IOException {
        try {
            this.f40832t.mo40564vf(9L);
            int iM43229vf = m43229vf(this.f40832t);
            if (iM43229vf < 0 || iM43229vf > 16384) {
                throw C9173i.m43173a("FRAME_SIZE_ERROR: %s", Integer.valueOf(iM43229vf));
            }
            byte bMo40569y = (byte) (this.f40832t.mo40569y() & 255);
            if (z && bMo40569y != 4) {
                throw C9173i.m43173a("Expected a SETTINGS frame but was %s", Byte.valueOf(bMo40569y));
            }
            byte bMo40569y2 = (byte) (this.f40832t.mo40569y() & 255);
            int iMo40551fo = this.f40832t.mo40551fo() & Integer.MAX_VALUE;
            Logger logger = f40828vf;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C9173i.m43176vf(true, iMo40551fo, iM43229vf, bMo40569y, bMo40569y2));
            }
            switch (bMo40569y) {
                case 0:
                    m43222a(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 1:
                    m43232vf(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 2:
                    m43227t(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 3:
                    m43223dt(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 4:
                    m43225i(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 5:
                    m43233w(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 6:
                    m43226mj(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 7:
                    m43234y(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                case 8:
                    m43224g(aVar, iM43229vf, bMo40569y2, iMo40551fo);
                    return true;
                default:
                    this.f40832t.mo40570y(iM43229vf);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m43232vf(a aVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw C9173i.m43173a("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b & 1) != 0;
        short sMo40569y = (b & 8) != 0 ? (short) (this.f40832t.mo40569y() & 255) : (short) 0;
        if ((b & 32) != 0) {
            m43231vf(aVar, i2);
            i -= 5;
        }
        aVar.mo43213vf(z, i2, -1, m43230vf(m43228vf(i, b, sMo40569y), sMo40569y, b, i2));
    }

    /* JADX INFO: renamed from: vf */
    private List<C9178t> m43230vf(int i, short s, byte b, int i2) throws IOException {
        vf vfVar = this.f40830dt;
        vfVar.f40834dt = i;
        vfVar.f40837vf = i;
        vfVar.f40835i = s;
        vfVar.f40833a = b;
        vfVar.f40836t = i2;
        this.f40829a.m43121vf();
        return this.f40829a.m43118a();
    }

    /* JADX INFO: renamed from: a */
    private void m43222a(a aVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw C9173i.m43173a("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b & 1) != 0;
        if ((b & 32) != 0) {
            throw C9173i.m43173a("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short sMo40569y = (b & 8) != 0 ? (short) (this.f40832t.mo40569y() & 255) : (short) 0;
        aVar.mo43214vf(z, i2, this.f40832t, m43228vf(i, b, sMo40569y));
        this.f40832t.mo40570y(sMo40569y);
    }

    /* JADX INFO: renamed from: t */
    private void m43227t(a aVar, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            throw C9173i.m43173a("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw C9173i.m43173a("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        m43231vf(aVar, i2);
    }

    /* JADX INFO: renamed from: vf */
    private void m43231vf(a aVar, int i) throws IOException {
        this.f40832t.mo40551fo();
        this.f40832t.mo40569y();
    }

    /* JADX INFO: renamed from: dt */
    private void m43223dt(a aVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw C9173i.m43173a("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw C9173i.m43173a("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int iMo40551fo = this.f40832t.mo40551fo();
        EnumC9168a enumC9168aM43094vf = EnumC9168a.m43094vf(iMo40551fo);
        if (enumC9168aM43094vf == null) {
            throw C9173i.m43173a("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iMo40551fo));
        }
        aVar.mo43210vf(i2, enumC9168aM43094vf);
    }

    /* JADX INFO: renamed from: i */
    private void m43225i(a aVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw C9173i.m43173a("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b & 1) != 0) {
            if (i != 0) {
                throw C9173i.m43173a("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            return;
        }
        if (i % 6 != 0) {
            throw C9173i.m43173a("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        C9172h c9172h = new C9172h();
        for (int i3 = 0; i3 < i; i3 += 6) {
            short sMo40552g = this.f40832t.mo40552g();
            int iMo40551fo = this.f40832t.mo40551fo();
            if (sMo40552g == 2) {
                if (iMo40551fo != 0 && iMo40551fo != 1) {
                    throw C9173i.m43173a("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (sMo40552g == 3) {
                sMo40552g = 4;
            } else if (sMo40552g != 4) {
                if (sMo40552g == 5 && (iMo40551fo < 16384 || iMo40551fo > 16777215)) {
                    throw C9173i.m43173a("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iMo40551fo));
                }
            } else {
                if (iMo40551fo < 0) {
                    throw C9173i.m43173a("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                sMo40552g = 7;
            }
            c9172h.m43169vf(sMo40552g, iMo40551fo);
        }
        aVar.mo43215vf(false, c9172h);
    }

    /* JADX INFO: renamed from: w */
    private void m43233w(a aVar, int i, byte b, int i2) throws IOException {
        if (i2 == 0) {
            throw C9173i.m43173a("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short sMo40569y = (b & 8) != 0 ? (short) (this.f40832t.mo40569y() & 255) : (short) 0;
        aVar.mo43208vf(i2, this.f40832t.mo40551fo() & Integer.MAX_VALUE, m43230vf(m43228vf(i - 4, b, sMo40569y), sMo40569y, b, i2));
    }

    /* JADX INFO: renamed from: mj */
    private void m43226mj(a aVar, int i, byte b, int i2) throws IOException {
        if (i != 8) {
            throw C9173i.m43173a("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw C9173i.m43173a("TYPE_PING streamId != 0", new Object[0]);
        }
        aVar.mo43212vf((b & 1) != 0, this.f40832t.mo40551fo(), this.f40832t.mo40551fo());
    }

    /* JADX INFO: renamed from: y */
    private void m43234y(a aVar, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            throw C9173i.m43173a("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw C9173i.m43173a("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int iMo40551fo = this.f40832t.mo40551fo();
        int iMo40551fo2 = this.f40832t.mo40551fo();
        int i3 = i - 8;
        EnumC9168a enumC9168aM43094vf = EnumC9168a.m43094vf(iMo40551fo2);
        if (enumC9168aM43094vf == null) {
            throw C9173i.m43173a("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iMo40551fo2));
        }
        C8749w c8749wMo40560t = C8749w.f38816a;
        if (i3 > 0) {
            c8749wMo40560t = this.f40832t.mo40560t(i3);
        }
        aVar.mo43211vf(iMo40551fo, enumC9168aM43094vf, c8749wMo40560t);
    }

    /* JADX INFO: renamed from: g */
    private void m43224g(a aVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw C9173i.m43173a("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long jMo40551fo = ((long) this.f40832t.mo40551fo()) & 2147483647L;
        if (jMo40551fo == 0) {
            throw C9173i.m43173a("windowSizeIncrement was 0", Long.valueOf(jMo40551fo));
        }
        aVar.mo43209vf(i2, jMo40551fo);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f40832t.close();
    }

    /* JADX INFO: renamed from: com.byazt.nmd.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public static final class vf implements InterfaceC8747tn {

        /* JADX INFO: renamed from: a */
        public byte f40833a;

        /* JADX INFO: renamed from: dt */
        public int f40834dt;

        /* JADX INFO: renamed from: i */
        public short f40835i;

        /* JADX INFO: renamed from: t */
        public int f40836t;

        /* JADX INFO: renamed from: vf */
        public int f40837vf;

        /* JADX INFO: renamed from: w */
        public final InterfaceC8738i f40838w;

        @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public vf(InterfaceC8738i interfaceC8738i) {
            this.f40838w = interfaceC8738i;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            while (true) {
                int i = this.f40834dt;
                if (i == 0) {
                    this.f40838w.mo40570y(this.f40835i);
                    this.f40835i = (short) 0;
                    if ((this.f40833a & 4) != 0) {
                        return -1L;
                    }
                    m43237a();
                } else {
                    long jMo35050vf = this.f40838w.mo35050vf(c8746t, Math.min(j, i));
                    if (jMo35050vf == -1) {
                        return -1L;
                    }
                    this.f40834dt = (int) (((long) this.f40834dt) - jMo35050vf);
                    return jMo35050vf;
                }
            }
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public C8732c mo35051vf() {
            return this.f40838w.mo35051vf();
        }

        /* JADX INFO: renamed from: a */
        private void m43237a() throws IOException {
            int i = this.f40836t;
            int iM43229vf = C9181y.m43229vf(this.f40838w);
            this.f40834dt = iM43229vf;
            this.f40837vf = iM43229vf;
            byte bMo40569y = (byte) (this.f40838w.mo40569y() & 255);
            this.f40833a = (byte) (this.f40838w.mo40569y() & 255);
            Logger logger = C9181y.f40828vf;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(C9173i.m43176vf(true, this.f40836t, this.f40837vf, bMo40569y, this.f40833a));
            }
            int iMo40551fo = this.f40838w.mo40551fo() & Integer.MAX_VALUE;
            this.f40836t = iMo40551fo;
            if (bMo40569y != 9) {
                throw C9173i.m43173a("%s != TYPE_CONTINUATION", Byte.valueOf(bMo40569y));
            }
            if (iMo40551fo != i) {
                throw C9173i.m43173a("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m43229vf(InterfaceC8738i interfaceC8738i) throws IOException {
        return (interfaceC8738i.mo40569y() & 255) | ((interfaceC8738i.mo40569y() & 255) << 16) | ((interfaceC8738i.mo40569y() & 255) << 8);
    }

    /* JADX INFO: renamed from: vf */
    public static int m43228vf(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw C9173i.m43173a("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
