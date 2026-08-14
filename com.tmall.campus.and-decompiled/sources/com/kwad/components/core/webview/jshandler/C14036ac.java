package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ac */
/* JADX INFO: loaded from: classes5.dex */
public final class C14036ac implements InterfaceC15240a {
    private final C15229b apJ;
    private boolean apV;
    private Handler aqd;
    private boolean aqh;
    private boolean aqi;

    /* JADX INFO: renamed from: fl */
    @Nullable
    private InterfaceC15249a f59440fl;

    @Nullable
    private final C13609d mApkDownloadHelper;

    public C14036ac(@NonNull C15229b c15229b, @Nullable C13609d c13609d, @Nullable InterfaceC15249a interfaceC15249a, boolean z, boolean z2, boolean z3) {
        this.aqh = false;
        this.aqi = false;
        this.apV = z;
        this.aqd = new Handler(Looper.getMainLooper());
        this.apJ = c15229b;
        this.mApkDownloadHelper = c13609d;
        this.aqh = false;
        if (c13609d != null) {
            c13609d.m63298aS(1);
        }
        this.f59440fl = interfaceC15249a;
        this.aqi = z3;
    }

    public C14036ac(@NonNull C15229b c15229b, @Nullable C13609d c13609d, @Nullable InterfaceC15249a interfaceC15249a) {
        this(c15229b, c13609d, interfaceC15249a, false, false, false);
    }

    public C14036ac(@NonNull C15229b c15229b, @Nullable C13609d c13609d, @Nullable InterfaceC15249a interfaceC15249a, byte b) {
        this(c15229b, c13609d, interfaceC15249a, false, false, false);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "convert";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.apJ.m69501Pv()) {
            interfaceC15242c.onError(-1, "native adTemplate is null");
            return;
        }
        final C15252a c15252a = new C15252a();
        try {
            c15252a.parseJson(new JSONObject(str));
            c15252a.f59664QK = true;
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        if (this.apJ.bbX) {
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.ac.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14036ac.this.apJ.bbY || c15252a.aqY) {
                        C14036ac.this.apJ.getAdTemplate();
                        C13606a.m63177a(C14036ac.this.apJ.adW.getContext(), C14036ac.this.apJ.getAdTemplate(), new C13606a.b() { // from class: com.kwad.components.core.webview.jshandler.ac.1.1
                            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                            public final void onAdClicked() {
                                if (C14036ac.this.f59440fl != null) {
                                    C14036ac.this.f59440fl.mo59194a(c15252a);
                                }
                            }
                        }, C14036ac.this.mApkDownloadHelper, c15252a.aqY, C14036ac.this.apV, C14036ac.this.aqh, C14036ac.this.aqi);
                    }
                }
            });
        } else if (this.f59440fl != null) {
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.ac.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14036ac.this.f59440fl != null) {
                        C14036ac.this.f59440fl.mo59194a(c15252a);
                    }
                }
            });
        }
        interfaceC15242c.mo64925b(null);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.aqd.removeCallbacksAndMessages(null);
        this.f59440fl = null;
    }
}
