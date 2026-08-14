package com.kwad.components.core.webview.jshandler.p1041a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.local.C15070b;
import com.kwad.sdk.core.local.LocalWriteResult;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15621i;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14032e implements InterfaceC15240a {
    private static SimpleDateFormat asa = new SimpleDateFormat("yyyyMMddHHmmss");
    private final WeakReference<Context> arZ;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14032e(Context context) {
        this.arZ = new WeakReference<>(context);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "saveImage";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(final String str, @NonNull final InterfaceC15242c interfaceC15242c) {
        final Context context = this.arZ.get();
        if (context == null) {
            return;
        }
        C15621i.execute(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.a.e.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a aVar = new a();
                    aVar.parseJson(new JSONObject(str));
                    C14994c.m68247d("SaveImageHandler", "saveImageData mime type: " + aVar.m65020yG());
                    LocalWriteResult localWriteResultM68561a = C15070b.m68561a(context, aVar.m65020yG(), aVar.m65019yF(), "ksad_image_" + C14032e.asa.format(new Date()));
                    if (LocalWriteResult.SUCCESS.equals(localWriteResultM68561a)) {
                        C14032e.this.m65017b(interfaceC15242c);
                    } else if (LocalWriteResult.FAIL.equals(localWriteResultM68561a)) {
                        C14032e.this.m65016a(interfaceC15242c, "write error", -1);
                    } else {
                        C14032e.this.m65016a(interfaceC15242c, "permission denied", -2);
                    }
                } catch (Throwable th) {
                    C14032e.this.m65016a(interfaceC15242c, "error_" + th.getMessage(), -3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65017b(final InterfaceC15242c interfaceC15242c) {
        C14994c.m68247d("SaveImageHandler", "notifySuccess function callback: " + interfaceC15242c);
        C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.a.e.2
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC15242c interfaceC15242c2 = interfaceC15242c;
                if (interfaceC15242c2 != null) {
                    interfaceC15242c2.mo64925b(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65016a(final InterfaceC15242c interfaceC15242c, final String str, final int i) {
        C14994c.m68247d("SaveImageHandler", "notifyError msg: " + str);
        C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.a.e.3
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC15242c interfaceC15242c2 = interfaceC15242c;
                if (interfaceC15242c2 != null) {
                    interfaceC15242c2.onError(i, str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.e$a */
    @KsJson
    public static class a extends C15131a {
        public String asc;
        private byte[] asd;
        private String ase;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public void afterParseJson(@Nullable JSONObject jSONObject) {
            super.afterParseJson(jSONObject);
            String[] strArrSplit = this.asc.split(";base64,");
            if (strArrSplit.length >= 2) {
                String str = strArrSplit[0];
                if (str.startsWith("data:")) {
                    this.ase = str.substring(5);
                }
                this.asd = C14537c.m67041LQ().decode(strArrSplit[1]);
            }
        }

        /* JADX INFO: renamed from: yF */
        public final byte[] m65019yF() {
            return this.asd;
        }

        /* JADX INFO: renamed from: yG */
        public final String m65020yG() {
            return this.ase;
        }
    }
}
