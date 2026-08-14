package com.byazt.p721vl;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vl.a */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1573, 63})
public class C10341a implements InterfaceC10342vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10342vf f46987a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f46988vf;

    public C10341a(InterfaceC10342vf interfaceC10342vf) {
        this.f46987a = interfaceC10342vf;
    }

    public C10341a(Function function) {
        this.f46988vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        this.f46987a.onSend((JSONObject) sparseArray.get(1));
        return null;
    }

    @Override // com.byazt.p721vl.InterfaceC10342vf
    public void onSend(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, jSONObject);
        this.f46988vf.apply(sparseArray);
    }
}
