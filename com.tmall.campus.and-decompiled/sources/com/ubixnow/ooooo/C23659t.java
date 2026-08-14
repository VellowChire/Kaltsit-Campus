package com.ubixnow.ooooo;

import com.ubixnow.ooooo.C23660u;
import com.ubixnow.ooooo.InterfaceRunnableC23658s;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubixnow.ooooo.t */
/* JADX INFO: compiled from: TaskManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class C23659t {
    private HashMap<String, InterfaceRunnableC23658s> OooO00o = new HashMap<>();
    private C23660u.OooO0O0 OooO0O0 = C23660u.OooO00o(hashCode() + "");

    public synchronized void OooO00o(InterfaceRunnableC23658s interfaceRunnableC23658s) {
        try {
            if (interfaceRunnableC23658s.OooO00o() == InterfaceRunnableC23658s.OooO00o.REPLACE_OLD) {
                this.OooO0O0.OooO00o(this.OooO00o.put(interfaceRunnableC23658s.getName(), interfaceRunnableC23658s));
            }
            this.OooO0O0.OooO0OO(interfaceRunnableC23658s);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void OooO00o() {
        this.OooO0O0.OooO00o();
        this.OooO00o.clear();
    }
}
