package com.kwad.components.core.webview.tachikoma;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13783a;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13785b;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.offline.api.p1051tk.model.BundleServiceConfig;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.InterfaceC15648g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14175g {
    private final Map<String, a> asi = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.g$b */
    public interface b {
        void onFailed(String str);

        void onSuccess();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.g$c */
    public static class c {
        private static final C14175g asr = new C14175g();
    }

    /* JADX INFO: renamed from: yH */
    public static C14175g m65267yH() {
        return c.asr;
    }

    public final void init() {
        try {
            InterfaceC13785b interfaceC13785b = (InterfaceC13785b) C14513d.m67002f(InterfaceC13785b.class);
            if (interfaceC13785b != null) {
                interfaceC13785b.mo63975a(new InterfaceC13783a() { // from class: com.kwad.components.core.webview.tachikoma.g.1
                    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13783a
                    /* JADX INFO: renamed from: a */
                    public final void mo62692a(int i, int i2, long j, long j2) {
                        C14175g.this.m65266aU(KsAdSDK.getContext());
                    }
                });
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aU */
    public void m65266aU(Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        C14994c.m68247d("KSAdTKBundleService", "begin load all services");
        SdkConfigData sdkConfigDataM68124JS = C14969e.m68124JS();
        if (context == null || (jSONObjectOptJSONObject = sdkConfigDataM68124JS.toJson().optJSONObject("appConfig")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tkServiceConfigs")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            BundleServiceConfig bundleServiceConfig = new BundleServiceConfig();
            bundleServiceConfig.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
            if (bundleServiceConfig.loadType == 1) {
                m65269b(context, bundleServiceConfig.bundleName, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m65268a(Context context, String str, b bVar) {
        if (TextUtils.isEmpty(str)) {
            bVar.onFailed("invalid bundle string");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            StyleTemplate styleTemplate = new StyleTemplate();
            styleTemplate.parseJson(jSONObject);
            if (TextUtils.isEmpty(styleTemplate.templateId) || TextUtils.isEmpty(styleTemplate.templateUrl)) {
                bVar.onFailed("invalid bundle:" + str);
            }
            m65264a(context, styleTemplate, bVar);
        } catch (Throwable th) {
            bVar.onFailed(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m65269b(Context context, String str, b bVar) {
        if (isLocalDebugEnable()) {
            unloadBundle(str);
        }
        C14994c.m68247d("KSAdTKBundleService", "load bundle:" + str);
        if (TextUtils.isEmpty(str)) {
            C14994c.m68247d("KSAdTKBundleService", "load bundle fail: invalid bundle name");
            if (bVar != null) {
                bVar.onFailed("invalid bundle name");
                return;
            }
            return;
        }
        SdkConfigData sdkConfigDataM68124JS = C14969e.m68124JS();
        if (sdkConfigDataM68124JS == null) {
            C14994c.m68247d("KSAdTKBundleService", "load bundle fail: config data empty");
            if (bVar != null) {
                bVar.onFailed("config data empty");
                return;
            }
            return;
        }
        if (context == null) {
            C14994c.m68247d("KSAdTKBundleService", "load bundle fail: no context");
            if (bVar != null) {
                bVar.onFailed("no context");
                return;
            }
            return;
        }
        JSONObject jSONObjectOptJSONObject = sdkConfigDataM68124JS.toJson().optJSONObject("styleTemplatesConfig");
        StyleTemplate styleTemplate = null;
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optJSONArray("styleTemplates");
        if (jSONArrayOptJSONArray != null) {
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    break;
                }
                StyleTemplate styleTemplate2 = new StyleTemplate();
                styleTemplate2.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                String str2 = styleTemplate2.templateId;
                if (str2 != null && str2.equals(str)) {
                    styleTemplate = styleTemplate2;
                    break;
                }
                i++;
            }
        }
        if (isLocalDebugEnable() && styleTemplate == null) {
            styleTemplate = new StyleTemplate();
            styleTemplate.templateId = str;
        }
        if (styleTemplate == null) {
            C14994c.m68247d("KSAdTKBundleService", "load bundle fail: no bundle");
            if (bVar != null) {
                bVar.onFailed("no bundle");
                return;
            }
            return;
        }
        m65264a(context, styleTemplate, bVar);
    }

    /* JADX INFO: renamed from: a */
    private void m65264a(Context context, final StyleTemplate styleTemplate, b bVar) {
        final String str = styleTemplate.templateId;
        if (str == null) {
            if (bVar != null) {
                bVar.onFailed("no bundle");
                return;
            }
            return;
        }
        a aVar = this.asi.get(str);
        if (aVar != null) {
            if (aVar.f59505VC) {
                C14994c.m68247d("KSAdTKBundleService", "load bundle finish: already load");
                if (bVar != null) {
                    bVar.onSuccess();
                    return;
                }
                return;
            }
            aVar.m65270a(bVar);
            return;
        }
        C14177i c14177i = new C14177i(context, false);
        c14177i.m65372a("isService", Boolean.TRUE);
        final a aVar2 = new a(c14177i);
        aVar2.m65270a(bVar);
        c14177i.m65370a(styleTemplate);
        c14177i.mo61195a((Activity) null, (AdResultData) null, new InterfaceC14178j() { // from class: com.kwad.components.core.webview.tachikoma.g.2
            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59197a(C14027a.a aVar3) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59187a(C14038ae.a aVar3) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59188a(C14059az c14059az) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59190a(C14119o c14119o) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59198a(C14120p c14120p) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59199a(C14144n c14144n) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59200a(C14151u c14151u) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59191a(WebCloseStatus webCloseStatus) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59201a(@Nullable C15252a c15252a) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: aF */
            public final void mo59202aF() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: aG */
            public final void mo59203aG() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: g */
            public final void mo59204g(AdTemplate adTemplate) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final String getRegisterViewKey() {
                return null;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final FrameLayout getTKContainer() {
                return null;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final InterfaceC15648g getTouchCoordsView() {
                return null;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final String getTkTemplateId() {
                return styleTemplate.templateId;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final String getTKReaderScene() {
                return "tk_bundle_service";
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
                C14994c.m68247d("KSAdTKBundleService", "load bundle fail: execute fail");
                aVar2.m65271bI("execute fail");
                C14175g.this.unloadBundle(str);
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: aE */
            public final void mo59193aE() {
                C14994c.m68247d("KSAdTKBundleService", "load bundle success: done");
                a aVar3 = aVar2;
                aVar3.f59505VC = true;
                aVar3.m65272yI();
            }
        });
        this.asi.put(str, aVar2);
    }

    public final void unloadBundle(String str) {
        if (this.asi.get(str) != null) {
            C14994c.m68247d("KSAdTKBundleService", "unload bundle" + str);
            a aVar = this.asi.get(str);
            if (aVar != null) {
                aVar.asn.mo61203kV();
            }
            this.asi.remove(str);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.g$a */
    public static class a {

        /* JADX INFO: renamed from: VC */
        public boolean f59505VC;
        public C14177i asn;
        public List<b> aso = new ArrayList();

        public a(C14177i c14177i) {
            this.asn = c14177i;
        }

        /* JADX INFO: renamed from: a */
        public final void m65270a(b bVar) {
            if (bVar != null) {
                this.aso.add(bVar);
            }
        }

        /* JADX INFO: renamed from: bI */
        public final void m65271bI(final String str) {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.g.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<b> it = a.this.aso.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed(str);
                    }
                    a.this.aso.clear();
                }
            });
        }

        /* JADX INFO: renamed from: yI */
        public final void m65272yI() {
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.g.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<b> it = a.this.aso.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                    a.this.aso.clear();
                }
            });
        }
    }

    private static boolean isLocalDebugEnable() {
        C14513d.m67002f(DevelopMangerComponents.class);
        return false;
    }
}
