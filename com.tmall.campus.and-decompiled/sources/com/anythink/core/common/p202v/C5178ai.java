package com.anythink.core.common.p202v;

import android.text.TextUtils;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4653by;
import com.anythink.core.common.p121h.C4657cb;
import com.anythink.core.p109c.C4517f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.v.ai */
/* JADX INFO: loaded from: classes2.dex */
public final class C5178ai {
    /* JADX INFO: renamed from: a */
    public static boolean m14350a(List<C4652bx> list) {
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C4652bx c4652bx = list.get(i);
                if (c4652bx != null && c4652bx.m9691av()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14349a(C4652bx c4652bx) {
        return c4652bx.m9795n() == 15 && !c4652bx.m9827w();
    }

    /* JADX INFO: renamed from: a */
    public static List<C4657cb.a> m14348a(String str, C4652bx c4652bx) {
        C4653by c4653byM7792a;
        if (c4652bx == null || (c4653byM7792a = C4520a.m7776a().m7792a(str, c4652bx)) == null) {
            return null;
        }
        List<C4657cb.a> listM10042f = c4653byM7792a.m9836a((C4605ad) null).m10042f();
        C4605ad c4605adM7762a = C4517f.m7755a().m7762a(str, c4652bx);
        if (c4605adM7762a != null && !c4605adM7762a.m8858a()) {
            if (listM10042f == null) {
                listM10042f = new ArrayList<>();
            }
            listM10042f.add(new C4657cb.a(c4652bx, c4605adM7762a));
        }
        return listM10042f;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14351b(C4652bx c4652bx) {
        return c4652bx.m9795n() == 66;
    }

    /* JADX INFO: renamed from: c */
    public static long m14352c(C4652bx c4652bx) {
        if (c4652bx == null) {
            return 0L;
        }
        if (c4652bx.m9795n() == 39 && c4652bx.m9723bk()) {
            return c4652bx.m9725bm();
        }
        return c4652bx.m9568C();
    }

    /* JADX INFO: renamed from: a */
    public static String m14347a(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
        String internalNetworkPlacementId;
        String strM9671af;
        if (aTBaseAdAdapter != null) {
            try {
                internalNetworkPlacementId = aTBaseAdAdapter.getInternalNetworkPlacementId();
            } catch (Throwable unused) {
            }
        } else {
            internalNetworkPlacementId = "";
        }
        if (!TextUtils.isEmpty(internalNetworkPlacementId)) {
            return internalNetworkPlacementId;
        }
        if (c4652bx == null) {
            strM9671af = "";
        } else {
            strM9671af = c4652bx.m9671af();
        }
        return !TextUtils.isEmpty(strM9671af) ? strM9671af : "";
    }
}
