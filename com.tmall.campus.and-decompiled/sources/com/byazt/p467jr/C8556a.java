package com.byazt.p467jr;

import android.util.SparseArray;
import android.view.View;
import com.byazt.p505ln.C8826qa;
import com.byazt.p523mj.AbstractC8949a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 509, 63})
public class C8556a extends AbstractC8562t {
    public C8556a(AbstractC8949a abstractC8949a, Function<SparseArray<Object>, Object> function) {
        super(abstractC8949a, function);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public View getAdView() {
        return getView();
    }

    public View getView() {
        try {
            if (((AbstractC8562t) this).f37719g != null) {
                Object objApply = ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(8113).m43890vf(View.class).m43887a());
                if (objApply instanceof View) {
                    return (View) objApply;
                }
                return null;
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return null;
    }
}
