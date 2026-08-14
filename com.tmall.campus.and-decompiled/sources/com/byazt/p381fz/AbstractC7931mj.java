package com.byazt.p381fz;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.fz.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 120})
public abstract class AbstractC7931mj {

    /* JADX INFO: renamed from: vf */
    public static final byte[] f34005vf = new byte[8];

    /* JADX INFO: renamed from: com.byazt.fz.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final byte[] f34011a;

        /* JADX INFO: renamed from: vf */
        public final ByteBuffer f34012vf;

        public vf(ByteBuffer byteBuffer, byte[] bArr) {
            this.f34012vf = byteBuffer;
            this.f34011a = bArr;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static vf m35142vf(RandomAccessFile randomAccessFile, C7928ju c7928ju, InterfaceC7924g interfaceC7924g) throws NoSuchAlgorithmException, DigestException, IOException, SecurityException {
        int i = m35139a(randomAccessFile.length() - (c7928ju.f33993t - c7928ju.f33990a))[r0.length - 1];
        int i2 = i + 4096;
        ByteBuffer byteBufferMo35132vf = interfaceC7924g.mo35132vf(i2);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferMo35132vf.order(byteOrder);
        ByteBuffer byteBufferM35143vf = m35143vf(byteBufferMo35132vf, 0, i);
        int i3 = i + 64;
        ByteBuffer byteBufferM35143vf2 = m35143vf(byteBufferMo35132vf, i, i3);
        ByteBuffer byteBufferM35143vf3 = m35143vf(byteBufferMo35132vf, i3, i2);
        byte[] bArr = new byte[32];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(byteOrder);
        m35148vf(randomAccessFile, c7928ju, byteBufferM35143vf, byteBufferWrap, byteBufferM35143vf2, byteBufferM35143vf3);
        byteBufferMo35132vf.position(i3 + byteBufferM35143vf3.limit());
        byteBufferMo35132vf.putInt(byteBufferM35143vf3.limit() + 68);
        byteBufferMo35132vf.flip();
        return new vf(byteBufferMo35132vf, bArr);
    }

    /* JADX INFO: renamed from: vf */
    private static void m35148vf(RandomAccessFile randomAccessFile, C7928ju c7928ju, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4) throws NoSuchAlgorithmException, DigestException, IOException {
        m35147vf(c7928ju);
        long j = c7928ju.f33993t - c7928ju.f33990a;
        int[] iArrM35139a = m35139a(randomAccessFile.length() - j);
        if (byteBuffer != null) {
            byte[] bArrM35151vf = m35151vf(randomAccessFile, c7928ju, f34005vf, iArrM35139a, byteBuffer);
            if (byteBuffer2 != null) {
                byteBuffer2.put(bArrM35151vf);
                byteBuffer2.flip();
            }
        }
        if (byteBuffer3 != null) {
            byteBuffer3.order(ByteOrder.LITTLE_ENDIAN);
            m35144vf(byteBuffer3, randomAccessFile.length(), iArrM35139a.length - 1, f34005vf);
        }
        if (byteBuffer4 != null) {
            byteBuffer4.order(ByteOrder.LITTLE_ENDIAN);
            m35145vf(byteBuffer4, c7928ju.f33990a, j, c7928ju.f33991dt);
        }
    }

    /* JADX INFO: renamed from: com.byazt.fz.mj$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 735, 1158})
    public static class a implements InterfaceC7923fo {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f34006a;

        /* JADX INFO: renamed from: dt */
        public final byte[] f34007dt;

        /* JADX INFO: renamed from: i */
        public final byte[] f34008i;

        /* JADX INFO: renamed from: t */
        public final MessageDigest f34009t;

        /* JADX INFO: renamed from: vf */
        public int f34010vf;

        private a(byte[] bArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException {
            this.f34007dt = new byte[32];
            this.f34008i = bArr;
            this.f34006a = byteBuffer.slice();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.f34009t = messageDigest;
            messageDigest.update(bArr);
            this.f34010vf = 0;
        }

        @Override // com.byazt.p381fz.InterfaceC7923fo
        /* JADX INFO: renamed from: vf */
        public void mo35131vf(ByteBuffer byteBuffer) throws DigestException {
            byteBuffer.position();
            int iRemaining = byteBuffer.remaining();
            while (iRemaining > 0) {
                int iMin = Math.min(iRemaining, 4096 - this.f34010vf);
                byteBuffer.limit(byteBuffer.position() + iMin);
                this.f34009t.update(byteBuffer);
                iRemaining -= iMin;
                int i = this.f34010vf + iMin;
                this.f34010vf = i;
                if (i == 4096) {
                    MessageDigest messageDigest = this.f34009t;
                    byte[] bArr = this.f34007dt;
                    messageDigest.digest(bArr, 0, bArr.length);
                    this.f34006a.put(this.f34007dt);
                    this.f34009t.update(this.f34008i);
                    this.f34010vf = 0;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m35154vf() throws DigestException {
            if (this.f34010vf == 0) {
                return;
            }
            throw new IllegalStateException("Buffer is not empty: " + this.f34010vf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m35152a() {
            int iPosition = this.f34006a.position() % 4096;
            if (iPosition == 0) {
                return;
            }
            this.f34006a.put(ByteBuffer.allocate(4096 - iPosition));
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m35146vf(InterfaceC7923fo interfaceC7923fo, InterfaceC7938z interfaceC7938z, int i) throws DigestException, IOException {
        long jMo35134vf = interfaceC7938z.mo35134vf();
        long j = 0;
        while (jMo35134vf > 0) {
            int iMin = (int) Math.min(jMo35134vf, i);
            interfaceC7938z.mo35135vf(interfaceC7923fo, j, iMin);
            long j2 = iMin;
            j += j2;
            jMo35134vf -= j2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m35149vf(RandomAccessFile randomAccessFile, C7928ju c7928ju, byte[] bArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException, DigestException, IOException {
        a aVar = new a(bArr, byteBuffer);
        m35146vf(aVar, new C7929l(randomAccessFile.getFD(), 0L, c7928ju.f33990a), 1048576);
        long j = c7928ju.f33991dt;
        FileDescriptor fd = randomAccessFile.getFD();
        long j2 = c7928ju.f33993t;
        m35146vf(aVar, new C7929l(fd, j2, (16 + j) - j2), 1048576);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(m35140vf(c7928ju.f33990a));
        byteBufferOrder.flip();
        aVar.mo35131vf(byteBufferOrder);
        long j3 = j + 20;
        m35146vf(aVar, new C7929l(randomAccessFile.getFD(), j3, randomAccessFile.length() - j3), 1048576);
        int length = (int) (randomAccessFile.length() % 4096);
        if (length != 0) {
            aVar.mo35131vf(ByteBuffer.allocate(4096 - length));
        }
        aVar.m35154vf();
        aVar.m35152a();
    }

    /* JADX INFO: renamed from: vf */
    private static byte[] m35151vf(RandomAccessFile randomAccessFile, C7928ju c7928ju, byte[] bArr, int[] iArr, ByteBuffer byteBuffer) throws NoSuchAlgorithmException, DigestException, IOException {
        m35149vf(randomAccessFile, c7928ju, bArr, m35143vf(byteBuffer, iArr[iArr.length - 2], iArr[iArr.length - 1]));
        int length = iArr.length - 3;
        while (true) {
            if (length >= 0) {
                int i = length + 1;
                ByteBuffer byteBufferM35143vf = m35143vf(byteBuffer, iArr[i], iArr[length + 2]);
                ByteBuffer byteBufferM35143vf2 = m35143vf(byteBuffer, iArr[length], iArr[i]);
                C7937y c7937y = new C7937y(byteBufferM35143vf);
                a aVar = new a(bArr, byteBufferM35143vf2);
                m35146vf(aVar, c7937y, 4096);
                aVar.m35154vf();
                aVar.m35152a();
                length--;
            } else {
                byte[] bArr2 = new byte[32];
                a aVar2 = new a(bArr, ByteBuffer.wrap(bArr2));
                aVar2.mo35131vf(m35143vf(byteBuffer, 0, 4096));
                aVar2.m35154vf();
                return bArr2;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static ByteBuffer m35144vf(ByteBuffer byteBuffer, long j, int i, byte[] bArr) {
        if (bArr.length != 8) {
            throw new IllegalArgumentException("salt is not 8 bytes long");
        }
        byteBuffer.put("TrueBrew".getBytes());
        byteBuffer.put((byte) 1);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 12);
        byteBuffer.put((byte) 7);
        byteBuffer.putShort((short) 1);
        byteBuffer.putShort((short) 1);
        byteBuffer.putInt(0);
        byteBuffer.putInt(0);
        byteBuffer.putLong(j);
        byteBuffer.put((byte) 2);
        byteBuffer.put((byte) 0);
        byteBuffer.put(bArr);
        m35150vf(byteBuffer, 22);
        byteBuffer.flip();
        return byteBuffer;
    }

    /* JADX INFO: renamed from: vf */
    private static ByteBuffer m35145vf(ByteBuffer byteBuffer, long j, long j2, long j3) {
        byteBuffer.putInt(24);
        byteBuffer.putShort((short) 1);
        m35150vf(byteBuffer, 2);
        byteBuffer.putLong(j);
        byteBuffer.putLong(j2);
        byteBuffer.putInt(20);
        byteBuffer.putShort((short) 2);
        m35150vf(byteBuffer, 2);
        byteBuffer.putLong(j3 + 16);
        byteBuffer.putInt(m35140vf(j));
        m35150vf(byteBuffer, 4);
        byteBuffer.flip();
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a */
    private static int[] m35139a(long j) {
        ArrayList arrayList = new ArrayList();
        do {
            j = m35141vf(j, 4096L) * 32;
            arrayList.add(Long.valueOf(m35141vf(j, 4096L) * 4096));
        } while (j > 4096);
        int[] iArr = new int[arrayList.size() + 1];
        int i = 0;
        iArr[0] = 0;
        while (i < arrayList.size()) {
            int i2 = i + 1;
            iArr[i2] = iArr[i] + m35140vf(((Long) arrayList.get((arrayList.size() - i) - 1)).longValue());
            i = i2;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: vf */
    private static void m35147vf(C7928ju c7928ju) {
        long j = c7928ju.f33990a;
        if (j % 4096 != 0) {
            throw new IllegalArgumentException("APK Signing Block does not start at the page  boundary: " + c7928ju.f33990a);
        }
        if ((c7928ju.f33993t - j) % 4096 == 0) {
            return;
        }
        throw new IllegalArgumentException("Size of APK Signing Block is not a multiple of 4096: " + (c7928ju.f33993t - c7928ju.f33990a));
    }

    /* JADX INFO: renamed from: vf */
    private static ByteBuffer m35143vf(ByteBuffer byteBuffer, int i, int i2) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(0);
        byteBufferDuplicate.limit(i2);
        byteBufferDuplicate.position(i);
        return byteBufferDuplicate.slice();
    }

    /* JADX INFO: renamed from: vf */
    private static void m35150vf(ByteBuffer byteBuffer, int i) {
        byteBuffer.position(byteBuffer.position() + i);
    }

    /* JADX INFO: renamed from: vf */
    private static long m35141vf(long j, long j2) {
        return ((j + j2) - 1) / j2;
    }

    /* JADX INFO: renamed from: vf */
    public static int m35140vf(long j) {
        int i = (int) j;
        if (i == j) {
            return i;
        }
        throw new ArithmeticException("integer overflow");
    }
}
