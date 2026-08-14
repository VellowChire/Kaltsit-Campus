package com.byazt.p364fe;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p423hv.C8170vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fe.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 508, 16})
public class C7765vf {

    /* JADX INFO: renamed from: vf */
    public final PluginValueSet f33156vf;

    public C7765vf(SparseArray<Object> sparseArray) {
        this.f33156vf = C7715vf.m33671vf(sparseArray).m33673a();
    }

    /* JADX INFO: renamed from: vf */
    public String m34178vf() {
        return (String) this.f33156vf.objectValue(261001, String.class);
    }

    /* JADX INFO: renamed from: a */
    public String m34164a() {
        return (String) this.f33156vf.objectValue(261002, String.class);
    }

    /* JADX INFO: renamed from: t */
    public boolean m34177t() {
        return this.f33156vf.booleanValue(261003);
    }

    /* JADX INFO: renamed from: dt */
    public String m34166dt() {
        return (String) this.f33156vf.objectValue(261004, String.class);
    }

    /* JADX INFO: renamed from: i */
    public String m34170i() {
        return (String) this.f33156vf.objectValue(261005, String.class);
    }

    /* JADX INFO: renamed from: w */
    public int m34179w() {
        return this.f33156vf.intValue(261006);
    }

    /* JADX INFO: renamed from: mj */
    public boolean m34175mj() {
        return this.f33156vf.booleanValue(261007);
    }

    /* JADX INFO: renamed from: y */
    public boolean m34180y() {
        return this.f33156vf.booleanValue(261008);
    }

    /* JADX INFO: renamed from: g */
    public int[] m34168g() {
        return (int[]) this.f33156vf.objectValue(261009, int[].class);
    }

    /* JADX INFO: renamed from: fo */
    public boolean m34167fo() {
        return this.f33156vf.booleanValue(261011);
    }

    /* JADX INFO: renamed from: z */
    public C7763dt m34181z() {
        SparseArray sparseArray = (SparseArray) this.f33156vf.objectValue(261012, SparseArray.class);
        if (sparseArray != null) {
            return new C7763dt(sparseArray);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m34173l() {
        return this.f33156vf.intValue(261013);
    }

    /* JADX INFO: renamed from: ju */
    public int m34172ju() {
        return this.f33156vf.intValue(261014);
    }

    /* JADX INFO: renamed from: h */
    public int m34169h() {
        return this.f33156vf.intValue(261015);
    }

    /* JADX INFO: renamed from: lg */
    public C8170vf m34174lg() {
        SparseArray sparseArray = (SparseArray) this.f33156vf.objectValue(261016, SparseArray.class);
        if (sparseArray != null) {
            return new C8170vf(sparseArray);
        }
        return null;
    }

    /* JADX INFO: renamed from: qa */
    public boolean m34176qa() {
        return this.f33156vf.booleanValue(261017);
    }

    /* JADX INFO: renamed from: cz */
    public Map<String, Object> m34165cz() {
        return (Map) this.f33156vf.objectValue(261018, Map.class);
    }

    /* JADX INFO: renamed from: jq */
    public Function<SparseArray<Object>, Object> m34171jq() {
        Map<String, Object> mapM34165cz = m34165cz();
        if (mapM34165cz != null && !mapM34165cz.isEmpty()) {
            Object obj = mapM34165cz.get("qa_common_tool");
            if (obj instanceof Function) {
                return (Function) obj;
            }
        }
        return null;
    }
}
