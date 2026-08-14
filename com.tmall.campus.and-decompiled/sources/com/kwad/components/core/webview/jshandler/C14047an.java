package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15255d;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.an */
/* JADX INFO: loaded from: classes5.dex */
public final class C14047an implements InterfaceC15240a {
    private final C15229b apJ;

    @Nullable
    private final b aqS;
    private final Handler aqd;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.an$a */
    @KsJson
    public static final class a extends C15131a {
        public boolean aqY;
        public String aqZ;
        public int ara;
        public C15255d arb;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.an$b */
    public interface b {
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "clickAction";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        final C13609d c13609d;
        final a aVar = new a();
        final AdTemplate adTemplate = new AdTemplate();
        try {
            aVar.parseJson(new JSONObject(str));
            adTemplate.parseJson(new JSONObject(aVar.aqZ));
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        if (C15136e.m69160eG(adTemplate)) {
            if (this.apJ.bbW != null) {
                c13609d = (C13609d) this.apJ.bbW.m70990hQ(C15136e.m69168eO(adTemplate).downloadId);
            } else {
                c13609d = null;
            }
            if (this.apJ.bbX) {
                this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.an.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13606a.m63178a(new C13606a.a(C14047an.this.apJ.adW.getContext()).m63206aJ(adTemplate).m63229b(c13609d).m63210aN(aVar.ara).m63221as(true).m63218aq(aVar.arb.f59669QY).m63223au(true).m63200a(new C13606a.b() { // from class: com.kwad.components.core.webview.jshandler.an.1.1
                            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                            public final void onAdClicked() {
                            }
                        }));
                    }
                });
            } else if (this.aqS != null) {
                this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.an.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                    }
                });
            }
            interfaceC15242c.mo64925b(null);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.aqd.removeCallbacksAndMessages(null);
    }
}
