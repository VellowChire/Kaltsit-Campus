package com.byazt.ezw;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ezw.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 738, 15})
public class C7730t {

    /* JADX INFO: renamed from: a */
    public InterfaceC7728a f32982a;

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f32983vf;

    /* JADX INFO: renamed from: vf */
    public void m33760vf(InterfaceC7728a interfaceC7728a) {
        this.f32982a = interfaceC7728a;
    }

    public C7730t(Function<SparseArray<Object>, Object> function) {
        this.f32983vf = function;
    }

    /* JADX INFO: renamed from: vf */
    public void m33759vf(int i, SparseArray<Object> sparseArray) {
        SparseArray<Object> sparseArrayM43887a;
        InterfaceC7728a interfaceC7728a;
        if (C7715vf.m33671vf(sparseArray).m33673a().booleanValue(-999903) && i == 8001 && (interfaceC7728a = this.f32982a) != null) {
            interfaceC7728a.mo26915vf(true);
        } else if (this.f32983vf != null) {
            if (C11189dt.m54926vf(C9414td.f41929dt)) {
                sparseArrayM43887a = C9289dt.m43886vf(sparseArray).m43888vf(i).m43890vf(Void.class).m43887a();
            } else {
                sparseArrayM43887a = C9289dt.m43885vf().m43888vf(i).m43890vf(Void.class).m43889vf(-99999979, sparseArray).m43887a();
            }
            this.f32983vf.apply(sparseArrayM43887a);
        }
    }
}
