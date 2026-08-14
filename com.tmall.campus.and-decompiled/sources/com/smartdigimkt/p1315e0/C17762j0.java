package com.smartdigimkt.p1315e0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import com.smartdigimkt.p1322f0.C17844b;
import com.smartdigimkt.p1322f0.C17845c;
import com.smartdigimkt.p1328g0.C17905c;
import com.smartdigimkt.p1328g0.C17908d0;
import com.smartdigimkt.p1328g0.InterfaceC17909e;
import com.smartdigimkt.p1364m0.C18206h;
import com.smartdigimkt.p1395r0.C18552j;
import com.smartdigimkt.p1395r0.C18568w;
import com.smartdigimkt.p1395r0.C18569x;
import com.smartdigimkt.p1408t0.C18941g;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1426w0.C19153g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.smartdigimkt.e0.j0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17762j0 implements InterfaceC17757h {

    /* JADX INFO: renamed from: a */
    public final AbstractC17743a[] f65695a;

    /* JADX INFO: renamed from: b */
    public final C17763k f65696b;

    /* JADX INFO: renamed from: c */
    public final Handler f65697c;

    /* JADX INFO: renamed from: d */
    public final SurfaceHolderCallbackC17760i0 f65698d;

    /* JADX INFO: renamed from: e */
    public final CopyOnWriteArraySet f65699e;

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArraySet f65700f;

    /* JADX INFO: renamed from: g */
    public final CopyOnWriteArraySet f65701g;

    /* JADX INFO: renamed from: h */
    public final CopyOnWriteArraySet f65702h;

    /* JADX INFO: renamed from: i */
    public final C17845c f65703i;

    /* JADX INFO: renamed from: j */
    public Surface f65704j;

    /* JADX INFO: renamed from: k */
    public boolean f65705k;

    /* JADX INFO: renamed from: l */
    public TextureView f65706l;

    /* JADX INFO: renamed from: m */
    public C18552j f65707m;

    public C17762j0(C17753f c17753f, C18941g c18941g, C17747c c17747c) {
        SurfaceHolderCallbackC17760i0 surfaceHolderCallbackC17760i0 = new SurfaceHolderCallbackC17760i0(this);
        this.f65698d = surfaceHolderCallbackC17760i0;
        this.f65699e = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f65700f = copyOnWriteArraySet;
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        this.f65701g = copyOnWriteArraySet2;
        CopyOnWriteArraySet copyOnWriteArraySet3 = new CopyOnWriteArraySet();
        this.f65702h = copyOnWriteArraySet3;
        Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.f65697c = handler;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C19153g(c17753f.f65675a, 5000L, handler, surfaceHolderCallbackC17760i0));
        Context context = c17753f.f65675a;
        InterfaceC17909e[] interfaceC17909eArr = new InterfaceC17909e[0];
        C17905c c17905c = C17905c.f66262c;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        arrayList.add(new C17908d0(context, handler, surfaceHolderCallbackC17760i0, (intentRegisterReceiver == null || intentRegisterReceiver.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? C17905c.f66262c : new C17905c(intentRegisterReceiver.getIntArrayExtra("android.media.extra.ENCODINGS"), intentRegisterReceiver.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 0)), interfaceC17909eArr));
        arrayList.add(new C18206h(surfaceHolderCallbackC17760i0, handler.getLooper()));
        AbstractC17743a[] abstractC17743aArr = (AbstractC17743a[]) arrayList.toArray(new AbstractC17743a[arrayList.size()]);
        this.f65695a = abstractC17743aArr;
        C17763k c17763k = new C17763k(abstractC17743aArr, c18941g, c17747c);
        this.f65696b = c17763k;
        C17845c c17845c = new C17845c(c17763k);
        this.f65703i = c17845c;
        c17763k.f65714g.add(c17845c);
        copyOnWriteArraySet2.add(c17845c);
        copyOnWriteArraySet3.add(c17845c);
        copyOnWriteArraySet.add(c17845c);
    }

    /* JADX INFO: renamed from: a */
    public final void m76687a(float f) {
        for (AbstractC17743a abstractC17743a : this.f65695a) {
            if (abstractC17743a.f65639a == 1) {
                C17763k c17763k = this.f65696b;
                C17752e0 c17752e0 = new C17752e0(c17763k.f65712e, abstractC17743a, c17763k.f65723p.f65844a, c17763k.mo76666c(), c17763k.f65713f);
                if (!(!c17752e0.f65672f)) {
                    throw new IllegalStateException();
                }
                c17752e0.f65669c = 2;
                Float fValueOf = Float.valueOf(f);
                if (!(!c17752e0.f65672f)) {
                    throw new IllegalStateException();
                }
                c17752e0.f65670d = fValueOf;
                c17752e0.m76663b();
            }
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: b */
    public final long mo76665b() {
        return this.f65696b.mo76665b();
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: c */
    public final int mo76666c() {
        return this.f65696b.mo76666c();
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: d */
    public final long mo76667d() {
        return this.f65696b.mo76667d();
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: e */
    public final AbstractC17770n0 mo76668e() {
        return this.f65696b.f65723p.f65844a;
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: f */
    public final long mo76669f() {
        return this.f65696b.mo76669f();
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: g */
    public final int mo76670g() {
        return this.f65696b.mo76670g();
    }

    /* JADX INFO: renamed from: h */
    public final long m76692h() {
        try {
            return this.f65696b.m76699h();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m76693i() {
        C17763k c17763k = this.f65696b;
        return c17763k.f65723p.f65849f == 3 && c17763k.f65718k;
    }

    /* JADX INFO: renamed from: j */
    public final void m76694j() {
        String str;
        C17763k c17763k = this.f65696b;
        c17763k.getClass();
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(c17763k)));
        sb.append(" [ExoPlayerLib/2.8.4] [");
        sb.append(AbstractC19100t.f70369e);
        sb.append("] [");
        synchronized (AbstractC17773q.class) {
            str = AbstractC17773q.f65781a;
        }
        sb.append(str);
        sb.append("]");
        Log.i("ExoPlayerImpl", sb.toString());
        c17763k.f65712e.m76744f();
        c17763k.f65711d.removeCallbacksAndMessages(null);
        TextureView textureView = this.f65706l;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f65698d) {
                Log.w("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f65706l.setSurfaceTextureListener(null);
            }
            this.f65706l = null;
        }
        Surface surface = this.f65704j;
        if (surface != null) {
            if (this.f65705k) {
                surface.release();
            }
            this.f65704j = null;
        }
        C18552j c18552j = this.f65707m;
        if (c18552j != null) {
            c18552j.m77542a(this.f65703i);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m76695k() {
        C17763k c17763k = this.f65696b;
        C17782z c17782zM76696a = c17763k.m76696a(false, false, 1);
        c17763k.f65719l++;
        c17763k.f65712e.f65760f.f70360a.obtainMessage(6, 0, 0).sendToTarget();
        c17763k.m76698a(c17782zM76696a, false, 4, 1, false, false);
        C18552j c18552j = this.f65707m;
        if (c18552j != null) {
            c18552j.m77542a(this.f65703i);
            this.f65707m = null;
            C17845c c17845c = this.f65703i;
            c17845c.getClass();
            for (C17844b c17844b : new ArrayList(c17845c.f66017d.f66006a)) {
                c17845c.m76822b(c17844b.f66012a, c17844b.f66013b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76690a(C18552j c18552j) {
        C18552j c18552j2 = this.f65707m;
        if (c18552j2 != c18552j) {
            if (c18552j2 != null) {
                c18552j2.m77542a(this.f65703i);
                C17845c c17845c = this.f65703i;
                c17845c.getClass();
                for (C17844b c17844b : new ArrayList(c17845c.f66017d.f66006a)) {
                    c17845c.m76822b(c17844b.f66012a, c17844b.f66013b);
                }
            }
            Handler handler = this.f65697c;
            C17845c c17845c2 = this.f65703i;
            C18569x c18569x = c18552j.f68482b;
            c18569x.getClass();
            if (handler != null && c17845c2 != null) {
                c18569x.f68523c.add(new C18568w(handler, c17845c2));
                this.f65707m = c18552j;
            } else {
                throw new IllegalArgumentException();
            }
        }
        C17763k c17763k = this.f65696b;
        C17782z c17782zM76696a = c17763k.m76696a(true, true, 2);
        c17763k.f65720m = true;
        c17763k.f65719l++;
        c17763k.f65712e.f65760f.f70360a.obtainMessage(0, 1, 1, c18552j).sendToTarget();
        c17763k.m76698a(c17782zM76696a, false, 4, 1, false, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m76691a(boolean z) {
        C17763k c17763k = this.f65696b;
        if (c17763k.f65718k != z) {
            c17763k.f65718k = z;
            c17763k.f65712e.f65760f.f70360a.obtainMessage(1, z ? 1 : 0, 0).sendToTarget();
            c17763k.m76698a(c17763k.f65723p, false, 4, 1, false, true);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: a */
    public final int mo76664a() {
        return this.f65696b.mo76664a();
    }

    /* JADX INFO: renamed from: a */
    public final void m76689a(TextureView textureView) {
        TextureView textureView2 = this.f65706l;
        if (textureView2 != null) {
            if (textureView2.getSurfaceTextureListener() != this.f65698d) {
                Log.w("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f65706l.setSurfaceTextureListener(null);
            }
            this.f65706l = null;
        }
        this.f65706l = textureView;
        if (textureView == null) {
            m76688a(null, true);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f65698d);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        m76688a(surfaceTexture != null ? new Surface(surfaceTexture) : null, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m76688a(Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC17743a abstractC17743a : this.f65695a) {
            if (abstractC17743a.f65639a == 2) {
                C17763k c17763k = this.f65696b;
                C17752e0 c17752e0 = new C17752e0(c17763k.f65712e, abstractC17743a, c17763k.f65723p.f65844a, c17763k.mo76666c(), c17763k.f65713f);
                boolean z2 = !c17752e0.f65672f;
                if (z2) {
                    c17752e0.f65669c = 1;
                    if (z2) {
                        c17752e0.f65670d = surface;
                        arrayList.add(c17752e0.m76663b());
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }
        Surface surface2 = this.f65704j;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C17752e0) it.next()).m76661a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                C17763k c17763k2 = this.f65696b;
                C17782z c17782zM76696a = c17763k2.m76696a(false, false, 1);
                c17763k2.f65719l++;
                c17763k2.f65712e.f65760f.f70360a.obtainMessage(6, 0, 0).sendToTarget();
                c17763k2.m76698a(c17782zM76696a, false, 4, 1, false, false);
            }
            if (this.f65705k) {
                this.f65704j.release();
            }
        }
        this.f65704j = surface;
        this.f65705k = z;
    }
}
