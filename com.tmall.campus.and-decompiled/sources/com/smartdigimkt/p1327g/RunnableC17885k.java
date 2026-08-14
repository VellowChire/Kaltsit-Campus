package com.smartdigimkt.p1327g;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4582g;
import com.smartdigimkt.p1321f.C17820b;
import com.smartdigimkt.p1331g3.AbstractC17982f;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.C18076e;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.g.k */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17885k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f66112a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f66113b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17820b f66114c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17889o f66115d;

    public RunnableC17885k(C17889o c17889o, ArrayList arrayList, int i, C17820b c17820b) {
        this.f66115d = c17889o;
        this.f66112a = arrayList;
        this.f66113b = i;
        this.f66114c = c17820b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = new ArrayList();
        C17983g c17983g = this.f66115d.f66122b;
        List list = this.f66112a;
        int i2 = this.f66113b;
        synchronized (c17983g) {
            arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("status IN (");
                for (int i3 = 0; i3 < list.size(); i3++) {
                    sb.append(list.get(i3));
                    if (i3 != list.size() - 1) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                }
                sb.append(")");
                sb.append(" AND ");
                sb.append(C4582g.a.f12070v);
                sb.append(" > ");
                sb.append(System.currentTimeMillis());
                sb.append(" - ");
                sb.append(C4582g.a.f12040G);
                if (i2 > 0) {
                    sb.append(" AND ");
                    sb.append(AbstractC17982f.f66536b);
                    sb.append(" = ");
                    sb.append(i2);
                }
                cursorQuery = c17983g.m76953a().query(C4582g.a.f12049a, null, sb.toString(), null, null, null, C4582g.a.f12070v);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(C17983g.m76964a(cursorQuery));
                }
            } catch (Throwable th) {
                try {
                    th.getMessage();
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            for (i = 0; i < arrayList.size(); i++) {
                arrayList2.add(C17889o.m76848a(this.f66115d, (C18076e) arrayList.get(i)));
            }
        }
        C17820b c17820b = this.f66114c;
        if (c17820b != null) {
            c17820b.m76795a(arrayList2);
        }
    }
}
