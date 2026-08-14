package com.smartdigimkt.p1358l0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.SystemClock;
import com.smartdigimkt.p1315e0.AbstractC17743a;
import com.smartdigimkt.p1315e0.C17755g;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17776t;
import com.smartdigimkt.p1334h0.C18002c;
import com.smartdigimkt.p1334h0.C18003d;
import com.smartdigimkt.p1420v0.AbstractC19098r;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.l0.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18155c extends AbstractC17743a {

    /* JADX INFO: renamed from: Q */
    public static final byte[] f67502Q;

    /* JADX INFO: renamed from: A */
    public ByteBuffer[] f67503A;

    /* JADX INFO: renamed from: B */
    public ByteBuffer[] f67504B;

    /* JADX INFO: renamed from: C */
    public long f67505C;

    /* JADX INFO: renamed from: D */
    public int f67506D;

    /* JADX INFO: renamed from: E */
    public int f67507E;

    /* JADX INFO: renamed from: F */
    public ByteBuffer f67508F;

    /* JADX INFO: renamed from: G */
    public boolean f67509G;

    /* JADX INFO: renamed from: H */
    public boolean f67510H;

    /* JADX INFO: renamed from: I */
    public int f67511I;

    /* JADX INFO: renamed from: J */
    public int f67512J;

    /* JADX INFO: renamed from: K */
    public boolean f67513K;

    /* JADX INFO: renamed from: L */
    public boolean f67514L;

    /* JADX INFO: renamed from: M */
    public boolean f67515M;

    /* JADX INFO: renamed from: N */
    public boolean f67516N;

    /* JADX INFO: renamed from: O */
    public boolean f67517O;

    /* JADX INFO: renamed from: P */
    public C18002c f67518P;

    /* JADX INFO: renamed from: i */
    public final C18156d f67519i;

    /* JADX INFO: renamed from: j */
    public final C18003d f67520j;

    /* JADX INFO: renamed from: k */
    public final C18003d f67521k;

    /* JADX INFO: renamed from: l */
    public final C17776t f67522l;

    /* JADX INFO: renamed from: m */
    public final ArrayList f67523m;

    /* JADX INFO: renamed from: n */
    public final MediaCodec.BufferInfo f67524n;

    /* JADX INFO: renamed from: o */
    public C17775s f67525o;

    /* JADX INFO: renamed from: p */
    public MediaCodec f67526p;

    /* JADX INFO: renamed from: q */
    public C18153a f67527q;

    /* JADX INFO: renamed from: r */
    public int f67528r;

    /* JADX INFO: renamed from: s */
    public boolean f67529s;

    /* JADX INFO: renamed from: t */
    public boolean f67530t;

    /* JADX INFO: renamed from: u */
    public boolean f67531u;

    /* JADX INFO: renamed from: v */
    public boolean f67532v;

    /* JADX INFO: renamed from: w */
    public boolean f67533w;

    /* JADX INFO: renamed from: x */
    public boolean f67534x;

    /* JADX INFO: renamed from: y */
    public boolean f67535y;

    /* JADX INFO: renamed from: z */
    public boolean f67536z;

    static {
        int i = AbstractC19100t.f70365a;
        byte[] bArr = new byte[38];
        for (int i2 = 0; i2 < 38; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (Character.digit("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78".charAt(i3 + 1), 16) + (Character.digit("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78".charAt(i3), 16) << 4));
        }
        f67502Q = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC18155c(int i) {
        super(i);
        C18156d c18156d = C18156d.f67537a;
        if (AbstractC19100t.f70365a < 16) {
            throw new IllegalStateException();
        }
        this.f67519i = c18156d;
        this.f67520j = new C18003d(0);
        this.f67521k = new C18003d(0);
        this.f67522l = new C17776t();
        this.f67523m = new ArrayList();
        this.f67524n = new MediaCodec.BufferInfo();
        this.f67511I = 0;
        this.f67512J = 0;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final int mo76632a(C17775s c17775s) throws C17755g {
        try {
            return mo76903b(this.f67519i, c17775s);
        } catch (C18158f e) {
            throw new C17755g(1, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo76896a(C18153a c18153a, C17775s c17775s, C17775s c17775s2);

    /* JADX INFO: renamed from: a */
    public void mo77245a(long j) {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo76898a(MediaCodec mediaCodec, MediaFormat mediaFormat);

    /* JADX INFO: renamed from: a */
    public abstract void mo76899a(C18003d c18003d);

    /* JADX INFO: renamed from: a */
    public abstract void mo76900a(C18153a c18153a, MediaCodec mediaCodec, C17775s c17775s);

    /* JADX INFO: renamed from: a */
    public abstract void mo76901a(String str, long j, long j2);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo76902a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z);

    /* JADX INFO: renamed from: a */
    public boolean mo77246a(C18153a c18153a) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo76903b(C18156d c18156d, C17775s c17775s);

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo76904b(C17775s c17775s) {
        int iMo76896a;
        C17775s c17775s2 = this.f67525o;
        this.f67525o = c17775s;
        boolean z = true;
        if ((!AbstractC19100t.m78043a(c17775s.f65791i, c17775s2 == null ? null : c17775s2.f65791i)) && this.f67525o.f65791i != null) {
            throw new C17755g(1, new IllegalStateException("Media requires a DrmSessionManager"));
        }
        if (this.f67526p == null || (iMo76896a = mo76896a(this.f67527q, c17775s2, this.f67525o)) == 0) {
            if (this.f67513K) {
                this.f67512J = 1;
                return;
            } else {
                mo77250n();
                m77248l();
                return;
            }
        }
        if (iMo76896a != 1) {
            if (iMo76896a != 3) {
                throw new IllegalStateException();
            }
            this.f67510H = true;
            this.f67511I = 1;
            int i = this.f67528r;
            if (i != 2) {
                if (i == 1) {
                    C17775s c17775s3 = this.f67525o;
                    if (c17775s3.f65793k != c17775s2.f65793k || c17775s3.f65794l != c17775s2.f65794l) {
                        z = false;
                    }
                }
            }
            this.f67535y = z;
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: d */
    public boolean mo76639d() {
        return this.f67516N;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: e */
    public boolean mo76640e() {
        if (this.f67525o != null) {
            if ((this.f65645g ? this.f65646h : this.f65642d.mo77500a()) || this.f67507E >= 0 || (this.f67505C != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f67505C)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: j */
    public final int mo76645j() {
        return 8;
    }

    /* JADX INFO: renamed from: k */
    public void mo77247k() {
        this.f67505C = -9223372036854775807L;
        m77251p();
        this.f67507E = -1;
        this.f67508F = null;
        this.f67517O = true;
        this.f67509G = false;
        this.f67523m.clear();
        this.f67535y = false;
        this.f67536z = false;
        if (this.f67530t || ((this.f67532v && this.f67514L) || this.f67512J != 0)) {
            mo77250n();
            m77248l();
        } else {
            this.f67526p.flush();
            this.f67513K = false;
        }
        if (!this.f67510H || this.f67525o == null) {
            return;
        }
        this.f67511I = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77248l() throws C17755g {
        C17775s c17775s;
        int i;
        if (this.f67526p != null || (c17775s = this.f67525o) == null) {
            return;
        }
        if (this.f67527q == null) {
            try {
                C18153a c18153aMo76897a = mo76897a(this.f67519i, c17775s);
                this.f67527q = c18153aMo76897a;
                if (c18153aMo76897a == null) {
                    throw new C17755g(1, new C18154b(this.f67525o, (C18158f) null, -49999));
                }
            } catch (C18158f e) {
                throw new C17755g(1, new C18154b(this.f67525o, e, -49998));
            }
        }
        if (mo77246a(this.f67527q)) {
            String str = this.f67527q.f67495a;
            int i2 = AbstractC19100t.f70365a;
            boolean z = false;
            if (i2 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = AbstractC19100t.f70368d;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i = 2;
                }
            } else if (i2 >= 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i = 0;
            } else {
                String str3 = AbstractC19100t.f70366b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i = 1;
                }
            }
            this.f67528r = i;
            this.f67529s = i2 < 21 && this.f67525o.f65790h.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.f67530t = i2 < 18 || (i2 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i2 == 19 && AbstractC19100t.f70368d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            C18153a c18153a = this.f67527q;
            String str4 = c18153a.f67495a;
            this.f67531u = (i2 <= 17 && ("OMX.rk.video_decoder.avc".equals(str4) || "OMX.allwinner.video.decoder.avc".equals(str4))) || ("Amazon".equals(AbstractC19100t.f70367c) && "AFTS".equals(AbstractC19100t.f70368d) && c18153a.f67500f);
            this.f67532v = (i2 <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (i2 <= 19 && "hb2000".equals(AbstractC19100t.f70366b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
            this.f67533w = i2 == 21 && "OMX.google.aac.decoder".equals(str);
            C17775s c17775s2 = this.f67525o;
            if (i2 <= 18 && c17775s2.f65801s == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str)) {
                z = true;
            }
            this.f67534x = z;
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AbstractC19098r.m78034a("createCodec:" + str);
                this.f67526p = MediaCodec.createByCodecName(str);
                AbstractC19098r.m78033a();
                AbstractC19098r.m78034a("configureCodec");
                mo76900a(this.f67527q, this.f67526p, this.f67525o);
                AbstractC19098r.m78033a();
                AbstractC19098r.m78034a("startCodec");
                this.f67526p.start();
                AbstractC19098r.m78033a();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                mo76901a(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
                if (i2 < 21) {
                    this.f67503A = this.f67526p.getInputBuffers();
                    this.f67504B = this.f67526p.getOutputBuffers();
                }
                this.f67505C = this.f65641c == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                m77251p();
                this.f67507E = -1;
                this.f67508F = null;
                this.f67517O = true;
                this.f67518P.getClass();
            } catch (Exception e2) {
                throw new C17755g(1, new C18154b(this.f67525o, e2, str));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m77249m() throws C17755g {
        if (this.f67512J == 2) {
            mo77250n();
            m77248l();
        } else {
            this.f67516N = true;
            mo76905o();
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo77250n() {
        this.f67505C = -9223372036854775807L;
        m77251p();
        this.f67507E = -1;
        this.f67508F = null;
        this.f67509G = false;
        this.f67523m.clear();
        if (AbstractC19100t.f70365a < 21) {
            this.f67503A = null;
            this.f67504B = null;
        }
        this.f67527q = null;
        this.f67510H = false;
        this.f67513K = false;
        this.f67529s = false;
        this.f67530t = false;
        this.f67528r = 0;
        this.f67531u = false;
        this.f67532v = false;
        this.f67534x = false;
        this.f67535y = false;
        this.f67536z = false;
        this.f67514L = false;
        this.f67511I = 0;
        this.f67512J = 0;
        MediaCodec mediaCodec = this.f67526p;
        if (mediaCodec != null) {
            this.f67518P.getClass();
            try {
                mediaCodec.stop();
                try {
                    this.f67526p.release();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    this.f67526p.release();
                    throw th;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void mo76905o() {
    }

    /* JADX INFO: renamed from: p */
    public final void m77251p() {
        this.f67506D = -1;
        this.f67520j.f66569c = null;
    }

    /* JADX INFO: renamed from: a */
    public C18153a mo76897a(C18156d c18156d, C17775s c17775s) {
        String str = c17775s.f65788f;
        c18156d.getClass();
        return AbstractC18162j.m77257a(str, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x0287, code lost:
    
        if (r27.f67511I != 2) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0289, code lost:
    
        r27.f67520j.m77008a();
        r27.f67511I = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0290, code lost:
    
        mo76904b(r27.f67522l.f65809a);
        r14 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0366 A[Catch: Exception -> 0x0370, TryCatch #0 {Exception -> 0x0370, blocks: (B:201:0x035a, B:203:0x0366, B:206:0x0372, B:208:0x0380, B:215:0x0398, B:217:0x03c5, B:211:0x0389, B:213:0x038d, B:214:0x0391, B:216:0x03ac), top: B:236:0x035a }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0380 A[Catch: Exception -> 0x0370, TryCatch #0 {Exception -> 0x0370, blocks: (B:201:0x035a, B:203:0x0366, B:206:0x0372, B:208:0x0380, B:215:0x0398, B:217:0x03c5, B:211:0x0389, B:213:0x038d, B:214:0x0391, B:216:0x03ac), top: B:236:0x035a }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ac A[Catch: Exception -> 0x0370, TryCatch #0 {Exception -> 0x0370, blocks: (B:201:0x035a, B:203:0x0366, B:206:0x0372, B:208:0x0380, B:215:0x0398, B:217:0x03c5, B:211:0x0389, B:213:0x038d, B:214:0x0391, B:216:0x03ac), top: B:236:0x035a }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x041d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03d8 A[ADDED_TO_REGION, EDGE_INSN: B:264:0x03d8->B:221:0x03d8 BREAK  A[LOOP:1: B:111:0x01c9->B:269:0x01c9], REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v51, types: [android.media.MediaFormat] */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.smartdigimkt.e0.a, com.smartdigimkt.l0.c] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0132 -> B:111:0x01c9). Please report as a decompilation issue!!! */
    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo76635a(long j, long j2) throws C17755g {
        ?? r14;
        int i;
        boolean z;
        boolean zMo76902a;
        int i2;
        MediaCodec mediaCodec;
        ByteBuffer byteBuffer;
        int i3;
        int i4;
        long j3;
        boolean z2;
        ?? r142;
        int i5;
        int i6;
        MediaCodec mediaCodec2;
        C18003d c18003d;
        ByteBuffer inputBuffer;
        int iDequeueOutputBuffer;
        ByteBuffer outputBuffer;
        boolean z3;
        if (this.f67516N) {
            mo76905o();
            return;
        }
        ?? r12 = 1;
        if (this.f67525o == null) {
            this.f67521k.m77008a();
            int iM76633a = m76633a(this.f67522l, this.f67521k, true);
            if (iM76633a != -5) {
                if (iM76633a == -4) {
                    if (this.f67521k.m77009b(4)) {
                        this.f67515M = true;
                        m77249m();
                        return;
                    }
                    throw new IllegalStateException();
                }
                return;
            }
            mo76904b(this.f67522l.f65809a);
        }
        m77248l();
        boolean z4 = false;
        if (this.f67526p != null) {
            AbstractC19098r.m78034a("drainAndFeed");
            while (true) {
                if (this.f67507E < 0) {
                    if (this.f67533w && this.f67514L) {
                        try {
                            iDequeueOutputBuffer = this.f67526p.dequeueOutputBuffer(this.f67524n, 0L);
                        } catch (IllegalStateException unused) {
                            m77249m();
                            if (this.f67516N) {
                                mo77250n();
                            }
                            i5 = 2;
                            i2 = 21;
                            i6 = r12 == true ? 1 : 0;
                            while (true) {
                                mediaCodec2 = this.f67526p;
                                if (mediaCodec2 == null) {
                                }
                            }
                            AbstractC19098r.m78033a();
                            synchronized (this.f67518P) {
                            }
                        }
                    } else {
                        iDequeueOutputBuffer = this.f67526p.dequeueOutputBuffer(this.f67524n, 0L);
                    }
                    if (iDequeueOutputBuffer < 0) {
                        i2 = 21;
                        ?? r143 = r12 == true ? 1 : 0;
                        if (iDequeueOutputBuffer == -2) {
                            ?? outputFormat = this.f67526p.getOutputFormat();
                            if (this.f67528r != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                                this.f67536z = r143;
                                r14 = r143;
                            } else {
                                if (this.f67534x) {
                                    outputFormat.setInteger(com.bykv.p828vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT, r143);
                                }
                                mo76898a(this.f67526p, outputFormat);
                                r14 = r143;
                            }
                        } else if (iDequeueOutputBuffer == -3) {
                            r14 = r143;
                            if (AbstractC19100t.f70365a < 21) {
                                this.f67504B = this.f67526p.getOutputBuffers();
                                r14 = r143;
                            }
                        } else {
                            r142 = r143;
                            if (this.f67531u) {
                                if (this.f67515M) {
                                    i5 = 2;
                                } else {
                                    i5 = 2;
                                    i6 = r143;
                                    if (this.f67512J == 2) {
                                    }
                                }
                                m77249m();
                                i6 = r143;
                            }
                        }
                        r12 = r14;
                        z4 = false;
                    } else if (this.f67536z) {
                        this.f67536z = z4;
                        this.f67526p.releaseOutputBuffer(iDequeueOutputBuffer, z4);
                    } else {
                        MediaCodec.BufferInfo bufferInfo = this.f67524n;
                        if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                            m77249m();
                            break;
                        }
                        this.f67507E = iDequeueOutputBuffer;
                        if (AbstractC19100t.f70365a >= 21) {
                            outputBuffer = this.f67526p.getOutputBuffer(iDequeueOutputBuffer);
                        } else {
                            outputBuffer = this.f67504B[iDequeueOutputBuffer];
                        }
                        this.f67508F = outputBuffer;
                        if (outputBuffer != null) {
                            outputBuffer.position(this.f67524n.offset);
                            ByteBuffer byteBuffer2 = this.f67508F;
                            MediaCodec.BufferInfo bufferInfo2 = this.f67524n;
                            byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                        }
                        long j4 = this.f67524n.presentationTimeUs;
                        int size = this.f67523m.size();
                        ?? r3 = z4;
                        while (true) {
                            if (r3 >= size) {
                                z3 = z4;
                                break;
                            } else {
                                if (((Long) this.f67523m.get(r3)).longValue() == j4) {
                                    this.f67523m.remove(r3);
                                    z3 = r12 == true ? 1 : 0;
                                    break;
                                }
                                r3++;
                            }
                        }
                        this.f67509G = z3;
                    }
                }
                if (this.f67533w && this.f67514L) {
                    try {
                        mediaCodec = this.f67526p;
                        byteBuffer = this.f67508F;
                        i3 = this.f67507E;
                        MediaCodec.BufferInfo bufferInfo3 = this.f67524n;
                        i4 = bufferInfo3.flags;
                        j3 = bufferInfo3.presentationTimeUs;
                        z2 = this.f67509G;
                        i = 21;
                        z = r12 == true ? 1 : 0;
                    } catch (IllegalStateException unused2) {
                        i = 21;
                        z = r12 == true ? 1 : 0;
                    }
                    try {
                        zMo76902a = mo76902a(j, j2, mediaCodec, byteBuffer, i3, i4, j3, z2);
                        z = z;
                    } catch (IllegalStateException unused3) {
                        m77249m();
                        if (this.f67516N) {
                            mo77250n();
                        }
                        i2 = i;
                        r142 = z;
                        i5 = 2;
                        i6 = r142;
                        while (true) {
                            mediaCodec2 = this.f67526p;
                            if (mediaCodec2 == null) {
                                break;
                            } else {
                                break;
                            }
                        }
                        AbstractC19098r.m78033a();
                        synchronized (this.f67518P) {
                        }
                    }
                } else {
                    i = 21;
                    z = r12 == true ? 1 : 0;
                    MediaCodec mediaCodec3 = this.f67526p;
                    ByteBuffer byteBuffer3 = this.f67508F;
                    int i7 = this.f67507E;
                    MediaCodec.BufferInfo bufferInfo4 = this.f67524n;
                    zMo76902a = mo76902a(j, j2, mediaCodec3, byteBuffer3, i7, bufferInfo4.flags, bufferInfo4.presentationTimeUs, this.f67509G);
                }
                if (!zMo76902a) {
                    break;
                }
                mo77245a(this.f67524n.presentationTimeUs);
                boolean z5 = (this.f67524n.flags & 4) != 0 ? z : false;
                this.f67507E = -1;
                this.f67508F = null;
                r14 = z;
                if (z5) {
                    m77249m();
                    break;
                }
                r12 = r14;
                z4 = false;
            }
            i5 = 2;
            i6 = r142;
            while (true) {
                mediaCodec2 = this.f67526p;
                if (mediaCodec2 == null || this.f67512J == i5 || this.f67515M) {
                    break;
                }
                if (this.f67506D < 0) {
                    int iDequeueInputBuffer = mediaCodec2.dequeueInputBuffer(0L);
                    this.f67506D = iDequeueInputBuffer;
                    if (iDequeueInputBuffer < 0) {
                        break;
                    }
                    C18003d c18003d2 = this.f67520j;
                    if (AbstractC19100t.f70365a >= i2) {
                        inputBuffer = this.f67526p.getInputBuffer(iDequeueInputBuffer);
                    } else {
                        inputBuffer = this.f67503A[iDequeueInputBuffer];
                    }
                    c18003d2.f66569c = inputBuffer;
                    this.f67520j.m77008a();
                }
                if (this.f67512J == i6) {
                    if (!this.f67531u) {
                        this.f67514L = i6;
                        this.f67526p.queueInputBuffer(this.f67506D, 0, 0, 0L, 4);
                        m77251p();
                    }
                    this.f67512J = 2;
                } else {
                    if (this.f67535y) {
                        this.f67535y = false;
                        ByteBuffer byteBuffer4 = this.f67520j.f66569c;
                        byte[] bArr = f67502Q;
                        byteBuffer4.put(bArr);
                        this.f67526p.queueInputBuffer(this.f67506D, 0, bArr.length, 0L, 0);
                        m77251p();
                        this.f67513K = i6;
                        r142 = i6;
                        break;
                    }
                    if (this.f67511I == i6) {
                        for (int i8 = 0; i8 < this.f67525o.f65790h.size(); i8++) {
                            this.f67520j.f66569c.put((byte[]) this.f67525o.f65790h.get(i8));
                        }
                        this.f67511I = 2;
                    }
                    int iPosition = this.f67520j.f66569c.position();
                    int iM76633a2 = m76633a(this.f67522l, this.f67520j, false);
                    if (iM76633a2 == -3) {
                        break;
                    }
                    if (iM76633a2 == -5) {
                        break;
                    }
                    if (this.f67520j.m77009b(4)) {
                        if (this.f67511I == 2) {
                            this.f67520j.m77008a();
                            this.f67511I = i6;
                        }
                        this.f67515M = i6;
                        if (!this.f67513K) {
                            m77249m();
                        } else {
                            try {
                                if (!this.f67531u) {
                                    this.f67514L = i6;
                                    this.f67526p.queueInputBuffer(this.f67506D, 0, 0, 0L, 4);
                                    m77251p();
                                }
                            } catch (Exception e) {
                                throw new C17755g(i6, e);
                            }
                        }
                    } else if (this.f67517O && !this.f67520j.m77009b(i6)) {
                        this.f67520j.m77008a();
                        if (this.f67511I == 2) {
                            this.f67511I = i6;
                        }
                        i5 = 2;
                    } else {
                        this.f67517O = false;
                        boolean zM77009b = this.f67520j.m77009b(1073741824);
                        if (this.f67529s && !zM77009b) {
                            ByteBuffer byteBuffer5 = this.f67520j.f66569c;
                            int iPosition2 = byteBuffer5.position();
                            int i9 = 0;
                            int i10 = 0;
                            while (true) {
                                int i11 = i9 + 1;
                                if (i11 < iPosition2) {
                                    int i12 = byteBuffer5.get(i9) & 255;
                                    if (i10 == 3) {
                                        if (i12 == i6 && (byteBuffer5.get(i11) & 31) == 7) {
                                            ByteBuffer byteBufferDuplicate = byteBuffer5.duplicate();
                                            byteBufferDuplicate.position(i9 - 3);
                                            byteBufferDuplicate.limit(iPosition2);
                                            byteBuffer5.position(0);
                                            byteBuffer5.put(byteBufferDuplicate);
                                            break;
                                        }
                                    } else if (i12 == 0) {
                                        i10++;
                                    }
                                    if (i12 != 0) {
                                        i10 = 0;
                                    }
                                    i9 = i11;
                                } else {
                                    byteBuffer5.clear();
                                    break;
                                }
                            }
                            if (this.f67520j.f66569c.position() != 0) {
                                this.f67529s = false;
                                c18003d = this.f67520j;
                                long j5 = c18003d.f66570d;
                                if (c18003d.m77009b(Integer.MIN_VALUE)) {
                                }
                                this.f67520j.f66569c.flip();
                                mo76899a(this.f67520j);
                                if (!zM77009b) {
                                }
                                m77251p();
                                this.f67513K = i6;
                                this.f67511I = 0;
                                this.f67518P.getClass();
                            }
                            i5 = 2;
                            i2 = 21;
                        } else {
                            try {
                                c18003d = this.f67520j;
                                long j52 = c18003d.f66570d;
                                if (c18003d.m77009b(Integer.MIN_VALUE)) {
                                    this.f67523m.add(Long.valueOf(j52));
                                }
                                this.f67520j.f66569c.flip();
                                mo76899a(this.f67520j);
                                if (!zM77009b) {
                                    MediaCodec.CryptoInfo cryptoInfo = this.f67520j.f66568b.f66564d;
                                    if (iPosition != 0) {
                                        if (cryptoInfo.numBytesOfClearData == null) {
                                            cryptoInfo.numBytesOfClearData = new int[i6];
                                        }
                                        int[] iArr = cryptoInfo.numBytesOfClearData;
                                        iArr[0] = iArr[0] + iPosition;
                                    }
                                    this.f67526p.queueSecureInputBuffer(this.f67506D, 0, cryptoInfo, j52, 0);
                                } else {
                                    this.f67526p.queueInputBuffer(this.f67506D, 0, this.f67520j.f66569c.limit(), j52, 0);
                                }
                                m77251p();
                                this.f67513K = i6;
                                this.f67511I = 0;
                                this.f67518P.getClass();
                                i5 = 2;
                                i2 = 21;
                            } catch (Exception e2) {
                                throw new C17755g(i6, e2);
                            }
                        }
                    }
                }
            }
            AbstractC19098r.m78033a();
        } else {
            this.f67518P.getClass();
            this.f65642d.mo77498a(j - this.f65644f);
            this.f67521k.m77008a();
            int iM76633a3 = m76633a(this.f67522l, this.f67521k, false);
            if (iM76633a3 == -5) {
                mo76904b(this.f67522l.f65809a);
            } else if (iM76633a3 == -4) {
                if (this.f67521k.m77009b(4)) {
                    this.f67515M = true;
                    m77249m();
                } else {
                    throw new IllegalStateException();
                }
            }
        }
        synchronized (this.f67518P) {
        }
    }
}
