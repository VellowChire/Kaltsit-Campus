package com.kwad.components.core.webview.tachikoma.p1043b;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.b.w */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14127w implements InterfaceC15240a {
    protected InterfaceC15242c atX;

    @NonNull
    protected CopyOnWriteArrayList<InterfaceC14555b> atY = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public void mo61228a(final InterfaceC14555b interfaceC14555b) {
        if (this.atX != null) {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.b.w.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    InterfaceC15242c interfaceC15242c = AbstractC14127w.this.atX;
                    if (interfaceC15242c != null) {
                        interfaceC15242c.mo64925b(interfaceC14555b);
                    }
                }
            });
        } else {
            this.atY.add(interfaceC14555b);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.atX = interfaceC15242c;
        if (this.atY.size() > 0) {
            for (InterfaceC14555b interfaceC14555b : this.atY) {
                mo61228a(interfaceC14555b);
                this.atY.remove(interfaceC14555b);
            }
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public void onDestroy() {
        this.atX = null;
    }
}
