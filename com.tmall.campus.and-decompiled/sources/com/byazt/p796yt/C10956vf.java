package com.byazt.p796yt;

import android.util.SparseArray;
import com.byazt.p364fe.C7765vf;
import com.byazt.p423hv.C8169t;
import com.byazt.p423hv.C8170vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yt.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 986, 16})
public class C10956vf {

    /* JADX INFO: renamed from: a */
    public C7765vf f50080a;

    /* JADX INFO: renamed from: t */
    public C8170vf f50081t;

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f50082vf;

    /* JADX INFO: renamed from: vf */
    public static C10956vf m53534vf(PluginValueSet pluginValueSet) {
        return new C10956vf(pluginValueSet);
    }

    private C10956vf(PluginValueSet pluginValueSet) {
        this.f50082vf = pluginValueSet;
        if (pluginValueSet != null) {
            C7765vf c7765vf = new C7765vf(pluginValueSet.sparseArray());
            this.f50080a = c7765vf;
            this.f50081t = c7765vf.m34174lg();
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m53558vf() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34176qa();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public PluginValueSet m53535a() {
        return this.f50082vf;
    }

    /* JADX INFO: renamed from: t */
    public Function<SparseArray<Object>, Object> m53555t() {
        PluginValueSet pluginValueSet = this.f50082vf;
        if (pluginValueSet != null) {
            return (Function) pluginValueSet.objectValue(15, Function.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m53539dt() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34180y();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public String m53544i() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34178vf();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public String m53559w() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34164a();
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m53550mj() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34177t();
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public String m53561y() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34166dt();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public String m53542g() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34170i();
        }
        return null;
    }

    /* JADX INFO: renamed from: fo */
    public int m53541fo() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34179w();
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public boolean m53563z() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34175mj();
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean m53547l() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34167fo();
        }
        return false;
    }

    /* JADX INFO: renamed from: ju */
    public int[] m53546ju() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34168g();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public Map<String, Object> m53543h() {
        C7765vf c7765vf = this.f50080a;
        if (c7765vf != null) {
            return c7765vf.m34165cz();
        }
        return null;
    }

    /* JADX INFO: renamed from: lg */
    public String m53548lg() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37007vf();
        }
        return null;
    }

    /* JADX INFO: renamed from: qa */
    public boolean m53554qa() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37000a();
        }
        return false;
    }

    /* JADX INFO: renamed from: cz */
    public C8169t m53538cz() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37006t();
        }
        return null;
    }

    /* JADX INFO: renamed from: jq */
    public Map<String, Object> m53545jq() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37001dt();
        }
        return null;
    }

    /* JADX INFO: renamed from: tn */
    public boolean m53557tn() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37004i();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m53536c() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37008w();
        }
        return null;
    }

    /* JADX INFO: renamed from: ot */
    public String m53551ot() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37005mj();
        }
        return "";
    }

    /* JADX INFO: renamed from: cp */
    public boolean m53537cp() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37009y();
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public boolean m53552p() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37003g();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m53540e() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null) {
            return c8170vf.m37002fo();
        }
        return false;
    }

    /* JADX INFO: renamed from: pw */
    public Function<SparseArray<Object>, Object> m53553pw() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null && c8170vf.m37001dt() != null) {
            Object obj = this.f50081t.m37001dt().get("qa_config_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ww */
    public Function<SparseArray<Object>, Object> m53560ww() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null && c8170vf.m37001dt() != null) {
            Object obj = this.f50081t.m37001dt().get("qa_event_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: td */
    public Function<SparseArray<Object>, Object> m53556td() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null && c8170vf.m37001dt() != null) {
            Object obj = this.f50081t.m37001dt().get("qa_onetap_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: yz */
    public Function<SparseArray<Object>, Object> m53562yz() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null && c8170vf.m37001dt() != null) {
            Object obj = this.f50081t.m37001dt().get("qa_preview_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: mg */
    public Function<SparseArray<Object>, Object> m53549mg() {
        C8170vf c8170vf = this.f50081t;
        if (c8170vf != null && c8170vf.m37001dt() != null) {
            Object obj = this.f50081t.m37001dt().get("qa_common_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }
}
