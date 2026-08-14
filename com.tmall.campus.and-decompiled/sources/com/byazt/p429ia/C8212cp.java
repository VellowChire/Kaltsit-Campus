package com.byazt.p429ia;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ia.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 193})
public class C8212cp {

    /* JADX INFO: renamed from: a */
    public final Map<String, C8225ot> f35869a;

    /* JADX INFO: renamed from: dt */
    public final Set<vf> f35870dt;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8234z f35871t;

    /* JADX INFO: renamed from: vf */
    public final Collection<String> f35872vf;

    /* JADX INFO: renamed from: com.byazt.ia.cp$vf */
    public interface vf {
    }

    /* JADX INFO: renamed from: vf */
    public C8225ot m37271vf(String str) {
        if (!this.f35872vf.contains(str) && !TextUtils.equals(str, "host")) {
            throw new IllegalArgumentException("Namespace: " + str + " not registered.");
        }
        return m37269vf(str, null);
    }

    /* JADX INFO: renamed from: vf */
    public void m37272vf(vf vfVar) {
        this.f35870dt.add(vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m37270a(vf vfVar) {
        this.f35870dt.remove(vfVar);
    }

    /* JADX INFO: renamed from: vf */
    private C8225ot m37269vf(String str, JSONObject jSONObject) {
        C8225ot c8225ot = this.f35869a.get(str);
        if (c8225ot == null) {
            C8225ot c8225ot2 = new C8225ot(str, this.f35871t.m37380t(), this.f35871t.m37381vf(), this.f35871t.m37379a(), jSONObject);
            this.f35869a.put(str, c8225ot2);
            return c8225ot2;
        }
        if (jSONObject == null) {
            return c8225ot;
        }
        c8225ot.update(jSONObject);
        return c8225ot;
    }
}
