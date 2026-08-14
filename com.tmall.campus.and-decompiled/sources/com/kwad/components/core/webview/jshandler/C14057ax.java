package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.p1044c.C14139i;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14171d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ax */
/* JADX INFO: loaded from: classes5.dex */
public final class C14057ax implements InterfaceC15240a {
    private a arq;
    private b arr;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ax$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo59965c(InterfaceC14171d interfaceC14171d);

        /* JADX INFO: renamed from: d */
        void mo59966d(InterfaceC14171d interfaceC14171d);

        /* JADX INFO: renamed from: e */
        void mo59967e(InterfaceC14171d interfaceC14171d);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ax$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo60730a(InterfaceC14171d interfaceC14171d, AdMatrixInfo.ShakeInfo shakeInfo, AdMatrixInfo.RotateInfo rotateInfo);

        /* JADX INFO: renamed from: b */
        void mo60731b(InterfaceC14171d interfaceC14171d, AdMatrixInfo.RotateInfo rotateInfo);

        /* JADX INFO: renamed from: b */
        void mo60732b(InterfaceC14171d interfaceC14171d, AdMatrixInfo.ShakeInfo shakeInfo);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14057ax(a aVar) {
        this.arq = aVar;
    }

    public C14057ax(b bVar) {
        this.arr = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerFeedMotionListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull final InterfaceC15242c interfaceC15242c) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final C14139i c14139i = new C14139i();
        try {
            c14139i.parseJson(new JSONObject(str));
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        InterfaceC14171d interfaceC14171d = new InterfaceC14171d() { // from class: com.kwad.components.core.webview.jshandler.ax.1
            @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14171d
            /* JADX INFO: renamed from: u */
            public final void mo65084u(int i, String str2) {
                C14139i c14139i2 = c14139i;
                c14139i2.auo = str2;
                c14139i2.convertType = i;
                interfaceC15242c.mo64925b(c14139i2);
            }
        };
        a aVar = this.arq;
        if (aVar != null) {
            int i = c14139i.aun;
            if (i == 1) {
                aVar.mo59966d(interfaceC14171d);
            } else if (i == 2) {
                aVar.mo59965c(interfaceC14171d);
            } else if (i == 3) {
                aVar.mo59967e(interfaceC14171d);
            }
        }
        b bVar = this.arr;
        if (bVar != null) {
            int i2 = c14139i.aun;
            if (i2 == 1) {
                bVar.mo60731b(interfaceC14171d, c14139i.interactionInfo.rotateInfo);
                return;
            }
            if (i2 == 2) {
                bVar.mo60732b(interfaceC14171d, c14139i.interactionInfo.shakeInfo);
            } else {
                if (i2 != 3) {
                    return;
                }
                AdMatrixInfo.AdInteractionInfo adInteractionInfo = c14139i.interactionInfo;
                bVar.mo60730a(interfaceC14171d, adInteractionInfo.shakeInfo, adInteractionInfo.rotateInfo);
            }
        }
    }
}
