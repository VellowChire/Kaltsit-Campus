package com.byazt.p575oy;

import android.util.SparseArray;
import com.byazt.ezw.AbstractC7731vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oy.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 73})
public class C9399i implements C11144vf.a {

    /* JADX INFO: renamed from: vf */
    public final Map<Integer, WeakReference<C11144vf.a>> f41838vf = new HashMap();

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppExit() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppStart() {
    }

    /* JADX INFO: renamed from: vf */
    public void m44649vf(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return;
        }
        function.apply(C9289dt.m43885vf().m43888vf(9).m43890vf(Boolean.class).m43889vf(0, new AbstractC7731vf() { // from class: com.byazt.oy.i.1
            @Override // com.byazt.ezw.AbstractC7731vf
            public void onAppBackground() {
                C9399i.this.onAppBackground();
            }

            @Override // com.byazt.ezw.AbstractC7731vf
            public void onAppForeground() {
                C9399i.this.onAppForeground();
            }
        }).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public void m44648vf(C11144vf.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f41838vf.put(Integer.valueOf(aVar.hashCode()), new WeakReference<>(aVar));
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppBackground() {
        Iterator<Map.Entry<Integer, WeakReference<C11144vf.a>>> it = this.f41838vf.entrySet().iterator();
        while (it.hasNext()) {
            WeakReference<C11144vf.a> value = it.next().getValue();
            if (value != null) {
                C11144vf.a aVar = value.get();
                if (aVar != null) {
                    aVar.onAppBackground();
                } else {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppForeground() {
        Iterator<Map.Entry<Integer, WeakReference<C11144vf.a>>> it = this.f41838vf.entrySet().iterator();
        while (it.hasNext()) {
            WeakReference<C11144vf.a> value = it.next().getValue();
            if (value != null) {
                C11144vf.a aVar = value.get();
                if (aVar != null) {
                    aVar.onAppForeground();
                } else {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }
}
