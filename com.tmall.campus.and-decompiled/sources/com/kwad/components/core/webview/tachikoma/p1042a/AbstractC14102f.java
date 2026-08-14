package com.kwad.components.core.webview.tachikoma.p1042a;

import android.os.Handler;
import android.os.Looper;
import com.kwad.components.core.webview.jshandler.C14045al;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14102f implements InterfaceC14522m {
    private Handler aqd = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public abstract void mo65171a(C14045al.a aVar);

    @Override // com.kwad.sdk.components.InterfaceC14522m
    public final Object call(Object... objArr) {
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    final C14045al.a aVar = new C14045al.a();
                    aVar.parseJson(objArr[0] instanceof String ? new JSONObject((String) objArr[0]) : null);
                    this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.a.f.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            AbstractC14102f.this.mo65171a(aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
        return null;
    }
}
