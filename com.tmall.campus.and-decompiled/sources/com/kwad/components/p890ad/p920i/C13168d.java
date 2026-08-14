package com.kwad.components.p890ad.p920i;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.p892b.p893a.InterfaceC13028b;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.InterfaceC15648g;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.i.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13168d extends KSFrameLayout implements InterfaceC14178j, InterfaceC15067c {

    /* JADX INFO: renamed from: rI */
    public static String f55825rI = "PUSH_VIEW_TAG";

    /* JADX INFO: renamed from: fk */
    private C14059az f55826fk;

    /* JADX INFO: renamed from: fx */
    private final C14205c f55827fx;

    /* JADX INFO: renamed from: go */
    private C14177i f55828go;

    /* JADX INFO: renamed from: rJ */
    private AdTemplate f55829rJ;

    /* JADX INFO: renamed from: rK */
    private InterfaceC13028b f55830rK;

    /* JADX INFO: renamed from: rL */
    private boolean f55831rL;

    /* JADX INFO: renamed from: rM */
    private ViewGroup f55832rM;

    /* JADX INFO: renamed from: rN */
    private boolean f55833rN;

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59197a(C14027a.a aVar) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59198a(C14120p c14120p) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59199a(C14144n c14144n) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aG */
    public final void mo59203aG() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getRegisterViewKey() {
        return null;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final InterfaceC15648g getTouchCoordsView() {
        return this;
    }

    public C13168d(@NonNull Context context, AdTemplate adTemplate) {
        super(context);
        this.f55831rL = false;
        setTag(f55825rI);
        this.f55829rJ = adTemplate;
        this.f55827fx = new C14205c(this, 100);
        this.f55828go = new C14177i(-1L, getContext()) { // from class: com.kwad.components.ad.i.d.1
            {
                super(-1L, context);
            }

            @Override // com.kwad.components.core.webview.tachikoma.C14177i
            /* JADX INFO: renamed from: a */
            public final void mo60140a(C15229b c15229b, C13609d c13609d, InterfaceC14529t interfaceC14529t, ViewGroup viewGroup) {
                super.mo60140a(c15229b, c13609d, interfaceC14529t, viewGroup);
                interfaceC14529t.mo65540c(new C14095z(c15229b, c13609d, this) { // from class: com.kwad.components.ad.i.d.1.1
                    @Override // com.kwad.components.core.webview.jshandler.C14095z
                    /* JADX INFO: renamed from: ai */
                    public final void mo60141ai(int i) {
                        super.mo60141ai(i);
                        if (i == 3) {
                            C13168d.this.mo59191a((WebCloseStatus) null);
                        }
                    }
                });
            }
        };
        this.f55828go.mo61195a((Activity) null, C15134c.m69144ez(this.f55829rJ), this);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m60138c(InterfaceC13028b interfaceC13028b) {
        this.f55830rK = interfaceC13028b;
        if (!this.f55831rL || !m60137gp()) {
            return false;
        }
        m60135gm();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gl */
    public void m60134gl() {
        if (this.f55833rN) {
            return;
        }
        this.f55833rN = true;
        m60136go();
        destroy();
    }

    private void destroy() {
        this.f55828go.mo61203kV();
        ViewGroup viewGroup = this.f55832rM;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
    }

    /* JADX INFO: renamed from: gm */
    private void m60135gm() {
        InterfaceC13028b interfaceC13028b = this.f55830rK;
        if (interfaceC13028b != null) {
            interfaceC13028b.mo59041Y();
        }
        C14059az c14059az = this.f55826fk;
        if (c14059az != null) {
            c14059az.m65092yx();
            this.f55826fk.m65093yy();
        }
    }

    /* JADX INFO: renamed from: gn */
    public final boolean m60139gn() {
        return this.f55831rL;
    }

    /* JADX INFO: renamed from: go */
    private void m60136go() {
        InterfaceC13028b interfaceC13028b = this.f55830rK;
        if (interfaceC13028b != null) {
            interfaceC13028b.mo59042Z();
        }
        C14059az c14059az = this.f55826fk;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f55826fk.m65089yA();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        this.f55827fx.mo65466a(this);
        this.f55827fx.m65462Aa();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        this.f55827fx.release();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69126eu(this.f55829rJ);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_push_ad";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14994c.m68247d("PushAdView", "onTkLoadFailed");
        this.f55831rL = false;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C14994c.m68247d("PushAdView", "onTkLoadSuccess");
        this.f55831rL = true;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
        C14994c.m68247d("PushAdView", "onAdClicked");
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        float screenHeight = C14445a.getScreenHeight(getContext());
        aVar.width = (int) ((C14445a.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((screenHeight / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        this.f55826fk = c14059az;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(@Nullable WebCloseStatus webCloseStatus) {
        m60134gl();
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        C14994c.m68247d("PushAdView", "onPageVisible: ");
        C14059az c14059az = this.f55826fk;
        if (c14059az != null) {
            c14059az.m65090yB();
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        C14994c.m68247d("PushAdView", "onPageInvisible: ");
        C14059az c14059az = this.f55826fk;
        if (c14059az != null) {
            c14059az.m65091yC();
        }
    }

    /* JADX INFO: renamed from: gp */
    private boolean m60137gp() {
        try {
            C14962b.m68046LW();
            final Activity currentActivity = C14962b.getCurrentActivity();
            if (currentActivity != null && !currentActivity.isFinishing()) {
                View viewFindViewById = currentActivity.getWindow().getDecorView().findViewById(R.id.content);
                if (!(viewFindViewById instanceof ViewGroup)) {
                    return false;
                }
                this.f55832rM = (ViewGroup) viewFindViewById;
                this.f55832rM.addView(this, new ViewGroup.LayoutParams(-1, -1));
                C14962b.m68046LW();
                C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.ad.i.d.2
                    @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
                    /* JADX INFO: renamed from: onActivityDestroyed */
                    public final void mo59445b(Activity activity) {
                        super.mo59445b(activity);
                        C14962b.m68046LW();
                        C14962b.m68050b((InterfaceC14963c) this);
                        if (activity.equals(currentActivity)) {
                            C13168d.this.m60134gl();
                        }
                    }
                });
                return true;
            }
            return false;
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            return false;
        }
    }
}
