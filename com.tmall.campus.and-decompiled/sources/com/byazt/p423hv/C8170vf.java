package com.byazt.p423hv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1473, 16})
public class C8170vf {

    /* JADX INFO: renamed from: vf */
    public final PluginValueSet f35623vf;

    public C8170vf(SparseArray<Object> sparseArray) {
        this.f35623vf = C7715vf.m33671vf(sparseArray).m33673a();
    }

    /* JADX INFO: renamed from: vf */
    public String m37007vf() {
        return (String) this.f35623vf.objectValue(264101, String.class);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37000a() {
        return this.f35623vf.booleanValue(264102);
    }

    /* JADX INFO: renamed from: t */
    public C8169t m37006t() {
        SparseArray sparseArray = (SparseArray) this.f35623vf.objectValue(264103, SparseArray.class);
        if (sparseArray == null) {
            return null;
        }
        return new C8169t(sparseArray);
    }

    /* JADX INFO: renamed from: dt */
    public Map<String, Object> m37001dt() {
        return (Map) this.f35623vf.objectValue(264104, Map.class);
    }

    /* JADX INFO: renamed from: i */
    public boolean m37004i() {
        return this.f35623vf.booleanValue(264105);
    }

    /* JADX INFO: renamed from: w */
    public JSONObject m37008w() {
        return (JSONObject) this.f35623vf.objectValue(264106, JSONObject.class);
    }

    /* JADX INFO: renamed from: mj */
    public String m37005mj() {
        return (String) this.f35623vf.objectValue(264107, String.class);
    }

    /* JADX INFO: renamed from: y */
    public boolean m37009y() {
        return this.f35623vf.booleanValue(264108);
    }

    /* JADX INFO: renamed from: g */
    public boolean m37003g() {
        return this.f35623vf.booleanValue(264109);
    }

    /* JADX INFO: renamed from: fo */
    public boolean m37002fo() {
        return this.f35623vf.booleanValue(264110);
    }

    /* JADX INFO: renamed from: z */
    public String m37010z() {
        return (String) this.f35623vf.objectValue(264111, String.class);
    }
}
