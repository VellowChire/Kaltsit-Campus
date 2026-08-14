package p007cj.mobile;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class _e0 implements _ht {

    /* JADX INFO: renamed from: _a */
    public ArrayList f785_a = new ArrayList();

    public _e0(_ht... _htVarArr) {
        for (_ht _htVar : _htVarArr) {
            this.f785_a.add(_htVar);
        }
    }

    @Override // p007cj.mobile._ht
    /* JADX INFO: renamed from: _a */
    public final boolean mo591_a(_ci _ciVar) {
        Iterator it = this.f785_a.iterator();
        while (it.hasNext()) {
            if (!((_ht) it.next()).mo591_a(_ciVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // p007cj.mobile._ht
    public final boolean start() {
        Iterator it = this.f785_a.iterator();
        while (it.hasNext()) {
            if (!((_ht) it.next()).start()) {
                return false;
            }
        }
        return true;
    }
}
