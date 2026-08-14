package com.kwad.components.core.webview.jshandler;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.offline.p1008a.p1014f.p1015a.C13784a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15103a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.widget.InterfaceC15648g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.am */
/* JADX INFO: loaded from: classes5.dex */
public class C14046am implements InterfaceC15240a {
    private final C15229b apJ;
    private int aqP = 0;
    private a aqQ;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.am$a */
    public interface a {
        void onAdShow();
    }

    /* JADX INFO: renamed from: a */
    public void mo61223a(C14554b c14554b) {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14046am(C15229b c15229b) {
        this.apJ = c15229b;
    }

    /* JADX INFO: renamed from: a */
    public final void m65054a(a aVar) {
        this.aqQ = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "log";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            b bVar = new b();
            bVar.parseJson(new JSONObject(str));
            if (m65053c(bVar) == null) {
                interfaceC15242c.onError(-1, "native adTemplate is null");
            }
            mo61222a(bVar);
            interfaceC15242c.mo64925b(null);
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
            interfaceC15242c.onError(-1, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo61224b(boolean z, AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable C14554b c14554b) {
        C13959b.m64682wF().m64683a(adTemplate, null, c14554b);
    }

    @SuppressLint({"SwitchIntDef"})
    /* JADX INFO: renamed from: a */
    public void mo61222a(@NonNull b bVar) {
        C14994c.m68247d("WebCardLogHandler", "handleH5Log actionType actionType" + bVar.actionType);
        if (bVar.actionType == 1) {
            C14554b c14554bM67226ec = new C14554b().m67226ec(bVar.f59458QY);
            a aVar = this.aqQ;
            if (aVar != null) {
                aVar.onAdShow();
            }
            if (bVar.adTemplate != null) {
                c14554bM67226ec.m67233eg(this.aqP);
                mo61224b(true, bVar.adTemplate, null, c14554bM67226ec);
                return;
            }
            if (C15592br.isNullString(bVar.m65060pc())) {
                mo61224b(true, this.apJ.getAdTemplate(), null, c14554bM67226ec);
                return;
            }
            if (this.apJ.m69500Pu() != null) {
                for (AdTemplate adTemplate : this.apJ.m69500Pu()) {
                    if (C15592br.isEquals(bVar.m65060pc(), String.valueOf(C15136e.m69178eY(adTemplate)))) {
                        mo61224b(false, adTemplate, null, c14554bM67226ec);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (bVar.actionType == 2) {
            InterfaceC15648g interfaceC15648g = this.apJ.bbV;
            C14554b c14554bM67226ec2 = new C14554b().m67233eg(this.aqP).m67226ec(bVar.f59458QY);
            if (interfaceC15648g != null) {
                c14554bM67226ec2.m67245f(interfaceC15648g.getTouchCoords());
            }
            mo61223a(c14554bM67226ec2);
            C14552c.m67132a(m65053c(bVar), c14554bM67226ec2, this.apJ.mReportExtData);
            return;
        }
        if (bVar.actionType == 12006) {
            C13823a.m64115vL().m64141l(m65053c(bVar), bVar.aqR, this.aqP);
            return;
        }
        if (bVar.actionType == 140) {
            C14552c.m67171d(m65053c(bVar), this.apJ.mReportExtData, new C14554b().m67226ec(bVar.f59458QY));
        } else if (bVar.actionType == 141) {
            C14552c.m67173e(m65053c(bVar), this.apJ.mReportExtData, new C14554b().m67226ec(bVar.f59458QY));
        } else {
            C14552c.m67125a(m65053c(bVar), bVar.actionType, this.apJ.mReportExtData, bVar.f59458QY);
            C14164a.m65237zA().m65238bR(bVar.f59458QY);
        }
    }

    /* JADX INFO: renamed from: c */
    private AdTemplate m65053c(@NonNull b bVar) {
        return bVar.adTemplate != null ? bVar.adTemplate : this.apJ.m69503dU(bVar.f59457PC);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.am$b */
    public static final class b extends C15103a implements InterfaceC14555b {

        /* JADX INFO: renamed from: PC */
        private String f59457PC;

        /* JADX INFO: renamed from: QY */
        private String f59458QY;
        private int actionType;
        private AdTemplate adTemplate;
        private int aqR;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.actionType = jSONObject.optInt("actionType");
            this.aqR = jSONObject.optInt("refreshType");
            this.f59458QY = jSONObject.optString("payload");
            this.f59457PC = jSONObject.optString("creativeId");
            try {
                if (jSONObject.has("adTemplate")) {
                    String string = jSONObject.getString("adTemplate");
                    if (this.adTemplate == null) {
                        this.adTemplate = new AdTemplate();
                    }
                    this.adTemplate.parseJson(new JSONObject(string));
                }
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
            if (this.adTemplate == null && jSONObject.has("adCacheId")) {
                this.adTemplate = C15134c.m69143a(C13784a.m63974bp(jSONObject.optInt("adCacheId")), this.f59457PC);
            }
        }

        @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "actionType", this.actionType);
            C15548ac.putValue(jSONObject, "payload", this.f59458QY);
            C15548ac.putValue(jSONObject, "refreshType", this.aqR);
            C15548ac.m70816a(jSONObject, "adTemplate", this.adTemplate);
            C15548ac.putValue(jSONObject, "creativeId", this.f59457PC);
            return jSONObject;
        }

        public final int getActionType() {
            return this.actionType;
        }

        /* JADX INFO: renamed from: yv */
        public final String m65061yv() {
            return this.f59458QY;
        }

        /* JADX INFO: renamed from: pc */
        public final String m65060pc() {
            return this.f59457PC;
        }
    }
}
