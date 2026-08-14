package com.kwad.components.core.webview.tachikoma.p1045d;

import android.content.DialogInterface;
import android.widget.FrameLayout;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14156z;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14521l;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15246g;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15594bt;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.c */
/* JADX INFO: loaded from: classes5.dex */
public class C14160c extends AbstractC14158a {

    /* JADX INFO: renamed from: Cd */
    private String f59501Cd;
    private FrameLayout akX;
    private DialogFragmentC14162e asx;
    private C14120p auI;
    private C14059az auJ;
    private InterfaceC14172e auK = new InterfaceC14172e() { // from class: com.kwad.components.core.webview.tachikoma.d.c.2
        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e
        /* JADX INFO: renamed from: hm */
        public final void mo65205hm() {
            if (C14160c.this.auJ != null) {
                C14160c.this.auJ.m65092yx();
                C14160c.this.auJ.m65093yy();
            }
        }

        @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14172e
        /* JADX INFO: renamed from: hu */
        public final void mo65206hu() {
            if (C14160c.this.auJ != null) {
                C14160c.this.auJ.m65094yz();
                C14160c.this.auJ.m65089yA();
            }
        }
    };

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aG */
    public final void mo59203aG() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.akX = (FrameLayout) findViewById(C14385R.id.ksad_tk_dialog_container);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        DialogFragmentC14162e dialogFragmentC14162e = this.asx;
        if (dialogFragmentC14162e != null) {
            dialogFragmentC14162e.m65213a(this.auK);
        }
        if (this.auC.auE != null) {
            this.f59498go.m65371a(new InterfaceC15246g() { // from class: com.kwad.components.core.webview.tachikoma.d.c.1
                @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15246g
                public final void callTKBridge(String str) {
                    C14160c.this.auC.auE.callTKBridge(str);
                }
            });
            this.auC.auE.mo65534a(this.f59498go);
            this.f59498go.m65372a("hasTKBridge", Boolean.TRUE);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a
    /* JADX INFO: renamed from: a */
    public final void mo65199a(C14159b c14159b) {
        super.mo65199a(c14159b);
        C14159b c14159b2 = this.auC;
        this.f59501Cd = c14159b2.f59499Cd;
        this.asx = c14159b2.asx;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float height;
        float width;
        float fM66644bB = C14445a.m66644bB(getContext());
        FrameLayout frameLayout = this.akX;
        if (frameLayout != null) {
            height = frameLayout.getHeight();
            width = this.akX.getWidth();
        } else {
            height = 0.0f;
            width = 0.0f;
        }
        if (height == 0.0f || width == 0.0f) {
            aVar.width = (int) ((C15594bt.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
            aVar.height = (int) ((C15594bt.getScreenHeight(getContext()) / fM66644bB) + 0.5f);
        } else {
            aVar.width = (int) ((width / fM66644bB) + 0.5f);
            aVar.height = (int) ((height / fM66644bB) + 0.5f);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59198a(C14120p c14120p) {
        this.auI = c14120p;
        long j = this.auC.f59500Cj;
        if (c14120p == null || j <= 0) {
            return;
        }
        C14156z c14156z = new C14156z();
        c14156z.f59497rq = (int) ((j / 1000.0f) + 0.5f);
        this.auI.m65182a(c14156z);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
        super.mo59202aF();
        C14159b c14159b = this.auC;
        if (c14159b.auG) {
            InterfaceC14170c interfaceC14170c = c14159b.akL;
            if (interfaceC14170c != null) {
                interfaceC14170c.mo61135H(true);
                return;
            }
            return;
        }
        DialogFragmentC14162e dialogFragmentC14162e = this.asx;
        if (dialogFragmentC14162e != null) {
            dialogFragmentC14162e.dismiss();
        }
        InterfaceC14170c interfaceC14170c2 = this.auC.akL;
        if (interfaceC14170c2 != null) {
            interfaceC14170c2.mo61137hv();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        this.auJ = c14059az;
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
        super.mo59200a(c14151u);
        DialogFragmentC14162e dialogFragmentC14162e = this.asx;
        if (dialogFragmentC14162e != null) {
            dialogFragmentC14162e.dismiss();
        }
        InterfaceC14170c interfaceC14170c = this.auC.akL;
        if (interfaceC14170c != null) {
            interfaceC14170c.mo61135H(true);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59191a(WebCloseStatus webCloseStatus) {
        super.mo59191a(webCloseStatus);
        InterfaceC14521l interfaceC14521l = this.auC.auE;
        if (interfaceC14521l != null) {
            interfaceC14521l.callbackDialogDismiss();
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getTkTemplateId() {
        StyleTemplate styleTemplate = this.auC.akN;
        if (styleTemplate != null) {
            return styleTemplate.templateId;
        }
        return this.f59501Cd;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getTKReaderScene() {
        return "tk_dialog";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public FrameLayout getTKContainer() {
        return this.akX;
    }

    /* JADX INFO: renamed from: a */
    public void mo59189a(TKRenderFailReason tKRenderFailReason) {
        DialogFragmentC14162e dialogFragmentC14162e = this.asx;
        if (dialogFragmentC14162e != null) {
            if (dialogFragmentC14162e.isShowing()) {
                this.asx.m65214d(new DialogInterface.OnDismissListener() { // from class: com.kwad.components.core.webview.tachikoma.d.c.3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        C14160c.this.asx.m65215e(this);
                        C14160c.this.m65204zx();
                    }
                });
            } else {
                m65204zx();
            }
            this.asx.dismiss();
            return;
        }
        m65204zx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zx */
    public void m65204zx() {
        DialogFragmentC14162e.a aVar = this.auC.auH;
        if (aVar != null) {
            aVar.mo61104ho();
        }
        C14166c.m65255zG().m65259x(getTkTemplateId(), getTKReaderScene());
        InterfaceC14521l interfaceC14521l = this.auC.auE;
        if (interfaceC14521l != null) {
            interfaceC14521l.callbackPageStatus(false, "render failed");
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        InterfaceC14521l interfaceC14521l = this.auC.auE;
        if (interfaceC14521l != null) {
            interfaceC14521l.callbackPageStatus(true, null);
        }
    }
}
