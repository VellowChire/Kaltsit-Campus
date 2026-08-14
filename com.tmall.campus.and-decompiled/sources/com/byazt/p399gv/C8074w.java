package com.byazt.p399gv;

import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.CRC32;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gv.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 80})
public class C8074w {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Long> f34846a;

    /* JADX INFO: renamed from: t */
    public static final ConcurrentHashMap<String, Boolean> f34847t;

    /* JADX INFO: renamed from: vf */
    public static final Map<String, Long> f34848vf;

    /* JADX INFO: renamed from: com.byazt.gv.w$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 35, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM})
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f34849a;

        /* JADX INFO: renamed from: dt */
        public long f34850dt;

        /* JADX INFO: renamed from: i */
        public long f34851i;

        /* JADX INFO: renamed from: mj */
        public int f34852mj;

        /* JADX INFO: renamed from: t */
        public long f34853t;

        /* JADX INFO: renamed from: vf */
        public boolean f34854vf;

        /* JADX INFO: renamed from: w */
        public int f34855w;
    }

    static {
        HashMap map = new HashMap();
        f34848vf = map;
        HashMap map2 = new HashMap();
        f34846a = map2;
        f34847t = new ConcurrentHashMap<>();
        map.put("pangleflipped", 2108457691L);
        map2.put("pangleflipped", 1987010392L);
        map2.put("panglearmor", 199833129L);
        map2.put("tt_ugen_layout", 4099492101L);
        map2.put("avmdl_lite", 2580523452L);
        map2.put("Pglbizssdk_ml", 2636633674L);
        map2.put("ttmplayer_lite", 2952398659L);
        map2.put("tobEmbedEncrypt", 1277933986L);
    }

    /* JADX INFO: renamed from: com.byazt.gv.w$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 35, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM})
    public static class t extends UnsatisfiedLinkError {
        public t(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36189vf(String str) {
        Boolean bool = Boolean.TRUE;
        ConcurrentHashMap<String, Boolean> concurrentHashMap = f34847t;
        if (bool.equals(concurrentHashMap.get(str))) {
            return true;
        }
        Map<String, Long> map = f34846a;
        if (map.get(str) == null) {
            return true;
        }
        try {
            File fileM36187a = m36187a(str);
            if (fileM36187a != null && fileM36187a.exists()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                a aVarM36191a = vf.m36191a(fileM36187a);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (!aVarM36191a.f34849a) {
                    map = f34848vf;
                }
                long jLongValue = map.get(str).longValue();
                long j = aVarM36191a.f34851i;
                if (j == jLongValue && j != 0) {
                    concurrentHashMap.put(str, bool);
                    m36188vf(str, jCurrentTimeMillis2, aVarM36191a, jLongValue, 1);
                    return true;
                }
                if (j == 0) {
                    m36188vf(str, jCurrentTimeMillis2, aVarM36191a, jLongValue, -2);
                    return true;
                }
                m36188vf(str, jCurrentTimeMillis2, aVarM36191a, jLongValue, -1);
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static File m36187a(String str) {
        String strFindLibrary;
        try {
            strFindLibrary = ((BaseDexClassLoader) C8071mj.class.getClassLoader()).findLibrary(str);
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(strFindLibrary)) {
            return new File(strFindLibrary);
        }
        String str2 = C9390c.getContext().getApplicationInfo().nativeLibraryDir;
        if (!TextUtils.isEmpty(str2)) {
            File file = new File(str2, "lib" + str + ".so");
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static void m36188vf(String str, long j, a aVar, long j2, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("lib", str);
            jSONObject.put("isV8", aVar.f34849a ? 1 : 0);
            jSONObject.put("phdrCrc", aVar.f34853t);
            jSONObject.put("textCrc", aVar.f34850dt);
            jSONObject.put("finalCrc", aVar.f34851i);
            jSONObject.put("expected", j2);
            jSONObject.put("loadCount", aVar.f34855w);
            jSONObject.put("execCount", aVar.f34852mj);
            jSONObject.put("checkResult", i);
            jSONObject.put("cost", j);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53443a("so_security_check", jSONObject);
    }

    /* JADX INFO: renamed from: com.byazt.gv.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 35, 480})
    public static class vf {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static a m36191a(File file) throws IOException {
            int iM36192t;
            int iM36192t2;
            int iM36192t3;
            int iM36192t4;
            int iM36192t5;
            long jM36195vf;
            long jM36195vf2;
            long jM36190a;
            long j;
            long j2;
            byte[] bArr;
            ByteOrder byteOrder;
            long j3;
            long j4;
            int i;
            int i2;
            a aVar = new a();
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
            try {
                byte[] bArr2 = new byte[16];
                randomAccessFile.readFully(bArr2);
                if (bArr2[0] != 127 || bArr2[1] != 69 || bArr2[2] != 76 || bArr2[3] != 70) {
                    throw new IOException("Not ELF");
                }
                boolean z = bArr2[4] == 2;
                ByteOrder byteOrder2 = bArr2[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                randomAccessFile.seek(18L);
                int iM36192t6 = m36192t(randomAccessFile, byteOrder2);
                aVar.f34854vf = iM36192t6 == 40;
                aVar.f34849a = iM36192t6 == 183;
                if (z) {
                    randomAccessFile.seek(32L);
                    jM36195vf = m36195vf(randomAccessFile, byteOrder2);
                    randomAccessFile.seek(40L);
                    jM36195vf2 = m36195vf(randomAccessFile, byteOrder2);
                    randomAccessFile.seek(54L);
                    iM36192t = m36192t(randomAccessFile, byteOrder2);
                    iM36192t2 = m36192t(randomAccessFile, byteOrder2);
                    iM36192t3 = m36192t(randomAccessFile, byteOrder2);
                    iM36192t4 = m36192t(randomAccessFile, byteOrder2);
                    iM36192t5 = m36192t(randomAccessFile, byteOrder2);
                } else {
                    randomAccessFile.seek(28L);
                    long jM36190a2 = m36190a(randomAccessFile, byteOrder2);
                    randomAccessFile.seek(32L);
                    long jM36190a3 = m36190a(randomAccessFile, byteOrder2);
                    randomAccessFile.seek(42L);
                    iM36192t = m36192t(randomAccessFile, byteOrder2);
                    iM36192t2 = m36192t(randomAccessFile, byteOrder2);
                    iM36192t3 = m36192t(randomAccessFile, byteOrder2);
                    iM36192t4 = m36192t(randomAccessFile, byteOrder2);
                    iM36192t5 = m36192t(randomAccessFile, byteOrder2);
                    jM36195vf = jM36190a2;
                    jM36195vf2 = jM36190a3;
                }
                CRC32 crc32 = new CRC32();
                byte[] bArr3 = new byte[iM36192t];
                int i3 = 0;
                while (i3 < iM36192t2) {
                    long j5 = jM36195vf2;
                    int i4 = iM36192t2;
                    int i5 = iM36192t3;
                    randomAccessFile.seek((((long) i3) * ((long) iM36192t)) + jM36195vf);
                    randomAccessFile.readFully(bArr3);
                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr3).order(byteOrder2);
                    if (z) {
                        i = byteBufferOrder.getInt();
                        i2 = byteBufferOrder.getInt();
                    } else {
                        i = byteBufferOrder.getInt();
                        byteBufferOrder.getInt();
                        byteBufferOrder.position(byteBufferOrder.position() + 8);
                        byteBufferOrder.getInt();
                        byteBufferOrder.position(byteBufferOrder.position() + 4);
                        i2 = byteBufferOrder.getInt();
                    }
                    if (i == 1) {
                        aVar.f34855w++;
                        if ((i2 & 1) != 0) {
                            aVar.f34852mj++;
                        }
                        m36198vf(crc32, i);
                        m36198vf(crc32, i2);
                    }
                    i3++;
                    jM36195vf2 = j5;
                    iM36192t2 = i4;
                    iM36192t3 = i5;
                }
                long j6 = jM36195vf2;
                int i6 = iM36192t3;
                aVar.f34853t = crc32.getValue();
                long j7 = i6;
                randomAccessFile.seek(j6 + (((long) iM36192t5) * j7));
                if (z) {
                    randomAccessFile.skipBytes(24);
                    jM36190a = m36195vf(randomAccessFile, byteOrder2);
                } else {
                    randomAccessFile.skipBytes(16);
                    jM36190a = m36190a(randomAccessFile, byteOrder2);
                }
                byte[] bArr4 = new byte[i6];
                int i7 = 0;
                while (true) {
                    if (i7 >= iM36192t4) {
                        j = -1;
                        j2 = -1;
                        break;
                    }
                    randomAccessFile.seek(j6 + (((long) i7) * j7));
                    randomAccessFile.readFully(bArr4);
                    ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr4).order(byteOrder2);
                    int i8 = byteBufferOrder2.getInt();
                    byteBufferOrder2.position(byteBufferOrder2.position() + 4);
                    byteBufferOrder2.position(byteBufferOrder2.position() + (z ? 8 : 4));
                    byteBufferOrder2.position(byteBufferOrder2.position() + (z ? 8 : 4));
                    if (z) {
                        bArr = bArr4;
                        byteOrder = byteOrder2;
                        j3 = byteBufferOrder2.getLong();
                    } else {
                        bArr = bArr4;
                        byteOrder = byteOrder2;
                        j3 = ((long) byteBufferOrder2.getInt()) & 4294967295L;
                    }
                    if (z) {
                        j2 = byteBufferOrder2.getLong();
                        j4 = j3;
                    } else {
                        j4 = j3;
                        j2 = 4294967295L & ((long) byteBufferOrder2.getInt());
                    }
                    if (".text".equals(m36197vf(randomAccessFile, ((long) i8) + jM36190a))) {
                        j = j4;
                        break;
                    }
                    i7++;
                    byteOrder2 = byteOrder;
                    bArr4 = bArr;
                }
                if (j < 0) {
                    throw new IOException(".text not found");
                }
                long jM36194vf = m36194vf(randomAccessFile, j, j2);
                aVar.f34850dt = jM36194vf;
                aVar.f34851i = m36193vf(aVar.f34853t, jM36194vf);
                randomAccessFile.close();
                return aVar;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private static long m36193vf(long j, long j2) {
            CRC32 crc32 = new CRC32();
            m36198vf(crc32, (int) j);
            m36198vf(crc32, (int) j2);
            return crc32.getValue();
        }

        /* JADX INFO: renamed from: vf */
        private static long m36194vf(RandomAccessFile randomAccessFile, long j, long j2) throws IOException {
            int i;
            randomAccessFile.seek(j);
            CRC32 crc32 = new CRC32();
            byte[] bArr = new byte[8192];
            while (j2 > 0 && (i = randomAccessFile.read(bArr, 0, (int) Math.min(8192L, j2))) > 0) {
                crc32.update(bArr, 0, i);
                j2 -= (long) i;
            }
            return crc32.getValue();
        }

        /* JADX INFO: renamed from: vf */
        private static void m36198vf(CRC32 crc32, int i) {
            crc32.update((i >>> 24) & 255);
            crc32.update((i >>> 16) & 255);
            crc32.update((i >>> 8) & 255);
            crc32.update(i & 255);
        }

        /* JADX INFO: renamed from: vf */
        private static String m36197vf(RandomAccessFile randomAccessFile, long j) throws IOException {
            randomAccessFile.seek(j);
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = randomAccessFile.read();
                if (i > 0) {
                    sb.append((char) i);
                } else {
                    return sb.toString();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private static long m36195vf(RandomAccessFile randomAccessFile, ByteOrder byteOrder) throws IOException {
            byte[] bArr = new byte[8];
            randomAccessFile.readFully(bArr);
            return ByteBuffer.wrap(bArr).order(byteOrder).getLong();
        }

        /* JADX INFO: renamed from: a */
        private static long m36190a(RandomAccessFile randomAccessFile, ByteOrder byteOrder) throws IOException {
            byte[] bArr = new byte[4];
            randomAccessFile.readFully(bArr);
            return ((long) ByteBuffer.wrap(bArr).order(byteOrder).getInt()) & 4294967295L;
        }

        /* JADX INFO: renamed from: t */
        private static int m36192t(RandomAccessFile randomAccessFile, ByteOrder byteOrder) throws IOException {
            byte[] bArr = new byte[2];
            randomAccessFile.readFully(bArr);
            return ByteBuffer.wrap(bArr).order(byteOrder).getShort() & 65535;
        }
    }
}
