package com.byazt.p750wq;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wbk.C10406dt;
import com.byazt.wbk.InterfaceC10408t;
import com.byazt.wbk.InterfaceC10409vf;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wq.vf */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 989, 16})
public class C10503vf implements InterfaceC10409vf, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            return getAdnStatusMap();
        }
        if (iIntValue == 2) {
            return Boolean.valueOf(getAndUpdateInitStatus((String) sparseArray.get(1)));
        }
        if (iIntValue == 3) {
            InterfaceC10408t dexPluginStrategy = getDexPluginStrategy((String) sparseArray.get(1));
            return dexPluginStrategy != null ? new C10406dt(dexPluginStrategy) : dexPluginStrategy;
        }
        if (iIntValue != 4) {
            return null;
        }
        return getAdnKeySet();
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public Map<String, Map<String, Object>> getAdnStatusMap() {
        return C10499a.m51407vf();
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public boolean getAndUpdateInitStatus(String str) {
        return C10499a.m51408vf(str);
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public InterfaceC10408t getDexPluginStrategy(String str) {
        return C10500dt.m51409vf(str);
    }

    @Override // com.byazt.wbk.InterfaceC10409vf
    public Set<String> getAdnKeySet() {
        return C10500dt.m51410vf();
    }
}
