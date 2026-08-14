package org.extra.tools;

import android.app.Fragment;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: org.extra.tools.c */
/* JADX INFO: loaded from: classes8.dex */
public class FragmentC25673c extends Fragment {

    /* JADX INFO: renamed from: a */
    public final Set f78524a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final Object f78525b = new Object();

    /* JADX INFO: renamed from: a */
    public void m86687a(InterfaceC25674d interfaceC25674d) {
        synchronized (this.f78525b) {
            this.f78524a.add(interfaceC25674d);
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        synchronized (this.f78525b) {
            try {
                for (InterfaceC25674d interfaceC25674d : this.f78524a) {
                    if (interfaceC25674d != null) {
                        interfaceC25674d.onResume();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
