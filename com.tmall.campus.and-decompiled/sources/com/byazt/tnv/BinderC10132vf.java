package com.byazt.tnv;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p719vh.InterfaceC10335vf;
import com.byazt.xml.InterfaceC10768i;
import com.byazt.xml.InterfaceC10775y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.tnv.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1321, 16})
public class BinderC10132vf extends InterfaceC10768i.vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10132vf f45777a;

    /* JADX INFO: renamed from: t */
    public final HashMap<ComponentName, IBinder> f45782t = new HashMap<>();

    /* JADX INFO: renamed from: dt */
    public final HashMap<ComponentName, a> f45778dt = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public final vf<Intent> f45780i = new vf<>();

    /* JADX INFO: renamed from: w */
    public final HashMap<ComponentName, InterfaceC10335vf> f45784w = new HashMap<>();

    /* JADX INFO: renamed from: mj */
    public final HashSet<ComponentName> f45781mj = new HashSet<>();

    /* JADX INFO: renamed from: y */
    public final HashSet<ComponentName> f45785y = new HashSet<>();

    /* JADX INFO: renamed from: g */
    public final List<Runnable> f45779g = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public final Handler f45783vf = new Handler(Looper.getMainLooper());

    @Override // com.byazt.xml.InterfaceC10768i.vf, android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.tnv.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1321, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public class a extends HashSet<InterfaceC10775y> {
        public a() {
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@Nullable Object obj) {
            if (super.contains(obj)) {
                return true;
            }
            if (!(obj instanceof InterfaceC10775y)) {
                return false;
            }
            Iterator<InterfaceC10775y> it = iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    C7565w.m32366vf(e);
                }
                if (it.next().mo52839vf() == ((InterfaceC10775y) obj).mo52839vf()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@Nullable Object obj) {
            InterfaceC10775y interfaceC10775y;
            if (super.remove(obj)) {
                return true;
            }
            Iterator it = iterator();
            while (true) {
                if (!it.hasNext()) {
                    interfaceC10775y = null;
                    break;
                }
                interfaceC10775y = (InterfaceC10775y) it.next();
                try {
                } catch (RemoteException e) {
                    C7565w.m32366vf(e);
                }
                if (interfaceC10775y.mo52839vf() == ((InterfaceC10775y) obj).mo52839vf()) {
                    break;
                }
            }
            return super.remove(interfaceC10775y);
        }
    }

    /* JADX INFO: renamed from: com.byazt.tnv.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1321, 303})
    public class vf<T> extends HashMap<InterfaceC10775y, T> {
        public vf() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@Nullable Object obj) {
            if (super.containsKey(obj)) {
                return true;
            }
            if (!(obj instanceof InterfaceC10775y)) {
                return false;
            }
            Iterator<InterfaceC10775y> it = keySet().iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    C7565w.m32366vf(e);
                }
                if (it.next().mo52839vf() == ((InterfaceC10775y) obj).mo52839vf()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        @Nullable
        public T remove(@Nullable Object obj) {
            InterfaceC10775y next;
            T t = (T) super.remove(obj);
            if (t != null) {
                return t;
            }
            Iterator<InterfaceC10775y> it = keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                try {
                } catch (RemoteException e) {
                    C7565w.m32366vf(e);
                }
                if (next.mo52839vf() == ((InterfaceC10775y) obj).mo52839vf()) {
                    break;
                }
            }
            return (T) super.remove(next);
        }
    }

    /* JADX INFO: renamed from: a */
    public static BinderC10132vf m49450a() {
        if (f45777a == null) {
            synchronized (BinderC10132vf.class) {
                try {
                    if (f45777a == null) {
                        f45777a = new BinderC10132vf();
                    }
                } finally {
                }
            }
        }
        return f45777a;
    }

    private BinderC10132vf() {
    }

    /* JADX INFO: renamed from: t */
    public void m49463t() {
        for (Runnable runnable : this.f45779g) {
            if (runnable != null) {
                this.f45783vf.post(runnable);
            }
        }
        this.f45779g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public ComponentName m49457vf(final Intent intent, final String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return m49448a(intent, str);
        }
        this.f45783vf.post(new Runnable() { // from class: com.byazt.tnv.vf.1
            @Override // java.lang.Runnable
            public void run() {
                BinderC10132vf.this.m49448a(intent, str);
            }
        });
        return intent.getComponent();
    }

    @Override // com.byazt.xml.InterfaceC10768i
    public ComponentName startService(final Intent intent, final String str) {
        if (Zeus.hasInit()) {
            Plugin plugin = Zeus.getPlugin(str);
            if (plugin.isLoaded()) {
                return m49457vf(intent, str);
            }
            plugin.addStartServicePluginPendingTask(new Plugin.InterfaceC11409vf() { // from class: com.byazt.tnv.vf.2
                @Override // com.bytedance.pangle.plugin.Plugin.InterfaceC11409vf
                /* JADX INFO: renamed from: vf */
                public void mo49465vf(int i) throws RemoteException {
                    BinderC10132vf.this.m49457vf(intent, str);
                }
            });
        } else {
            this.f45779g.add(new Runnable() { // from class: com.byazt.tnv.vf.3
                @Override // java.lang.Runnable
                public void run() {
                    BinderC10132vf.this.m49448a(intent, str);
                }
            });
        }
        return intent.getComponent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized ComponentName m49448a(Intent intent, String str) {
        try {
            ComponentName component = intent.getComponent();
            if (!this.f45784w.containsKey(component)) {
                InterfaceC10335vf interfaceC10335vfM49455t = m49455t(intent, str);
                if (interfaceC10335vfM49455t == null) {
                    return component;
                }
                this.f45784w.put(component, interfaceC10335vfM49455t);
                this.f45781mj.add(component);
            }
            InterfaceC10335vf interfaceC10335vf = this.f45784w.get(component);
            if (interfaceC10335vf != null) {
                interfaceC10335vf.onStartCommand(intent, 0, 0);
            }
            return component;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC10335vf m49455t(Intent intent, String str) {
        InterfaceC10335vf interfaceC10335vfM49454dt = m49454dt(intent, str);
        if (interfaceC10335vfM49454dt != null) {
            interfaceC10335vfM49454dt.onCreate();
        }
        return interfaceC10335vfM49454dt;
    }

    /* JADX INFO: renamed from: dt */
    private InterfaceC10335vf m49454dt(Intent intent, String str) {
        boolean zLoadPlugin;
        ComponentName component = intent.getComponent();
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        try {
            zLoadPlugin = Zeus.loadPlugin(str);
        } catch (Exception e) {
            e = e;
            zLoadPlugin = false;
        }
        try {
            InterfaceC10335vf interfaceC10335vf = (InterfaceC10335vf) plugin.mClassLoader.loadClass(component.getClassName()).newInstance();
            interfaceC10335vf.attach(plugin);
            return interfaceC10335vf;
        } catch (Exception e2) {
            e = e2;
            ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "newServiceInstance failed! loadPlugin = ".concat(String.valueOf(zLoadPlugin)), e);
            return null;
        }
    }

    @Override // com.byazt.xml.InterfaceC10768i
    public boolean stopService(final Intent intent, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m49450a().m49464vf(intent.getComponent());
            return true;
        }
        this.f45783vf.post(new Runnable() { // from class: com.byazt.tnv.vf.4
            @Override // java.lang.Runnable
            public void run() {
                BinderC10132vf.m49450a().m49464vf(intent.getComponent());
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized boolean m49464vf(ComponentName componentName) {
        if (!this.f45784w.containsKey(componentName)) {
            return false;
        }
        this.f45785y.add(componentName);
        return m49451a(componentName);
    }

    /* JADX INFO: renamed from: a */
    private boolean m49451a(ComponentName componentName) {
        if (!this.f45781mj.contains(componentName)) {
            if (this.f45778dt.get(componentName) != null) {
                return false;
            }
            m49456t(componentName);
            return true;
        }
        if (!this.f45785y.contains(componentName) || this.f45778dt.containsKey(componentName)) {
            return false;
        }
        m49456t(componentName);
        return true;
    }

    /* JADX INFO: renamed from: t */
    private void m49456t(ComponentName componentName) {
        InterfaceC10335vf interfaceC10335vfRemove = this.f45784w.remove(componentName);
        this.f45785y.remove(componentName);
        this.f45782t.remove(componentName);
        this.f45781mj.remove(componentName);
        if (interfaceC10335vfRemove != null) {
            interfaceC10335vfRemove.onDestroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m49461vf(final Intent intent, final InterfaceC10775y interfaceC10775y, final int i, final String str) throws RemoteException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return m49452a(intent, interfaceC10775y, i, str);
        }
        this.f45783vf.post(new Runnable() { // from class: com.byazt.tnv.vf.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10132vf.this.m49452a(intent, interfaceC10775y, i, str);
                } catch (RemoteException e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "bindService failed", e);
                }
            }
        });
        return true;
    }

    @Override // com.byazt.xml.InterfaceC10768i
    public boolean bindService(final Intent intent, final InterfaceC10775y interfaceC10775y, final int i, final String str) throws RemoteException {
        if (Zeus.hasInit()) {
            Plugin plugin = Zeus.getPlugin(str);
            if (plugin.isLoaded()) {
                return m49461vf(intent, interfaceC10775y, i, str);
            }
            if (Zeus.loadPlugin(str)) {
                m49461vf(intent, interfaceC10775y, i, str);
                return true;
            }
            plugin.addBindServicePluginPendingTask(new Plugin.InterfaceC11409vf() { // from class: com.byazt.tnv.vf.6
                @Override // com.bytedance.pangle.plugin.Plugin.InterfaceC11409vf
                /* JADX INFO: renamed from: vf */
                public void mo49465vf(int i2) throws RemoteException {
                    BinderC10132vf.this.m49461vf(intent, interfaceC10775y, i, str);
                }
            });
            return true;
        }
        this.f45779g.add(new Runnable() { // from class: com.byazt.tnv.vf.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BinderC10132vf.this.m49452a(intent, interfaceC10775y, i, str);
                } catch (RemoteException e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "pending bindService failed", e);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m49452a(Intent intent, InterfaceC10775y interfaceC10775y, int i, String str) throws RemoteException {
        try {
            ComponentName component = intent.getComponent();
            if (!this.f45784w.containsKey(component)) {
                InterfaceC10335vf interfaceC10335vfM49455t = m49455t(intent, str);
                if (interfaceC10335vfM49455t == null) {
                    return false;
                }
                this.f45784w.put(component, interfaceC10335vfM49455t);
            }
            InterfaceC10335vf interfaceC10335vf = this.f45784w.get(component);
            if (!this.f45782t.containsKey(component)) {
                this.f45782t.put(component, interfaceC10335vf.onBind(intent));
            }
            IBinder iBinder = this.f45782t.get(component);
            if (iBinder != null) {
                if (this.f45778dt.containsKey(component)) {
                    if (!this.f45778dt.get(component).contains(interfaceC10775y)) {
                        this.f45778dt.get(component).add(interfaceC10775y);
                        this.f45780i.put(interfaceC10775y, intent);
                        interfaceC10775y.mo52840vf(component, iBinder);
                    }
                } else {
                    a aVar = new a();
                    aVar.add(interfaceC10775y);
                    this.f45778dt.put(component, aVar);
                    this.f45780i.put(interfaceC10775y, intent);
                    interfaceC10775y.mo52840vf(component, iBinder);
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.xml.InterfaceC10768i
    public void unbindService(final InterfaceC10775y interfaceC10775y) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m49460vf(interfaceC10775y);
        } else {
            this.f45783vf.post(new Runnable() { // from class: com.byazt.tnv.vf.8
                @Override // java.lang.Runnable
                public void run() {
                    BinderC10132vf.this.m49460vf(interfaceC10775y);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m49460vf(InterfaceC10775y interfaceC10775y) {
        try {
            for (ComponentName componentName : this.f45778dt.keySet()) {
                a aVar = this.f45778dt.get(componentName);
                if (aVar.contains(interfaceC10775y)) {
                    aVar.remove(interfaceC10775y);
                    Intent intentRemove = this.f45780i.remove(interfaceC10775y);
                    if (aVar.size() == 0) {
                        this.f45778dt.remove(componentName);
                        InterfaceC10335vf interfaceC10335vf = this.f45784w.get(componentName);
                        if (interfaceC10335vf != null) {
                            interfaceC10335vf.onUnbind(intentRemove);
                        }
                    }
                    m49451a(componentName);
                    return;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
