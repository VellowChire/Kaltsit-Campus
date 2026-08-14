package com.smartdigimkt.p1328g0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.smartdigimkt.p1315e0.C17744a0;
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
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.InterfaceC19087g;
import java.nio.ByteBuffer;
import java.util.List;
import p007cj.mobile.utils.videocache.sourcestorage.DatabaseSourceInfoStorage;

/* JADX INFO: renamed from: com.smartdigimkt.g0.d0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17908d0 extends AbstractC18155c implements InterfaceC19087g {

    /* JADX INFO: renamed from: R */
    public final Context f66266R;

    /* JADX INFO: renamed from: S */
    public final C17921l f66267S;

    /* JADX INFO: renamed from: T */
    public final InterfaceC17926q f66268T;

    /* JADX INFO: renamed from: U */
    public int f66269U;

    /* JADX INFO: renamed from: V */
    public boolean f66270V;

    /* JADX INFO: renamed from: W */
    public boolean f66271W;

    /* JADX INFO: renamed from: X */
    public MediaFormat f66272X;

    /* JADX INFO: renamed from: Y */
    public int f66273Y;

    /* JADX INFO: renamed from: Z */
    public int f66274Z;

    /* JADX INFO: renamed from: a0 */
    public int f66275a0;

    /* JADX INFO: renamed from: b0 */
    public int f66276b0;

    /* JADX INFO: renamed from: c0 */
    public long f66277c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f66278d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f66279e0;

    public C17908d0(Context context, Handler handler, SurfaceHolderCallbackC17760i0 surfaceHolderCallbackC17760i0, C17905c c17905c, InterfaceC17909e... interfaceC17909eArr) {
        C17902a0 c17902a0 = new C17902a0(c17905c, interfaceC17909eArr);
        super(1);
        this.f66266R = context.getApplicationContext();
        this.f66268T = c17902a0;
        this.f66267S = new C17921l(handler, surfaceHolderCallbackC17760i0);
        c17902a0.f66236j = new C17906c0(this);
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final int mo76896a(C18153a c18153a, C17775s c17775s, C17775s c17775s2) {
        return 0;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final C18153a mo76897a(C18156d c18156d, C17775s c17775s) {
        int iM78002a = AbstractC19088h.m78002a(c17775s.f65788f);
        if (iM78002a != 0 && ((C17902a0) this.f66268T).m76876a(iM78002a)) {
            c18156d.getClass();
            C18153a c18153a = AbstractC18162j.f67542a;
            if (c18153a != null) {
                return c18153a;
            }
        }
        String str = c17775s.f65788f;
        c18156d.getClass();
        return AbstractC18162j.m77257a(str, false);
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: b */
    public final long mo76660b() {
        if (this.f65641c == 2) {
            long jM76871a = ((C17902a0) this.f66268T).m76871a(mo76639d());
            if (jM76871a != Long.MIN_VALUE) {
                if (!this.f66279e0) {
                    jM76871a = Math.max(this.f66277c0, jM76871a);
                }
                this.f66277c0 = jM76871a;
                this.f66279e0 = false;
            }
        }
        return this.f66277c0;
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: c */
    public final InterfaceC19087g mo76638c() {
        return this;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c, com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: d */
    public final boolean mo76639d() {
        if (this.f67516N) {
            C17902a0 c17902a0 = (C17902a0) this.f66268T;
            if (!c17902a0.m76880c() || (c17902a0.f66222S && (!c17902a0.m76880c() || !c17902a0.f66234h.m76918b(c17902a0.m76878b())))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c, com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: e */
    public final boolean mo76640e() {
        C17902a0 c17902a0 = (C17902a0) this.f66268T;
        return (c17902a0.m76880c() && c17902a0.f66234h.m76918b(c17902a0.m76878b())) || super.mo76640e();
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: f */
    public final void mo76641f() {
        try {
            C17902a0 c17902a0 = (C17902a0) this.f66268T;
            c17902a0.m76884g();
            for (InterfaceC17909e interfaceC17909e : c17902a0.f66231e) {
                interfaceC17909e.mo76895h();
            }
            for (InterfaceC17909e interfaceC17909e2 : c17902a0.f66232f) {
                interfaceC17909e2.mo76895h();
            }
            c17902a0.f66224U = 0;
            c17902a0.f66223T = false;
            try {
                this.f67525o = null;
                mo77250n();
                synchronized (this.f67518P) {
                }
                C17921l c17921l = this.f66267S;
                C18002c c18002c = this.f67518P;
                if (c17921l.f66364b != null) {
                    c17921l.f66363a.post(new RunnableC17919j(c17921l, c18002c));
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                this.f67525o = null;
                mo77250n();
                throw th;
            } finally {
                this.f67518P.m77006a();
                C17921l c17921l2 = this.f66267S;
                C18002c c18002c2 = this.f67518P;
                if (c17921l2.f66364b != null) {
                    c17921l2.f66363a.post(new RunnableC17919j(c17921l2, c18002c2));
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: g */
    public final void mo76642g() {
        C18002c c18002c = new C18002c();
        this.f67518P = c18002c;
        C17921l c17921l = this.f66267S;
        if (c17921l.f66364b != null) {
            c17921l.f66363a.post(new RunnableC17911f(c17921l, c18002c));
        }
        int i = this.f65640b.f65677a;
        if (i == 0) {
            C17902a0 c17902a0 = (C17902a0) this.f66268T;
            if (c17902a0.f66225V) {
                c17902a0.f66225V = false;
                c17902a0.f66224U = 0;
                c17902a0.m76884g();
                return;
            }
            return;
        }
        C17902a0 c17902a02 = (C17902a0) this.f66268T;
        c17902a02.getClass();
        if (AbstractC19100t.f70365a < 21) {
            throw new IllegalStateException();
        }
        if (c17902a02.f66225V && c17902a02.f66224U == i) {
            return;
        }
        c17902a02.f66225V = true;
        c17902a02.f66224U = i;
        c17902a02.m76884g();
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: h */
    public final void mo76643h() {
        ((C17902a0) this.f66268T).m76882e();
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: i */
    public final void mo76644i() {
        long jM76871a = ((C17902a0) this.f66268T).m76871a(mo76639d());
        if (jM76871a != Long.MIN_VALUE) {
            if (!this.f66279e0) {
                jM76871a = Math.max(this.f66277c0, jM76871a);
            }
            this.f66277c0 = jM76871a;
            this.f66279e0 = false;
        }
        ((C17902a0) this.f66268T).m76881d();
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: o */
    public final void mo76905o() throws C17755g {
        try {
            ((C17902a0) this.f66268T).m76883f();
        } catch (C17925p e) {
            throw new C17755g(1, e);
        }
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76901a(String str, long j, long j2) {
        C17921l c17921l = this.f66267S;
        if (c17921l.f66364b != null) {
            c17921l.f66363a.post(new RunnableC17913g(c17921l, str, j, j2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo76903b(C18156d c18156d, C17775s c17775s) {
        boolean z;
        int i;
        int i2;
        int iM78002a;
        String str = c17775s.f65788f;
        if (!"audio".equals(AbstractC19088h.m78004b(str))) {
            return 0;
        }
        int i3 = AbstractC19100t.f70365a >= 21 ? 32 : 0;
        boolean z2 = c17775s.f65791i == null;
        if (z2 && (iM78002a = AbstractC19088h.m78002a(str)) != 0 && ((C17902a0) this.f66268T).m76876a(iM78002a)) {
            c18156d.getClass();
            if (AbstractC18162j.f67542a != null) {
                return i3 | 12;
            }
        }
        if ("audio/raw".equals(str)) {
            if (((C17902a0) this.f66268T).m76876a(c17775s.f65803u)) {
                if (((C17902a0) this.f66268T).m76876a(2)) {
                    C18035d c18035d = c17775s.f65791i;
                    if (c18035d != null) {
                        z = false;
                        for (int i4 = 0; i4 < c18035d.f66662d; i4++) {
                            z |= c18035d.f66659a[i4].f66658f;
                        }
                    } else {
                        z = false;
                    }
                    c18156d.getClass();
                    C18153a c18153aM77257a = AbstractC18162j.m77257a(str, z);
                    if (c18153aM77257a == null) {
                        return (!z || AbstractC18162j.m77257a(str, false) == null) ? 1 : 2;
                    }
                    if (z2) {
                        return ((AbstractC19100t.f70365a < 21 || (((i = c17775s.f65802t) == -1 || c18153aM77257a.m77244b(i)) && ((i2 = c17775s.f65801s) == -1 || c18153aM77257a.m77240a(i2)))) ? 4 : 3) | i3 | 8;
                    }
                    return 2;
                }
            }
        }
        return 1;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76898a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C17755g {
        int iM78002a;
        int[] iArr;
        int i;
        MediaFormat mediaFormat2 = this.f66272X;
        if (mediaFormat2 != null) {
            iM78002a = AbstractC19088h.m78002a(mediaFormat2.getString(DatabaseSourceInfoStorage.COLUMN_MIME));
            mediaFormat = this.f66272X;
        } else {
            iM78002a = this.f66273Y;
        }
        int i2 = iM78002a;
        int integer = mediaFormat.getInteger(com.bykv.p828vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT);
        int integer2 = mediaFormat.getInteger(com.bykv.p828vk.component.ttvideo.player.MediaFormat.KEY_SAMPLE_RATE);
        if (this.f66271W && integer == 6 && (i = this.f66274Z) < 6) {
            iArr = new int[i];
            for (int i3 = 0; i3 < this.f66274Z; i3++) {
                iArr[i3] = i3;
            }
        } else {
            iArr = null;
        }
        try {
            ((C17902a0) this.f66268T).m76873a(i2, integer, integer2, iArr, this.f66275a0, this.f66276b0);
        } catch (C17923n e) {
            throw new C17755g(1, e);
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76636a(long j, boolean z) {
        this.f67515M = false;
        this.f67516N = false;
        if (this.f67526p != null) {
            mo77247k();
        }
        ((C17902a0) this.f66268T).m76884g();
        this.f66277c0 = j;
        this.f66278d0 = true;
        this.f66279e0 = true;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: b */
    public final void mo76904b(C17775s c17775s) {
        super.mo76904b(c17775s);
        C17921l c17921l = this.f66267S;
        if (c17921l.f66364b != null) {
            c17921l.f66363a.post(new RunnableC17915h(c17921l, c17775s));
        }
        this.f66273Y = "audio/raw".equals(c17775s.f65788f) ? c17775s.f65803u : 2;
        this.f66274Z = c17775s.f65801s;
        this.f66275a0 = c17775s.f65804v;
        this.f66276b0 = c17775s.f65805w;
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: a */
    public final C17744a0 mo76659a(C17744a0 c17744a0) {
        return ((C17902a0) this.f66268T).m76872a(c17744a0);
    }

    @Override // com.smartdigimkt.p1420v0.InterfaceC19087g
    /* JADX INFO: renamed from: a */
    public final C17744a0 mo76658a() {
        return ((C17902a0) this.f66268T).f66249w;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final void mo76899a(C18003d c18003d) {
        if (!this.f66278d0 || c18003d.m77009b(Integer.MIN_VALUE)) {
            return;
        }
        if (Math.abs(c18003d.f66570d - this.f66277c0) > 500000) {
            this.f66277c0 = c18003d.f66570d;
        }
        this.f66278d0 = false;
    }

    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    public final boolean mo76902a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws C17755g {
        if (this.f66270V && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.f67518P.getClass();
            C17902a0 c17902a0 = (C17902a0) this.f66268T;
            if (c17902a0.f66212I == 1) {
                c17902a0.f66212I = 2;
            }
            return true;
        }
        try {
            if (!((C17902a0) this.f66268T).m76877a(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.f67518P.getClass();
            return true;
        } catch (C17924o | C17925p e) {
            throw new C17755g(1, e);
        }
    }

    @Override // com.smartdigimkt.p1315e0.AbstractC17743a
    /* JADX INFO: renamed from: a */
    public final void mo76634a(int i, Object obj) {
        if (i == 2) {
            InterfaceC17926q interfaceC17926q = this.f66268T;
            float fFloatValue = ((Float) obj).floatValue();
            C17902a0 c17902a0 = (C17902a0) interfaceC17926q;
            if (c17902a0.f66214K != fFloatValue) {
                c17902a0.f66214K = fFloatValue;
                c17902a0.m76885h();
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        C17903b c17903b = (C17903b) obj;
        C17902a0 c17902a02 = (C17902a0) this.f66268T;
        if (c17902a02.f66244r.equals(c17903b)) {
            return;
        }
        c17902a02.f66244r = c17903b;
        if (c17902a02.f66225V) {
            return;
        }
        c17902a02.m76884g();
        c17902a02.f66224U = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    @Override // com.smartdigimkt.p1358l0.AbstractC18155c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo76900a(C18153a c18153a, MediaCodec mediaCodec, C17775s c17775s) {
        boolean z;
        PackageManager packageManager;
        int i = AbstractC19100t.f70365a;
        this.f66269U = (i >= 24 || !"OMX.google.raw.decoder".equals(c18153a.f67495a) || (i == 23 && (packageManager = this.f66266R.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback"))) ? c17775s.f65789g : -1;
        String str = c18153a.f67495a;
        if (i < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(AbstractC19100t.f70367c)) {
            String str2 = AbstractC19100t.f70366b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            }
        } else {
            z = false;
        }
        this.f66271W = z;
        this.f66270V = c18153a.f67501g;
        String str3 = c18153a.f67496b;
        if (str3 == null) {
            str3 = "audio/raw";
        }
        int i2 = this.f66269U;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(DatabaseSourceInfoStorage.COLUMN_MIME, str3);
        mediaFormat.setInteger(com.bykv.p828vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT, c17775s.f65801s);
        mediaFormat.setInteger(com.bykv.p828vk.component.ttvideo.player.MediaFormat.KEY_SAMPLE_RATE, c17775s.f65802t);
        List list = c17775s.f65790h;
        for (int i3 = 0; i3 < list.size(); i3++) {
            mediaFormat.setByteBuffer("csd-" + i3, ByteBuffer.wrap((byte[]) list.get(i3)));
        }
        AbstractC18163k.m77260a(mediaFormat, "max-input-size", i2);
        if (i >= 23) {
            mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        }
        mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
        if (this.f66270V) {
            this.f66272X = mediaFormat;
            mediaFormat.setString(DatabaseSourceInfoStorage.COLUMN_MIME, c17775s.f65788f);
        } else {
            this.f66272X = null;
        }
    }
}
