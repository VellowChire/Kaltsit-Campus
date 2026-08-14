package com.byazt.lag;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p610qo.C9619dt;
import com.byazt.p610qo.C9627vf;
import com.byazt.p610qo.C9630z;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p663su.C10013a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.lag.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1267, 16})
public class C8764vf {

    /* JADX INFO: renamed from: a */
    public final C9627vf f38885a;

    /* JADX INFO: renamed from: vf */
    public final C10013a f38886vf;

    public C8764vf(C10013a c10013a, C9627vf c9627vf) {
        this.f38886vf = c10013a;
        this.f38885a = c9627vf;
    }

    /* JADX INFO: renamed from: vf */
    public Object m40752vf(SparseArray sparseArray) {
        Object obj = sparseArray.get(0);
        if (!(obj instanceof Integer)) {
            return null;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            this.f38885a.m46109vf(true);
            return null;
        }
        if (iIntValue == 1) {
            return Boolean.valueOf(this.f38885a.m46095a());
        }
        if (iIntValue == 2) {
            return Integer.valueOf(m40747t(sparseArray));
        }
        if (iIntValue == 3) {
            return m40745a(sparseArray);
        }
        if (iIntValue != 4) {
            return null;
        }
        return Integer.valueOf(C9619dt.getInstance().getVersion());
    }

    /* JADX INFO: renamed from: a */
    private Object m40745a(SparseArray sparseArray) {
        Object obj = sparseArray.get(1);
        String str = (String) sparseArray.get(2);
        return this.f38885a.m46104vf((String) obj, !TextUtils.isEmpty(str) ? this.f38885a.m46100vf(str) : null, false);
    }

    /* JADX INFO: renamed from: t */
    private int m40747t(SparseArray sparseArray) {
        Object obj = sparseArray.get(1);
        if (!(obj instanceof String)) {
            return 0;
        }
        C9630z c9630zM48345vf = this.f38886vf.m48345vf((String) obj);
        if (c9630zM48345vf == null || !c9630zM48345vf.f43258i) {
            return -1;
        }
        return c9630zM48345vf.f43262t;
    }

    /* JADX INFO: renamed from: vf */
    public static int m40749vf(Function function, String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof Integer) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static Object m40751vf(Function function, String str, InterfaceC9827vf interfaceC9827vf) {
        if (m40748t(function) < 7500) {
            return function.apply(str);
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        if (interfaceC9827vf != null) {
            sparseArray.put(2, interfaceC9827vf.getAppId());
        }
        return function.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public static Boolean m40750vf(Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof Boolean) {
            return (Boolean) objApply;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: a */
    public static Function m40746a(Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, -5);
        return (Function) function.apply(sparseArray);
    }

    /* JADX INFO: renamed from: t */
    public static int m40748t(Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof Integer) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }
}
