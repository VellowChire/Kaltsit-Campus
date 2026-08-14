package com.anythink.core.common.p121h;

import com.anythink.core.common.p121h.C4657cb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4668j {

    /* JADX INFO: renamed from: a */
    protected List<C4655c> f13264a;

    /* JADX INFO: renamed from: b */
    protected C4655c f13265b;

    /* JADX INFO: renamed from: c */
    protected boolean f13266c;

    /* JADX INFO: renamed from: a */
    public final C4655c m10037a() {
        List<C4655c> list = this.f13264a;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f13264a.get(0);
    }

    /* JADX INFO: renamed from: b */
    public final C4655c m10038b() {
        List<C4655c> list = this.f13264a;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f13264a.get(r0.size() - 1);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10039c() {
        return this.f13266c;
    }

    /* JADX INFO: renamed from: d */
    public final int m10040d() {
        List<C4655c> list = this.f13264a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final C4655c m10041e() {
        return this.f13265b;
    }

    /* JADX INFO: renamed from: f */
    public final List<C4657cb.a> m10042f() {
        List<C4655c> list = this.f13264a;
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C4655c> it = this.f13264a.iterator();
        while (it.hasNext()) {
            C4652bx unitGroupInfo = it.next().m9859e().getUnitGroupInfo();
            arrayList.add(new C4657cb.a(unitGroupInfo, unitGroupInfo.m9612Y()));
        }
        return arrayList;
    }
}
