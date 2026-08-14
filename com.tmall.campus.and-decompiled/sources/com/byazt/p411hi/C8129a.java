package com.byazt.p411hi;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.bfq.InterfaceC7192dt;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9528a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p706uu.C10271vf;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.hi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 788, 63})
public class C8129a {

    /* JADX INFO: renamed from: vf */
    public static volatile C8129a f35137vf;

    /* JADX INFO: renamed from: a */
    public LruCache<String, C10271vf> f35138a;

    /* JADX INFO: renamed from: dt */
    public int f35139dt;

    /* JADX INFO: renamed from: t */
    public final long f35143t;

    /* JADX INFO: renamed from: i */
    public CopyOnWriteArrayList<String> f35141i = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w */
    public CopyOnWriteArrayList<String> f35144w = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: mj */
    public ConcurrentHashMap<String, WeakReference<InterfaceC7192dt>> f35142mj = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y */
    public ConcurrentHashMap<String, Long> f35145y = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    public final Object f35140g = new Object();

    /* JADX INFO: renamed from: vf */
    public static /* synthetic */ void m36556vf(C8129a c8129a, String str) {
    }

    private C8129a() {
        int iM52370rl = C9390c.m44357a().m52370rl();
        this.f35139dt = iM52370rl;
        if (iM52370rl > 30) {
            this.f35139dt = 30;
        } else if (iM52370rl < 0) {
            this.f35139dt = 5;
        }
        this.f35143t = C9390c.m44357a().m52362qt() * 1000;
        this.f35138a = new LruCache<String, C10271vf>(this.f35139dt) { // from class: com.byazt.hi.a.1
            @Override // android.util.LruCache
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, C10271vf c10271vf) {
                return 1;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static C8129a m36552vf() {
        if (f35137vf == null) {
            synchronized (C8129a.class) {
                try {
                    if (f35137vf == null) {
                        f35137vf = new C8129a();
                    }
                } finally {
                }
            }
        }
        return f35137vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m36560vf(C7088k c7088k) {
        if (c7088k != null) {
            try {
                if (c7088k.m28323of() == 3) {
                    m36549dt(c7088k);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m36549dt(final C7088k c7088k) {
        if (TextUtils.isEmpty(c7088k.m28251iw())) {
            return;
        }
        final String strM28251iw = c7088k.m28251iw();
        if (this.f35141i.contains(strM28251iw) || this.f35144w.contains(strM28251iw) || this.f35138a.get(strM28251iw) != null) {
            return;
        }
        this.f35141i.add(strM28251iw);
        this.f35145y.put(strM28251iw, Long.valueOf(System.currentTimeMillis()));
        C10182i.m49719a(new AbstractRunnableC10183mj("playable_prefetch") { // from class: com.byazt.hi.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C8129a.this.m36554vf(c7088k, strM28251iw);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m36554vf(C7088k c7088k, final String str) {
        C9528a.m45665vf(c7088k, c7088k == null ? null : c7088k.m28256jg(), new InterfaceC7192dt() { // from class: com.byazt.hi.a.3
            @Override // com.byazt.bfq.InterfaceC7192dt
            /* JADX INFO: renamed from: vf */
            public void mo29481vf(boolean z, List<C7088k> list, boolean z2) {
                try {
                    if (C8129a.this.f35144w != null && C8129a.this.f35144w.contains(str)) {
                        C8129a.m36556vf(C8129a.this, "prefetchCache-onAdLoaded.. discardTask. key: " + str);
                        return;
                    }
                    C8129a.m36556vf(C8129a.this, "prefetchCache-onAdLoaded.. success: ".concat(String.valueOf(z)));
                    synchronized (C8129a.this.f35140g) {
                        if (z && list != null) {
                            try {
                                if (list.size() > 0) {
                                    C10271vf c10271vf = new C10271vf();
                                    c10271vf.f46569vf = list;
                                    c10271vf.f46567a = z;
                                    c10271vf.f46568t = SystemClock.elapsedRealtime();
                                    C8129a.this.f35138a.put(str, c10271vf);
                                    C8129a.m36556vf(C8129a.this, "prefetchCache-onAdLoaded.. 缓存save  key: " + str);
                                }
                            } finally {
                            }
                        }
                        C8129a.this.f35141i.remove(str);
                    }
                    WeakReference weakReference = (WeakReference) C8129a.this.f35142mj.get(str);
                    InterfaceC7192dt interfaceC7192dt = weakReference == null ? null : (InterfaceC7192dt) weakReference.get();
                    if (interfaceC7192dt != null) {
                        interfaceC7192dt.mo29481vf(z, list, true);
                        C8129a.this.f35142mj.remove(str);
                        C8129a.m36556vf(C8129a.this, "prefetchCache-onAdLoaded..callback invoke key: " + str);
                    }
                } catch (Exception unused) {
                }
            }
        }, (C7762a) null);
    }

    /* JADX INFO: renamed from: a */
    public void m36558a(C7088k c7088k) {
        if (c7088k != null) {
            try {
                if (TextUtils.isEmpty(c7088k.m28251iw())) {
                    return;
                }
                String strM28251iw = c7088k.m28251iw();
                this.f35144w.add(strM28251iw);
                this.f35138a.remove(strM28251iw);
                this.f35141i.remove(strM28251iw);
                this.f35142mj.remove(strM28251iw);
                this.f35145y.remove(strM28251iw);
                this.f35138a.size();
                this.f35141i.size();
                this.f35144w.size();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36561vf(C7088k c7088k, InterfaceC7192dt interfaceC7192dt) {
        if (c7088k != null && !TextUtils.isEmpty(c7088k.m28251iw())) {
            String strM28251iw = c7088k.m28251iw();
            try {
                synchronized (this.f35140g) {
                    try {
                        if (this.f35141i.contains(strM28251iw)) {
                            this.f35142mj.put(strM28251iw, new WeakReference<>(interfaceC7192dt));
                            return true;
                        }
                        C10271vf c10271vf = this.f35138a.get(strM28251iw);
                        if (c10271vf == null) {
                            return false;
                        }
                        if (m36557vf(c10271vf)) {
                            m36558a(c7088k);
                            return false;
                        }
                        if (interfaceC7192dt != null) {
                            interfaceC7192dt.mo29481vf(c10271vf.f46567a, c10271vf.f46569vf, true);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m36557vf(C10271vf c10271vf) {
        return this.f35143t > 0 && c10271vf != null && SystemClock.elapsedRealtime() - c10271vf.f46568t > this.f35143t;
    }

    /* JADX INFO: renamed from: t */
    public long m36559t(C7088k c7088k) {
        try {
            if (this.f35145y == null || c7088k == null || TextUtils.isEmpty(c7088k.m28251iw())) {
                return 0L;
            }
            return this.f35145y.get(c7088k.m28251iw()).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }
}
