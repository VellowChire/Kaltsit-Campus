package com.byazt.p433if;

import android.os.Handler;
import android.os.Looper;
import com.byazt.p401gx.C8090w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10179a;
import com.byazt.p691tz.ThreadFactoryC10187y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.byazt.if.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 3})
public class C8308ju<T> {

    /* JADX INFO: renamed from: vf */
    public static Executor f36598vf = C10179a.m49671a(new ThreadFactoryC10187y("ie/LottieTask"));

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC8303fo<T>> f36599a;

    /* JADX INFO: renamed from: dt */
    public final Handler f36600dt;

    /* JADX INFO: renamed from: i */
    public volatile C8309l<T> f36601i;

    /* JADX INFO: renamed from: t */
    public final Set<InterfaceC8303fo<Throwable>> f36602t;

    public C8308ju(Callable<C8309l<T>> callable) {
        this(callable, false);
    }

    public C8308ju(Callable<C8309l<T>> callable, boolean z) {
        this.f36599a = new LinkedHashSet(1);
        this.f36602t = new LinkedHashSet(1);
        this.f36600dt = new Handler(Looper.getMainLooper());
        this.f36601i = null;
        if (z) {
            try {
                setResult(callable.call());
                return;
            } catch (Throwable th) {
                setResult(new C8309l<>(th));
                return;
            }
        }
        f36598vf.execute(new vf(callable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(C8309l<T> c8309l) {
        if (this.f36601i != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f36601i = c8309l;
        m37984vf();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized C8308ju<T> m37993vf(InterfaceC8303fo<T> interfaceC8303fo) {
        try {
            C8309l<T> c8309l = this.f36601i;
            if (c8309l != null && c8309l.m37995vf() != null) {
                interfaceC8303fo.mo37941vf(c8309l.m37995vf());
            }
            this.f36599a.add(interfaceC8303fo);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C8308ju<T> m37990a(InterfaceC8303fo<T> interfaceC8303fo) {
        this.f36599a.remove(interfaceC8303fo);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public synchronized C8308ju<T> m37992t(InterfaceC8303fo<Throwable> interfaceC8303fo) {
        try {
            C8309l<T> c8309l = this.f36601i;
            if (c8309l != null && c8309l.m37994a() != null) {
                interfaceC8303fo.mo37941vf(c8309l.m37994a());
            }
            this.f36602t.add(interfaceC8303fo);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public synchronized C8308ju<T> m37991dt(InterfaceC8303fo<Throwable> interfaceC8303fo) {
        this.f36602t.remove(interfaceC8303fo);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    private void m37984vf() {
        this.f36600dt.post(new Runnable() { // from class: com.byazt.if.ju.1
            @Override // java.lang.Runnable
            public void run() {
                C8309l c8309l = C8308ju.this.f36601i;
                if (c8309l == null) {
                    return;
                }
                if (c8309l.m37995vf() != null) {
                    C8308ju.this.m37988vf(c8309l.m37995vf());
                } else {
                    C8308ju.this.m37989vf(c8309l.m37994a());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m37988vf(T t) {
        Iterator it = new ArrayList(this.f36599a).iterator();
        while (it.hasNext()) {
            ((InterfaceC8303fo) it.next()).mo37941vf(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m37989vf(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f36602t);
        if (arrayList.isEmpty()) {
            C8090w.m36333vf("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC8303fo) it.next()).mo37941vf(th);
        }
    }

    /* JADX INFO: renamed from: com.byazt.if.ju$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 307, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME})
    public class vf extends FutureTask<C8309l<T>> {
        public vf(Callable<C8309l<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                C8308ju.this.setResult(get());
            } catch (InterruptedException | ExecutionException e) {
                C8308ju.this.setResult(new C8309l(e));
            }
        }
    }
}
