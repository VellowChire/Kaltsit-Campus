package com.kwad.components.core.webview.tachikoma.p1042a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14098b implements InterfaceC14522m {
    private Handler aqd = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public abstract void mo65163c(WebCloseStatus webCloseStatus);

    @Override // com.kwad.sdk.components.InterfaceC14522m
    public final Object call(@Nullable Object... objArr) {
        try {
            final WebCloseStatus webCloseStatus = new WebCloseStatus();
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    webCloseStatus.parseJson(new JSONObject((String) obj));
                }
            }
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.a.b.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    AbstractC14098b.this.mo65163c(webCloseStatus);
                }
            });
            return null;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }
}
