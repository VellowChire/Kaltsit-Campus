package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1014f.p1015a.C13784a;
import com.kwad.components.core.p976e.p980d.C13611f;
import com.kwad.components.core.webview.p1039a.C14016c;
import com.kwad.sdk.commercial.smallApp.JumpFrom;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ar */
/* JADX INFO: loaded from: classes5.dex */
public final class C14051ar implements InterfaceC15240a {
    private AdTemplate mAdTemplate;
    private Context mContext;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14051ar(Context context, AdTemplate adTemplate) {
        this.mContext = context;
        this.mAdTemplate = adTemplate;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "openWechatMiniProgram";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C14016c c14016c = new C14016c();
        if (this.mContext == null) {
            C14552c.m67189n(this.mAdTemplate, 2);
            interfaceC15242c.onError(-1, "context为空");
            return;
        }
        AdTemplate adTemplate = null;
        try {
            c14016c.parseJson(new JSONObject(str));
            AdTemplate adTemplateM69143a = this.mAdTemplate;
            try {
                int i = c14016c.apo;
                if (i > 0) {
                    adTemplateM69143a = C15134c.m69143a(C13784a.m63974bp(i), c14016c.f59424PC);
                }
                if (adTemplateM69143a == null) {
                    C14552c.m67189n(this.mAdTemplate, 2);
                    interfaceC15242c.onError(-1, "adTemplate为空：" + c14016c.apo);
                    return;
                }
                if (C13611f.m63349a(this.mContext, c14016c.m64934bB(C15132a.m68981du(C15136e.m69168eO(adTemplateM69143a))), JumpFrom.H5, adTemplateM69143a) == 1) {
                    interfaceC15242c.mo64925b(null);
                } else {
                    interfaceC15242c.onError(-1, "跳转失败");
                }
            } catch (Exception e) {
                e = e;
                adTemplate = adTemplateM69143a;
                C14552c.m67189n(adTemplate, 2);
                interfaceC15242c.onError(-1, "解析失败");
                C14994c.printStackTrace(e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
