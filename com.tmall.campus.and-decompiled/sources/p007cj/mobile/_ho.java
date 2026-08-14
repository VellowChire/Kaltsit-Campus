package p007cj.mobile;

import java.util.HashSet;
import java.util.Iterator;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ho implements _ht {

    /* JADX INFO: renamed from: _a */
    public String f1328_a;

    public _ho(String str) {
        this.f1328_a = str;
    }

    @Override // p007cj.mobile._ht
    /* JADX INFO: renamed from: _a */
    public final boolean mo591_a(_ci _ciVar) {
        HashSet hashSet = _ciVar.f538_l;
        if (hashSet == null || hashSet.size() == 0) {
            return true;
        }
        Logger.m1203d("OsVersionFilter", String.format("matchPolicyItem: %s", this.f1328_a));
        Iterator it = _ciVar.f538_l.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(this.f1328_a)) {
                return true;
            }
        }
        return false;
    }

    @Override // p007cj.mobile._ht
    public final boolean start() {
        return true;
    }
}
