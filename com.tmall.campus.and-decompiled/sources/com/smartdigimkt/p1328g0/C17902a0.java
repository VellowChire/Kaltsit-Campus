package com.smartdigimkt.p1328g0;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.smartdigimkt.p1315e0.AbstractC17745b;
import com.smartdigimkt.p1315e0.C17744a0;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.smartdigimkt.g0.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17902a0 implements InterfaceC17926q {

    /* JADX INFO: renamed from: A */
    public int f66204A;

    /* JADX INFO: renamed from: B */
    public int f66205B;

    /* JADX INFO: renamed from: C */
    public long f66206C;

    /* JADX INFO: renamed from: D */
    public long f66207D;

    /* JADX INFO: renamed from: E */
    public int f66208E;

    /* JADX INFO: renamed from: F */
    public long f66209F;

    /* JADX INFO: renamed from: G */
    public long f66210G;

    /* JADX INFO: renamed from: H */
    public int f66211H;

    /* JADX INFO: renamed from: I */
    public int f66212I;

    /* JADX INFO: renamed from: J */
    public long f66213J;

    /* JADX INFO: renamed from: K */
    public float f66214K;

    /* JADX INFO: renamed from: L */
    public InterfaceC17909e[] f66215L;

    /* JADX INFO: renamed from: M */
    public ByteBuffer[] f66216M;

    /* JADX INFO: renamed from: N */
    public ByteBuffer f66217N;

    /* JADX INFO: renamed from: O */
    public ByteBuffer f66218O;

    /* JADX INFO: renamed from: P */
    public byte[] f66219P;

    /* JADX INFO: renamed from: Q */
    public int f66220Q;

    /* JADX INFO: renamed from: R */
    public int f66221R;

    /* JADX INFO: renamed from: S */
    public boolean f66222S;

    /* JADX INFO: renamed from: T */
    public boolean f66223T;

    /* JADX INFO: renamed from: U */
    public int f66224U;

    /* JADX INFO: renamed from: V */
    public boolean f66225V;

    /* JADX INFO: renamed from: W */
    public long f66226W;

    /* JADX INFO: renamed from: a */
    public final C17905c f66227a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17932w f66228b;

    /* JADX INFO: renamed from: c */
    public final C17930u f66229c;

    /* JADX INFO: renamed from: d */
    public final C17918i0 f66230d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17909e[] f66231e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC17909e[] f66232f;

    /* JADX INFO: renamed from: g */
    public final ConditionVariable f66233g;

    /* JADX INFO: renamed from: h */
    public final C17929t f66234h;

    /* JADX INFO: renamed from: i */
    public final ArrayDeque f66235i;

    /* JADX INFO: renamed from: j */
    public C17906c0 f66236j;

    /* JADX INFO: renamed from: k */
    public AudioTrack f66237k;

    /* JADX INFO: renamed from: l */
    public boolean f66238l;

    /* JADX INFO: renamed from: m */
    public boolean f66239m;

    /* JADX INFO: renamed from: n */
    public int f66240n;

    /* JADX INFO: renamed from: o */
    public int f66241o;

    /* JADX INFO: renamed from: p */
    public int f66242p;

    /* JADX INFO: renamed from: q */
    public int f66243q;

    /* JADX INFO: renamed from: r */
    public C17903b f66244r;

    /* JADX INFO: renamed from: s */
    public boolean f66245s;

    /* JADX INFO: renamed from: t */
    public boolean f66246t;

    /* JADX INFO: renamed from: u */
    public int f66247u;

    /* JADX INFO: renamed from: v */
    public C17744a0 f66248v;

    /* JADX INFO: renamed from: w */
    public C17744a0 f66249w;

    /* JADX INFO: renamed from: x */
    public long f66250x;

    /* JADX INFO: renamed from: y */
    public long f66251y;

    /* JADX INFO: renamed from: z */
    public ByteBuffer f66252z;

    public C17902a0(C17905c c17905c, InterfaceC17909e[] interfaceC17909eArr) {
        C17933x c17933x = new C17933x(interfaceC17909eArr);
        this.f66227a = c17905c;
        this.f66228b = c17933x;
        this.f66233g = new ConditionVariable(true);
        this.f66234h = new C17929t(new C17935z(this));
        C17930u c17930u = new C17930u();
        this.f66229c = c17930u;
        C17918i0 c17918i0 = new C17918i0();
        this.f66230d = c17918i0;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C17910e0(), c17930u, c17918i0);
        Collections.addAll(arrayList, c17933x.f66411a);
        this.f66231e = (InterfaceC17909e[]) arrayList.toArray(new InterfaceC17909e[arrayList.size()]);
        this.f66232f = new InterfaceC17909e[]{new C17904b0()};
        this.f66214K = 1.0f;
        this.f66212I = 0;
        this.f66244r = C17903b.f66253b;
        this.f66224U = 0;
        this.f66249w = C17744a0.f65647e;
        this.f66221R = -1;
        this.f66215L = new InterfaceC17909e[0];
        this.f66216M = new ByteBuffer[0];
        this.f66235i = new ArrayDeque();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76876a(int i) {
        if (AbstractC19100t.m78042a(i)) {
            return i != 4 || AbstractC19100t.f70365a >= 21;
        }
        C17905c c17905c = this.f66227a;
        return c17905c != null && Arrays.binarySearch(c17905c.f66263a, i) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76879b(ByteBuffer byteBuffer, long j) throws C17925p {
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.f66218O;
            int iWrite = 0;
            if (byteBuffer2 == null) {
                this.f66218O = byteBuffer;
                if (AbstractC19100t.f70365a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f66219P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f66219P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f66219P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f66220Q = 0;
                }
            } else if (byteBuffer2 != byteBuffer) {
                throw new IllegalArgumentException();
            }
            int iRemaining2 = byteBuffer.remaining();
            if (AbstractC19100t.f70365a < 21) {
                C17929t c17929t = this.f66234h;
                int iM76915a = c17929t.f66380e - ((int) (this.f66209F - (c17929t.m76915a() * ((long) c17929t.f66379d))));
                if (iM76915a > 0) {
                    iWrite = this.f66237k.write(this.f66219P, this.f66220Q, Math.min(iRemaining2, iM76915a));
                    if (iWrite > 0) {
                        this.f66220Q += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                }
            } else if (!this.f66225V) {
                iWrite = this.f66237k.write(byteBuffer, iRemaining2, 1);
            } else {
                if (j == -9223372036854775807L) {
                    throw new IllegalStateException();
                }
                AudioTrack audioTrack = this.f66237k;
                if (this.f66252z == null) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                    this.f66252z = byteBufferAllocate;
                    byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                    this.f66252z.putInt(1431633921);
                }
                if (this.f66204A == 0) {
                    this.f66252z.putInt(4, iRemaining2);
                    this.f66252z.putLong(8, j * 1000);
                    this.f66252z.position(0);
                    this.f66204A = iRemaining2;
                }
                int iRemaining3 = this.f66252z.remaining();
                if (iRemaining3 <= 0) {
                    int iWrite2 = audioTrack.write(byteBuffer, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.f66204A = 0;
                    } else {
                        this.f66204A -= iWrite2;
                    }
                    iWrite = iWrite2;
                } else {
                    int iWrite3 = audioTrack.write(this.f66252z, iRemaining3, 1);
                    if (iWrite3 < 0) {
                        this.f66204A = 0;
                        iWrite = iWrite3;
                    } else if (iWrite3 >= iRemaining3) {
                    }
                }
            }
            this.f66226W = SystemClock.elapsedRealtime();
            if (iWrite < 0) {
                throw new C17925p(iWrite);
            }
            boolean z = this.f66238l;
            if (z) {
                this.f66209F += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (!z) {
                    this.f66210G += (long) this.f66211H;
                }
                this.f66218O = null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m76880c() {
        return this.f66237k != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m76881d() {
        this.f66223T = false;
        if (m76880c()) {
            C17929t c17929t = this.f66234h;
            c17929t.f66385j = 0L;
            c17929t.f66396u = 0;
            c17929t.f66395t = 0;
            c17929t.f66386k = 0L;
            if (c17929t.f66397v == -9223372036854775807L) {
                c17929t.f66381f.m76913a();
                this.f66237k.pause();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m76882e() {
        this.f66223T = true;
        if (m76880c()) {
            this.f66234h.f66381f.m76913a();
            this.f66237k.play();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m76883f() {
        if (!this.f66222S && m76880c() && m76875a()) {
            C17929t c17929t = this.f66234h;
            long jM76878b = m76878b();
            c17929t.f66399x = c17929t.m76915a();
            c17929t.f66397v = SystemClock.elapsedRealtime() * 1000;
            c17929t.f66400y = jM76878b;
            this.f66237k.stop();
            this.f66204A = 0;
            this.f66222S = true;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m76884g() {
        if (m76880c()) {
            this.f66206C = 0L;
            this.f66207D = 0L;
            this.f66209F = 0L;
            this.f66210G = 0L;
            this.f66211H = 0;
            C17744a0 c17744a0 = this.f66248v;
            if (c17744a0 != null) {
                this.f66249w = c17744a0;
                this.f66248v = null;
            } else if (!this.f66235i.isEmpty()) {
                this.f66249w = ((C17934y) this.f66235i.getLast()).f66414a;
            }
            this.f66235i.clear();
            this.f66250x = 0L;
            this.f66251y = 0L;
            this.f66217N = null;
            this.f66218O = null;
            int i = 0;
            while (true) {
                InterfaceC17909e[] interfaceC17909eArr = this.f66215L;
                if (i >= interfaceC17909eArr.length) {
                    break;
                }
                InterfaceC17909e interfaceC17909e = interfaceC17909eArr[i];
                interfaceC17909e.flush();
                this.f66216M[i] = interfaceC17909e.mo76886a();
                i++;
            }
            this.f66222S = false;
            this.f66221R = -1;
            this.f66252z = null;
            this.f66204A = 0;
            this.f66212I = 0;
            if (this.f66234h.f66378c.getPlayState() == 3) {
                this.f66237k.pause();
            }
            AudioTrack audioTrack = this.f66237k;
            this.f66237k = null;
            C17929t c17929t = this.f66234h;
            c17929t.f66385j = 0L;
            c17929t.f66396u = 0;
            c17929t.f66395t = 0;
            c17929t.f66386k = 0L;
            c17929t.f66378c = null;
            c17929t.f66381f = null;
            this.f66233g.close();
            new C17931v(this, audioTrack).start();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m76885h() {
        if (m76880c()) {
            if (AbstractC19100t.f70365a >= 21) {
                this.f66237k.setVolume(this.f66214K);
                return;
            }
            AudioTrack audioTrack = this.f66237k;
            float f = this.f66214K;
            audioTrack.setStereoVolume(f, f);
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m76871a(boolean z) {
        long j;
        long jM78038a;
        if (!m76880c() || this.f66212I == 0) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.f66234h.m76917a(z), (m76878b() * C11367C.MICROS_PER_SECOND) / ((long) this.f66241o));
        long j2 = this.f66213J;
        C17934y c17934y = null;
        while (!this.f66235i.isEmpty() && jMin >= ((C17934y) this.f66235i.getFirst()).f66416c) {
            c17934y = (C17934y) this.f66235i.remove();
        }
        if (c17934y != null) {
            this.f66249w = c17934y.f66414a;
            this.f66251y = c17934y.f66416c;
            this.f66250x = c17934y.f66415b - this.f66213J;
        }
        if (this.f66249w.f65648a == 1.0f) {
            j = (jMin + this.f66250x) - this.f66251y;
        } else if (this.f66235i.isEmpty()) {
            long j3 = this.f66250x;
            InterfaceC17932w interfaceC17932w = this.f66228b;
            long j4 = jMin - this.f66251y;
            C17916h0 c17916h0 = ((C17933x) interfaceC17932w).f66413c;
            long j5 = c17916h0.f66342m;
            if (j5 >= 1024) {
                int i = c17916h0.f66335f;
                int i2 = c17916h0.f66332c;
                if (i == i2) {
                    jM78038a = AbstractC19100t.m78038a(j4, c17916h0.f66341l, j5);
                } else {
                    jM78038a = AbstractC19100t.m78038a(j4, c17916h0.f66341l * ((long) i), j5 * ((long) i2));
                }
            } else {
                jM78038a = (long) (((double) c17916h0.f66333d) * j4);
            }
            j = jM78038a + j3;
        } else {
            long j6 = this.f66250x;
            long jRound = jMin - this.f66251y;
            float f = this.f66249w.f65648a;
            int i3 = AbstractC19100t.f70365a;
            if (f != 1.0f) {
                jRound = Math.round(jRound * ((double) f));
            }
            j = jRound + j6;
        }
        return ((((C17933x) this.f66228b).f66412b.f66302o * C11367C.MICROS_PER_SECOND) / ((long) this.f66241o)) + j + j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00be  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76873a(int i, int i2, int i3, int[] iArr, int i4, int i5) throws C17923n {
        InterfaceC17909e[] interfaceC17909eArr;
        this.f66240n = i3;
        boolean zM78042a = AbstractC19100t.m78042a(i);
        this.f66238l = zM78042a;
        int i6 = 0;
        this.f66239m = false;
        if (zM78042a) {
            this.f66205B = AbstractC19100t.m78035a(i, i2);
        }
        int i7 = 4;
        boolean z = this.f66238l && i != 4;
        this.f66246t = z && !this.f66239m;
        if (z) {
            C17918i0 c17918i0 = this.f66230d;
            c17918i0.f66349c = i4;
            c17918i0.f66350d = i5;
            this.f66229c.f66403d = iArr;
            if (this.f66239m) {
                interfaceC17909eArr = this.f66232f;
            } else {
                interfaceC17909eArr = this.f66231e;
            }
            int length = interfaceC17909eArr.length;
            int i8 = 0;
            while (i6 < length) {
                InterfaceC17909e interfaceC17909e = interfaceC17909eArr[i6];
                try {
                    i8 |= interfaceC17909e.mo76888a(i3, i2, i) ? 1 : 0;
                    if (interfaceC17909e.mo76889b()) {
                        int iMo76893f = interfaceC17909e.mo76893f();
                        int iMo76890c = interfaceC17909e.mo76890c();
                        i2 = iMo76893f;
                        i = interfaceC17909e.mo76891d();
                        i3 = iMo76890c;
                    }
                    i6++;
                } catch (C17907d e) {
                    throw new C17923n(e);
                }
            }
            i6 = i8;
        }
        int i9 = MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF;
        switch (i2) {
            case 1:
                break;
            case 2:
                i7 = 12;
                break;
            case 3:
                i7 = 28;
                break;
            case 4:
                i7 = 204;
                break;
            case 5:
                i7 = MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM;
                break;
            case 6:
                i7 = 252;
                break;
            case 7:
                i7 = 1276;
                break;
            case 8:
                i7 = AbstractC17745b.f65652a;
                break;
            default:
                throw new C17923n("Unsupported channel count: " + i2);
        }
        int i10 = AbstractC19100t.f70365a;
        if (i10 > 23 || !"foster".equals(AbstractC19100t.f70366b) || !"NVIDIA".equals(AbstractC19100t.f70367c)) {
            i9 = i7;
        } else if (i2 != 3 && i2 != 5) {
            if (i2 == 7) {
                i9 = AbstractC17745b.f65652a;
            }
        }
        int i11 = (i10 > 25 || !"fugu".equals(AbstractC19100t.f70366b) || this.f66238l || i2 != 1) ? i9 : 12;
        if (i6 == 0 && m76880c() && this.f66243q == i && this.f66241o == i3 && this.f66242p == i11) {
            return;
        }
        m76884g();
        this.f66245s = z;
        this.f66241o = i3;
        this.f66242p = i11;
        this.f66243q = i;
        this.f66208E = this.f66238l ? AbstractC19100t.m78035a(i, i2) : -1;
        if (this.f66238l) {
            int minBufferSize = AudioTrack.getMinBufferSize(i3, i11, this.f66243q);
            if (minBufferSize != -2) {
                long j = this.f66241o;
                int i12 = (int) ((250000 * j) / C11367C.MICROS_PER_SECOND);
                int i13 = this.f66208E;
                this.f66247u = Math.max(i12 * i13, Math.min(minBufferSize * 4, (int) Math.max(minBufferSize, ((j * 750000) / C11367C.MICROS_PER_SECOND) * ((long) i13))));
                return;
            }
            throw new IllegalStateException();
        }
        int i14 = this.f66243q;
        if (i14 == 5 || i14 == 6) {
            this.f66247u = 20480;
        } else if (i14 == 7) {
            this.f66247u = 49152;
        } else {
            this.f66247u = 294912;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m76878b() {
        return this.f66238l ? this.f66209F / ((long) this.f66208E) : this.f66210G;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02ff  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m76877a(ByteBuffer byteBuffer, long j) throws C17925p, C17924o {
        InterfaceC17909e[] interfaceC17909eArr;
        int i;
        byte b;
        int i2;
        int i3;
        byte b2;
        int i4;
        C17935z c17935z;
        AudioTrack audioTrack;
        C17744a0 c17744a0M76919a;
        InterfaceC17909e[] interfaceC17909eArr2;
        AudioAttributes audioAttributesBuild;
        ByteBuffer byteBuffer2 = this.f66217N;
        if (byteBuffer2 != null && byteBuffer != byteBuffer2) {
            throw new IllegalArgumentException();
        }
        if (!m76880c()) {
            this.f66233g.block();
            int i5 = AbstractC19100t.f70365a;
            if (i5 >= 21) {
                if (this.f66225V) {
                    audioAttributesBuild = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
                } else {
                    C17903b c17903b = this.f66244r;
                    if (c17903b.f66254a == null) {
                        c17903b.f66254a = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1).build();
                    }
                    audioAttributesBuild = c17903b.f66254a;
                }
                AudioAttributes audioAttributes = audioAttributesBuild;
                AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.f66242p).setEncoding(this.f66243q).setSampleRate(this.f66241o).build();
                int i6 = this.f66224U;
                audioTrack = new AudioTrack(audioAttributes, audioFormatBuild, this.f66247u, 1, i6 != 0 ? i6 : 0);
            } else {
                this.f66244r.getClass();
                if (this.f66224U == 0) {
                    audioTrack = new AudioTrack(3, this.f66241o, this.f66242p, this.f66243q, this.f66247u, 1);
                } else {
                    audioTrack = new AudioTrack(3, this.f66241o, this.f66242p, this.f66243q, this.f66247u, 1, this.f66224U);
                }
            }
            int state = audioTrack.getState();
            if (state == 1) {
                this.f66237k = audioTrack;
                int audioSessionId = audioTrack.getAudioSessionId();
                if (this.f66224U != audioSessionId) {
                    this.f66224U = audioSessionId;
                    C17906c0 c17906c0 = this.f66236j;
                    if (c17906c0 != null) {
                        C17921l c17921l = c17906c0.f66265a.f66267S;
                        if (c17921l.f66364b != null) {
                            c17921l.f66363a.post(new RunnableC17920k(c17921l, audioSessionId));
                        }
                        c17906c0.f66265a.getClass();
                    }
                }
                if (this.f66246t) {
                    c17744a0M76919a = ((C17933x) this.f66228b).m76919a(this.f66249w);
                } else {
                    c17744a0M76919a = C17744a0.f65647e;
                }
                this.f66249w = c17744a0M76919a;
                ArrayList arrayList = new ArrayList();
                if (this.f66239m) {
                    interfaceC17909eArr2 = this.f66232f;
                } else {
                    interfaceC17909eArr2 = this.f66231e;
                }
                for (InterfaceC17909e interfaceC17909e : interfaceC17909eArr2) {
                    if (interfaceC17909e.mo76889b()) {
                        arrayList.add(interfaceC17909e);
                    } else {
                        interfaceC17909e.flush();
                    }
                }
                int size = arrayList.size();
                this.f66215L = (InterfaceC17909e[]) arrayList.toArray(new InterfaceC17909e[size]);
                this.f66216M = new ByteBuffer[size];
                int i7 = 0;
                while (true) {
                    InterfaceC17909e[] interfaceC17909eArr3 = this.f66215L;
                    if (i7 >= interfaceC17909eArr3.length) {
                        break;
                    }
                    InterfaceC17909e interfaceC17909e2 = interfaceC17909eArr3[i7];
                    interfaceC17909e2.flush();
                    this.f66216M[i7] = interfaceC17909e2.mo76886a();
                    i7++;
                }
                C17929t c17929t = this.f66234h;
                AudioTrack audioTrack2 = this.f66237k;
                int i8 = this.f66243q;
                int i9 = this.f66208E;
                int i10 = this.f66247u;
                c17929t.f66378c = audioTrack2;
                c17929t.f66379d = i9;
                c17929t.f66380e = i10;
                c17929t.f66381f = new C17928s(audioTrack2);
                c17929t.f66382g = audioTrack2.getSampleRate();
                c17929t.f66383h = i5 < 23 && (i8 == 5 || i8 == 6);
                boolean zM78042a = AbstractC19100t.m78042a(i8);
                c17929t.f66390o = zM78042a;
                c17929t.f66384i = zM78042a ? c17929t.m76916a(i10 / i9) : -9223372036854775807L;
                c17929t.f66392q = 0L;
                c17929t.f66393r = 0L;
                c17929t.f66394s = 0L;
                c17929t.f66389n = false;
                c17929t.f66397v = -9223372036854775807L;
                c17929t.f66398w = -9223372036854775807L;
                c17929t.f66388m = 0L;
                m76885h();
                if (this.f66223T) {
                    m76882e();
                }
            } else {
                try {
                    audioTrack.release();
                } catch (Exception unused) {
                }
                throw new C17924o(state, this.f66241o, this.f66242p, this.f66247u);
            }
        }
        C17929t c17929t2 = this.f66234h;
        long jM76878b = m76878b();
        int playState = c17929t2.f66378c.getPlayState();
        if (c17929t2.f66383h) {
            if (playState == 2) {
                c17929t2.f66389n = false;
                return false;
            }
            if (playState == 1 && c17929t2.m76915a() == 0) {
                return false;
            }
        }
        boolean z = c17929t2.f66389n;
        boolean zM76918b = c17929t2.m76918b(jM76878b);
        c17929t2.f66389n = zM76918b;
        if (z && !zM76918b && playState != 1 && (c17935z = c17929t2.f66376a) != null) {
            int i11 = c17929t2.f66380e;
            long jM76647b = AbstractC17745b.m76647b(c17929t2.f66384i);
            if (c17935z.f66417a.f66236j != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C17902a0 c17902a0 = c17935z.f66417a;
                long j2 = jElapsedRealtime - c17902a0.f66226W;
                C17906c0 c17906c02 = c17902a0.f66236j;
                C17921l c17921l2 = c17906c02.f66265a.f66267S;
                if (c17921l2.f66364b != null) {
                    c17921l2.f66363a.post(new RunnableC17917i(c17921l2, i11, jM76647b, j2));
                }
                c17906c02.f66265a.getClass();
            }
        }
        if (this.f66217N == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.f66238l && this.f66211H == 0) {
                int i12 = this.f66243q;
                if (i12 != 7) {
                    if (i12 == 8) {
                        int iPosition = byteBuffer.position();
                        byte b3 = byteBuffer.get(iPosition);
                        if (b3 != -2) {
                            if (b3 == -1) {
                                i = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                b2 = byteBuffer.get(iPosition + 7);
                            } else if (b3 != 31) {
                                i = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                b = byteBuffer.get(iPosition + 5);
                            } else {
                                i = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                b2 = byteBuffer.get(iPosition + 6);
                            }
                            i2 = b2 & 60;
                            i3 = (((i2 >> 2) | i) + 1) * 32;
                        } else {
                            i = (byteBuffer.get(iPosition + 5) & 1) << 6;
                            b = byteBuffer.get(iPosition + 4);
                        }
                        i2 = b & 252;
                        i3 = (((i2 >> 2) | i) + 1) * 32;
                    } else if (i12 == 5) {
                        i3 = 1536;
                    } else if (i12 == 6) {
                        i3 = (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? AbstractC17901a.f66201a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
                    } else if (i12 == 14) {
                        int iPosition2 = byteBuffer.position();
                        int iLimit = byteBuffer.limit() - 10;
                        int i13 = iPosition2;
                        while (true) {
                            if (i13 > iLimit) {
                                i4 = -1;
                                break;
                            }
                            if ((byteBuffer.getInt(i13 + 4) & (-16777217)) == -1167101192) {
                                i4 = i13 - iPosition2;
                                break;
                            }
                            i13++;
                        }
                        i3 = i4 == -1 ? 0 : (40 << ((byteBuffer.get((byteBuffer.position() + i4) + ((byteBuffer.get((byteBuffer.position() + i4) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                    } else {
                        throw new IllegalStateException("Unexpected audio encoding: " + i12);
                    }
                    this.f66211H = i3;
                    if (i3 == 0) {
                        return true;
                    }
                }
            }
            if (this.f66248v != null) {
                if (!m76875a()) {
                    return false;
                }
                C17744a0 c17744a0 = this.f66248v;
                this.f66248v = null;
                this.f66235i.add(new C17934y(((C17933x) this.f66228b).m76919a(c17744a0), Math.max(0L, j), (m76878b() * C11367C.MICROS_PER_SECOND) / ((long) this.f66241o)));
                ArrayList arrayList2 = new ArrayList();
                if (this.f66239m) {
                    interfaceC17909eArr = this.f66232f;
                } else {
                    interfaceC17909eArr = this.f66231e;
                }
                for (InterfaceC17909e interfaceC17909e3 : interfaceC17909eArr) {
                    if (interfaceC17909e3.mo76889b()) {
                        arrayList2.add(interfaceC17909e3);
                    } else {
                        interfaceC17909e3.flush();
                    }
                }
                int size2 = arrayList2.size();
                this.f66215L = (InterfaceC17909e[]) arrayList2.toArray(new InterfaceC17909e[size2]);
                this.f66216M = new ByteBuffer[size2];
                int i14 = 0;
                while (true) {
                    InterfaceC17909e[] interfaceC17909eArr4 = this.f66215L;
                    if (i14 >= interfaceC17909eArr4.length) {
                        break;
                    }
                    InterfaceC17909e interfaceC17909e4 = interfaceC17909eArr4[i14];
                    interfaceC17909e4.flush();
                    this.f66216M[i14] = interfaceC17909e4.mo76886a();
                    i14++;
                }
            }
            int i15 = this.f66212I;
            if (i15 == 0) {
                this.f66213J = Math.max(0L, j);
                this.f66212I = 1;
            } else {
                long j3 = (((this.f66238l ? this.f66206C / ((long) this.f66205B) : this.f66207D) * C11367C.MICROS_PER_SECOND) / ((long) this.f66240n)) + this.f66213J;
                if (i15 == 1 && Math.abs(j3 - j) > 200000) {
                    Log.e("AudioTrack", "Discontinuity detected [expected " + j3 + ", got " + j + "]");
                    this.f66212I = 2;
                }
                if (this.f66212I == 2) {
                    this.f66213J = (j - j3) + this.f66213J;
                    this.f66212I = 1;
                    C17906c0 c17906c03 = this.f66236j;
                    if (c17906c03 != null) {
                        c17906c03.f66265a.getClass();
                        c17906c03.f66265a.f66279e0 = true;
                    }
                }
            }
            if (this.f66238l) {
                this.f66206C += (long) byteBuffer.remaining();
            } else {
                this.f66207D += (long) this.f66211H;
            }
            this.f66217N = byteBuffer;
        }
        if (this.f66245s) {
            m76874a(j);
        } else {
            m76879b(this.f66217N, j);
        }
        if (!this.f66217N.hasRemaining()) {
            this.f66217N = null;
            return true;
        }
        C17929t c17929t3 = this.f66234h;
        long jM76878b2 = m76878b();
        if (c17929t3.f66398w == -9223372036854775807L || jM76878b2 <= 0 || SystemClock.elapsedRealtime() - c17929t3.f66398w < 200) {
            return false;
        }
        Log.w("AudioTrack", "Resetting stalled audio track");
        m76884g();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m76874a(long j) throws C17925p {
        ByteBuffer byteBuffer;
        int length = this.f66215L.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f66216M[i - 1];
            } else {
                byteBuffer = this.f66217N;
                if (byteBuffer == null) {
                    byteBuffer = InterfaceC17909e.f66280a;
                }
            }
            if (i == length) {
                m76879b(byteBuffer, j);
            } else {
                InterfaceC17909e interfaceC17909e = this.f66215L[i];
                interfaceC17909e.mo76887a(byteBuffer);
                ByteBuffer byteBufferMo76886a = interfaceC17909e.mo76886a();
                this.f66216M[i] = byteBufferMo76886a;
                if (byteBufferMo76886a.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m76875a() throws C17925p {
        boolean z;
        int i;
        InterfaceC17909e[] interfaceC17909eArr;
        if (this.f66221R == -1) {
            this.f66221R = this.f66245s ? 0 : this.f66215L.length;
            z = true;
            i = this.f66221R;
            interfaceC17909eArr = this.f66215L;
            if (i < interfaceC17909eArr.length) {
                InterfaceC17909e interfaceC17909e = interfaceC17909eArr[i];
                if (z) {
                    interfaceC17909e.mo76892e();
                }
                m76874a(-9223372036854775807L);
                if (!interfaceC17909e.mo76894g()) {
                    return false;
                }
                this.f66221R++;
                z = true;
                i = this.f66221R;
                interfaceC17909eArr = this.f66215L;
                if (i < interfaceC17909eArr.length) {
                    ByteBuffer byteBuffer = this.f66218O;
                    if (byteBuffer != null) {
                        m76879b(byteBuffer, -9223372036854775807L);
                        if (this.f66218O != null) {
                            return false;
                        }
                    }
                    this.f66221R = -1;
                    return true;
                }
            }
        } else {
            z = false;
            i = this.f66221R;
            interfaceC17909eArr = this.f66215L;
            if (i < interfaceC17909eArr.length) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17744a0 m76872a(C17744a0 c17744a0) {
        if (m76880c() && !this.f66246t) {
            C17744a0 c17744a02 = C17744a0.f65647e;
            this.f66249w = c17744a02;
            return c17744a02;
        }
        C17744a0 c17744a03 = this.f66248v;
        if (c17744a03 == null) {
            if (!this.f66235i.isEmpty()) {
                c17744a03 = ((C17934y) this.f66235i.getLast()).f66414a;
            } else {
                c17744a03 = this.f66249w;
            }
        }
        if (!c17744a0.equals(c17744a03)) {
            if (m76880c()) {
                this.f66248v = c17744a0;
            } else {
                this.f66249w = ((C17933x) this.f66228b).m76919a(c17744a0);
            }
        }
        return this.f66249w;
    }
}
