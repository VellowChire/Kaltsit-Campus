package com.byazt.xlv;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10894mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xlv.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1009, 80})
public class C10760w implements Closeable {

    /* JADX INFO: renamed from: a */
    public vf f49191a;

    /* JADX INFO: renamed from: dt */
    public t[] f49192dt;

    /* JADX INFO: renamed from: i */
    public final Map<String, t> f49193i = new HashMap();

    /* JADX INFO: renamed from: t */
    public a[] f49194t;

    /* JADX INFO: renamed from: vf */
    public final FileInputStream f49195vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m52811vf(File file) {
        try {
            C10894mj.m53181vf(new C10760w(file));
            return true;
        } catch (IOException unused) {
            C10894mj.m53181vf((Closeable) null);
            return false;
        } catch (Throwable th) {
            C10894mj.m53181vf((Closeable) null);
            throw th;
        }
    }

    private C10760w(File file) throws IOException {
        t[] tVarArr;
        this.f49191a = null;
        this.f49194t = null;
        this.f49192dt = null;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.f49195vf = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        this.f49191a = new vf(channel);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        byteBufferAllocate.limit(this.f49191a.f49217fo);
        byteBufferAllocate.order(this.f49191a.f49225vf[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        channel.position(this.f49191a.f49226w);
        this.f49194t = new a[this.f49191a.f49228z];
        for (int i = 0; i < this.f49194t.length; i++) {
            m52806a(channel, byteBufferAllocate, "failed to read phdr.");
            this.f49194t[i] = new a(byteBufferAllocate, this.f49191a.f49225vf[4]);
        }
        channel.position(this.f49191a.f49223mj);
        byteBufferAllocate.limit(this.f49191a.f49222l);
        this.f49192dt = new t[this.f49191a.f49221ju];
        int i2 = 0;
        while (true) {
            tVarArr = this.f49192dt;
            if (i2 >= tVarArr.length) {
                break;
            }
            m52806a(channel, byteBufferAllocate, "failed to read shdr.");
            this.f49192dt[i2] = new t(byteBufferAllocate, this.f49191a.f49225vf[4]);
            i2++;
        }
        short s = this.f49191a.f49219h;
        if (s > 0) {
            ByteBuffer byteBufferM52808vf = m52808vf(tVarArr[s]);
            for (t tVar : this.f49192dt) {
                byteBufferM52808vf.position(tVar.f49211vf);
                String strM52807vf = m52807vf(byteBufferM52808vf);
                tVar.f49214z = strM52807vf;
                this.f49193i.put(strM52807vf, tVar);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m52807vf(ByteBuffer byteBuffer) {
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position();
        while (byteBuffer.hasRemaining() && bArrArray[byteBuffer.position()] != 0) {
            byteBuffer.position(byteBuffer.position() + 1);
        }
        byteBuffer.position(byteBuffer.position() + 1);
        return new String(bArrArray, iPosition, (byteBuffer.position() - iPosition) - 1, Charset.forName("ASCII"));
    }

    /* JADX INFO: renamed from: vf */
    private ByteBuffer m52808vf(t tVar) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) tVar.f49212w);
        this.f49195vf.getChannel().position(tVar.f49208i);
        m52806a(this.f49195vf.getChannel(), byteBufferAllocate, "failed to read section: " + tVar.f49214z);
        return byteBufferAllocate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m52806a(FileChannel fileChannel, ByteBuffer byteBuffer, String str) throws IOException {
        byteBuffer.rewind();
        int i = fileChannel.read(byteBuffer);
        if (i != byteBuffer.limit()) {
            throw new IOException(str + " Rest bytes insufficient, expect to read " + byteBuffer.limit() + " bytes but only " + i + " bytes were read.");
        }
        byteBuffer.flip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m52805a(int i, int i2, int i3, String str) throws IOException {
        if (i < i2 || i > i3) {
            throw new IOException(str);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f49195vf.close();
        this.f49193i.clear();
        this.f49194t = null;
        this.f49192dt = null;
    }

    /* JADX INFO: renamed from: com.byazt.xlv.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1009, 480})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final short f49215a;

        /* JADX INFO: renamed from: dt */
        public final int f49216dt;

        /* JADX INFO: renamed from: fo */
        public final short f49217fo;

        /* JADX INFO: renamed from: g */
        public final short f49218g;

        /* JADX INFO: renamed from: h */
        public final short f49219h;

        /* JADX INFO: renamed from: i */
        public final long f49220i;

        /* JADX INFO: renamed from: ju */
        public final short f49221ju;

        /* JADX INFO: renamed from: l */
        public final short f49222l;

        /* JADX INFO: renamed from: mj */
        public final long f49223mj;

        /* JADX INFO: renamed from: t */
        public final short f49224t;

        /* JADX INFO: renamed from: vf */
        public final byte[] f49225vf;

        /* JADX INFO: renamed from: w */
        public final long f49226w;

        /* JADX INFO: renamed from: y */
        public final int f49227y;

        /* JADX INFO: renamed from: z */
        public final short f49228z;

        private vf(FileChannel fileChannel) throws IOException {
            byte[] bArr = new byte[16];
            this.f49225vf = bArr;
            fileChannel.position(0L);
            fileChannel.read(ByteBuffer.wrap(bArr));
            if (bArr[0] != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
            }
            C10760w.m52805a(bArr[4], 1, 2, "bad elf class: " + ((int) bArr[4]));
            C10760w.m52805a(bArr[5], 1, 2, "bad elf data encoding: " + ((int) bArr[5]));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr[4] == 1 ? 36 : 48);
            byteBufferAllocate.order(bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
            C10760w.m52806a(fileChannel, byteBufferAllocate, "failed to read rest part of ehdr.");
            this.f49215a = byteBufferAllocate.getShort();
            this.f49224t = byteBufferAllocate.getShort();
            int i = byteBufferAllocate.getInt();
            this.f49216dt = i;
            C10760w.m52805a(i, 1, 1, "bad elf version: " + i);
            byte b = bArr[4];
            if (b == 1) {
                this.f49220i = byteBufferAllocate.getInt();
                this.f49226w = byteBufferAllocate.getInt();
                this.f49223mj = byteBufferAllocate.getInt();
            } else if (b == 2) {
                this.f49220i = byteBufferAllocate.getLong();
                this.f49226w = byteBufferAllocate.getLong();
                this.f49223mj = byteBufferAllocate.getLong();
            } else {
                throw new IOException("Unexpected elf class: " + ((int) bArr[4]));
            }
            this.f49227y = byteBufferAllocate.getInt();
            this.f49218g = byteBufferAllocate.getShort();
            this.f49217fo = byteBufferAllocate.getShort();
            this.f49228z = byteBufferAllocate.getShort();
            this.f49222l = byteBufferAllocate.getShort();
            this.f49221ju = byteBufferAllocate.getShort();
            this.f49219h = byteBufferAllocate.getShort();
        }
    }

    /* JADX INFO: renamed from: com.byazt.xlv.w$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1009, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM})
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f49196a;

        /* JADX INFO: renamed from: dt */
        public final long f49197dt;

        /* JADX INFO: renamed from: i */
        public final long f49198i;

        /* JADX INFO: renamed from: mj */
        public final long f49199mj;

        /* JADX INFO: renamed from: t */
        public final long f49200t;

        /* JADX INFO: renamed from: vf */
        public final int f49201vf;

        /* JADX INFO: renamed from: w */
        public final long f49202w;

        /* JADX INFO: renamed from: y */
        public final long f49203y;

        private a(ByteBuffer byteBuffer, int i) throws IOException {
            if (i == 1) {
                this.f49201vf = byteBuffer.getInt();
                this.f49200t = byteBuffer.getInt();
                this.f49197dt = byteBuffer.getInt();
                this.f49198i = byteBuffer.getInt();
                this.f49202w = byteBuffer.getInt();
                this.f49199mj = byteBuffer.getInt();
                this.f49196a = byteBuffer.getInt();
                this.f49203y = byteBuffer.getInt();
                return;
            }
            if (i == 2) {
                this.f49201vf = byteBuffer.getInt();
                this.f49196a = byteBuffer.getInt();
                this.f49200t = byteBuffer.getLong();
                this.f49197dt = byteBuffer.getLong();
                this.f49198i = byteBuffer.getLong();
                this.f49202w = byteBuffer.getLong();
                this.f49199mj = byteBuffer.getLong();
                this.f49203y = byteBuffer.getLong();
                return;
            }
            throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
        }
    }

    /* JADX INFO: renamed from: com.byazt.xlv.w$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 1009, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM})
    public static class t {

        /* JADX INFO: renamed from: a */
        public final int f49204a;

        /* JADX INFO: renamed from: dt */
        public final long f49205dt;

        /* JADX INFO: renamed from: fo */
        public final long f49206fo;

        /* JADX INFO: renamed from: g */
        public final long f49207g;

        /* JADX INFO: renamed from: i */
        public final long f49208i;

        /* JADX INFO: renamed from: mj */
        public final int f49209mj;

        /* JADX INFO: renamed from: t */
        public final long f49210t;

        /* JADX INFO: renamed from: vf */
        public final int f49211vf;

        /* JADX INFO: renamed from: w */
        public final long f49212w;

        /* JADX INFO: renamed from: y */
        public final int f49213y;

        /* JADX INFO: renamed from: z */
        public String f49214z;

        private t(ByteBuffer byteBuffer, int i) throws IOException {
            if (i == 1) {
                this.f49211vf = byteBuffer.getInt();
                this.f49204a = byteBuffer.getInt();
                this.f49210t = byteBuffer.getInt();
                this.f49205dt = byteBuffer.getInt();
                this.f49208i = byteBuffer.getInt();
                this.f49212w = byteBuffer.getInt();
                this.f49209mj = byteBuffer.getInt();
                this.f49213y = byteBuffer.getInt();
                this.f49207g = byteBuffer.getInt();
                this.f49206fo = byteBuffer.getInt();
            } else if (i == 2) {
                this.f49211vf = byteBuffer.getInt();
                this.f49204a = byteBuffer.getInt();
                this.f49210t = byteBuffer.getLong();
                this.f49205dt = byteBuffer.getLong();
                this.f49208i = byteBuffer.getLong();
                this.f49212w = byteBuffer.getLong();
                this.f49209mj = byteBuffer.getInt();
                this.f49213y = byteBuffer.getInt();
                this.f49207g = byteBuffer.getLong();
                this.f49206fo = byteBuffer.getLong();
            } else {
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
            }
            this.f49214z = null;
        }
    }
}
