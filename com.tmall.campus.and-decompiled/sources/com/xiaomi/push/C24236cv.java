package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.cv */
/* JADX INFO: loaded from: classes8.dex */
public class C24236cv extends C24230cp {

    /* JADX INFO: renamed from: a */
    public C24230cp f76265a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24234ct f76266a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24230cp f76267b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24236cv(C24234ct c24234ct, String str, C24230cp c24230cp) {
        super(str);
        this.f76266a = c24234ct;
        this.f76267b = c24230cp;
        this.f76265a = c24230cp;
        ((C24230cp) this).f76236b = ((C24230cp) this).f76236b;
        if (c24230cp != null) {
            this.f76240f = c24230cp.f76240f;
        }
    }

    @Override // com.xiaomi.push.C24230cp
    /* JADX INFO: renamed from: a */
    public synchronized ArrayList<String> mo84314a(boolean z) {
        ArrayList<String> arrayList;
        try {
            arrayList = new ArrayList<>();
            C24230cp c24230cp = this.f76265a;
            if (c24230cp != null) {
                arrayList.addAll(c24230cp.mo84314a(true));
            }
            Map<String, C24230cp> map = C24234ct.f76253b;
            synchronized (map) {
                try {
                    C24230cp c24230cp2 = map.get(((C24230cp) this).f76236b);
                    if (c24230cp2 != null) {
                        for (String str : c24230cp2.mo84314a(true)) {
                            if (arrayList.indexOf(str) == -1) {
                                arrayList.add(str);
                            }
                        }
                        arrayList.remove(((C24230cp) this).f76236b);
                        arrayList.add(((C24230cp) this).f76236b);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.C24230cp
    /* JADX INFO: renamed from: a */
    public synchronized void mo84323a(String str, C24229co c24229co) {
        C24230cp c24230cp = this.f76265a;
        if (c24230cp != null) {
            c24230cp.mo84323a(str, c24229co);
        }
    }

    @Override // com.xiaomi.push.C24230cp
    /* JADX INFO: renamed from: b */
    public boolean mo84330b() {
        return false;
    }
}
