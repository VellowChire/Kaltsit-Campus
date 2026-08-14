package com.smartdigimkt.p1353k1;

import android.content.Context;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18080i;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.k1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18143b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18075d f67423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f67424b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f67425c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18074c f67426d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18144c f67427e;

    public RunnableC18143b(C18144c c18144c, C18080i c18080i, String str, Context context, AbstractC18074c abstractC18074c) {
        this.f67427e = c18144c;
        this.f67423a = c18080i;
        this.f67424b = str;
        this.f67425c = context;
        this.f67426d = abstractC18074c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f67427e.f67430b) {
            C18080i c18080i = (C18080i) this.f67423a;
            ArrayList arrayList = (ArrayList) this.f67427e.f67429a.get(this.f67424b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(AbstractC19261y.m78366b(this.f67425c, "sdm_adx_rpown_offerid_impression", this.f67424b));
                    if (jSONArray.length() > 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(jSONArray.optString(i));
                        }
                    }
                } catch (Exception unused) {
                }
                this.f67427e.f67429a.put(this.f67424b, arrayList);
            }
            if (arrayList.size() >= c18080i.f67017Z1) {
                arrayList.remove(arrayList.size() - 1);
            }
            arrayList.add(0, this.f67426d.f66765a);
            AbstractC19261y.m78365a(this.f67425c, "sdm_adx_rpown_offerid_impression", this.f67424b, new JSONArray((Collection<?>) arrayList).toString());
        }
    }
}
