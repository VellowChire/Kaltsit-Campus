package com.byazt.p610qo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.SparseArray;
import com.byazt.p505ln.C8821mj;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p596px.C9534dt;
import com.byazt.p596px.C9535i;
import com.byazt.p596px.C9536t;
import com.byazt.p596px.C9537vf;
import com.byazt.p596px.C9538w;
import com.byazt.p613qr.InterfaceC9651a;
import com.byazt.p613qr.InterfaceC9654vf;
import com.byazt.p634rp.InterfaceC9801cz;
import com.byazt.p653si.C9933vf;
import com.byazt.p657sn.C9950dt;
import com.byazt.p657sn.C9954w;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10672w;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.w */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 80})
public class C9628w implements InterfaceC9801cz, Function {
    public static final int TYPE_NEW_SHARED_PREFERENCES = 3;

    /* JADX INFO: renamed from: a */
    public static File f43249a;

    /* JADX INFO: renamed from: t */
    public static final Set<String> f43250t = new HashSet();

    /* JADX INFO: renamed from: vf */
    public Map<String, InterfaceSharedPreferencesC9951i> f43251vf = new ConcurrentHashMap();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = get((String) sparseArray.get(1));
            return interfaceSharedPreferencesC9951i != null ? new C9954w(interfaceSharedPreferencesC9951i) : interfaceSharedPreferencesC9951i;
        }
        if (iIntValue == 2) {
            InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i2 = get((String) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue());
            return interfaceSharedPreferencesC9951i2 != null ? new C9954w(interfaceSharedPreferencesC9951i2) : interfaceSharedPreferencesC9951i2;
        }
        if (iIntValue == 3) {
            InterfaceC9952t encrypt = getEncrypt(((Integer) sparseArray.get(1)).intValue());
            return encrypt != null ? new C9950dt(encrypt) : encrypt;
        }
        if (iIntValue == 4) {
            store();
            return null;
        }
        if (iIntValue != 5) {
            return null;
        }
        clear();
        return null;
    }

    public C9628w() {
        f43250t.add("sp_bidding_opt_libra");
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public InterfaceSharedPreferencesC9951i get(String str) {
        if (str == null) {
            str = "tt_sp";
        }
        InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = this.f43251vf.get(str);
        if (interfaceSharedPreferencesC9951i != null) {
            return interfaceSharedPreferencesC9951i;
        }
        synchronized (this.f43251vf) {
            try {
                InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i2 = this.f43251vf.get(str);
                if (interfaceSharedPreferencesC9951i2 != null) {
                    return interfaceSharedPreferencesC9951i2;
                }
                InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951iM46117vf = m46117vf(str);
                this.f43251vf.put(str, interfaceSharedPreferencesC9951iM46117vf);
                return interfaceSharedPreferencesC9951iM46117vf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceSharedPreferencesC9951i m46117vf(String str) {
        int iM52252ej = C9390c.m44357a().m52252ej();
        C10672w c10672wM52371rm = C9390c.m44357a().m52371rm();
        if (iM52252ej == 3 && Build.VERSION.SDK_INT != 27) {
            File spFile = getSpFile(str);
            return new C9536t(spFile, m46116vf(spFile, str), m46114vf(str, c10672wM52371rm.f48675vf), c10672wM52371rm.f48674a);
        }
        return new C9534dt(C9390c.getContext().getSharedPreferences(m46112a(str), 0));
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public InterfaceSharedPreferencesC9951i get(String str, int i) {
        return get(str);
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC9654vf m46116vf(File file, String str) {
        if (f43250t.contains(str)) {
            return m46115vf();
        }
        if (C9414td.f41929dt >= 6900) {
            m46118vf(file);
            return new C9537vf(null);
        }
        return m46115vf();
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC9651a m46114vf(String str, boolean z) {
        if (f43250t.contains(str)) {
            return m46111a();
        }
        C9933vf c9933vf = z ? new C9933vf() : null;
        if (Build.VERSION.SDK_INT != 27 && C9414td.f41929dt >= 6900) {
            return new C9537vf(c9933vf);
        }
        return m46111a();
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC9654vf m46115vf() {
        if (C9535i.m45687vf()) {
            return new C9535i(null);
        }
        return new C9538w(null);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC9651a m46111a() {
        if (C9535i.m45687vf()) {
            return new C9535i(null);
        }
        return new C9538w(null);
    }

    /* JADX INFO: renamed from: vf */
    private void m46118vf(File file) {
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        if (!file2.exists() || file2.length() <= 0) {
            return;
        }
        file.delete();
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public InterfaceC9952t getEncrypt(int i) {
        if (i != 32) {
            return null;
        }
        return new C9933vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public void store() {
        Iterator<String> it = this.f43251vf.keySet().iterator();
        while (it.hasNext()) {
            InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = this.f43251vf.get(it.next());
            if (interfaceSharedPreferencesC9951i != null) {
                interfaceSharedPreferencesC9951i.apply();
            }
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9801cz
    public void clear() {
        synchronized (this.f43251vf) {
            this.f43251vf.clear();
        }
    }

    public static InterfaceSharedPreferencesC9951i getKVStore(String str) {
        return ((InterfaceC9801cz) C9619dt.getService("kv_store_factory")).get(str);
    }

    public static SharedPreferences getKVStore(@ForbidWrapParam Context context, String str, int i) {
        return getKVStore(str);
    }

    /* JADX INFO: renamed from: t */
    private static File m46113t() {
        String name;
        File fileM41059vf = C8821mj.m41059vf(C9390c.getContext(), false, null);
        do {
            name = fileM41059vf.getName();
            if (name == null) {
                break;
            }
            fileM41059vf = fileM41059vf.getParentFile();
        } while (!name.equals("files"));
        return new File(fileM41059vf, "shared_prefs");
    }

    public static File getSpFile(String str) {
        if (f43249a == null) {
            f43249a = m46113t();
        }
        return new File(f43249a, m46112a(str) + ".xml");
    }

    /* JADX INFO: renamed from: a */
    private static String m46112a(String str) {
        return !str.startsWith("pangle_") ? "pangle_com.byted.pangle_".concat(str) : str;
    }
}
