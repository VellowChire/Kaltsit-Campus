package com.smartdigimkt.p1327g;

import android.database.Cursor;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.C18076e;
import com.smartdigimkt.p1345j.AbstractC18088b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.g.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17882h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17889o f66105a;

    public RunnableC17882h(C17889o c17889o) {
        this.f66105a = c17889o;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        Cursor cursorQuery;
        int i;
        ArrayList arrayList2;
        C17983g c17983g = this.f66105a.f66122b;
        synchronized (c17983g) {
            arrayList = new ArrayList();
            try {
                cursorQuery = c17983g.m76953a().query(C4582g.a.f12049a, null, "status = 5 AND is_upload_installed_agentevent != 1 AND download_end_timestamp >= " + (System.currentTimeMillis() - 604800000), null, null, null, C4582g.a.f12070v);
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(C17983g.m76964a(cursorQuery));
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.getMessage();
                            if (cursorQuery != null) {
                            }
                            if (arrayList.size() != 0) {
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
            cursorQuery.close();
        }
        if (arrayList.size() != 0) {
            return;
        }
        arrayList.size();
        String packageName = this.f66105a.f66121a.getPackageName();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            C18076e c18076e = (C18076e) arrayList.get(i2);
            if (AbstractC18088b.m77173b(this.f66105a.f66121a, c18076e.f66967f)) {
                boolean zEquals = TextUtils.equals(packageName, AbstractC18088b.m77172a(this.f66105a.f66121a, c18076e.f66967f));
                String str = c18076e.f66964c;
                String str2 = c18076e.f66956H;
                String str3 = c18076e.f66958J;
                String str4 = c18076e.f66957I;
                String str5 = c18076e.f66982u;
                String str6 = c18076e.f66965d;
                String str7 = c18076e.f66967f;
                long jCurrentTimeMillis = 0;
                if (c18076e.f66949A > 0) {
                    i = i2;
                    arrayList2 = arrayList;
                    jCurrentTimeMillis = System.currentTimeMillis() - c18076e.f66949A;
                } else {
                    i = i2;
                    arrayList2 = arrayList;
                }
                int i3 = zEquals ? 2 : 3;
                C18240c c18240c = new C18240c(null, null);
                c18240c.f67763a = "1004713";
                c18240c.f67764b = str;
                c18240c.f67765c = str2;
                c18240c.f67774l = str3;
                c18240c.f67775m = str4;
                c18240c.f67776n = str5;
                c18240c.f67777o = str6;
                c18240c.f67778p = str7;
                c18240c.f67779q = String.valueOf(jCurrentTimeMillis);
                c18240c.f67780r = String.valueOf(2);
                c18240c.f67781s = String.valueOf(i3);
                AbstractC19029h.m77931a(c18240c);
                c18076e.f66951C = 1;
                this.f66105a.f66122b.m76966a(c18076e);
            } else {
                i = i2;
                arrayList2 = arrayList;
            }
            i2 = i + 1;
            arrayList = arrayList2;
        }
    }
}
