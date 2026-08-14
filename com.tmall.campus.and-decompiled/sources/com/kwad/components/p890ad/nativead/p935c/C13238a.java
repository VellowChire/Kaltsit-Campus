package com.kwad.components.p890ad.nativead.p935c;

import android.app.Activity;
import android.content.Context;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14057ax;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.jshandler.InterfaceC14085p;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14171d;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.nativead.C13225b;
import com.kwad.components.p890ad.nativead.C13244g;
import com.kwad.components.p890ad.nativead.DialogInterfaceOnDismissListenerC13239d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.widget.InterfaceC15648g;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13238a extends KSFrameLayout {

    /* JADX INFO: renamed from: fF */
    private InterfaceC15067c f56308fF;

    /* JADX INFO: renamed from: fx */
    private C14205c f56309fx;

    /* JADX INFO: renamed from: go */
    private C14177i f56310go;

    /* JADX INFO: renamed from: gp */
    @Nullable
    private KSFrameLayout f56311gp;

    /* JADX INFO: renamed from: iY */
    private C14059az f56312iY;
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private Context mContext;

    /* JADX INFO: renamed from: pl */
    private C13225b.c f56313pl;

    /* JADX INFO: renamed from: pm */
    private C13225b.e f56314pm;

    /* JADX INFO: renamed from: qC */
    private DialogInterfaceOnDismissListenerC13239d.a f56315qC;

    /* JADX INFO: renamed from: qD */
    private ViewTreeObserver f56316qD;

    /* JADX INFO: renamed from: qE */
    private ViewTreeObserver.OnGlobalLayoutListener f56317qE;

    /* JADX INFO: renamed from: qF */
    private C14038ae.d f56318qF;

    /* JADX INFO: renamed from: qG */
    private int f56319qG;

    /* JADX INFO: renamed from: qH */
    private int f56320qH;

    /* JADX INFO: renamed from: qI */
    private boolean f56321qI;

    /* JADX INFO: renamed from: qJ */
    private boolean f56322qJ;

    /* JADX INFO: renamed from: qK */
    private boolean f56323qK;

    /* JADX INFO: renamed from: qL */
    private boolean f56324qL;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m60708a(C13238a c13238a, boolean z) {
        c13238a.f56321qI = true;
        return true;
    }

    public C13238a(@NonNull Context context) {
        super(context);
        this.f56319qG = 0;
        this.f56320qH = 0;
        this.f56321qI = false;
        m60699B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m60699B(Context context) {
        this.mContext = context;
        C15668m.inflate(context, C14385R.layout.ksad_native_tk_card_layout, this);
        this.f56311gp = (KSFrameLayout) findViewById(C14385R.id.ksad_native_tk_container);
        int iM68205a = C14969e.m68205a(C14967c.aPy);
        this.f56310go = new C14177i(context, iM68205a, iM68205a);
        final WeakReference weakReference = new WeakReference(C15668m.getActivityFromContext(context));
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.ad.nativead.c.a.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
                C13238a.this.release();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m60726a(@NonNull AdResultData adResultData, C13609d c13609d) {
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        this.mAdInfo = C15136e.m69168eO(adTemplateM69145r);
        this.mApkDownloadHelper = c13609d;
        m60716fQ();
        m60711bR();
    }

    /* JADX INFO: renamed from: fQ */
    private void m60716fQ() {
        if (this.f56309fx == null) {
            this.f56309fx = new C13244g(this.f56311gp);
        }
        if (this.f56308fF == null) {
            this.f56308fF = new InterfaceC15067c() { // from class: com.kwad.components.ad.nativead.c.a.2
                @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
                /* JADX INFO: renamed from: bz */
                public final void mo59300bz() {
                    if (C13238a.this.f56312iY != null) {
                        if (!C13238a.this.f56321qI) {
                            C13238a.this.f56312iY.m65092yx();
                            C13238a.this.f56312iY.m65093yy();
                            C13238a.m60708a(C13238a.this, true);
                        }
                        C13238a.this.f56312iY.m65090yB();
                    }
                }

                @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
                /* JADX INFO: renamed from: bA */
                public final void mo59299bA() {
                    if (C13238a.this.f56312iY != null) {
                        C13238a.this.f56312iY.m65091yC();
                    }
                }
            };
        }
        this.f56309fx.mo65466a(this.f56308fF);
        this.f56309fx.m65462Aa();
        this.f56317qE = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.ad.nativead.c.a.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (C13238a.this.f56311gp == null) {
                    return;
                }
                int iPx2dip = C14445a.px2dip(C13238a.this.mContext, C13238a.this.f56311gp.getWidth());
                int iPx2dip2 = C14445a.px2dip(C13238a.this.mContext, C13238a.this.f56311gp.getHeight());
                if (iPx2dip == C13238a.this.f56319qG && iPx2dip2 == C13238a.this.f56320qH) {
                    return;
                }
                C14994c.m68247d("NativeTKView", "监听器1 - 尺寸: " + iPx2dip + "x" + iPx2dip2 + " old: " + C13238a.this.f56319qG + "x" + C13238a.this.f56320qH);
                C13238a.this.f56319qG = iPx2dip;
                C13238a.this.f56320qH = iPx2dip2;
                if (C13238a.this.f56318qF != null) {
                    C13238a.this.f56318qF.mo65033u(iPx2dip, iPx2dip2);
                }
            }
        };
    }

    /* JADX INFO: renamed from: bR */
    private void m60711bR() {
        C14177i c14177i = this.f56310go;
        if (c14177i != null) {
            c14177i.mo61195a(C15668m.getActivityFromContext(this.mContext), this.mAdResultData, new InterfaceC14178j() { // from class: com.kwad.components.ad.nativead.c.a.4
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
                public final InterfaceC15648g getTouchCoordsView() {
                    return null;
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final String getTkTemplateId() {
                    return C15133b.m69067du(C13238a.this.mAdTemplate).templateId;
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final String getTKReaderScene() {
                    return "tk_native_interact_card";
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final FrameLayout getTKContainer() {
                    return C13238a.this.f56311gp;
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
                    if (C13238a.this.f56311gp != null) {
                        C13238a.this.f56311gp.setVisibility(8);
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: aE */
                public final void mo59193aE() {
                    if (C13238a.this.f56311gp != null) {
                        C13238a.this.f56311gp.setVisibility(0);
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
                    interfaceC14529t.mo65540c(new C14057ax(new C14057ax.b() { // from class: com.kwad.components.ad.nativead.c.a.4.1
                        @Override // com.kwad.components.core.webview.jshandler.C14057ax.b
                        /* JADX INFO: renamed from: b */
                        public final void mo60732b(InterfaceC14171d interfaceC14171d, AdMatrixInfo.ShakeInfo shakeInfo) {
                            C13238a.this.m60707a(interfaceC14171d, shakeInfo);
                        }

                        @Override // com.kwad.components.core.webview.jshandler.C14057ax.b
                        /* JADX INFO: renamed from: b */
                        public final void mo60731b(InterfaceC14171d interfaceC14171d, AdMatrixInfo.RotateInfo rotateInfo) {
                            C13238a.this.m60706a(interfaceC14171d, rotateInfo);
                        }

                        @Override // com.kwad.components.core.webview.jshandler.C14057ax.b
                        /* JADX INFO: renamed from: a */
                        public final void mo60730a(InterfaceC14171d interfaceC14171d, AdMatrixInfo.ShakeInfo shakeInfo, AdMatrixInfo.RotateInfo rotateInfo) {
                            C13238a.this.m60707a(interfaceC14171d, shakeInfo);
                            C13238a.this.m60706a(interfaceC14171d, rotateInfo);
                        }
                    }));
                    interfaceC14529t.mo65540c(new C14095z(c15229b, C13238a.this.mApkDownloadHelper, (InterfaceC15249a) C13238a.this.f56310go, true));
                    interfaceC14529t.mo65540c(new C14079j(new InterfaceC14085p() { // from class: com.kwad.components.ad.nativead.c.a.4.2
                        @Override // com.kwad.components.core.webview.jshandler.InterfaceC14085p
                        /* JADX INFO: renamed from: a */
                        public final void mo60733a(C14079j c14079j, String str) {
                            if (str.equals("getConvertCount")) {
                                c14079j.m65124cd(C13238a.this.mAdInfo.convertCount);
                            }
                        }
                    }));
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59201a(@Nullable C15252a c15252a) {
                    if (C13238a.this.f56315qC != null) {
                        C13238a.this.f56315qC.mo60776l(new FrameLayout(C13238a.this.mContext));
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59187a(C14038ae.a aVar) {
                    if (C13238a.this.f56311gp != null) {
                        aVar.width = C14445a.px2dip(C13238a.this.mContext, C13238a.this.f56311gp.getWidth());
                        aVar.height = C14445a.px2dip(C13238a.this.mContext, C13238a.this.f56311gp.getHeight());
                    }
                    if (aVar instanceof C14038ae.b) {
                        C13238a.this.f56318qF = ((C14038ae.b) aVar).aqp;
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59191a(WebCloseStatus webCloseStatus) {
                    C13238a.this.release();
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59188a(C14059az c14059az) {
                    C13238a.this.f56312iY = c14059az;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void mo59197a(C14027a.a aVar) {
                    byte b;
                    if (C13238a.this.f56315qC == null || aVar == null) {
                        return;
                    }
                    String str = aVar.aps;
                    switch (str.hashCode()) {
                        case -1929947611:
                            b = !str.equals("adShowCallback") ? (byte) -1 : (byte) 1;
                            break;
                        case -532703741:
                            if (str.equals("adDownloadConfirmTipShow")) {
                                b = 2;
                                break;
                            }
                            break;
                        case -268512828:
                            if (str.equals("adDownloadConfirmTipDismiss")) {
                                b = 3;
                                break;
                            }
                            break;
                        case 1844215864:
                            if (str.equals("handleDownloadDialog")) {
                                b = 4;
                                break;
                            }
                            break;
                        case 1852274314:
                            if (str.equals("adClickCallback")) {
                                b = 0;
                                break;
                            }
                            break;
                    }
                    if (b == 0) {
                        C13238a.this.f56315qC.mo60776l(new FrameLayout(C13238a.this.mContext));
                        return;
                    }
                    if (b == 1) {
                        C13238a.this.f56315qC.mo60775fy();
                    } else if (b == 2) {
                        C13238a.this.f56315qC.onDownloadTipsDialogShow();
                    } else {
                        if (b != 3) {
                            return;
                        }
                        C13238a.this.f56315qC.onDownloadTipsDialogDismiss();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m60707a(final InterfaceC14171d interfaceC14171d, AdMatrixInfo.ShakeInfo shakeInfo) {
        if (shakeInfo == null) {
            return;
        }
        float f = shakeInfo.acceleration;
        if (f <= 0.0f) {
            return;
        }
        this.f56314pm = new C13225b.e() { // from class: com.kwad.components.ad.nativead.c.a.5
            @Override // com.kwad.components.p890ad.nativead.C13225b.e
            /* JADX INFO: renamed from: b */
            public final boolean mo60635b(double d) {
                if (!C15609cb.m71322r(C13238a.this.f56311gp, (int) (C14969e.m68178Kd() * 100.0f)) || C13238a.this.m60717fx() || !C13225b.m60623ce()) {
                    return false;
                }
                interfaceC14171d.mo65084u(2, Double.toString(d));
                return true;
            }
        };
        C13225b.m60624ft().m60630a(C15133b.m69072dz(this.mAdTemplate) || C15132a.m68829am(this.mAdInfo), f, this.f56311gp, this.f56314pm, C15133b.m69016dK(this.mAdInfo));
        this.f56323qK = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m60706a(final InterfaceC14171d interfaceC14171d, AdMatrixInfo.RotateInfo rotateInfo) {
        if (rotateInfo == null) {
            return;
        }
        this.f56313pl = new C13225b.c() { // from class: com.kwad.components.ad.nativead.c.a.6
            @Override // com.kwad.components.p890ad.nativead.C13225b.c
            /* JADX INFO: renamed from: u */
            public final boolean mo60633u(String str) {
                if (!C15609cb.m71322r(C13238a.this.f56311gp, (int) (C14969e.m68178Kd() * 100.0f)) || C13238a.this.m60717fx() || !C13225b.m60623ce()) {
                    return false;
                }
                interfaceC14171d.mo65084u(1, str);
                return true;
            }
        };
        C13225b.m60624ft().m60629a(rotateInfo, this.mContext, this.f56313pl);
        this.f56324qL = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        try {
            C14059az c14059az = this.f56312iY;
            if (c14059az != null) {
                c14059az.m65094yz();
                this.f56312iY.m65089yA();
                this.f56312iY = null;
            }
            C14205c c14205c = this.f56309fx;
            if (c14205c != null) {
                c14205c.mo65467b(this.f56308fF);
                this.f56309fx.m65463Ab();
            }
            C14177i c14177i = this.f56310go;
            if (c14177i != null) {
                c14177i.mo61203kV();
            }
            ViewTreeObserver viewTreeObserver = this.f56316qD;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.f56316qD.removeOnGlobalLayoutListener(this.f56317qE);
                }
                this.f56316qD = null;
            }
            if (this.f56314pm != null) {
                C13225b.m60624ft().m60628a(this.f56314pm);
            }
            if (this.f56313pl != null) {
                C13225b.m60624ft().m60627a(this.f56313pl);
            }
            KSFrameLayout kSFrameLayout = this.f56311gp;
            if (kSFrameLayout != null) {
                kSFrameLayout.removeAllViews();
                this.f56311gp.setVisibility(8);
                this.f56311gp = null;
            }
            this.f56322qJ = true;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
        KSFrameLayout kSFrameLayout = this.f56311gp;
        if (kSFrameLayout == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = kSFrameLayout.getViewTreeObserver();
        this.f56316qD = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this.f56317qE);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        ViewTreeObserver viewTreeObserver = this.f56316qD;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f56316qD.removeOnGlobalLayoutListener(this.f56317qE);
            }
            this.f56316qD = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fx */
    public boolean m60717fx() {
        int i = this.mAdInfo.status;
        return i == 2 || i == 3;
    }

    public final void setAdInteractionListener(DialogInterfaceOnDismissListenerC13239d.a aVar) {
        this.f56315qC = aVar;
    }

    /* JADX INFO: renamed from: fR */
    public final boolean m60727fR() {
        return this.f56322qJ;
    }

    /* JADX INFO: renamed from: fS */
    public final boolean m60728fS() {
        return this.f56323qK;
    }

    /* JADX INFO: renamed from: fT */
    public final boolean m60729fT() {
        return this.f56324qL;
    }
}
