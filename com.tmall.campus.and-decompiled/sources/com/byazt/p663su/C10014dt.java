package com.byazt.p663su;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.byazt.lag.C8764vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p610qo.C9627vf;
import com.byazt.p610qo.C9630z;
import com.byazt.p610qo.InterfaceC9621g;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.su.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1743, 71})
public class C10014dt {

    /* JADX INFO: renamed from: a */
    public InterfaceC9621g f45118a;

    /* JADX INFO: renamed from: vf */
    public volatile InterfaceC9818p f45119vf;

    /* JADX INFO: renamed from: vf */
    public void m48354vf(InterfaceC9621g interfaceC9621g) {
        this.f45118a = interfaceC9621g;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC9818p m48347a() {
        if (this.f45119vf == null) {
            this.f45119vf = (InterfaceC9818p) C9619dt.getService("m_d_s");
        }
        return this.f45119vf;
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m48353vf() {
        InterfaceC9818p interfaceC9818pM48347a = m48347a();
        if (interfaceC9818pM48347a != null) {
            synchronized (interfaceC9818pM48347a) {
                try {
                    Object data = interfaceC9818pM48347a.getData(-1);
                    if (data == null) {
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                        interfaceC9818pM48347a.setData(-1, concurrentHashMap);
                        return concurrentHashMap;
                    }
                    if (data instanceof Map) {
                        return (Map) data;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C8826qa.m41125dt(C9619dt.TAG, "provideMemoryService: memoryDataService is null");
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private Object m48348vf(C9630z c9630z) {
        Map<String, Object> mapM48353vf = m48353vf();
        if (mapM48353vf == null) {
            return null;
        }
        String str = c9630z.f43264w;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return mapM48353vf.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public Pair<Function, Object> m48352vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf) {
        Object objM48348vf = m48348vf(c9630z);
        if (objM48348vf == null) {
            return null;
        }
        if (!c9630z.f43261mj || interfaceC9827vf == null) {
            if (objM48348vf instanceof Pair) {
                return (Pair) objM48348vf;
            }
            C8826qa.m41125dt(C9619dt.TAG, "provideMemoryService:noContextService serviceObj is not Pair, key: " + c9630z.f43264w);
            return null;
        }
        if (objM48348vf instanceof Map) {
            Map map = (Map) objM48348vf;
            if (map.isEmpty() || TextUtils.isEmpty(interfaceC9827vf.getAppId())) {
                return null;
            }
            return (Pair) map.get(interfaceC9827vf.getAppId());
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m48356vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, Object obj, Function function) {
        Map map;
        Map<String, Object> mapM48353vf = m48353vf();
        if (mapM48353vf == null) {
            return;
        }
        String str = c9630z.f43264w;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!c9630z.f43263vf.isAssignableFrom(obj.getClass())) {
            if (this.f45118a != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("key", str);
                    jSONObject.putOpt(LiveConfigKey.ORIGIN, obj.getClass().getName());
                    jSONObject.putOpt("apiClazz", c9630z.f43263vf.getName());
                } catch (JSONException unused) {
                }
                this.f45118a.mo46086vf(6, jSONObject.toString(), new RuntimeException("newService is not assignable to apiClazz"));
                return;
            }
            return;
        }
        Object obj2 = mapM48353vf.get(str);
        if (!c9630z.f43261mj || interfaceC9827vf == null) {
            if (obj2 instanceof Pair) {
                m48350vf(c9630z, ((Pair) obj2).second, obj);
            }
            mapM48353vf.put(str, new Pair(function, obj));
            return;
        }
        String appId = interfaceC9827vf.getAppId();
        if (obj2 instanceof Map) {
            map = (Map) obj2;
            Pair pair = (Pair) map.get(appId);
            if (pair != null) {
                m48350vf(c9630z, pair.second, obj);
            }
        } else {
            map = new HashMap();
            mapM48353vf.put(str, map);
        }
        map.put(appId, new Pair(function, obj));
    }

    /* JADX INFO: renamed from: vf */
    public void m48355vf(C9630z c9630z, C9627vf c9627vf) {
        Map map;
        Pair<Function, Object> pairM48364vf;
        Map<String, Object> mapM48353vf = m48353vf();
        if (mapM48353vf == null) {
            return;
        }
        String str = c9630z.f43264w;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Object obj = mapM48353vf.get(str);
        if (!c9630z.f43261mj) {
            if (obj instanceof Pair) {
                Pair pair = (Pair) obj;
                int iM40749vf = C8764vf.m40749vf((Function) pair.first, c9630z.f43264w);
                if (iM40749vf >= c9630z.f43262t || (pairM48364vf = c9627vf.m46099t().m48364vf(c9630z, null, false)) == null) {
                    return;
                }
                m48350vf(c9630z, pair.second, pairM48364vf.second);
                mapM48353vf.put(str, pairM48364vf);
                InterfaceC9621g interfaceC9621g = this.f45118a;
                if (interfaceC9621g != null) {
                    interfaceC9621g.mo46084a(str, pair.second, pairM48364vf.second, iM40749vf, c9630z.f43262t);
                }
                c9627vf.m46096dt().m48360vf(c9630z, null, pairM48364vf.second, (Function) pairM48364vf.first, true);
                return;
            }
            return;
        }
        if (!(obj instanceof Map) || (map = (Map) obj) == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : new ArrayList(map.entrySet())) {
            Pair pair2 = (Pair) entry.getValue();
            int iM40749vf2 = C8764vf.m40749vf((Function) pair2.first, c9630z.f43264w);
            if (iM40749vf2 < c9630z.f43262t) {
                C10016vf c10016vfM46099t = c9627vf.m46099t();
                InterfaceC9827vf interfaceC9827vfM46100vf = c9627vf.m46100vf((String) entry.getKey());
                Pair<Function, Object> pairM48364vf2 = c10016vfM46099t.m48364vf(c9630z, interfaceC9827vfM46100vf, false);
                if (pairM48364vf2 != null) {
                    m48350vf(c9630z, pair2.second, pairM48364vf2.second);
                    map.put(entry.getKey(), pairM48364vf2);
                    InterfaceC9621g interfaceC9621g2 = this.f45118a;
                    if (interfaceC9621g2 != null) {
                        interfaceC9621g2.mo46084a(c9630z.f43264w, pair2.second, pairM48364vf2.second, iM40749vf2, c9630z.f43262t);
                    }
                    c9627vf.m46096dt().m48360vf(c9630z, interfaceC9827vfM46100vf, pairM48364vf2.second, (Function) pairM48364vf2.first, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48350vf(C9630z c9630z, Object obj, Object obj2) {
        Object objM48349vf;
        int[] iArr = c9630z.f43265y;
        if (iArr == null || iArr.length <= 0 || (objM48349vf = m48349vf((Function) obj)) == null) {
            return;
        }
        m48351vf((Function) obj2, objM48349vf);
    }

    /* JADX INFO: renamed from: vf */
    private void m48351vf(Function function, Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, -3);
        sparseArray.put(1, obj);
        function.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    private Object m48349vf(Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, -2);
        return function.apply(sparseArray);
    }
}
