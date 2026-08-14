package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C14115k extends AbstractC14127w {
    b atO = new b() { // from class: com.kwad.components.core.webview.tachikoma.b.k.1
        @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14115k.b
        /* JADX INFO: renamed from: Y */
        public final void mo65177Y(final long j) {
            if (C14115k.this.f59491re != null) {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.b.k.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        a aVar = new a((byte) 0);
                        aVar.creativeId = j;
                        C14115k.this.f59491re.mo64925b(aVar);
                    }
                });
            }
        }
    };

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f59491re;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.k$b */
    public interface b {
        /* JADX INFO: renamed from: Y */
        void mo65177Y(long j);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerAdConvertListener";
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f59491re = interfaceC15242c;
        C13606a.m63179a(this.atO);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        C13606a.m63182b(this.atO);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.k$a */
    public static class a implements InterfaceC14555b {
        public long creativeId;

        private a() {
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "creativeId", this.creativeId);
            return jSONObject;
        }
    }
}
