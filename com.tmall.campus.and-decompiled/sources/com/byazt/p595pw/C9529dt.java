package com.byazt.p595pw;

import android.content.Context;
import android.location.Address;
import com.byazt.p575oy.C9414td;
import com.byazt.p644rz.InterfaceC9855a;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11133n;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pw.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 34, 71})
public class C9529dt implements InterfaceC9855a {

    /* JADX INFO: renamed from: t */
    public Context f42803t;

    /* JADX INFO: renamed from: vf */
    public String f42804vf = "sp_multi_ttadnet_config";

    /* JADX INFO: renamed from: a */
    public InterfaceSharedPreferencesC9951i f42802a = C11133n.m54445vf("sp_multi_ttadnet_config");

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public Address mo42509vf(Context context) {
        return null;
    }

    public C9529dt(Context context) {
        this.f42803t = context;
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    public Context getContext() {
        return this.f42803t;
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public int mo42508vf() {
        return Integer.parseInt("1371");
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: a */
    public String mo42504a() {
        return "openadsdk";
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: t */
    public String mo42507t() {
        return "android";
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: dt */
    public int mo42505dt() {
        return C9414td.f41929dt;
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: i */
    public String mo42506i() {
        return C11128lg.m54407vf();
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public String mo42510vf(Context context, String str, String str2) {
        return this.f42802a.get(str, str2);
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public void mo42511vf(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        this.f42802a.put(entry.getKey(), ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        this.f42802a.put(entry.getKey(), ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        this.f42802a.put(entry.getKey(), ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        this.f42802a.put(entry.getKey(), ((Boolean) value).booleanValue());
                    } else if (value instanceof String) {
                        this.f42802a.put(entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: w */
    public String[] mo42512w() {
        return new String[]{"tnc3-bjlgy.zijieapi.com", "tnc3-alisc1.zijieapi.com", "tnc3-aliec2.zijieapi.com"};
    }
}
