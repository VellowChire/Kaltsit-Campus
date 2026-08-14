package p007cj.mobile;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class _o3 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f2224_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _ck f2225_b;

    public _o3(Context context, _ck _ckVar) {
        this.f2224_a = context;
        this.f2225_b = _ckVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ArrayList arrayList = _o4.f2226_a;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((_ep) it.next()).mo624_a(this.f2224_a, this.f2225_b);
            }
            ArrayList arrayList2 = _o4.f2226_a;
        } catch (Exception unused) {
        }
    }
}
