package com.smartdigimkt.p1426w0;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1574uc.crashsdk.export.LogType;
import com.smartdigimkt.p1315e0.C17755g;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.SurfaceHolderCallbackC17760i0;
import com.smartdigimkt.p1334h0.C18002c;
import com.smartdigimkt.p1334h0.C18003d;
import com.smartdigimkt.p1340i0.C18035d;
import com.smartdigimkt.p1358l0.AbstractC18155c;
import com.smartdigimkt.p1358l0.AbstractC18162j;
import com.smartdigimkt.p1358l0.AbstractC18163k;
import com.smartdigimkt.p1358l0.C18153a;
import com.smartdigimkt.p1358l0.C18156d;
import com.smartdigimkt.p1420v0.AbstractC19088h;
import com.smartdigimkt.p1420v0.AbstractC19098r;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.taobao.android.weex_framework.util.AtomString;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import kotlin.p1590io.encoding.Base64;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.smartdigimkt.w0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C19153g extends AbstractC18155c {

    /* JADX INFO: renamed from: C0 */
    public static final int[] f70518C0 = {1920, 1600, 1440, LogType.UNEXP_ANR, 960, 854, 640, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, 480};

    /* JADX INFO: renamed from: D0 */
    public static boolean f70519D0;

    /* JADX INFO: renamed from: E0 */
    public static boolean f70520E0;

    /* JADX INFO: renamed from: A0 */
    public long f70521A0;

    /* JADX INFO: renamed from: B0 */
    public int f70522B0;

    /* JADX INFO: renamed from: R */
    public final Context f70523R;

    /* JADX INFO: renamed from: S */
    public final C19156j f70524S;

    /* JADX INFO: renamed from: T */
    public final C19165s f70525T;

    /* JADX INFO: renamed from: U */
    public final long f70526U;

    /* JADX INFO: renamed from: V */
    public final int f70527V;

    /* JADX INFO: renamed from: W */
    public final boolean f70528W;

    /* JADX INFO: renamed from: X */
    public final long[] f70529X;

    /* JADX INFO: renamed from: Y */
    public final long[] f70530Y;

    /* JADX INFO: renamed from: Z */
    public C19151e f70531Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f70532a0;

    /* JADX INFO: renamed from: b0 */
    public Surface f70533b0;

    /* JADX INFO: renamed from: c0 */
    public C19150d f70534c0;

    /* JADX INFO: renamed from: d0 */
    public int f70535d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f70536e0;

    /* JADX INFO: renamed from: f0 */
    public long f70537f0;

    /* JADX INFO: renamed from: g0 */
    public long f70538g0;

    /* JADX INFO: renamed from: h0 */
    public long f70539h0;

    /* JADX INFO: renamed from: i0 */
    public int f70540i0;

    /* JADX INFO: renamed from: j0 */
    public int f70541j0;

    /* JADX INFO: renamed from: k0 */
    public int f70542k0;

    /* JADX INFO: renamed from: l0 */
    public long f70543l0;

    /* JADX INFO: renamed from: m0 */
    public int f70544m0;

    /* JADX INFO: renamed from: n0 */
    public float f70545n0;

    /* JADX INFO: renamed from: o0 */
    public int f70546o0;

    /* JADX INFO: renamed from: p0 */
    public int f70547p0;

    /* JADX INFO: renamed from: q0 */
    public int f70548q0;

    /* JADX INFO: renamed from: r0 */
    public float f70549r0;

    /* JADX INFO: renamed from: s0 */
    public int f70550s0;

    /* JADX INFO: renamed from: t0 */
    public int f70551t0;

    /* JADX INFO: renamed from: u0 */
    public int f70552u0;

    /* JADX INFO: renamed from: v0 */
    public float f70553v0;

    /* JADX INFO: renamed from: w0 */
    public boolean f70554w0;

    /* JADX INFO: renamed from: x0 */
    public int f70555x0;

    /* JADX INFO: renamed from: y0 */
    public C19152f f70556y0;

    /* JADX INFO: renamed from: z0 */
    public long f70557z0;

    public C19153g(Context context, long j, Handler handler, SurfaceHolderCallbackC17760i0 surfaceHolderCallbackC17760i0) {
        super(2);
        this.f70526U = j;
        this.f70527V = 50;
        Context applicationContext = context.getApplicationContext();
        this.f70523R = applicationContext;
        this.f70524S = new C19156j(applicationContext);
        this.f70525T = new C19165s(handler, surfaceHolderCallbackC17760i0);
        this.f70528W = AbstractC19100t.f70365a <= 22 && "foster".equals(AbstractC19100t.f70366b) && "NVIDIA".equals(AbstractC19100t.f70367c);
        this.f70529X = new long[10];
        this.f70530Y = new long[10];
        this.f70521A0 = -9223372036854775807L;
        this.f70557z0 = -9223372036854775807L;
        this.f70538g0 = -9223372036854775807L;
        this.f70546o0 = -1;
        this.f70547p0 = -1;
        this.f70549r0 = -1.0f;
        this.f70545n0 = -1.0f;
        this.f70535d0 = 1;
        this.f70550s0 = -1;
        this.f70551t0 = -1;
        this.f70553v0 = -1.0f;
        this.f70552u0 = -1;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76900a(C18153a c18153a, MediaCodec mediaCodec, C17775s c17775s) {
        C19151e c19151e;
        String str;
        Point point;
        int i;
        C17775s[] c17775sArr = this.f65643e;
        int iMax = c17775s.f65793k;
        int iMax2 = c17775s.f65794l;
        int iM78089a = m78089a(c18153a, c17775s);
        if (c17775sArr.length == 1) {
            c19151e = new C19151e(iMax, iMax2, iM78089a);
        } else {
            boolean z = false;
            for (C17775s c17775s2 : c17775sArr) {
                if (m78092a(c18153a.f67498d, c17775s, c17775s2)) {
                    int i2 = c17775s2.f65793k;
                    z |= i2 == -1 || c17775s2.f65794l == -1;
                    iMax = Math.max(iMax, i2);
                    iMax2 = Math.max(iMax2, c17775s2.f65794l);
                    iM78089a = Math.max(iM78089a, m78089a(c18153a, c17775s2));
                }
            }
            if (z) {
                String str2 = "MediaCodecVideoRenderer";
                Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                int i3 = c17775s.f65794l;
                int i4 = c17775s.f65793k;
                boolean z2 = i3 > i4;
                int i5 = z2 ? i3 : i4;
                if (z2) {
                    i3 = i4;
                }
                float f = i3 / i5;
                int[] iArr = f70518C0;
                int i6 = 0;
                while (i6 < 9) {
                    int i7 = iArr[i6];
                    int[] iArr2 = iArr;
                    int i8 = (int) (i7 * f);
                    if (i7 <= i5 || i8 <= i3) {
                        break;
                    }
                    int i9 = i3;
                    float f2 = f;
                    if (AbstractC19100t.f70365a >= 21) {
                        int i10 = z2 ? i8 : i7;
                        if (!z2) {
                            i7 = i8;
                        }
                        point = c18153a.m77239a(i10, i7);
                        str = str2;
                        if (c18153a.m77241a(point.x, point.y, c17775s.f65795m)) {
                            break;
                        }
                        i6++;
                        iArr = iArr2;
                        i3 = i9;
                        f = f2;
                        str2 = str;
                    } else {
                        str = str2;
                        int i11 = ((i7 + 15) / 16) * 16;
                        int i12 = ((i8 + 15) / 16) * 16;
                        if (i11 * i12 <= AbstractC18162j.m77256a()) {
                            int i13 = z2 ? i12 : i11;
                            if (!z2) {
                                i11 = i12;
                            }
                            point = new Point(i13, i11);
                        } else {
                            i6++;
                            iArr = iArr2;
                            i3 = i9;
                            f = f2;
                            str2 = str;
                        }
                    }
                }
                str = str2;
                point = null;
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    iM78089a = Math.max(iM78089a, m78090a(c18153a, c17775s.f65788f, iMax, iMax2));
                    Log.w(str, "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            }
            c19151e = new C19151e(iMax, iMax2, iM78089a);
        }
        this.f70531Z = c19151e;
        boolean z3 = this.f70528W;
        int i14 = this.f70555x0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(DatabaseSourceInfoStorage.COLUMN_MIME, c17775s.f65788f);
        mediaFormat.setInteger("width", c17775s.f65793k);
        mediaFormat.setInteger("height", c17775s.f65794l);
        List list = c17775s.f65790h;
        for (int i15 = 0; i15 < list.size(); i15++) {
            mediaFormat.setByteBuffer("csd-" + i15, ByteBuffer.wrap((byte[]) list.get(i15)));
        }
        float f3 = c17775s.f65795m;
        if (f3 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f3);
        }
        AbstractC18163k.m77260a(mediaFormat, "rotation-degrees", c17775s.f65796n);
        C19148b c19148b = c17775s.f65800r;
        if (c19148b != null) {
            AbstractC18163k.m77260a(mediaFormat, "color-transfer", c19148b.f70502c);
            AbstractC18163k.m77260a(mediaFormat, "color-standard", c19148b.f70500a);
            AbstractC18163k.m77260a(mediaFormat, "color-range", c19148b.f70501b);
            byte[] bArr = c19148b.f70503d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        mediaFormat.setInteger(AtomString.ATOM_EXT_UDL_max_width, c19151e.f70514a);
        mediaFormat.setInteger(AtomString.ATOM_EXT_UDL_max_height, c19151e.f70515b);
        AbstractC18163k.m77260a(mediaFormat, "max-input-size", c19151e.f70516c);
        int i16 = AbstractC19100t.f70365a;
        if (i16 >= 23) {
            i = 0;
            mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        } else {
            i = 0;
        }
        if (z3) {
            mediaFormat.setInteger("auto-frc", i);
        }
        if (i14 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i14);
        }
        if (this.f70533b0 == null) {
            if (!m78093b(c18153a)) {
                throw new IllegalStateException();
            }
            if (this.f70534c0 == null) {
                Context context = this.f70523R;
                boolean z4 = c18153a.f67500f;
                int i17 = C19150d.f70510c;
                if (i16 < 17) {
                    throw new UnsupportedOperationException("Unsupported prior to API level 17");
                }
                if (z4 && !C19150d.m78088a(context)) {
                    throw new IllegalStateException();
                }
                this.f70534c0 = new HandlerThreadC19149c().m78086a(z4 ? C19150d.f70510c : 0);
            }
            this.f70533b0 = this.f70534c0;
        }
        mediaCodec.configure(mediaFormat, this.f70533b0, (MediaCrypto) null, 0);
        if (i16 < 23 || !this.f70554w0) {
            return;
        }
        this.f70556y0 = new C19152f(this, mediaCodec);
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: b */
    public final int mo76903b(C18156d c18156d, C17775s c17775s) {
        boolean z;
        int i;
        int i2;
        String str = c17775s.f65788f;
        if (!"video".equals(AbstractC19088h.m78004b(str))) {
            return 0;
        }
        C18035d c18035d = c17775s.f65791i;
        if (c18035d != null) {
            z = false;
            for (int i3 = 0; i3 < c18035d.f66662d; i3++) {
                z |= c18035d.f66659a[i3].f66658f;
            }
        } else {
            z = false;
        }
        c18156d.getClass();
        C18153a c18153aM77257a = AbstractC18162j.m77257a(str, z);
        if (c18153aM77257a == null) {
            return (!z || AbstractC18162j.m77257a(str, false) == null) ? 1 : 2;
        }
        if (c18035d != null) {
            return 2;
        }
        boolean zM77242a = c18153aM77257a.m77242a(c17775s.f65785c);
        if (zM77242a && (i = c17775s.f65793k) > 0 && (i2 = c17775s.f65794l) > 0) {
            if (AbstractC19100t.f70365a >= 21) {
                zM77242a = c18153aM77257a.m77241a(i, i2, c17775s.f65795m);
            } else {
                boolean z2 = i * i2 <= AbstractC18162j.m77256a();
                if (!z2) {
                    Log.d("MediaCodecVideoRenderer", "FalseCheck [legacyFrameSize, " + c17775s.f65793k + "x" + c17775s.f65794l + "] [" + AbstractC19100t.f70369e + "]");
                }
                zM77242a = z2;
            }
        }
        return (zM77242a ? 4 : 3) | (c18153aM77257a.f67498d ? 16 : 8) | (c18153aM77257a.f67499e ? 32 : 0);
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c, com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: e */
    public final boolean mo76640e() {
        C19150d c19150d;
        if (super.mo76640e() && (this.f70536e0 || (((c19150d = this.f70534c0) != null && this.f70533b0 == c19150d) || this.f67526p == null || this.f70554w0))) {
            this.f70538g0 = -9223372036854775807L;
            return true;
        }
        if (this.f70538g0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f70538g0) {
            return true;
        }
        this.f70538g0 = -9223372036854775807L;
        return false;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: f */
    public final void mo76641f() {
        this.f70546o0 = -1;
        this.f70547p0 = -1;
        this.f70549r0 = -1.0f;
        this.f70545n0 = -1.0f;
        this.f70521A0 = -9223372036854775807L;
        this.f70557z0 = -9223372036854775807L;
        this.f70522B0 = 0;
        this.f70550s0 = -1;
        this.f70551t0 = -1;
        this.f70553v0 = -1.0f;
        this.f70552u0 = -1;
        m78094q();
        C19156j c19156j = this.f70524S;
        if (c19156j.f70565a != null) {
            C19154h c19154h = c19156j.f70567c;
            if (c19154h != null) {
                c19154h.m78097b();
            }
            c19156j.f70566b.f70562b.sendEmptyMessage(2);
        }
        this.f70556y0 = null;
        this.f70554w0 = false;
        try {
            this.f67525o = null;
            mo77250n();
            synchronized (this.f67518P) {
            }
            C19165s c19165s = this.f70525T;
            C18002c c18002c = this.f67518P;
            if (c19165s.f70598b != null) {
                c19165s.f70597a.post(new RunnableC19164r(c19165s, c18002c));
            }
        } catch (Throwable th) {
            this.f67518P.m77006a();
            C19165s c19165s2 = this.f70525T;
            C18002c c18002c2 = this.f67518P;
            if (c19165s2.f70598b != null) {
                c19165s2.f70597a.post(new RunnableC19164r(c19165s2, c18002c2));
            }
            throw th;
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: g */
    public final void mo76642g() {
        C18002c c18002c = new C18002c();
        this.f67518P = c18002c;
        int i = this.f65640b.f65677a;
        this.f70555x0 = i;
        this.f70554w0 = i != 0;
        C19165s c19165s = this.f70525T;
        if (c19165s.f70598b != null) {
            c19165s.f70597a.post(new RunnableC19158l(c19165s, c18002c));
        }
        C19156j c19156j = this.f70524S;
        c19156j.f70573i = false;
        if (c19156j.f70565a != null) {
            c19156j.f70566b.f70562b.sendEmptyMessage(1);
            C19154h c19154h = c19156j.f70567c;
            if (c19154h != null) {
                c19154h.m78096a();
            }
            c19156j.m78098a();
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: h */
    public final void mo76643h() {
        this.f70540i0 = 0;
        this.f70539h0 = SystemClock.elapsedRealtime();
        this.f70543l0 = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: i */
    public final void mo76644i() {
        this.f70538g0 = -9223372036854775807L;
        if (this.f70540i0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.f70539h0;
            C19165s c19165s = this.f70525T;
            int i = this.f70540i0;
            if (c19165s.f70598b != null) {
                c19165s.f70597a.post(new RunnableC19161o(c19165s, i, j));
            }
            this.f70540i0 = 0;
            this.f70539h0 = jElapsedRealtime;
        }
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: k */
    public final void mo77247k() {
        super.mo77247k();
        this.f70542k0 = 0;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: n */
    public final void mo77250n() {
        try {
            super.mo77250n();
            this.f70542k0 = 0;
            C19150d c19150d = this.f70534c0;
            if (c19150d != null) {
                if (this.f70533b0 == c19150d) {
                    this.f70533b0 = null;
                }
                c19150d.release();
                this.f70534c0 = null;
            }
        } catch (Throwable th) {
            this.f70542k0 = 0;
            if (this.f70534c0 != null) {
                Surface surface = this.f70533b0;
                C19150d c19150d2 = this.f70534c0;
                if (surface == c19150d2) {
                    this.f70533b0 = null;
                }
                c19150d2.release();
                this.f70534c0 = null;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m78094q() {
        MediaCodec mediaCodec;
        this.f70536e0 = false;
        if (AbstractC19100t.f70365a < 23 || !this.f70554w0 || (mediaCodec = this.f67526p) == null) {
            return;
        }
        this.f70556y0 = new C19152f(this, mediaCodec);
    }

    /* JADX INFO: renamed from: r */
    public final void m78095r() {
        int i = this.f70546o0;
        if (i == -1 && this.f70547p0 == -1) {
            return;
        }
        if (this.f70550s0 == i && this.f70551t0 == this.f70547p0 && this.f70552u0 == this.f70548q0 && this.f70553v0 == this.f70549r0) {
            return;
        }
        C19165s c19165s = this.f70525T;
        int i2 = this.f70547p0;
        int i3 = this.f70548q0;
        float f = this.f70549r0;
        if (c19165s.f70598b != null) {
            c19165s.f70597a.post(new RunnableC19162p(c19165s, i, i2, i3, f));
        }
        this.f70550s0 = this.f70546o0;
        this.f70551t0 = this.f70547p0;
        this.f70552u0 = this.f70548q0;
        this.f70553v0 = this.f70549r0;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: b */
    public final void mo76904b(C17775s c17775s) {
        super.mo76904b(c17775s);
        C19165s c19165s = this.f70525T;
        if (c19165s.f70598b != null) {
            c19165s.f70597a.post(new RunnableC19160n(c19165s, c17775s));
        }
        this.f70545n0 = c17775s.f65797o;
        this.f70544m0 = c17775s.f65796n;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m78093b(C18153a c18153a) {
        return AbstractC19100t.f70365a >= 23 && !this.f70554w0 && !m78091a(c18153a.f67495a) && (!c18153a.f67500f || C19150d.m78088a(this.f70523R));
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76637a(C17775s[] c17775sArr, long j) {
        if (this.f70521A0 == -9223372036854775807L) {
            this.f70521A0 = j;
            return;
        }
        int i = this.f70522B0;
        if (i == this.f70529X.length) {
            Log.w("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + this.f70529X[this.f70522B0 - 1]);
        } else {
            this.f70522B0 = i + 1;
        }
        long[] jArr = this.f70529X;
        int i2 = this.f70522B0 - 1;
        jArr[i2] = j;
        this.f70530Y[i2] = this.f70557z0;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76634a(int i, Object obj) throws C17755g {
        if (i != 1) {
            if (i == 4) {
                int iIntValue = ((Integer) obj).intValue();
                this.f70535d0 = iIntValue;
                MediaCodec mediaCodec = this.f67526p;
                if (mediaCodec != null) {
                    mediaCodec.setVideoScalingMode(iIntValue);
                    return;
                }
                return;
            }
            return;
        }
        Surface surface = (Surface) obj;
        Surface surface2 = surface;
        if (surface == null) {
            C19150d c19150d = this.f70534c0;
            if (c19150d != null) {
                surface2 = c19150d;
            } else {
                C18153a c18153a = this.f67527q;
                surface2 = surface;
                if (c18153a != null) {
                    surface2 = surface;
                    if (m78093b(c18153a)) {
                        Context context = this.f70523R;
                        boolean z = c18153a.f67500f;
                        int i2 = C19150d.f70510c;
                        if (AbstractC19100t.f70365a >= 17) {
                            if (z && !C19150d.m78088a(context)) {
                                throw new IllegalStateException();
                            }
                            C19150d c19150dM78086a = new HandlerThreadC19149c().m78086a(z ? C19150d.f70510c : 0);
                            this.f70534c0 = c19150dM78086a;
                            surface2 = c19150dM78086a;
                        } else {
                            throw new UnsupportedOperationException("Unsupported prior to API level 17");
                        }
                    }
                }
            }
        }
        if (this.f70533b0 != surface2) {
            this.f70533b0 = surface2;
            int i3 = this.f65641c;
            if (i3 == 1 || i3 == 2) {
                MediaCodec mediaCodec2 = this.f67526p;
                if (AbstractC19100t.f70365a >= 23 && mediaCodec2 != null && surface2 != null && !this.f70532a0) {
                    mediaCodec2.setOutputSurface(surface2);
                } else {
                    mo77250n();
                    m77248l();
                }
            }
            if (surface2 != null && surface2 != this.f70534c0) {
                int i4 = this.f70550s0;
                if (i4 != -1 || this.f70551t0 != -1) {
                    C19165s c19165s = this.f70525T;
                    int i5 = this.f70551t0;
                    int i6 = this.f70552u0;
                    float f = this.f70553v0;
                    if (c19165s.f70598b != null) {
                        c19165s.f70597a.post(new RunnableC19162p(c19165s, i4, i5, i6, f));
                    }
                }
                m78094q();
                if (i3 == 2) {
                    this.f70538g0 = this.f70526U > 0 ? SystemClock.elapsedRealtime() + this.f70526U : -9223372036854775807L;
                    return;
                }
                return;
            }
            this.f70550s0 = -1;
            this.f70551t0 = -1;
            this.f70553v0 = -1.0f;
            this.f70552u0 = -1;
            m78094q();
            return;
        }
        if (surface2 == null || surface2 == this.f70534c0) {
            return;
        }
        int i7 = this.f70550s0;
        if (i7 != -1 || this.f70551t0 != -1) {
            C19165s c19165s2 = this.f70525T;
            int i8 = this.f70551t0;
            int i9 = this.f70552u0;
            float f2 = this.f70553v0;
            if (c19165s2.f70598b != null) {
                c19165s2.f70597a.post(new RunnableC19162p(c19165s2, i7, i8, i9, f2));
            }
        }
        if (this.f70536e0) {
            C19165s c19165s3 = this.f70525T;
            Surface surface3 = this.f70533b0;
            if (c19165s3.f70598b != null) {
                c19165s3.f70597a.post(new RunnableC19163q(c19165s3, surface3));
            }
        }
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final boolean mo77246a(C18153a c18153a) {
        return this.f70533b0 != null || m78093b(c18153a);
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final int mo76896a(C18153a c18153a, C17775s c17775s, C17775s c17775s2) {
        if (m78092a(c18153a.f67498d, c17775s, c17775s2)) {
            int i = c17775s2.f65793k;
            C19151e c19151e = this.f70531Z;
            if (i <= c19151e.f70514a && c17775s2.f65794l <= c19151e.f70515b && m78089a(c18153a, c17775s2) <= this.f70531Z.f70516c) {
                if (c17775s.f65790h.size() == c17775s2.f65790h.size()) {
                    for (int i2 = 0; i2 < c17775s.f65790h.size(); i2++) {
                        if (Arrays.equals((byte[]) c17775s.f65790h.get(i2), (byte[]) c17775s2.f65790h.get(i2))) {
                        }
                    }
                    return 1;
                }
                return 3;
            }
        }
        return 0;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76636a(long j, boolean z) {
        this.f67515M = false;
        this.f67516N = false;
        if (this.f67526p != null) {
            mo77247k();
        }
        m78094q();
        long jElapsedRealtime = -9223372036854775807L;
        this.f70537f0 = -9223372036854775807L;
        this.f70541j0 = 0;
        this.f70557z0 = -9223372036854775807L;
        int i = this.f70522B0;
        if (i != 0) {
            this.f70521A0 = this.f70529X[i - 1];
            this.f70522B0 = 0;
        }
        if (!z) {
            this.f70538g0 = -9223372036854775807L;
            return;
        }
        if (this.f70526U > 0) {
            jElapsedRealtime = this.f70526U + SystemClock.elapsedRealtime();
        }
        this.f70538g0 = jElapsedRealtime;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76901a(String str, long j, long j2) {
        C19165s c19165s = this.f70525T;
        if (c19165s.f70598b != null) {
            c19165s.f70597a.post(new RunnableC19159m(c19165s, str, j, j2));
        }
        this.f70532a0 = m78091a(str);
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76899a(C18003d c18003d) {
        this.f70542k0++;
        this.f70557z0 = Math.max(c18003d.f66570d, this.f70557z0);
        if (AbstractC19100t.f70365a >= 23 || !this.f70554w0 || this.f70536e0) {
            return;
        }
        this.f70536e0 = true;
        C19165s c19165s = this.f70525T;
        Surface surface = this.f70533b0;
        if (c19165s.f70598b != null) {
            c19165s.f70597a.post(new RunnableC19163q(c19165s, surface));
        }
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76898a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            integer = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.f70546o0 = integer;
        if (z) {
            integer2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.f70547p0 = integer2;
        float f = this.f70545n0;
        this.f70549r0 = f;
        if (AbstractC19100t.f70365a >= 21) {
            int i = this.f70544m0;
            if (i == 90 || i == 270) {
                int i2 = this.f70546o0;
                this.f70546o0 = integer2;
                this.f70547p0 = i2;
                this.f70549r0 = 1.0f / f;
            }
        } else {
            this.f70548q0 = this.f70544m0;
        }
        mediaCodec.setVideoScalingMode(this.f70535d0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r8 > 100000) goto L27;
     */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean, int] */
    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo76902a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) {
        long j4;
        long j5;
        int iMo77498a;
        ?? r5;
        long j6;
        if (this.f70537f0 == -9223372036854775807L) {
            this.f70537f0 = j;
        }
        if (z) {
            AbstractC19098r.m78034a("skipVideoBuffer");
            mediaCodec.releaseOutputBuffer(i, false);
            AbstractC19098r.m78033a();
            this.f67518P.getClass();
            return true;
        }
        long j7 = j3 - j;
        if (this.f70533b0 == this.f70534c0) {
            if (j7 >= -30000) {
                return false;
            }
            AbstractC19098r.m78034a("skipVideoBuffer");
            mediaCodec.releaseOutputBuffer(i, false);
            AbstractC19098r.m78033a();
            this.f67518P.getClass();
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        boolean z2 = this.f65641c == 2;
        if (this.f70536e0) {
            if (z2) {
                long j8 = jElapsedRealtime - this.f70543l0;
                if (j7 < -30000) {
                }
            }
            if (!z2 || j == this.f70537f0) {
                return false;
            }
            long jNanoTime = System.nanoTime();
            long j9 = ((j7 - (jElapsedRealtime - j2)) * 1000) + jNanoTime;
            C19156j c19156j = this.f70524S;
            long j10 = j3 * 1000;
            if (c19156j.f70573i) {
                if (j3 != c19156j.f70570f) {
                    c19156j.f70576l++;
                    c19156j.f70571g = c19156j.f70572h;
                }
                long j11 = c19156j.f70576l;
                if (j11 >= 6) {
                    long j12 = c19156j.f70575k;
                    long j13 = c19156j.f70571g + ((j10 - j12) / j11);
                    j9 = j9;
                    if (Math.abs((j9 - c19156j.f70574j) - (j13 - j12)) > 20000000) {
                        c19156j.f70573i = false;
                    } else {
                        j4 = (c19156j.f70574j + j13) - c19156j.f70575k;
                        j5 = j13;
                    }
                } else {
                    j9 = j9;
                    if (Math.abs((j9 - c19156j.f70574j) - (j10 - c19156j.f70575k)) > 20000000) {
                        c19156j.f70573i = false;
                    }
                }
                j4 = j9;
                j5 = j10;
            } else {
                j4 = j9;
                j5 = j10;
            }
            if (!c19156j.f70573i) {
                c19156j.f70575k = j10;
                c19156j.f70574j = j9;
                c19156j.f70576l = 0L;
                c19156j.f70573i = true;
            }
            c19156j.f70570f = j3;
            c19156j.f70572h = j5;
            ChoreographerFrameCallbackC19155i choreographerFrameCallbackC19155i = c19156j.f70566b;
            if (choreographerFrameCallbackC19155i != null && c19156j.f70568d != -9223372036854775807L) {
                long j14 = choreographerFrameCallbackC19155i.f70561a;
                if (j14 != -9223372036854775807L) {
                    long j15 = c19156j.f70568d;
                    long j16 = (((j4 - j14) / j15) * j15) + j14;
                    if (j4 <= j16) {
                        j6 = j16 - j15;
                    } else {
                        j6 = j16;
                        j16 = j15 + j16;
                    }
                    if (j16 - j4 >= j4 - j6) {
                        j16 = j6;
                    }
                    j4 = j16 - c19156j.f70569e;
                }
            }
            long j17 = (j4 - jNanoTime) / 1000;
            if (j17 < -500000 && (iMo77498a = this.f65642d.mo77498a(j - this.f65644f)) != 0) {
                this.f67518P.getClass();
                int i3 = this.f70542k0 + iMo77498a;
                C18002c c18002c = this.f67518P;
                c18002c.getClass();
                this.f70540i0 += i3;
                int i4 = this.f70541j0 + i3;
                this.f70541j0 = i4;
                c18002c.f66566a = Math.max(i4, c18002c.f66566a);
                int i5 = this.f70540i0;
                if (i5 < this.f70527V || i5 <= 0) {
                    r5 = 0;
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j18 = jElapsedRealtime2 - this.f70539h0;
                    C19165s c19165s = this.f70525T;
                    int i6 = this.f70540i0;
                    if (c19165s.f70598b != null) {
                        c19165s.f70597a.post(new RunnableC19161o(c19165s, i6, j18));
                    }
                    r5 = 0;
                    this.f70540i0 = 0;
                    this.f70539h0 = jElapsedRealtime2;
                }
                super.mo77247k();
                this.f70542k0 = r5;
                return r5;
            }
            if (j17 < -30000) {
                AbstractC19098r.m78034a("dropVideoBuffer");
                mediaCodec.releaseOutputBuffer(i, false);
                AbstractC19098r.m78033a();
                C18002c c18002c2 = this.f67518P;
                c18002c2.getClass();
                this.f70540i0++;
                int i7 = this.f70541j0 + 1;
                this.f70541j0 = i7;
                c18002c2.f66566a = Math.max(i7, c18002c2.f66566a);
                int i8 = this.f70540i0;
                if (i8 < this.f70527V || i8 <= 0) {
                    return true;
                }
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                long j19 = jElapsedRealtime3 - this.f70539h0;
                C19165s c19165s2 = this.f70525T;
                int i9 = this.f70540i0;
                if (c19165s2.f70598b != null) {
                    c19165s2.f70597a.post(new RunnableC19161o(c19165s2, i9, j19));
                }
                this.f70540i0 = 0;
                this.f70539h0 = jElapsedRealtime3;
                return true;
            }
            if (AbstractC19100t.f70365a >= 21) {
                if (j17 < 50000) {
                    m78095r();
                    AbstractC19098r.m78034a("releaseOutputBuffer");
                    mediaCodec.releaseOutputBuffer(i, j4);
                    AbstractC19098r.m78033a();
                    this.f70543l0 = SystemClock.elapsedRealtime() * 1000;
                    this.f67518P.getClass();
                    this.f70541j0 = 0;
                    if (this.f70536e0) {
                        return true;
                    }
                    this.f70536e0 = true;
                    C19165s c19165s3 = this.f70525T;
                    Surface surface = this.f70533b0;
                    if (c19165s3.f70598b == null) {
                        return true;
                    }
                    c19165s3.f70597a.post(new RunnableC19163q(c19165s3, surface));
                    return true;
                }
            } else if (j17 < 30000) {
                if (j17 > 11000) {
                    try {
                        Thread.sleep((j17 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                m78095r();
                AbstractC19098r.m78034a("releaseOutputBuffer");
                mediaCodec.releaseOutputBuffer(i, true);
                AbstractC19098r.m78033a();
                this.f70543l0 = SystemClock.elapsedRealtime() * 1000;
                this.f67518P.getClass();
                this.f70541j0 = 0;
                if (this.f70536e0) {
                    return true;
                }
                this.f70536e0 = true;
                C19165s c19165s4 = this.f70525T;
                Surface surface2 = this.f70533b0;
                if (c19165s4.f70598b != null) {
                    c19165s4.f70597a.post(new RunnableC19163q(c19165s4, surface2));
                }
                return true;
            }
            return false;
        }
        if (AbstractC19100t.f70365a >= 21) {
            long jNanoTime2 = System.nanoTime();
            m78095r();
            AbstractC19098r.m78034a("releaseOutputBuffer");
            mediaCodec.releaseOutputBuffer(i, jNanoTime2);
            AbstractC19098r.m78033a();
            this.f70543l0 = SystemClock.elapsedRealtime() * 1000;
            this.f67518P.getClass();
            this.f70541j0 = 0;
            if (!this.f70536e0) {
                this.f70536e0 = true;
                C19165s c19165s5 = this.f70525T;
                Surface surface3 = this.f70533b0;
                if (c19165s5.f70598b != null) {
                    c19165s5.f70597a.post(new RunnableC19163q(c19165s5, surface3));
                }
            }
        } else {
            m78095r();
            AbstractC19098r.m78034a("releaseOutputBuffer");
            mediaCodec.releaseOutputBuffer(i, true);
            AbstractC19098r.m78033a();
            this.f70543l0 = SystemClock.elapsedRealtime() * 1000;
            this.f67518P.getClass();
            this.f70541j0 = 0;
            if (this.f70536e0) {
                return true;
            }
            this.f70536e0 = true;
            C19165s c19165s6 = this.f70525T;
            Surface surface4 = this.f70533b0;
            if (c19165s6.f70598b != null) {
                c19165s6.f70597a.post(new RunnableC19163q(c19165s6, surface4));
            }
        }
        return true;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo77245a(long j) {
        this.f70542k0--;
        while (true) {
            int i = this.f70522B0;
            if (i == 0 || j < this.f70530Y[0]) {
                return;
            }
            long[] jArr = this.f70529X;
            this.f70521A0 = jArr[0];
            int i2 = i - 1;
            this.f70522B0 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.f70530Y;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f70522B0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m78089a(C18153a c18153a, C17775s c17775s) {
        if (c17775s.f65789g != -1) {
            int size = c17775s.f65790h.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                length += ((byte[]) c17775s.f65790h.get(i)).length;
            }
            return c17775s.f65789g + length;
        }
        return m78090a(c18153a, c17775s.f65788f, c17775s.f65793k, c17775s.f65794l);
    }

    /* JADX INFO: renamed from: a */
    public static int m78090a(C18153a c18153a, String str, int i, int i2) {
        int i3;
        int i4;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.getClass();
        i3 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                i4 = i2 * i;
                i3 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                i4 = i2 * i;
                break;
            case "video/avc":
                String str2 = AbstractC19100t.f70368d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(AbstractC19100t.f70367c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !c18153a.f67500f)))) {
                    i4 = ((i2 + 15) / 16) * ((i + 15) / 16) * 256;
                    i3 = 2;
                    break;
                }
                break;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78092a(boolean z, C17775s c17775s, C17775s c17775s2) {
        return c17775s.f65788f.equals(c17775s2.f65788f) && c17775s.f65796n == c17775s2.f65796n && (z || (c17775s.f65793k == c17775s2.f65793k && c17775s.f65794l == c17775s2.f65794l)) && AbstractC19100t.m78043a(c17775s.f65800r, c17775s2.f65800r);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x05e2 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:9:0x0014, B:11:0x0018, B:12:0x0020, B:371:0x05b2, B:374:0x05b8, B:390:0x05e4, B:389:0x05e2, B:379:0x05c9, B:382:0x05d3, B:373:0x05b6, B:14:0x0025, B:19:0x0034, B:22:0x0040, B:25:0x004c, B:28:0x0058, B:31:0x0064, B:34:0x0070, B:37:0x007c, B:40:0x0089, B:43:0x0095, B:46:0x00a1, B:49:0x00ae, B:52:0x00ba, B:55:0x00c4, B:58:0x00d0, B:61:0x00dc, B:64:0x00e8, B:67:0x00f5, B:70:0x0101, B:73:0x010c, B:76:0x0119, B:79:0x0125, B:82:0x0131, B:85:0x013d, B:88:0x0149, B:91:0x0155, B:94:0x0161, B:97:0x016d, B:100:0x0179, B:103:0x0185, B:106:0x0191, B:109:0x019d, B:112:0x01a9, B:115:0x01b6, B:118:0x01c2, B:121:0x01cd, B:124:0x01d9, B:127:0x01e5, B:130:0x01f1, B:133:0x01fd, B:136:0x0209, B:139:0x0215, B:142:0x0221, B:145:0x022d, B:148:0x0239, B:151:0x0245, B:154:0x0251, B:157:0x025d, B:160:0x0269, B:163:0x0275, B:166:0x0280, B:169:0x028c, B:172:0x0298, B:175:0x02a5, B:178:0x02b2, B:181:0x02be, B:184:0x02ca, B:187:0x02d6, B:190:0x02e2, B:193:0x02ed, B:196:0x02f8, B:199:0x0303, B:202:0x030f, B:205:0x031b, B:208:0x0327, B:211:0x0333, B:214:0x033f, B:217:0x034b, B:220:0x0357, B:223:0x0363, B:226:0x036f, B:229:0x037b, B:232:0x0387, B:235:0x0394, B:238:0x03a0, B:241:0x03ac, B:244:0x03b8, B:247:0x03c4, B:250:0x03d1, B:253:0x03dd, B:256:0x03e9, B:259:0x03f5, B:262:0x0402, B:265:0x040e, B:268:0x041a, B:271:0x0426, B:274:0x0432, B:277:0x043f, B:280:0x044c, B:283:0x0458, B:286:0x0463, B:289:0x0470, B:292:0x047d, B:295:0x0489, B:298:0x0496, B:301:0x04a1, B:304:0x04ae, B:307:0x04ba, B:310:0x04c6, B:313:0x04d2, B:316:0x04de, B:319:0x04eb, B:322:0x04f8, B:325:0x0505, B:328:0x0512, B:331:0x051e, B:334:0x052a, B:337:0x0536, B:340:0x0542, B:343:0x054e, B:346:0x0559, B:349:0x0564, B:352:0x056f, B:355:0x057a, B:358:0x0585, B:361:0x0590, B:364:0x059b, B:367:0x05a6, B:391:0x05e6), top: B:397:0x0014 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m78091a(String str) {
        byte b = 0;
        byte b2 = 27;
        if (AbstractC19100t.f70365a >= 27 || str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C19153g.class) {
            try {
                if (!f70519D0) {
                    String str2 = AbstractC19100t.f70366b;
                    switch (str2.hashCode()) {
                        case -2144781245:
                            b2 = !str2.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 39;
                            break;
                        case -2144781185:
                            if (str2.equals("GIONEE_SWW1627")) {
                                b2 = 40;
                                break;
                            }
                            break;
                        case -2144781160:
                            if (str2.equals("GIONEE_SWW1631")) {
                                b2 = 41;
                                break;
                            }
                            break;
                        case -2097309513:
                            if (str2.equals("K50a40")) {
                                b2 = 57;
                                break;
                            }
                            break;
                        case -2022874474:
                            if (str2.equals("CP8676_I02")) {
                                b2 = 16;
                                break;
                            }
                            break;
                        case -1978993182:
                            if (str2.equals("NX541J")) {
                                b2 = 69;
                                break;
                            }
                            break;
                        case -1978990237:
                            if (str2.equals("NX573J")) {
                                b2 = 70;
                                break;
                            }
                            break;
                        case -1936688988:
                            if (str2.equals("PGN528")) {
                                b2 = 80;
                                break;
                            }
                            break;
                        case -1936688066:
                            if (str2.equals("PGN610")) {
                                b2 = 81;
                                break;
                            }
                            break;
                        case -1936688065:
                            if (str2.equals("PGN611")) {
                                b2 = 82;
                                break;
                            }
                            break;
                        case -1931988508:
                            if (str2.equals("AquaPowerM")) {
                                b2 = 10;
                                break;
                            }
                            break;
                        case -1696512866:
                            if (str2.equals("XT1663")) {
                                b2 = 115;
                                break;
                            }
                            break;
                        case -1680025915:
                            if (str2.equals("ComioS1")) {
                                b2 = 15;
                                break;
                            }
                            break;
                        case -1615810839:
                            if (str2.equals("Phantom6")) {
                                b2 = 83;
                                break;
                            }
                            break;
                        case -1554255044:
                            if (str2.equals("vernee_M5")) {
                                b2 = 108;
                                break;
                            }
                            break;
                        case -1481772737:
                            if (str2.equals("panell_dl")) {
                                b2 = 76;
                                break;
                            }
                            break;
                        case -1481772730:
                            if (str2.equals("panell_ds")) {
                                b2 = 77;
                                break;
                            }
                            break;
                        case -1481772729:
                            if (str2.equals("panell_dt")) {
                                b2 = 78;
                                break;
                            }
                            break;
                        case -1320080169:
                            if (str2.equals("GiONEE_GBL7319")) {
                                b2 = 37;
                                break;
                            }
                            break;
                        case -1217592143:
                            if (str2.equals("BRAVIA_ATV2")) {
                                b2 = 13;
                                break;
                            }
                            break;
                        case -1180384755:
                            if (str2.equals("iris60")) {
                                b2 = 53;
                                break;
                            }
                            break;
                        case -1139198265:
                            if (str2.equals("Slate_Pro")) {
                                b2 = 96;
                                break;
                            }
                            break;
                        case -1052835013:
                            if (str2.equals("namath")) {
                                b2 = 67;
                                break;
                            }
                            break;
                        case -993250464:
                            if (str2.equals("A10-70F")) {
                                b2 = 3;
                                break;
                            }
                            break;
                        case -965403638:
                            if (str2.equals("s905x018")) {
                                b2 = 98;
                                break;
                            }
                            break;
                        case -958336948:
                            if (str2.equals("ELUGA_Ray_X")) {
                                b2 = 26;
                                break;
                            }
                            break;
                        case -879245230:
                            if (str2.equals("tcl_eu")) {
                                b2 = 104;
                                break;
                            }
                            break;
                        case -842500323:
                            if (str2.equals("nicklaus_f")) {
                                b2 = 68;
                                break;
                            }
                            break;
                        case -821392978:
                            if (str2.equals("A7000-a")) {
                                b2 = 6;
                                break;
                            }
                            break;
                        case -797483286:
                            if (str2.equals("SVP-DTV15")) {
                                b2 = 97;
                                break;
                            }
                            break;
                        case -794946968:
                            if (str2.equals("watson")) {
                                b2 = 109;
                                break;
                            }
                            break;
                        case -788334647:
                            if (str2.equals("whyred")) {
                                b2 = 110;
                                break;
                            }
                            break;
                        case -782144577:
                            if (str2.equals("OnePlus5T")) {
                                b2 = 71;
                                break;
                            }
                            break;
                        case -575125681:
                            if (str2.equals("GiONEE_CBL7513")) {
                                b2 = 36;
                                break;
                            }
                            break;
                        case -521118391:
                            if (str2.equals("GIONEE_GBL7360")) {
                                b2 = 38;
                                break;
                            }
                            break;
                        case -430914369:
                            if (str2.equals("Pixi4-7_3G")) {
                                b2 = 84;
                                break;
                            }
                            break;
                        case -290434366:
                            if (str2.equals("taido_row")) {
                                b2 = 99;
                                break;
                            }
                            break;
                        case -282781963:
                            if (str2.equals("BLACK-1X")) {
                                b2 = 12;
                                break;
                            }
                            break;
                        case -277133239:
                            if (str2.equals("Z12_PRO")) {
                                b2 = 116;
                                break;
                            }
                            break;
                        case -173639913:
                            if (str2.equals("ELUGA_A3_Pro")) {
                                b2 = 23;
                                break;
                            }
                            break;
                        case -56598463:
                            if (str2.equals("woods_fn")) {
                                b2 = 112;
                                break;
                            }
                            break;
                        case 2126:
                            if (str2.equals("C1")) {
                                b2 = 14;
                                break;
                            }
                            break;
                        case 2564:
                            if (str2.equals("Q5")) {
                                b2 = 92;
                                break;
                            }
                            break;
                        case 2715:
                            if (str2.equals("V1")) {
                                b2 = 105;
                                break;
                            }
                            break;
                        case 2719:
                            if (str2.equals("V5")) {
                                b2 = 107;
                                break;
                            }
                            break;
                        case 3483:
                            if (str2.equals("mh")) {
                                b2 = InterfaceC5106c.f17081b;
                                break;
                            }
                            break;
                        case 73405:
                            if (str2.equals("JGZ")) {
                                b2 = 56;
                                break;
                            }
                            break;
                        case 75739:
                            if (str2.equals("M5c")) {
                                b2 = 60;
                                break;
                            }
                            break;
                        case 76779:
                            if (str2.equals("MX6")) {
                                b2 = 66;
                                break;
                            }
                            break;
                        case 78669:
                            if (str2.equals("P85")) {
                                b2 = 74;
                                break;
                            }
                            break;
                        case 79305:
                            if (str2.equals("PLE")) {
                                b2 = 86;
                                break;
                            }
                            break;
                        case 80618:
                            if (str2.equals("QX1")) {
                                b2 = 94;
                                break;
                            }
                            break;
                        case 88274:
                            if (str2.equals("Z80")) {
                                b2 = 117;
                                break;
                            }
                            break;
                        case 98846:
                            if (str2.equals("cv1")) {
                                b2 = 19;
                                break;
                            }
                            break;
                        case 98848:
                            if (str2.equals("cv3")) {
                                b2 = 20;
                                break;
                            }
                            break;
                        case 99329:
                            if (str2.equals("deb")) {
                                b2 = 21;
                                break;
                            }
                            break;
                        case 101481:
                            if (str2.equals("flo")) {
                                b2 = 35;
                                break;
                            }
                            break;
                        case 1513190:
                            if (str2.equals("1601")) {
                                b2 = 0;
                                break;
                            }
                            break;
                        case 1514184:
                            if (str2.equals("1713")) {
                                b2 = 1;
                                break;
                            }
                            break;
                        case 1514185:
                            if (str2.equals("1714")) {
                                b2 = 2;
                                break;
                            }
                            break;
                        case 2436959:
                            if (str2.equals("P681")) {
                                b2 = 73;
                                break;
                            }
                            break;
                        case 2463773:
                            if (str2.equals("Q350")) {
                                b2 = 88;
                                break;
                            }
                            break;
                        case 2464648:
                            if (str2.equals("Q427")) {
                                b2 = 90;
                                break;
                            }
                            break;
                        case 2689555:
                            if (str2.equals("XE2X")) {
                                b2 = 114;
                                break;
                            }
                            break;
                        case 3351335:
                            if (str2.equals("mido")) {
                                b2 = 65;
                                break;
                            }
                            break;
                        case 3386211:
                            if (str2.equals("p212")) {
                                b2 = 72;
                                break;
                            }
                            break;
                        case 41325051:
                            if (str2.equals("MEIZU_M5")) {
                                b2 = InterfaceC5106c.f17082c;
                                break;
                            }
                            break;
                        case 55178625:
                            if (str2.equals("Aura_Note_2")) {
                                b2 = 11;
                                break;
                            }
                            break;
                        case 61542055:
                            if (str2.equals("A1601")) {
                                b2 = 4;
                                break;
                            }
                            break;
                        case 65355429:
                            if (str2.equals("E5643")) {
                                b2 = 22;
                                break;
                            }
                            break;
                        case 66214468:
                            if (str2.equals("F3111")) {
                                b2 = 28;
                                break;
                            }
                            break;
                        case 66214470:
                            if (str2.equals("F3113")) {
                                b2 = 29;
                                break;
                            }
                            break;
                        case 66214473:
                            if (str2.equals("F3116")) {
                                b2 = 30;
                                break;
                            }
                            break;
                        case 66215429:
                            if (str2.equals("F3211")) {
                                b2 = 31;
                                break;
                            }
                            break;
                        case 66215431:
                            if (str2.equals("F3213")) {
                                b2 = 32;
                                break;
                            }
                            break;
                        case 66215433:
                            if (str2.equals("F3215")) {
                                b2 = 33;
                                break;
                            }
                            break;
                        case 66216390:
                            if (str2.equals("F3311")) {
                                b2 = 34;
                                break;
                            }
                            break;
                        case 76402249:
                            if (str2.equals("PRO7S")) {
                                b2 = 87;
                                break;
                            }
                            break;
                        case 76404105:
                            if (str2.equals("Q4260")) {
                                b2 = 89;
                                break;
                            }
                            break;
                        case 76404911:
                            if (str2.equals("Q4310")) {
                                b2 = 91;
                                break;
                            }
                            break;
                        case 80963634:
                            if (str2.equals("V23GB")) {
                                b2 = 106;
                                break;
                            }
                            break;
                        case 82882791:
                            if (str2.equals("X3_HK")) {
                                b2 = 113;
                                break;
                            }
                            break;
                        case 102844228:
                            if (str2.equals("le_x6")) {
                                b2 = 58;
                                break;
                            }
                            break;
                        case 165221241:
                            if (str2.equals("A2016a40")) {
                                b2 = 5;
                                break;
                            }
                            break;
                        case 182191441:
                            if (str2.equals("CPY83_I00")) {
                                b2 = 18;
                                break;
                            }
                            break;
                        case 245388979:
                            if (str2.equals("marino_f")) {
                                b2 = 62;
                                break;
                            }
                            break;
                        case 287431619:
                            if (str2.equals("griffin")) {
                                b2 = 45;
                                break;
                            }
                            break;
                        case 307593612:
                            if (str2.equals("A7010a48")) {
                                b2 = 8;
                                break;
                            }
                            break;
                        case 308517133:
                            if (str2.equals("A7020a48")) {
                                b2 = 9;
                                break;
                            }
                            break;
                        case 316215098:
                            if (str2.equals("TB3-730F")) {
                                b2 = 100;
                                break;
                            }
                            break;
                        case 316215116:
                            if (str2.equals("TB3-730X")) {
                                b2 = 101;
                                break;
                            }
                            break;
                        case 316246811:
                            if (str2.equals("TB3-850F")) {
                                b2 = 102;
                                break;
                            }
                            break;
                        case 316246818:
                            if (str2.equals("TB3-850M")) {
                                b2 = 103;
                                break;
                            }
                            break;
                        case 407160593:
                            if (str2.equals("Pixi5-10_4G")) {
                                b2 = 85;
                                break;
                            }
                            break;
                        case 507412548:
                            if (str2.equals("QM16XE_U")) {
                                b2 = 93;
                                break;
                            }
                            break;
                        case 793982701:
                            if (str2.equals("GIONEE_WBL5708")) {
                                b2 = 42;
                                break;
                            }
                            break;
                        case 794038622:
                            if (str2.equals("GIONEE_WBL7365")) {
                                b2 = 43;
                                break;
                            }
                            break;
                        case 794040393:
                            if (str2.equals("GIONEE_WBL7519")) {
                                b2 = 44;
                                break;
                            }
                            break;
                        case 835649806:
                            if (str2.equals("manning")) {
                                b2 = Base64.padSymbol;
                                break;
                            }
                            break;
                        case 917340916:
                            if (str2.equals("A7000plus")) {
                                b2 = 7;
                                break;
                            }
                            break;
                        case 958008161:
                            if (str2.equals("j2xlteins")) {
                                b2 = 55;
                                break;
                            }
                            break;
                        case 1060579533:
                            if (str2.equals("panell_d")) {
                                b2 = 75;
                                break;
                            }
                            break;
                        case 1150207623:
                            if (str2.equals("LS-5017")) {
                                b2 = 59;
                                break;
                            }
                            break;
                        case 1176899427:
                            if (str2.equals("itel_S41")) {
                                b2 = 54;
                                break;
                            }
                            break;
                        case 1280332038:
                            if (str2.equals("hwALE-H")) {
                                b2 = 47;
                                break;
                            }
                            break;
                        case 1306947716:
                            if (str2.equals("EverStar_S")) {
                                break;
                            }
                            break;
                        case 1349174697:
                            if (str2.equals("htc_e56ml_dtul")) {
                                b2 = 46;
                                break;
                            }
                            break;
                        case 1522194893:
                            if (str2.equals("woods_f")) {
                                b2 = 111;
                                break;
                            }
                            break;
                        case 1691543273:
                            if (str2.equals("CPH1609")) {
                                b2 = 17;
                                break;
                            }
                            break;
                        case 1709443163:
                            if (str2.equals("iball8735_9806")) {
                                b2 = DXNanoExpressionOPCode.MAX_COUNT;
                                break;
                            }
                            break;
                        case 1865889110:
                            if (str2.equals("santoni")) {
                                b2 = 95;
                                break;
                            }
                            break;
                        case 1906253259:
                            if (str2.equals("PB2-670M")) {
                                b2 = 79;
                                break;
                            }
                            break;
                        case 1977196784:
                            if (str2.equals("Infinix-X572")) {
                                b2 = 52;
                                break;
                            }
                            break;
                        case 2029784656:
                            if (str2.equals("HWBLN-H")) {
                                b2 = 48;
                                break;
                            }
                            break;
                        case 2030379515:
                            if (str2.equals("HWCAM-H")) {
                                b2 = DXNanoExpressionOPCode.OP_LOAD;
                                break;
                            }
                            break;
                        case 2047190025:
                            if (str2.equals("ELUGA_Note")) {
                                b2 = 24;
                                break;
                            }
                            break;
                        case 2047252157:
                            if (str2.equals("ELUGA_Prim")) {
                                b2 = 25;
                                break;
                            }
                            break;
                        case 2048319463:
                            if (str2.equals("HWVNS-H")) {
                                b2 = DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    switch (b2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                        case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                        case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                            f70520E0 = true;
                            break;
                    }
                    String str3 = AbstractC19100t.f70368d;
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 2006354) {
                        b = (iHashCode == 2006367 && str3.equals("AFTN")) ? (byte) 1 : (byte) -1;
                        if (b != 0 || b == 1) {
                            f70520E0 = true;
                        }
                        f70519D0 = true;
                    } else {
                        if (str3.equals("AFTA")) {
                        }
                        if (b != 0) {
                            f70520E0 = true;
                            f70519D0 = true;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f70520E0;
    }
}
