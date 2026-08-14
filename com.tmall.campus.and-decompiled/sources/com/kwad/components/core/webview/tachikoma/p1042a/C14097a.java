package com.kwad.components.core.webview.tachikoma.p1042a;

import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p978b.C13598a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15254c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.InterfaceC15648g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14097a implements InterfaceC14522m {

    /* JADX INFO: renamed from: Cs */
    @Nullable
    private DialogInterface.OnDismissListener f59488Cs;
    protected final C15229b apJ;
    private int apU;
    private boolean apV;
    private final boolean apW;
    private boolean apX;
    private List<C13609d> apY;
    private boolean apZ;

    /* JADX INFO: renamed from: fl */
    @Nullable
    private InterfaceC15249a f59489fl;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m65152a(C14097a c14097a, C15252a c15252a) {
        return m65154b(c15252a);
    }

    private C14097a(@NonNull C15229b c15229b, @Nullable C13609d c13609d, @Nullable InterfaceC15249a interfaceC15249a, boolean z, int i, boolean z2, boolean z3) {
        this.apV = false;
        this.apY = new ArrayList();
        this.apV = false;
        this.apJ = c15229b;
        this.apU = 0;
        if (c13609d != null) {
            c13609d.m63298aS(1);
            this.apY.add(c13609d);
        }
        this.f59489fl = interfaceC15249a;
        this.apW = false;
        this.apZ = false;
    }

    public C14097a(@NonNull C15229b c15229b, @Nullable C13609d c13609d, @Nullable InterfaceC15249a interfaceC15249a, boolean z) {
        this(c15229b, c13609d, interfaceC15249a, false, 0, false, false);
        this.apX = true;
    }

    @Override // com.kwad.sdk.components.InterfaceC14522m
    public final Object call(@Nullable Object... objArr) {
        final C15252a c15252a = new C15252a();
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        c15252a.parseJson(new JSONObject((String) obj));
                    }
                }
            } catch (JSONException e) {
                C14994c.printStackTrace(e);
            }
        }
        if (this.apJ.m69501Pv() && c15252a.adTemplate == null) {
            return null;
        }
        if (this.apJ.bbX && !c15252a.bdi) {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.a.a.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    String strM63123B;
                    TKAdLiveShopItemInfo tKAdLiveShopItemInfo;
                    C15229b c15229b = C14097a.this.apJ;
                    if (c15229b.bbY) {
                        C15252a c15252a2 = c15252a;
                        AdTemplate adTemplate = c15252a2.adTemplate;
                        if (adTemplate != null) {
                            C14097a.this.apY.add(new C13609d(adTemplate));
                        } else if (c15252a2.creativeId >= 0) {
                            List<AdTemplate> listM69500Pu = c15229b.m69500Pu();
                            C15252a c15252a3 = c15252a;
                            adTemplate = C15136e.m69157a(listM69500Pu, c15252a3.creativeId, c15252a3.adStyle);
                        } else {
                            adTemplate = c15229b.getAdTemplate();
                            c15252a.creativeId = C15136e.m69178eY(adTemplate);
                            c15252a.adStyle = C15136e.m69163eJ(adTemplate);
                        }
                        C13609d c13609dM65161W = C14097a.this.m65161W(c15252a.creativeId);
                        if (C14097a.this.f59488Cs != null && c13609dM65161W != null) {
                            c13609dM65161W.setOnDismissListener(C14097a.this.f59488Cs);
                        }
                        if (!TextUtils.isEmpty(c15252a.f59665Rk)) {
                            try {
                                strM63123B = C13598a.m63123B(Long.parseLong(c15252a.f59665Rk));
                            } catch (Exception unused) {
                                strM63123B = c15252a.f59665Rk;
                            }
                        } else {
                            strM63123B = (adTemplate == null || (tKAdLiveShopItemInfo = adTemplate.tkLiveShopItemInfo) == null) ? null : tKAdLiveShopItemInfo.itemId;
                        }
                        C13606a.m63178a(C14097a.this.m65162a(new C13606a.a(C14097a.this.apJ.adW.getContext()).m63206aJ(adTemplate).m63229b(c13609dM65161W).m63216ap(strM63123B).m63221as(C14097a.m65152a(C14097a.this, c15252a)).m63222at(C14097a.this.apV).m63231d(C14097a.this.apJ.mReportExtData).m63210aN(c15252a.ara).m63208aL(c15252a.bdh).m63209aM(c15252a.f59666nm).m63223au(C14097a.this.apW || c15252a.needReport).m63214aR(C14097a.this.apU).m63217ap(C14097a.this.apZ).m63225aw(C14097a.this.apX).m63203aA(true).m63200a(new C13606a.b() { // from class: com.kwad.components.core.webview.tachikoma.a.a.1.1
                            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                            public final void onAdClicked() {
                                if (C14097a.this.f59489fl != null) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    if (c15252a.bdj) {
                                        return;
                                    }
                                    C14097a.this.f59489fl.mo59194a(c15252a);
                                }
                            }
                        }), c15252a, adTemplate));
                    }
                }
            });
        } else if (this.f59489fl != null) {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.a.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C14097a.this.f59489fl == null || c15252a.bdj) {
                        return;
                    }
                    C14097a.this.f59489fl.mo59194a(c15252a);
                }
            });
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: W */
    public final C13609d m65161W(long j) {
        List<C13609d> list = this.apY;
        if (list == null) {
            return null;
        }
        if (j < 0 && list.size() == 1) {
            return this.apY.get(0);
        }
        for (C13609d c13609d : this.apY) {
            if (C15136e.m69178eY(c13609d.m63317qt()) == j) {
                return c13609d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m65154b(C15252a c15252a) {
        return c15252a.ara == 1;
    }

    /* JADX INFO: renamed from: a */
    public final C13606a.a m65162a(C13606a.a aVar, C15252a c15252a, AdTemplate adTemplate) {
        C15255d c15255d;
        int i;
        C15255d c15255d2 = c15252a.arb;
        if (c15255d2 != null && !TextUtils.isEmpty(c15255d2.f59669QY)) {
            aVar.m63218aq(c15252a.arb.f59669QY);
        }
        C15255d c15255d3 = c15252a.arb;
        if (c15255d3 != null && (i = c15255d3.convertType) != 0) {
            aVar.m63212aP(i);
        }
        if (C15136e.m69187fh(adTemplate) && (c15255d = c15252a.arb) != null && c15255d.bdk != null) {
            C15557al.a aVar2 = new C15557al.a();
            C15254c c15254c = c15252a.arb.bdk;
            aVar2.m70971k((float) c15254c.f59667x, (float) c15254c.f59668y);
            C15254c c15254c2 = c15252a.arb.bdk;
            aVar2.m70970j((float) c15254c2.f59667x, (float) c15254c2.f59668y);
            C15254c c15254c3 = c15252a.arb.bdk;
            aVar2.m70965H(c15254c3.width, c15254c3.height);
            aVar.m63230d(aVar2);
        } else {
            InterfaceC15648g interfaceC15648g = this.apJ.bbV;
            if (interfaceC15648g != null) {
                aVar.m63230d(interfaceC15648g.getTouchCoords());
            }
        }
        aVar.m63201a(null, null, null);
        return aVar;
    }
}
