package com.smartdigimkt.p1314e;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1345j.AbstractC18088b;
import com.smartdigimkt.p1345j.AbstractC18089c;
import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.e.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17730b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18411a f65624a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18074c f65625b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f65626c;

    public RunnableC17730b(InterfaceC18411a interfaceC18411a, AbstractC18074c abstractC18074c, Context context) {
        this.f65624a = interfaceC18411a;
        this.f65625b = abstractC18074c;
        this.f65626c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC18411a interfaceC18411a = this.f65624a;
        if (interfaceC18411a == null) {
            return;
        }
        if (this.f65625b == null) {
            interfaceC18411a.mo77394a(false);
            return;
        }
        C17839u c17839uM76803a = C17839u.m76803a(this.f65626c);
        AbstractC18074c abstractC18074c = this.f65625b;
        c17839uM76803a.getClass();
        String strM78317a = AbstractC19246j.m78317a(abstractC18074c);
        ConcurrentHashMap concurrentHashMap = c17839uM76803a.f65986c;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(strM78317a)) {
            this.f65624a.mo77394a(true);
        } else if (AbstractC18088b.m77173b(this.f65626c, this.f65625b.f66781m)) {
            this.f65624a.mo77394a(true);
        } else {
            String strM77178a = AbstractC18089c.m77178a(AbstractC19246j.m78317a(this.f65625b));
            C19202e.m78157a().m78162a(new RunnableC17729a(this, TextUtils.isEmpty(strM77178a) ? false : new File(strM77178a).exists()));
        }
    }
}
