package com.byazt.p817zn;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Window;
import com.byazt.nqo.C9204mj;
import com.byazt.p271az.C7088k;
import com.byazt.p301ch.C7344a;
import com.byazt.p395gq.InterfaceC8048vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9801cz;
import com.byazt.p644rz.C9860vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.zjs.C11074a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 16})
public class C11144vf implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static long f51093a = 0;

    /* JADX INFO: renamed from: t */
    public static long f51094t = 0;

    /* JADX INFO: renamed from: vf */
    public static boolean f51095vf = false;

    /* JADX INFO: renamed from: cz */
    public volatile WeakReference<Activity> f51096cz;

    /* JADX INFO: renamed from: dt */
    public volatile vf f51097dt;

    /* JADX INFO: renamed from: i */
    public volatile Application.ActivityLifecycleCallbacks f51101i;

    /* JADX INFO: renamed from: lg */
    public volatile WeakReference<Activity> f51104lg;

    /* JADX INFO: renamed from: qa */
    public Handler f51106qa;

    /* JADX INFO: renamed from: w */
    public volatile a f51107w;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f51105mj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: y */
    public final AtomicBoolean f51108y = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public final HashSet<Integer> f51099g = new HashSet<>();

    /* JADX INFO: renamed from: fo */
    public volatile CopyOnWriteArrayList<WeakReference<InterfaceC8048vf>> f51098fo = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: z */
    public volatile CopyOnWriteArrayList<a> f51109z = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: l */
    public volatile CopyOnWriteArrayList<vf> f51103l = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: ju */
    public final ArrayList<String> f51102ju = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public SparseArray<Set<Runnable>> f51100h = new SparseArray<>();

    /* JADX INFO: renamed from: com.byazt.zn.vf$a */
    public interface a {
        void onAppBackground();

        void onAppExit();

        void onAppForeground();

        void onAppStart();
    }

    /* JADX INFO: renamed from: com.byazt.zn.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public static abstract class t implements vf {
        @Override // com.byazt.p817zn.C11144vf.vf
        /* JADX INFO: renamed from: a */
        public void mo33153a(String str, Window window) {
        }

        @Override // com.byazt.p817zn.C11144vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo29384vf() {
        }

        @Override // com.byazt.p817zn.C11144vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo33154vf(String str, Window window) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.zn.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo33153a(String str, Window window);

        /* JADX INFO: renamed from: vf */
        void mo29384vf();

        /* JADX INFO: renamed from: vf */
        void mo33154vf(String str, Window window);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    /* JADX INFO: renamed from: vf */
    public WeakReference<Activity> m54665vf() {
        return this.f51104lg;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
        if (this.f51101i != null) {
            this.f51101i.onActivityCreated(activity, bundle);
        }
        Iterator<vf> it = this.f51103l.iterator();
        while (it.hasNext()) {
            it.next();
        }
        try {
            C9204mj.m43396vf(activity);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private Handler m54645i() {
        if (this.f51106qa == null) {
            if (C9390c.m44357a().m52442zv()) {
                this.f51106qa = C8811fo.m40999t();
            } else {
                this.f51106qa = C8811fo.m40998a();
            }
        }
        return this.f51106qa;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@ForbidWrapParam final Activity activity) {
        final String name = activity.getClass().getName();
        final Window window = activity.getWindow();
        C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.zn.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C11144vf.this.m54652vf(activity, name, window);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54652vf(@ForbidWrapParam Activity activity, String str, Window window) {
        if (this.f51108y.get()) {
            m54649t(true);
        }
        if (this.f51105mj.get()) {
            m54643a(true);
        }
        if (!this.f51102ju.contains(activity.toString())) {
            this.f51102ju.add(activity.toString());
            this.f51105mj.set(false);
            C7344a.m31011i();
        }
        if (this.f51096cz != null && this.f51096cz.get() != null && this.f51096cz.get() == activity) {
            m54657y();
        }
        if (this.f51097dt != null) {
            this.f51097dt.mo33154vf(str, window);
        }
        if (this.f51101i != null) {
            this.f51101i.onActivityStarted(activity);
        }
        for (vf vfVar : this.f51103l) {
            if (vfVar != null) {
                vfVar.mo33154vf(str, window);
            }
        }
        C11112ab.m54245i(activity);
    }

    /* JADX INFO: renamed from: a */
    private void m54643a(boolean z) {
        try {
            if (z) {
                if (this.f51107w != null) {
                    this.f51107w.onAppForeground();
                }
                for (a aVar : this.f51109z) {
                    if (aVar != null) {
                        aVar.onAppForeground();
                    }
                }
                return;
            }
            if (this.f51107w != null) {
                this.f51107w.onAppBackground();
            }
            for (a aVar2 : this.f51109z) {
                if (aVar2 != null) {
                    aVar2.onAppBackground();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m54649t(boolean z) {
        try {
            if (z) {
                if (this.f51107w != null) {
                    this.f51107w.onAppStart();
                }
                for (a aVar : this.f51109z) {
                    if (aVar != null) {
                        aVar.onAppStart();
                    }
                }
                return;
            }
            if (this.f51107w != null) {
                this.f51107w.onAppExit();
            }
            for (a aVar2 : this.f51109z) {
                if (aVar2 != null) {
                    aVar2.onAppExit();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@ForbidWrapParam final Activity activity) {
        m54645i().post(new Runnable() { // from class: com.byazt.zn.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C11144vf.this.m54639a(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m54639a(@ForbidWrapParam Activity activity) {
        if (activity != null && this.f51099g.add(Integer.valueOf(activity.hashCode()))) {
            this.f51108y.set(false);
        }
        if (this.f51097dt != null) {
            this.f51097dt.mo29384vf();
        }
        if (this.f51101i != null) {
            this.f51101i.onActivityResumed(activity);
        }
        for (vf vfVar : this.f51103l) {
            if (vfVar != null) {
                vfVar.mo29384vf();
            }
        }
        C9860vf.m47398vf(C9390c.getContext(), Integer.parseInt("1371"));
        if (!f51095vf) {
            f51093a = System.currentTimeMillis();
            f51095vf = true;
        }
        this.f51104lg = new WeakReference<>(activity);
        if (!C9420y.m44864qa().m44899gn()) {
            if (activity != null && activity.getComponentName() != null) {
                C11111a.m54214vf().m54223vf(activity.getComponentName().getClassName());
            }
            if (activity != null && activity.getIntent() != null) {
                C11127l.m54403vf().m54406vf(activity.getIntent());
            }
        }
        try {
            C9204mj.m43364a(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@ForbidWrapParam final Activity activity) {
        m54645i().post(new Runnable() { // from class: com.byazt.zn.vf.3
            @Override // java.lang.Runnable
            public void run() {
                C11144vf.this.m54647t(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m54647t(@ForbidWrapParam Activity activity) {
        if (this.f51101i != null) {
            this.f51101i.onActivityPaused(activity);
        }
        Iterator<vf> it = this.f51103l.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (!C9420y.m44864qa().m44899gn() && activity != null && activity.getComponentName() != null) {
            C11111a.m54214vf().m54222t(activity.getComponentName().getClassName());
        }
        try {
            C9204mj.m43390t(activity);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@ForbidWrapParam final Activity activity) {
        final String name = activity.getClass().getName();
        final Window window = activity.getWindow();
        m54645i().post(new Runnable() { // from class: com.byazt.zn.vf.4
            @Override // java.lang.Runnable
            public void run() {
                C11144vf.this.m54640a(activity, name, window);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m54640a(@ForbidWrapParam Activity activity, String str, Window window) {
        if (this.f51102ju.contains(activity.toString())) {
            this.f51102ju.remove(activity.toString());
            if (this.f51102ju.size() == 0) {
                this.f51105mj.set(true);
                C7344a.m31010dt();
                m54643a(false);
            }
        }
        this.f51096cz = new WeakReference<>(activity);
        if (this.f51097dt != null) {
            this.f51097dt.mo33153a(str, window);
        }
        if (this.f51101i != null) {
            this.f51101i.onActivityStopped(activity);
        }
        for (vf vfVar : this.f51103l) {
            if (vfVar != null) {
                vfVar.mo33153a(str, window);
            }
        }
        m54646mj();
        ((InterfaceC9801cz) C9619dt.getService("kv_store_factory")).store();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@ForbidWrapParam final Activity activity) {
        m54645i().post(new Runnable() { // from class: com.byazt.zn.vf.5
            @Override // java.lang.Runnable
            public void run() {
                C11144vf.this.m54644dt(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m54644dt(@ForbidWrapParam Activity activity) {
        if (activity != null) {
            this.f51099g.remove(Integer.valueOf(activity.hashCode()));
            if (this.f51099g.size() == 0) {
                this.f51108y.set(true);
                m54649t(false);
            }
        }
        if (this.f51101i != null) {
            this.f51101i.onActivityDestroyed(activity);
        }
        Iterator<vf> it = this.f51103l.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (this.f51098fo != null && this.f51098fo.size() > 0) {
            for (WeakReference<InterfaceC8048vf> weakReference : this.f51098fo) {
                if (weakReference != null && weakReference.get() != null) {
                    try {
                        weakReference.get().mo36051vf(activity);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            }
        }
        if (this.f51104lg != null && this.f51104lg.get() == activity) {
            this.f51104lg = null;
        }
        try {
            C9204mj.m43372dt(activity);
        } catch (Throwable unused) {
        }
        if (activity != null) {
            int iHashCode = activity.hashCode();
            synchronized (this.f51100h) {
                try {
                    Set<Runnable> set = this.f51100h.get(iHashCode);
                    if (set != null) {
                        for (Runnable runnable : set) {
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                        this.f51100h.remove(iHashCode);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m54660a() {
        return m54656w();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m54672vf(boolean z) {
        Activity activity;
        Window window;
        WeakReference<Activity> weakReference = this.f51104lg;
        return (weakReference == null || (activity = weakReference.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }

    /* JADX INFO: renamed from: w */
    private boolean m54656w() {
        Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
        if (functionM44907jr != null) {
            try {
                Object objApply = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(2).m43890vf(Boolean.class).m43887a());
                if (objApply != null) {
                    return ((Boolean) objApply).booleanValue();
                }
                return false;
            } catch (Exception unused) {
            }
        }
        return this.f51105mj.get();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m54670vf(@ForbidWrapParam Activity activity) {
        return activity != null && this.f51099g.contains(Integer.valueOf(activity.hashCode()));
    }

    /* JADX INFO: renamed from: mj */
    private void m54646mj() {
        if (!C9420y.m44864qa().m44899gn() && m54660a()) {
            C10182i.m49725t(new AbstractRunnableC10183mj("reportSdkUseTime") { // from class: com.byazt.zn.vf.6
                @Override // java.lang.Runnable
                public void run() {
                    C11144vf.f51095vf = false;
                    C11144vf.f51094t = System.currentTimeMillis();
                    C10944h.m53426vf().m53464vf(C11144vf.f51093a / 1000, C11144vf.f51094t / 1000, !C9400jq.f41840a.get() ? 1 : 0);
                    C9400jq.f41840a.set(false);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    private void m54657y() {
        C7088k c7088kM44827vf;
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        long j = interfaceC10751tM44356vf.get("save_jump_success_time", 0L);
        if (j <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String str = interfaceC10751tM44356vf.get("save_jump_success_ad_tag", "");
        String str2 = interfaceC10751tM44356vf.get("save_dpl_success_materialmeta", "");
        String str3 = interfaceC10751tM44356vf.get("save_download_open_app_success_meta", "");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            interfaceC10751tM44356vf.remove("save_download_open_app_success_meta");
            m54655vf(str3, jCurrentTimeMillis);
            return;
        }
        interfaceC10751tM44356vf.remove("save_dpl_success_materialmeta");
        try {
            c7088kM44827vf = C9416vf.m44827vf(new JSONObject(str2));
        } catch (JSONException unused) {
            c7088kM44827vf = null;
        }
        if (c7088kM44827vf != null) {
            m54650vf(jCurrentTimeMillis, c7088kM44827vf);
            m54651vf(jCurrentTimeMillis, c7088kM44827vf, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54655vf(String str, long j) {
        C7088k c7088kM44827vf;
        try {
            c7088kM44827vf = C9416vf.m44827vf(new JSONObject(str));
        } catch (JSONException unused) {
            c7088kM44827vf = null;
        }
        if (c7088kM44827vf != null) {
            m54650vf(j, c7088kM44827vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54650vf(long j, C7088k c7088k) {
        if (!c7088k.m28540zi() || c7088k.m28494wq() < 0) {
            return;
        }
        boolean z = j >= ((long) c7088k.m28494wq()) * 1000;
        C11074a c11074a = (C11074a) C9407ot.m44698vf(c7088k.mo28330ot(), C11074a.class);
        if (c11074a != null) {
            c11074a.m54026vf(z ? 5 : 6, null);
        }
        if (z) {
            C8567dt.m39480vf(c7088k, 4);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m54651vf(final long j, final C7088k c7088k, final String str) {
        if (C9420y.m44864qa().m44899gn()) {
            return;
        }
        C8075y.m36200a(new Runnable() { // from class: com.byazt.zn.vf.7
            @Override // java.lang.Runnable
            public void run() {
                long j2 = j;
                if (j2 >= 86400000 || j2 <= 0) {
                    return;
                }
                C8567dt.m39477vf(j2, str, c7088k);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m54669vf(vf vfVar) {
        this.f51097dt = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m54666vf(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.f51101i = activityLifecycleCallbacks;
    }

    /* JADX INFO: renamed from: vf */
    public void m54667vf(InterfaceC8048vf interfaceC8048vf) {
        this.f51098fo.add(new WeakReference<>(interfaceC8048vf));
    }

    /* JADX INFO: renamed from: a */
    public boolean m54661a(InterfaceC8048vf interfaceC8048vf) {
        return this.f51098fo.remove(new WeakReference(interfaceC8048vf));
    }

    /* JADX INFO: renamed from: vf */
    public void m54668vf(a aVar) {
        if (this.f51109z.contains(aVar)) {
            return;
        }
        this.f51109z.add(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m54659a(vf vfVar) {
        if (this.f51103l.contains(vfVar)) {
            return;
        }
        this.f51103l.add(vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m54658a(a aVar) {
        if (aVar != null) {
            this.f51109z.remove(aVar);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m54664t(a aVar) {
        this.f51107w = aVar;
    }

    /* JADX INFO: renamed from: t */
    public void m54663t() {
        if (this.f51097dt != null) {
            this.f51097dt = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m54671vf(Activity activity, Runnable runnable) {
        boolean zAdd;
        if (activity == null) {
            return false;
        }
        int iHashCode = activity.hashCode();
        synchronized (this.f51100h) {
            try {
                Set<Runnable> hashSet = this.f51100h.get(iHashCode);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.f51100h.put(iHashCode, hashSet);
                }
                zAdd = hashSet.add(runnable);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: dt */
    public void m54662dt() {
        C11111a.m54214vf().m54219a();
    }
}
