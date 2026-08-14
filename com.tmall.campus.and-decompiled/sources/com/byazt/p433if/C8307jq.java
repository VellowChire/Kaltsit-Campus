package com.byazt.p433if;

import android.util.Pair;
import com.byazt.p401gx.C8091y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.if.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 181})
public class C8307jq {

    /* JADX INFO: renamed from: vf */
    public boolean f36596vf = false;

    /* JADX INFO: renamed from: a */
    public final Set<Object> f36593a = new C8316vf();

    /* JADX INFO: renamed from: t */
    public final Map<String, C8091y> f36595t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public final Comparator<Pair<String, Float>> f36594dt = new Comparator<Pair<String, Float>>() { // from class: com.byazt.if.jq.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    };

    /* JADX INFO: renamed from: vf */
    public void m37981vf(boolean z) {
        this.f36596vf = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m37980vf(String str, float f) {
        if (this.f36596vf) {
            C8091y c8091y = this.f36595t.get(str);
            if (c8091y == null) {
                c8091y = new C8091y();
                this.f36595t.put(str, c8091y);
            }
            c8091y.m36334vf(f);
            if ("__container".equals(str)) {
                Iterator<Object> it = this.f36593a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }
}
