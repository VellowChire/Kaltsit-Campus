package com.byazt.p508lr;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p505ln.C8810e;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p616qu.C9669vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10749i;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 765, 15})
public class C8851t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public static Function<SparseArray<Object>, Object> f39218vf;

    private C8851t() {
    }

    public static C8851t getInstance() {
        return vf.f39219vf;
    }

    public static void setQATool(Function<SparseArray<Object>, Object> function) {
        f39218vf = function;
        m41212vf();
    }

    /* JADX INFO: renamed from: vf */
    private static void m41212vf() {
        if (f39218vf == null) {
            return;
        }
        C8810e.m40988vf().m40996vf(true);
        C8810e.m40988vf().m40995vf(new C8810e.vf() { // from class: com.byazt.lr.t.1
            @Override // com.byazt.p505ln.C8810e.vf
            /* JADX INFO: renamed from: vf */
            public void mo40997vf(int i, Map<String, Object> map) {
                if (map != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (String str : map.keySet()) {
                            jSONObject.put(str, map.get(str));
                        }
                        C8851t.notifyCommonEvent(1, jSONObject);
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        });
    }

    public static void reportEvent(C9669vf c9669vf) {
        if (f39218vf != null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            c9289dtM43885vf.m43888vf(10001).m43890vf(Void.class);
            c9289dtM43885vf.m43889vf(20001, c9669vf.mo34749mj());
            f39218vf.apply(c9289dtM43885vf.m43887a());
        }
    }

    public static void notifyCommonEvent(int i, JSONObject jSONObject) {
        if (f39218vf != null) {
            C9289dt c9289dtM43885vf = C9289dt.m43885vf();
            c9289dtM43885vf.m43888vf(10005).m43890vf(Void.class);
            c9289dtM43885vf.m43889vf(20004, Integer.valueOf(i));
            c9289dtM43885vf.m43889vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION, jSONObject);
            f39218vf.apply(c9289dtM43885vf.m43887a());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41213vf(Map<String, String> map) {
        InterfaceC10749i interfaceC10749i = C9390c.m44357a().f48893w;
        if (map == null || interfaceC10749i == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            interfaceC10749i.put(key + "_qa_modify_setting", entry.getValue());
        }
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        if (pluginValueSetM33673a.intValue(-99999987) != 10003) {
            return null;
        }
        m41213vf((Map) pluginValueSetM33673a.objectValue(20003, Map.class));
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.lr.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 765, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C8851t f39219vf = new C8851t();
    }
}
