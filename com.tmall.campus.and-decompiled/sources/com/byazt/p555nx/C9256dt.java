package com.byazt.p555nx;

import android.app.Application;
import android.util.SparseArray;
import com.byazt.mrm.C8985t;
import com.byazt.p313cv.C7434vf;
import com.byazt.p531mw.Stub_SingleTask_Activity_T;
import com.byazt.p531mw.Stub_Standard_Activity;
import com.byazt.p531mw.Stub_Standard_Activity_T;
import com.byazt.p531mw.Stub_Standard_Landscape_Activity;
import com.byazt.p531mw.Stub_Standard_Portrait_Activity;
import com.byazt.p555nx.C9259vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p761xb.C10645t;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.nx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 466, 71})
public final class C9256dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public static volatile C9256dt f41070vf;

    /* JADX INFO: renamed from: a */
    public InterfaceC9258t f41071a;

    /* JADX INFO: renamed from: t */
    public final C9259vf f41072t = new C9259vf();

    private C9256dt() {
    }

    public static C9256dt instance() {
        if (f41070vf == null) {
            synchronized (C9256dt.class) {
                try {
                    if (f41070vf == null) {
                        f41070vf = new C9256dt();
                    }
                } finally {
                }
            }
        }
        return f41070vf;
    }

    public Application.ActivityLifecycleCallbacks getActivityLifecycleCallback() {
        return this.f41072t;
    }

    public void setBridgeFactory(InterfaceC9258t interfaceC9258t) {
        this.f41071a = interfaceC9258t;
    }

    /* JADX INFO: renamed from: vf */
    private Function<SparseArray<Object>, Object> m43681vf(int i) {
        if (i == 2) {
            return C8985t.instance();
        }
        if (i == 3) {
            return C10645t.instance(TTAppContextHolder.getContext());
        }
        if (i != 4) {
            return null;
        }
        return C7434vf.instance();
    }

    /* JADX INFO: renamed from: vf */
    private void m43682vf(final C9255a c9255a) {
        this.f41072t.m43686vf(new C9259vf.vf() { // from class: com.byazt.nx.dt.1
            @Override // com.byazt.p555nx.C9259vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo43680vf() {
                c9255a.mo43680vf();
            }

            @Override // com.byazt.p555nx.C9259vf.vf
            /* JADX INFO: renamed from: a */
            public void mo43679a() {
                c9255a.mo43679a();
            }
        });
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        Function<SparseArray<Object>, Object> functionMo42977vf;
        int iIntValue = ((Integer) sparseArray.get(-99999987)).intValue();
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 2:
                    return this.f41072t.m43685vf();
                case 3:
                    return TTAppContextHolder.getContext();
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    InterfaceC9258t interfaceC9258t = this.f41071a;
                    if (interfaceC9258t != null && (functionMo42977vf = interfaceC9258t.mo42977vf(4)) != null) {
                        return functionMo42977vf.apply(sparseArray);
                    }
                    return null;
                case 9:
                    Object obj = sparseArray.get(0);
                    if (obj instanceof Function) {
                        m43682vf(new C9255a((Function) obj));
                    }
                    return null;
                case 10:
                    InterfaceC9258t interfaceC9258t2 = this.f41071a;
                    return interfaceC9258t2 == null ? m43681vf(((Integer) sparseArray.get(0)).intValue()) : interfaceC9258t2.mo42977vf(((Integer) sparseArray.get(0)).intValue());
                default:
                    switch (iIntValue) {
                        case 14:
                            return this.f41072t.m43684a();
                        case 15:
                            HashMap map = new HashMap();
                            map.put("STUB_STANDARD_ACTIVITY_T", Stub_Standard_Activity_T.class.getName());
                            map.put("STUB_STANDARD_PORTRAIT_ACTIVITY_T", Stub_Standard_Portrait_Activity.class.getName());
                            map.put("STUB_STANDARD_ACTIVITY", Stub_Standard_Activity.class.getName());
                            map.put("STUB_STANDARD_LANDSCAPE_ACTIVITY", Stub_Standard_Landscape_Activity.class.getName());
                            map.put("STUB_SINGLE_TASK_ACTIVITY_T", Stub_SingleTask_Activity_T.class.getName());
                            return map;
                        case 16:
                            return TTAppContextHolder.class;
                        case 17:
                            return C9257i.m43683vf();
                        case 18:
                            InterfaceC10114vf interfaceC10114vf = (InterfaceC10114vf) ((Class) sparseArray.get(0)).getAnnotation(InterfaceC10114vf.class);
                            if (interfaceC10114vf != null) {
                                return interfaceC10114vf.m49241vf();
                            }
                            return null;
                        default:
                            return null;
                    }
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(10000, 5);
        return sparseArray2;
    }
}
