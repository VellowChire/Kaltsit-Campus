package com.kwad.components.core.webview.jshandler.p1041a;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14031d implements InterfaceC15240a {
    private final WeakReference<Context> arZ;

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14031d(Context context) {
        this.arZ = new WeakReference<>(context);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "openWechatQRScan";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        if (this.arZ.get() != null) {
            boolean zM65013aT = m65013aT(this.arZ.get());
            if (interfaceC15242c != null) {
                if (zM65013aT) {
                    interfaceC15242c.mo64925b(null);
                } else {
                    interfaceC15242c.onError(-1, "wechat launch error");
                }
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: aT */
    private static boolean m65013aT(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
            intent.putExtra("LauncherUI.From.Scaner.Shortcut", true);
            intent.setFlags(335544320);
            intent.setAction("android.intent.action.VIEW");
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
