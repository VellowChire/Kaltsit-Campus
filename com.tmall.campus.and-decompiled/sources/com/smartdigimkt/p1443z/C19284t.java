package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.z.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C19284t {

    /* JADX INFO: renamed from: b */
    public static volatile C19284t f71092b;

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f71093a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static C19284t m78391a() {
        if (f71092b == null) {
            synchronized (C19284t.class) {
                try {
                    if (f71092b == null) {
                        f71092b = new C19284t();
                    }
                } finally {
                }
            }
        }
        return f71092b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m78393a(C19281q c19281q) {
        this.f71093a.add(c19281q);
    }

    /* JADX INFO: renamed from: a */
    public final void m78392a(int i, String str) {
        CopyOnWriteArrayList<C19281q> copyOnWriteArrayList = this.f71093a;
        if (copyOnWriteArrayList != null) {
            for (C19281q c19281q : copyOnWriteArrayList) {
                c19281q.f71077d.size();
                synchronized (c19281q) {
                    try {
                        AbstractC19283s.m78388b(i, str);
                        ArrayList arrayList = c19281q.f71077d;
                        if (arrayList != null && arrayList.contains(str) && (!c19281q.f71079f.m77075a(str) || c19281q.f71080g.f66852T <= i)) {
                            c19281q.f71077d.remove(str);
                            if (c19281q.f71079f.m77075a(str)) {
                                AbstractC19266b0.m78372a(c19281q.f71079f, c19281q.f71080g);
                            }
                            if (c19281q.f71077d.isEmpty()) {
                                c19281q.m78377a(1);
                            } else if (AbstractC19080z.m77993c(c19281q.f71079f, c19281q.f71081h)) {
                                String strMo77072a = c19281q.f71079f.f66774f;
                                if (TextUtils.equals(String.valueOf(c19281q.f71081h.f66605r.f66871a), "2")) {
                                    strMo77072a = c19281q.f71079f.mo77072a(c19281q.f71080g);
                                }
                                if (c19281q.f71079f.m77075a(str) && !TextUtils.isEmpty(strMo77072a)) {
                                    c19281q.f71077d.remove(strMo77072a);
                                    if (c19281q.f71077d.isEmpty()) {
                                        c19281q.m78377a(1);
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public final void m78394a(String str, C17633f c17633f) {
        CopyOnWriteArrayList<C19281q> copyOnWriteArrayList = this.f71093a;
        if (copyOnWriteArrayList != null) {
            for (C19281q c19281q : copyOnWriteArrayList) {
                c19281q.f71077d.size();
                c17633f.m76608a();
                synchronized (c19281q) {
                    byte b = -1;
                    try {
                        AbstractC19283s.m78388b(-1, str);
                        ArrayList arrayList = c19281q.f71077d;
                        if (arrayList != null) {
                            arrayList.remove(str);
                        }
                        if (c19281q.f71079f.m77075a(str) && AbstractC19080z.m77993c(c19281q.f71079f, c19281q.f71081h)) {
                            AbstractC19029h.m77915a(c19281q.f71081h, c19281q.f71079f, 1, c17633f.m76608a());
                        }
                        String strValueOf = String.valueOf(c19281q.f71081h.f66605r.f66871a);
                        switch (strValueOf.hashCode()) {
                            case 48:
                                if (strValueOf.equals("0")) {
                                    b = 2;
                                }
                                break;
                            case 49:
                                if (strValueOf.equals("1")) {
                                    b = 0;
                                }
                                break;
                            case 50:
                                if (strValueOf.equals("2")) {
                                    b = 4;
                                }
                                break;
                            case 51:
                                if (strValueOf.equals("3")) {
                                    b = 1;
                                }
                                break;
                            case 52:
                                if (strValueOf.equals("4")) {
                                    b = 3;
                                }
                                break;
                        }
                        if (b == 0 || b == 1) {
                            c19281q.m78378a(c17633f);
                        } else if (b == 2) {
                            c19281q.m78377a(1);
                        } else if (b == 3 || b == 4) {
                            String strMo77072a = c19281q.f71079f.f66774f;
                            if (TextUtils.equals(String.valueOf(c19281q.f71081h.f66605r.f66871a), "2")) {
                                strMo77072a = c19281q.f71079f.mo77072a(c19281q.f71080g);
                            }
                            if (!c19281q.f71079f.m77075a(str) && (TextUtils.isEmpty(strMo77072a) || !TextUtils.equals(strMo77072a, str))) {
                                c19281q.m78378a(c17633f);
                            }
                            if (TextUtils.isEmpty(strMo77072a)) {
                                c19281q.m78378a(c17633f);
                            } else if (c19281q.f71079f.m77075a(str) && c19281q.f71077d.size() == 0) {
                                c19281q.m78377a(1);
                            } else {
                                ArrayList arrayList2 = c19281q.f71077d;
                                if (arrayList2 == null || (!arrayList2.contains(c19281q.f71079f.f66777i) && !c19281q.f71077d.contains(c19281q.f71079f.f66774f))) {
                                    c19281q.m78378a(c17633f);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
    }
}
