package com.kwad.components.offline.p1057e.p1058a;

import android.content.Intent;
import com.kwad.components.offline.api.p1051tk.IOfflineHostActionHandler;
import com.kwad.components.offline.api.p1051tk.IOfflineTKDialog;
import com.kwad.components.offline.api.p1051tk.IOfflineTKNativeIntent;
import com.kwad.sdk.components.InterfaceC14521l;
import com.kwad.sdk.components.InterfaceC14523n;
import com.kwad.sdk.components.InterfaceC14526q;
import com.kwad.sdk.components.InterfaceC14527r;

/* JADX INFO: renamed from: com.kwad.components.offline.e.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14239c implements IOfflineHostActionHandler {
    private final InterfaceC14527r ati;

    public C14239c(InterfaceC14527r interfaceC14527r) {
        this.ati = interfaceC14527r;
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineHostActionHandler
    public final void showDialog(IOfflineTKDialog iOfflineTKDialog) {
        InterfaceC14527r interfaceC14527r = this.ati;
        if (interfaceC14527r != null) {
            interfaceC14527r.mo65381a(m65531a(iOfflineTKDialog));
        }
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineHostActionHandler
    public final void dismissDialog(IOfflineTKDialog iOfflineTKDialog) {
        InterfaceC14527r interfaceC14527r = this.ati;
        if (interfaceC14527r != null) {
            interfaceC14527r.mo65383b(m65531a(iOfflineTKDialog));
        }
    }

    @Override // com.kwad.components.offline.api.p1051tk.IOfflineHostActionHandler
    public final void startActivity(IOfflineTKNativeIntent iOfflineTKNativeIntent) {
        InterfaceC14527r interfaceC14527r = this.ati;
        if (interfaceC14527r != null) {
            interfaceC14527r.mo65382a(m65532a(iOfflineTKNativeIntent));
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC14523n m65532a(final IOfflineTKNativeIntent iOfflineTKNativeIntent) {
        return new InterfaceC14523n() { // from class: com.kwad.components.offline.e.a.c.1
            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final Intent getIntent() {
                return iOfflineTKNativeIntent.getIntent();
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final void callbackPageStatus(boolean z, String str) {
                iOfflineTKNativeIntent.callbackPageStatus(z, str);
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final void callbackDismiss() {
                iOfflineTKNativeIntent.callbackDismiss();
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            /* JADX INFO: renamed from: a */
            public final void mo65533a(InterfaceC14526q interfaceC14526q) {
                iOfflineTKNativeIntent.registerJSCallHandler(new C14243g(interfaceC14526q));
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final void callTKBridge(String str) {
                iOfflineTKNativeIntent.callTKBridge(str);
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final String getTemplateString() {
                return iOfflineTKNativeIntent.getTemplateString();
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final String getViewKey() {
                return iOfflineTKNativeIntent.getViewKey();
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final String getClassName() {
                return iOfflineTKNativeIntent.getClassName();
            }

            @Override // com.kwad.sdk.components.InterfaceC14523n
            public final String getUrl() {
                return iOfflineTKNativeIntent.getUrl();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC14521l m65531a(final IOfflineTKDialog iOfflineTKDialog) {
        return new InterfaceC14521l() { // from class: com.kwad.components.offline.e.a.c.2
            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final int getDialogId() {
                return iOfflineTKDialog.getDialogId();
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final String getViewKey() {
                return iOfflineTKDialog.getViewKey();
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final String getStyleTemplate() {
                return iOfflineTKDialog.getStyleTemplate();
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final boolean isHideNavigationBar() {
                return iOfflineTKDialog.isHideNavigationBar();
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final void callbackPageStatus(boolean z, String str) {
                iOfflineTKDialog.callbackPageStatus(z, str);
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final void callbackDialogDismiss() {
                iOfflineTKDialog.callbackDialogDismiss();
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            /* JADX INFO: renamed from: a */
            public final void mo65534a(InterfaceC14526q interfaceC14526q) {
                iOfflineTKDialog.registerJSCallHandler(new C14243g(interfaceC14526q));
            }

            @Override // com.kwad.sdk.components.InterfaceC14521l
            public final void callTKBridge(String str) {
                iOfflineTKDialog.callTKBridge(str);
            }
        };
    }
}
