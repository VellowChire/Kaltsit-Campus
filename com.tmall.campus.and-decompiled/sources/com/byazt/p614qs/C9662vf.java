package com.byazt.p614qs;

import android.util.Pair;
import android.util.SparseArray;
import com.byazt.lag.C8764vf;
import com.byazt.p610qo.C9627vf;
import com.byazt.p610qo.C9630z;
import com.byazt.p610qo.InterfaceC9621g;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2024, 16})
public class C9662vf {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9621g f43323vf;

    public C9662vf(InterfaceC9621g interfaceC9621g) {
        this.f43323vf = interfaceC9621g;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m46181vf(C9630z c9630z, Function function) {
        int iM40749vf = C8764vf.m40749vf(function, c9630z.f43264w);
        if (iM40749vf <= c9630z.f43262t) {
            return false;
        }
        c9630z.m46120a(iM40749vf);
        c9630z.m46128vf(function);
        InterfaceC9621g interfaceC9621g = this.f43323vf;
        if (interfaceC9621g == null) {
            return true;
        }
        interfaceC9621g.mo46090vf(c9630z.f43264w, function, c9630z.f43262t, iM40749vf);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m46180vf(C9630z c9630z, C9627vf c9627vf, Function function) {
        if (c9630z.m46129w()) {
            if (!c9630z.f43261mj) {
                Object objM46121dt = c9630z.m46121dt();
                if (objM46121dt != null) {
                    m46177vf(c9630z, null, objM46121dt, c9627vf);
                    return;
                }
                return;
            }
            for (Map.Entry<InterfaceC9827vf, Object> entry : c9630z.m46123t().entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    m46177vf(c9630z, entry.getKey(), value, c9627vf);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m46177vf(C9630z c9630z, InterfaceC9827vf interfaceC9827vf, Object obj, C9627vf c9627vf) {
        int iM40749vf;
        Object obj2;
        Pair<Function, Object> pairM48352vf = c9627vf.m46097i().m48352vf(c9630z, interfaceC9827vf);
        if (pairM48352vf != null && (iM40749vf = C8764vf.m40749vf((Function) pairM48352vf.first, c9630z.f43264w)) > c9630z.m46124vf() && (obj2 = pairM48352vf.second) != null && (obj instanceof Function) && (obj2 instanceof Function)) {
            Function function = (Function) obj;
            Function function2 = (Function) obj2;
            if (function.getClass().getClassLoader() == function2.getClass().getClassLoader()) {
                if (this.f43323vf != null) {
                    this.f43323vf.mo46087vf(c9630z, 3, "source:" + obj + " target:" + function2 + " classloader:" + function.getClass().getClassLoader() + " target classloader:" + function2.getClass().getClassLoader(), (Throwable) null);
                    return;
                }
                return;
            }
            m46178vf(function, function2);
            c9630z.m46126vf(iM40749vf);
            InterfaceC9621g interfaceC9621g = this.f43323vf;
            if (interfaceC9621g != null) {
                interfaceC9621g.mo46091vf(c9630z.f43264w, obj, pairM48352vf.second, c9630z.f43262t, c9630z.m46122i());
            }
            m46179vf(function, c9630z);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m46179vf(Function function, C9630z c9630z) {
        Function functionM40746a = C8764vf.m40746a(function);
        if (functionM40746a == null) {
            InterfaceC9621g interfaceC9621g = this.f43323vf;
            if (interfaceC9621g != null) {
                interfaceC9621g.mo46086vf(2, "get origin service impl failed:" + c9630z.f43264w, (Throwable) null);
            }
            return false;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, -1);
        functionM40746a.apply(sparseArray);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private void m46178vf(Function function, Function function2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, -4);
        sparseArray.put(1, function2);
        function.apply(sparseArray);
    }
}
