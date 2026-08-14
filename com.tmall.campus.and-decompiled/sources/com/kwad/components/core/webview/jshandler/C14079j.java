package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C14079j implements InterfaceC15240a {
    private InterfaceC14085p apB;
    private InterfaceC15242c apx;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.j$b */
    @KsJson
    public static class b extends C15131a {
        public int aaV;
        public int apD;
        public int apE;
        public String apF;
        public int convertCount;
    }

    public C14079j(InterfaceC14085p interfaceC14085p) {
        this.apB = interfaceC14085p;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "getNativeData";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            String target = aVar.getTarget();
            InterfaceC14085p interfaceC14085p = this.apB;
            if (interfaceC14085p != null) {
                interfaceC14085p.mo60733a(this, target);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m65125f(PlayableSource playableSource) {
        if (playableSource == null) {
            return;
        }
        b bVar = new b();
        bVar.apD = playableSource.getCode();
        m65121a(bVar);
    }

    /* JADX INFO: renamed from: cc */
    public final void m65123cc(int i) {
        b bVar = new b();
        bVar.aaV = i;
        m65121a(bVar);
    }

    /* JADX INFO: renamed from: bk */
    public final void m65122bk(boolean z) {
        b bVar = new b();
        bVar.apE = z ? 1 : 0;
        m65121a(bVar);
    }

    /* JADX INFO: renamed from: V */
    public final void m65120V(long j) {
        b bVar = new b();
        bVar.apF = Long.toString(j);
        m65121a(bVar);
    }

    /* JADX INFO: renamed from: cd */
    public final void m65124cd(int i) {
        b bVar = new b();
        bVar.convertCount = i;
        m65121a(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m65121a(C15131a c15131a) {
        InterfaceC15242c interfaceC15242c = this.apx;
        if (interfaceC15242c == null || c15131a == null) {
            return;
        }
        interfaceC15242c.mo64925b(c15131a);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.j$a */
    @KsJson
    public static class a extends C15131a {
        public String apC;

        public final String getTarget() {
            return this.apC;
        }
    }
}
