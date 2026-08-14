package com.byazt.wbk;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wbk.a */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 725, 63})
public class C10405a implements InterfaceC10409vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10409vf f47326a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f47327vf;

    public C10405a(InterfaceC10409vf interfaceC10409vf) {
        this.f47326a = interfaceC10409vf;
    }

    public C10405a(Function function) {
        this.f47327vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f47326a != null ? this.f47326a : this.f47327vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f47326a = null;
            this.f47327vf = function;
        }
        return null;
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public Set getAdnKeySet() {
        if (this.f47326a != null) {
            return this.f47326a.getAdnKeySet();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (Set) this.f47327vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public Map getAdnStatusMap() {
        if (this.f47326a != null) {
            return this.f47326a.getAdnStatusMap();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (Map) this.f47327vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public boolean getAndUpdateInitStatus(String str) {
        if (this.f47326a != null) {
            return this.f47326a.getAndUpdateInitStatus(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        return ((Boolean) this.f47327vf.apply(sparseArray)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // com.byazt.wbk.InterfaceC10409vf
    public InterfaceC10408t getDexPluginStrategy(String str) {
        if (this.f47326a != null) {
            return this.f47326a.getDexPluginStrategy(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        ?? Apply = this.f47327vf.apply(sparseArray);
        ?? c10406dt = Apply;
        if (Apply != 0) {
            c10406dt = new C10406dt((Function) Apply);
        }
        return (InterfaceC10408t) c10406dt;
    }
}
