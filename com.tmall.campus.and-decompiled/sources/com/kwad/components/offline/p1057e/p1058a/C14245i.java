package com.kwad.components.offline.p1057e.p1058a;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.p1051tk.IOfflineCompoTachikomaContext;
import com.kwad.components.offline.api.p1051tk.IOfflineTKFunction;
import com.kwad.components.offline.api.p1051tk.IOfflineTKView;
import com.kwad.sdk.components.InterfaceC14520k;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.components.InterfaceC14524o;
import com.kwad.sdk.components.InterfaceC14527r;
import com.kwad.sdk.components.InterfaceC14528s;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15246g;
import com.kwad.sdk.utils.C15571az;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C14245i implements InterfaceC14529t {
    private final IOfflineCompoTachikomaContext ayx;

    public C14245i(@NonNull IOfflineCompoTachikomaContext iOfflineCompoTachikomaContext) {
        C15571az.checkNotNull(iOfflineCompoTachikomaContext);
        this.ayx = iOfflineCompoTachikomaContext;
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    /* JADX INFO: renamed from: a */
    public final InterfaceC14524o mo65535a(String str, Object... objArr) {
        final IOfflineTKView tKView = this.ayx.getTKView(str, objArr);
        return new InterfaceC14524o() { // from class: com.kwad.components.offline.e.a.i.1
            @Override // com.kwad.sdk.components.InterfaceC14524o
            public final View getView() {
                return tKView.getView();
            }

            @Override // com.kwad.sdk.components.InterfaceC14524o
            public final void bindActivity(Activity activity) {
                tKView.bindActivity(activity);
            }

            @Override // com.kwad.sdk.components.InterfaceC14524o
            public final void render() {
                tKView.render();
            }

            @Override // com.kwad.sdk.components.InterfaceC14524o
            public final boolean onBackPressed() {
                return tKView.onBackPressed();
            }

            @Override // com.kwad.sdk.components.InterfaceC14524o
            public final void setDownloadProgress(String str2) {
                tKView.setDownloadProgress(str2);
            }

            @Override // com.kwad.sdk.components.InterfaceC14524o
            /* JADX INFO: renamed from: b */
            public final Object mo65541b(String str2, String str3, final InterfaceC14522m interfaceC14522m) {
                return tKView.callJSFunc(str2, str3, new IOfflineTKFunction() { // from class: com.kwad.components.offline.e.a.i.1.1
                    @Override // com.kwad.components.offline.api.p1051tk.IOfflineTKFunction
                    public final Object call(Object... objArr2) {
                        return interfaceC14522m.call(objArr2);
                    }
                });
            }
        };
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    public final View getView() {
        return this.ayx.getView();
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    /* JADX INFO: renamed from: a */
    public final void mo65538a(String str, String str2, InterfaceC14528s interfaceC14528s) {
        this.ayx.execute(str, str2, new C14244h(interfaceC14528s));
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    public final Object execute(String str) {
        return this.ayx.execute(str);
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    public final void onDestroy() {
        this.ayx.onDestroy();
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    /* JADX INFO: renamed from: c */
    public final void mo65540c(InterfaceC15240a interfaceC15240a) {
        if (interfaceC15240a == null) {
            return;
        }
        this.ayx.registerJsBridge(new C14238b(interfaceC15240a));
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    /* JADX INFO: renamed from: b */
    public final void mo65539b(InterfaceC15246g interfaceC15246g) {
        if (interfaceC15246g == null) {
            return;
        }
        this.ayx.registerTKBridge(new C14242f(interfaceC15246g));
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    public final void setCustomEnv(Map<String, Object> map) {
        this.ayx.setCustomEnv(map);
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    /* JADX INFO: renamed from: a */
    public final void mo65537a(InterfaceC14527r interfaceC14527r) {
        if (interfaceC14527r != null) {
            this.ayx.registerHostActionHandler(new C14239c(interfaceC14527r));
        }
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    /* JADX INFO: renamed from: a */
    public final void mo65536a(InterfaceC14520k interfaceC14520k) {
        if (interfaceC14520k != null) {
            this.ayx.registerApkLoadCreator(new C14241e(interfaceC14520k));
        }
    }

    @Override // com.kwad.sdk.components.InterfaceC14529t
    public final int getUniqId() {
        return this.ayx.getUniqId();
    }
}
