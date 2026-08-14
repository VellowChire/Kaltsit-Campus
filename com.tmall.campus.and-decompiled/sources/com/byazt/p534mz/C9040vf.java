package com.byazt.p534mz;

import android.content.Context;
import android.location.Address;
import com.byazt.p551nt.C9223cp;
import com.byazt.p644rz.InterfaceC9855a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.C10287a;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.mz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1217, 16})
public class C9040vf implements InterfaceC9855a {

    /* JADX INFO: renamed from: vf */
    public Context f40184vf;

    /* JADX INFO: renamed from: t */
    public final String f40183t = "gm_sp_multi_ttmadnet_config";

    /* JADX INFO: renamed from: a */
    public final InterfaceC10751t f40182a = C10726dt.m52709vf(null, "gm_sp_multi_ttmadnet_config");

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public int mo42508vf() {
        return 4741;
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public Address mo42509vf(Context context) {
        return null;
    }

    public C9040vf(Context context) {
        this.f40184vf = context;
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    public Context getContext() {
        return this.f40184vf;
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: a */
    public String mo42504a() {
        return "msdk";
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: t */
    public String mo42507t() {
        return "android";
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: dt */
    public int mo42505dt() {
        return C10287a.m50325vf();
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: i */
    public String mo42506i() {
        return C9223cp.m43490vf();
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public String mo42510vf(Context context, String str, String str2) {
        return this.f40182a.getString(str, str2);
    }

    @Override // com.byazt.p644rz.InterfaceC9855a
    /* JADX INFO: renamed from: vf */
    public void mo42511vf(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        this.f40182a.put(entry.getKey(), ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        this.f40182a.put(entry.getKey(), ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        this.f40182a.put(entry.getKey(), ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        this.f40182a.put(entry.getKey(), ((Boolean) value).booleanValue());
                    } else if (value instanceof String) {
                        this.f40182a.put(entry.getKey(), (String) value);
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
