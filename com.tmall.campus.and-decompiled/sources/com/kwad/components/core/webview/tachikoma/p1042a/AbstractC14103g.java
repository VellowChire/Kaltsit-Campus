package com.kwad.components.core.webview.tachikoma.p1042a;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14103g implements InterfaceC14522m {
    /* JADX INFO: renamed from: a */
    public abstract void mo59496a(C14155y c14155y);

    /* JADX INFO: renamed from: bV */
    public abstract void mo59497bV();

    /* JADX INFO: renamed from: bW */
    public abstract void mo59498bW();

    /* JADX INFO: renamed from: bX */
    public abstract void mo59499bX();

    /* JADX INFO: renamed from: bY */
    public abstract void mo59500bY();

    @Override // com.kwad.sdk.components.InterfaceC14522m
    public final Object call(@Nullable Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            try {
                final C14155y c14155y = new C14155y();
                if (objArr[0] instanceof String) {
                    c14155y.parseJson(new JSONObject((String) objArr[0]));
                    C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.a.g.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            if (c14155y.m65193zr()) {
                                AbstractC14103g.this.mo59500bY();
                                return;
                            }
                            if (c14155y.m65195zt()) {
                                return;
                            }
                            if (c14155y.m65196zu()) {
                                AbstractC14103g.this.mo59498bW();
                                return;
                            }
                            if (c14155y.m65197zv()) {
                                AbstractC14103g.this.mo59497bV();
                            } else if (c14155y.m65194zs()) {
                                AbstractC14103g.this.mo59499bX();
                            } else if (c14155y.isFailed()) {
                                AbstractC14103g.this.mo59496a(c14155y);
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
