package com.smartdigimkt.p1419v;

import android.content.Context;
import android.content.IntentFilter;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1325f3.C17867c;
import com.smartdigimkt.p1325f3.C17868d;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v.d0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C19054d0 {

    /* JADX INFO: renamed from: d */
    public static volatile C19054d0 f70254d;

    /* JADX INFO: renamed from: a */
    public final Context f70255a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f70256b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public C19052c0 f70257c;

    public C19054d0(Context context) {
        this.f70255a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C19054d0 m77966a(Context context) {
        if (f70254d == null) {
            synchronized (C19054d0.class) {
                try {
                    if (f70254d == null) {
                        f70254d = new C19054d0(context);
                    }
                } finally {
                }
            }
        }
        return f70254d;
    }

    /* JADX INFO: renamed from: b */
    public final void m77969b() {
        if (this.f70257c != null) {
            C17868d c17868dM76841a = C17868d.m76841a(this.f70255a);
            C19052c0 c19052c0 = this.f70257c;
            synchronized (c17868dM76841a.f66073b) {
                try {
                    ArrayList arrayList = (ArrayList) c17868dM76841a.f66073b.remove(c19052c0);
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            C17867c c17867c = (C17867c) arrayList.get(size);
                            c17867c.f66069d = true;
                            for (int i = 0; i < c17867c.f66066a.countActions(); i++) {
                                String action = c17867c.f66066a.getAction(i);
                                ArrayList arrayList2 = (ArrayList) c17868dM76841a.f66074c.get(action);
                                if (arrayList2 != null) {
                                    for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                        C17867c c17867c2 = (C17867c) arrayList2.get(size2);
                                        if (c17867c2.f66067b == c19052c0) {
                                            c17867c2.f66069d = true;
                                            arrayList2.remove(size2);
                                        }
                                    }
                                    if (arrayList2.size() <= 0) {
                                        c17868dM76841a.f66074c.remove(action);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f70257c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77968a() {
        if (this.f70255a != null && this.f70257c == null) {
            this.f70257c = new C19052c0();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("at_offer_action_1");
            intentFilter.addAction("at_offer_action_2");
            intentFilter.addAction("at_offer_action_3");
            intentFilter.addAction("at_offer_action_4");
            intentFilter.addAction("at_offer_action_5");
            C17868d c17868dM76841a = C17868d.m76841a(this.f70255a);
            C19052c0 c19052c0 = this.f70257c;
            synchronized (c17868dM76841a.f66073b) {
                try {
                    C17867c c17867c = new C17867c(intentFilter, c19052c0);
                    ArrayList arrayList = (ArrayList) c17868dM76841a.f66073b.get(c19052c0);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                        c17868dM76841a.f66073b.put(c19052c0, arrayList);
                    }
                    arrayList.add(c17867c);
                    for (int i = 0; i < intentFilter.countActions(); i++) {
                        String action = intentFilter.getAction(i);
                        ArrayList arrayList2 = (ArrayList) c17868dM76841a.f66074c.get(action);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(1);
                            c17868dM76841a.f66074c.put(action, arrayList2);
                        }
                        arrayList2.add(c17867c);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77967a(AbstractC18074c abstractC18074c, C17639l c17639l) {
        AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
        if (abstractC18075d == null || abstractC18075d.f66827K1 != 1) {
            return;
        }
        if (c17639l.f65420i == null) {
            c17639l.f65420i = new C17629b();
        }
        c17639l.f65420i.f65382c = 1001;
        AbstractC19070p.m77974a(9, abstractC18074c, c17639l);
    }
}
