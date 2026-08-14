package com.byazt.p663su;

import android.util.Pair;
import com.byazt.lag.C8764vf;
import com.byazt.p610qo.C9627vf;
import com.byazt.p610qo.C9630z;
import com.byazt.p610qo.InterfaceC9621g;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.su.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1743, 15})
public class C10015t {

    /* JADX INFO: renamed from: a */
    public final C9627vf f45120a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9621g f45121vf;

    /* JADX INFO: renamed from: vf */
    public void m48361vf(InterfaceC9621g interfaceC9621g) {
        this.f45121vf = interfaceC9621g;
    }

    public C10015t(C9627vf c9627vf) {
        this.f45120a = c9627vf;
    }

    /* JADX INFO: renamed from: vf */
    public Object m48360vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, Object obj, Function function, boolean z) {
        return m48357vf(c9630z, interfaceC9827vf, obj, function, z, false);
    }

    /* JADX INFO: renamed from: vf */
    private Object m48357vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, Object obj, Function function, boolean z, boolean z2) {
        if (obj.getClass().getClassLoader() == C9627vf.class.getClassLoader() && !c9630z.f43263vf.isAssignableFrom(obj.getClass())) {
            Object objM46125vf = c9630z.m46125vf(interfaceC9827vf);
            if (this.f45121vf != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("key", c9630z.f43264w);
                    jSONObject.putOpt(LiveConfigKey.ORIGIN, obj.getClass().getName());
                    jSONObject.putOpt("memoryProxyService", objM46125vf);
                    jSONObject.putOpt("apiClazz", c9630z.f43263vf.getName());
                    Map<String, Object> mapM48353vf = this.f45120a.m46097i().m48353vf();
                    if (mapM48353vf != null) {
                        for (String str : mapM48353vf.keySet()) {
                            Object obj2 = mapM48353vf.get(str);
                            if (obj2 instanceof Pair) {
                                Pair pair = (Pair) obj2;
                                jSONObject.putOpt(str + "_create", pair.first);
                                jSONObject.putOpt(str, pair.second);
                            } else {
                                jSONObject.putOpt(str, obj2);
                            }
                        }
                    }
                    jSONObject.putOpt("allServices", mapM48353vf);
                } catch (JSONException unused) {
                }
                this.f45121vf.mo46086vf(5, jSONObject.toString(), new RuntimeException("service not match"));
            }
            if (objM46125vf != null) {
                return objM46125vf;
            }
            return null;
        }
        Object objM48358vf = m48358vf(c9630z, interfaceC9827vf, obj, z2);
        if (z) {
            c9630z.m46127vf(objM48358vf, interfaceC9827vf);
            if (function != null) {
                c9630z.m46128vf(function);
                c9630z.m46126vf(C8764vf.m40749vf(function, c9630z.f43264w));
            } else {
                c9630z.m46126vf(c9630z.f43262t);
            }
        }
        return objM48358vf;
    }

    /* JADX INFO: renamed from: a */
    public Object m48359a(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, Object obj, Function function, boolean z) {
        return m48357vf(c9630z, interfaceC9827vf, obj, function, z, true);
    }

    /* JADX INFO: renamed from: vf */
    private Object m48358vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, Object obj, boolean z) {
        try {
        } catch (Throwable th) {
            InterfaceC9621g interfaceC9621g = this.f45121vf;
            if (interfaceC9621g != null) {
                interfaceC9621g.mo46087vf(c9630z, 0, "reuse failed", th);
            }
        }
        if (c9630z.f43253a.isInstance(obj)) {
            return obj;
        }
        if (c9630z.f43263vf.isInstance(obj)) {
            return c9630z.f43253a.getDeclaredConstructor(c9630z.f43263vf).newInstance(obj);
        }
        if (obj instanceof Function) {
            if (c9630z.f43256g && z) {
                obj = c9630z.f43253a.getDeclaredConstructor(Function.class, c9630z.f43263vf).newInstance(obj, this.f45120a.m46099t().m48364vf(c9630z, interfaceC9827vf, false).second);
            } else {
                obj = c9630z.f43253a.getDeclaredConstructor(Function.class).newInstance(obj);
            }
            InterfaceC9621g interfaceC9621g2 = this.f45121vf;
        } else {
            InterfaceC9621g interfaceC9621g3 = this.f45121vf;
            if (interfaceC9621g3 != null) {
                interfaceC9621g3.mo46087vf(c9630z, 0, "service not instanceof Function:".concat(String.valueOf(obj)), (Throwable) null);
            }
        }
        return obj;
    }
}
