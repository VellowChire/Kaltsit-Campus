package com.kwad.components.core.innerEc.live.p988a;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1016b.p1017a.C13788a;
import com.kwad.components.core.webview.tachikoma.p1044c.C14145o;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.a.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13653k implements InterfaceC15240a {

    /* JADX INFO: renamed from: TG */
    private final WeakReference<Activity> f58867TG;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C13653k(Activity activity) {
        this.f58867TG = new WeakReference<>(activity);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "openMerchantPage";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull final InterfaceC15242c interfaceC15242c) {
        try {
            final C14145o c14145o = new C14145o();
            c14145o.parseJson(new JSONObject(str));
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.a.k.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    Activity activity = (Activity) C13653k.this.f58867TG.get();
                    if (activity == null || activity.isFinishing()) {
                        return;
                    }
                    boolean zM64012h = C13788a.m64012h(activity, c14145o.url);
                    InterfaceC15242c interfaceC15242c2 = interfaceC15242c;
                    if (interfaceC15242c2 != null) {
                        if (zM64012h) {
                            interfaceC15242c2.mo64925b(null);
                        } else {
                            interfaceC15242c2.onError(-1, "jump failed");
                        }
                    }
                }
            });
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
