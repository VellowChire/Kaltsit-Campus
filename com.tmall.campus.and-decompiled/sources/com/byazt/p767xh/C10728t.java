package com.byazt.p767xh;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import com.byazt.p575oy.C9390c;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p610qo.C9619dt;
import com.byazt.p613qr.C9652dt;
import com.byazt.p634rp.InterfaceC9816n;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;
import com.byazt.plt.C9497vf;
import com.byazt.xlh.C10748dt;
import com.byazt.xlh.C10753w;
import com.byazt.xlh.C10754y;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.xlh.InterfaceC10750mj;
import com.byazt.xlh.InterfaceC10751t;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xh.t */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 118, 15})
public final class C10728t implements InterfaceC9816n, Function {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, InterfaceC10749i> f49138vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final Map<String, InterfaceC10751t> f49136a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public static final Map<String, InterfaceC10750mj> f49137t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.byazt.xh.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 118, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        @SuppressLint({"StaticFieldLeak"})
        public static final C9652dt.vf f49140vf = C10728t.m52712dt();

        /* JADX INFO: renamed from: a */
        public static final C9652dt.vf f49139a = C10728t.m52713t();
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            Object appContext = sparseArray.get(1);
            Object obj2 = sparseArray.get(2);
            if (appContext != null) {
                appContext = C9619dt.getAppContext((String) appContext);
            }
            InterfaceC10749i layerIsolateStore = getLayerIsolateStore((InterfaceC9827vf) appContext, (String) obj2);
            return layerIsolateStore != null ? new C10753w(layerIsolateStore) : layerIsolateStore;
        }
        if (iIntValue == 2) {
            Object appContext2 = sparseArray.get(1);
            Object obj3 = sparseArray.get(2);
            if (appContext2 != null) {
                appContext2 = C9619dt.getAppContext((String) appContext2);
            }
            InterfaceC10751t globalStorage = getGlobalStorage((InterfaceC9827vf) appContext2, (String) obj3);
            return globalStorage != null ? new C10748dt(globalStorage) : globalStorage;
        }
        if (iIntValue != 3) {
            return null;
        }
        Object appContext3 = sparseArray.get(1);
        Object obj4 = sparseArray.get(2);
        if (appContext3 != null) {
            appContext3 = C9619dt.getAppContext((String) appContext3);
        }
        InterfaceC10750mj versionIsolateStore = getVersionIsolateStore((InterfaceC9827vf) appContext3, (String) obj4);
        return versionIsolateStore != null ? new C10754y(versionIsolateStore) : versionIsolateStore;
    }

    @Override // com.byazt.p634rp.InterfaceC9816n
    public InterfaceC10749i getLayerIsolateStore(InterfaceC9827vf interfaceC9827vf, String str) {
        boolean z;
        InterfaceC10749i c10725a;
        boolean z2 = true;
        if (str == null || !str.startsWith("gm_") || str.length() <= 3) {
            z = false;
        } else {
            str = str.substring(3);
            z = true;
        }
        String strM45425vf = C9497vf.m45425vf(interfaceC9827vf, str);
        Map<String, InterfaceC10749i> map = f49138vf;
        InterfaceC10749i interfaceC10749i = map.get(strM45425vf);
        if (interfaceC10749i != null) {
            return interfaceC10749i;
        }
        synchronized (map) {
            try {
                c10725a = map.get(strM45425vf);
                if (c10725a == null) {
                    if (interfaceC9827vf == null || !interfaceC9827vf.isSupportMultiProcess()) {
                        z2 = false;
                    }
                    c10725a = new C10725a(m52715vf(strM45425vf, z2, z));
                    map.put(strM45425vf, c10725a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10725a;
    }

    @Override // com.byazt.p634rp.InterfaceC9816n
    public InterfaceC10751t getGlobalStorage(InterfaceC9827vf interfaceC9827vf, String str) {
        boolean z;
        InterfaceC10751t c10729vf;
        boolean z2 = true;
        if (str == null || !str.startsWith("gm_") || str.length() <= 3) {
            z = false;
        } else {
            str = str.substring(3);
            z = true;
        }
        String strM45421a = C9497vf.m45421a(interfaceC9827vf, str);
        Map<String, InterfaceC10751t> map = f49136a;
        InterfaceC10751t interfaceC10751t = map.get(strM45421a);
        if (interfaceC10751t != null) {
            return interfaceC10751t;
        }
        synchronized (map) {
            try {
                c10729vf = map.get(strM45421a);
                if (c10729vf == null) {
                    if (interfaceC9827vf == null || !interfaceC9827vf.isSupportMultiProcess()) {
                        z2 = false;
                    }
                    c10729vf = new C10729vf(m52715vf(strM45421a, z2, z));
                    map.put(strM45421a, c10729vf);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10729vf;
    }

    @Override // com.byazt.p634rp.InterfaceC9816n
    public InterfaceC10750mj getVersionIsolateStore(InterfaceC9827vf interfaceC9827vf, String str) {
        InterfaceC10750mj c10727i;
        String strM45424t = C9497vf.m45424t(interfaceC9827vf, str);
        Map<String, InterfaceC10750mj> map = f49137t;
        InterfaceC10750mj interfaceC10750mj = map.get(strM45424t);
        if (interfaceC10750mj != null) {
            return interfaceC10750mj;
        }
        synchronized (map) {
            try {
                c10727i = map.get(strM45424t);
                if (c10727i == null) {
                    c10727i = new C10727i(m52715vf(strM45424t, interfaceC9827vf != null && interfaceC9827vf.isSupportMultiProcess(), false));
                    map.put(strM45424t, c10727i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c10727i;
    }

    /* JADX INFO: renamed from: vf */
    private static InterfaceSharedPreferencesC9951i m52715vf(String str, boolean z, boolean z2) {
        if (z2) {
            return vf.f49139a.m46172vf(z).m46171vf(str).m46173vf();
        }
        return vf.f49140vf.m46172vf(z).m46171vf(str).m46173vf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static C9652dt.vf m52713t() {
        return new C9652dt.vf().m46170vf(C9390c.getContext()).m46169vf(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public static C9652dt.vf m52712dt() {
        C10674z c10674zM44357a = C9390c.m44357a();
        c10674zM44357a.m52363qw();
        return new C9652dt.vf().m46170vf(C9390c.getContext()).m46169vf(1).m46168a(c10674zM44357a.m52433yu());
    }
}
