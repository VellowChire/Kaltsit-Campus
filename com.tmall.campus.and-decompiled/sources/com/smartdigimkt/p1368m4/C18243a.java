package com.smartdigimkt.p1368m4;

import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1350j4.C18114f;
import com.smartdigimkt.p1356k4.C18148a;
import com.smartdigimkt.p1356k4.C18149b;
import com.smartdigimkt.p1356k4.C18150c;
import com.smartdigimkt.p1356k4.C18151d;
import com.smartdigimkt.p1362l4.C18192a;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1374n4.C18355j;
import com.smartdigimkt.p1435x3.AbstractRunnableC19204g;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.smartdigimkt.m4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18243a extends AbstractRunnableC19204g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f67796b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18244b f67797c;

    public C18243a(AbstractC18244b abstractC18244b, int i) {
        this.f67797c = abstractC18244b;
        this.f67796b = i;
    }

    @Override // com.smartdigimkt.p1435x3.AbstractRunnableC19204g
    /* JADX INFO: renamed from: b */
    public final void mo77300b() {
        C18114f c18114f;
        C18086d c18086dMo77198a;
        try {
            byte[] bArrMo76536h = this.f67797c.f67801d.mo76536h();
            AbstractC18244b abstractC18244b = this.f67797c;
            AbstractC18244b.m77302a(abstractC18244b, abstractC18244b.f67801d, bArrMo76536h);
            this.f67797c.getClass();
            AbstractC18244b abstractC18244b2 = this.f67797c;
            abstractC18244b2.f67805h = false;
            abstractC18244b2.f67798a = abstractC18244b2.f67801d.mo76539k();
            AbstractC18349d abstractC18349d = this.f67797c.f67801d;
            int iMo76538j = abstractC18349d != null ? abstractC18349d.mo76538j() : 2;
            boolean zM77364l = true;
            String str = ((iMo76538j == 1 || iMo76538j == 2) && iMo76538j != 2) ? "POST" : "GET";
            this.f67797c.getClass();
            AbstractC18244b abstractC18244b3 = this.f67797c;
            String str2 = abstractC18244b3.f67798a;
            InterfaceC18021b interfaceC18021b = abstractC18244b3.f67799b;
            if (interfaceC18021b != null) {
                interfaceC18021b.mo76494a(this.f67796b);
            }
            AbstractC18244b abstractC18244b4 = this.f67797c;
            if (abstractC18244b4.f67802e == null) {
                AbstractC18349d abstractC18349d2 = abstractC18244b4.f67801d;
                abstractC18244b4.f67802e = abstractC18349d2 != null ? abstractC18349d2.mo76535f() : null;
            }
            AbstractC18244b abstractC18244b5 = this.f67797c;
            C18085c c18085c = abstractC18244b5.f67802e;
            if (c18085c != null && (c18114f = abstractC18244b5.f67800c) != null && (c18086dMo77198a = c18114f.mo77198a(c18085c)) != null && c18086dMo77198a.f67099d) {
                int i = c18086dMo77198a.f67100e;
                String strValueOf = String.valueOf(i);
                if (i != 200) {
                    this.f67797c.m77306a(this.f67796b, i, "", AbstractC17996b.m77003a(strValueOf, i == 699 ? "Your App or Placement has been suspended or deleted and no longer obtains strategy." : i == 700 ? "API access restricted due to too many requests. Please reduce requests or try again later." : ""), false, false);
                    return;
                }
                AbstractC18244b abstractC18244b6 = this.f67797c;
                int i2 = this.f67796b;
                Object obj = c18086dMo77198a.f67101f;
                if (abstractC18244b6.f67805h) {
                    return;
                }
                abstractC18244b6.f67805h = true;
                InterfaceC18021b interfaceC18021b2 = abstractC18244b6.f67799b;
                if (interfaceC18021b2 != null) {
                    interfaceC18021b2.mo76495a(i2, obj);
                    return;
                }
                return;
            }
            C18192a c18192a = this.f67797c.f67803f;
            if (c18192a == null) {
                int i3 = C18148a.f67476d;
                ArrayList arrayList = new ArrayList();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                C18148a c18148a = new C18148a();
                c18148a.f67478b = 60000L;
                c18148a.f67477a = 60000L;
                if (!arrayList.isEmpty()) {
                    c18148a.f67479c.addAll(new ArrayList(arrayList));
                }
                c18192a = new C18192a(c18148a);
                this.f67797c.f67803f = c18192a;
            }
            AbstractC18244b abstractC18244b7 = this.f67797c;
            abstractC18244b7.getClass();
            try {
                AbstractC18349d abstractC18349d3 = abstractC18244b7.f67801d;
                if (abstractC18349d3 instanceof C18355j) {
                    zM77364l = ((C18355j) abstractC18349d3).m77364l();
                }
            } catch (Throwable unused) {
            }
            AbstractC18244b abstractC18244b8 = this.f67797c;
            String str3 = abstractC18244b8.f67798a;
            C18149b c18149b = new C18149b();
            c18149b.f67480a = str3;
            c18149b.f67481b = str;
            AbstractC18349d abstractC18349d4 = abstractC18244b8.f67801d;
            Map mapMo76534e = abstractC18349d4 != null ? abstractC18349d4.mo76534e() : new HashMap();
            if (mapMo76534e != null && mapMo76534e.containsKey("Content-Type")) {
            }
            c18149b.f67482c = bArrMo76536h;
            AbstractC18349d abstractC18349d5 = this.f67797c.f67801d;
            Map mapMo76534e2 = abstractC18349d5 != null ? abstractC18349d5.mo76534e() : new HashMap();
            if (mapMo76534e2 == null) {
                mapMo76534e2 = new HashMap();
            }
            if (!mapMo76534e2.containsKey(RequestParamsUtils.USER_AGENT_KEY) && C19229g.m78213f().m78221a("ua")) {
                mapMo76534e2.put(RequestParamsUtils.USER_AGENT_KEY, AbstractC19246j.m78316a());
            }
            c18149b.f67483d = mapMo76534e2;
            c18149b.f67484e = zM77364l;
            C18151d c18151dM77267a = c18192a.m77267a(new C18150c(c18149b));
            int i4 = c18151dM77267a.f67491b;
            if (i4 != 200 && i4 != 201 && i4 != 204 && !this.f67797c.mo77311b(i4)) {
                AbstractC18244b.m77303b(this.f67797c, c18151dM77267a, this.f67796b);
                return;
            }
            AbstractC18244b.m77301a(this.f67797c, c18151dM77267a, this.f67796b);
        } catch (Throwable th) {
            this.f67797c.m77305a(0, 0, th.getMessage(), AbstractC17996b.m77003a("90002", "" + th));
        }
    }
}
