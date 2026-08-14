package com.kwad.components.p890ad.feed.widget;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.p1003l.C13767a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14057ax;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14062bb;
import com.kwad.components.core.webview.jshandler.C14093x;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g;
import com.kwad.components.core.webview.tachikoma.p1043b.C14118n;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14134d;
import com.kwad.components.core.webview.tachikoma.p1044c.C14139i;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14171d;
import com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b;
import com.kwad.components.model.FeedType;
import com.kwad.components.p890ad.feed.C13108b;
import com.kwad.components.p890ad.feed.C13110d;
import com.kwad.components.p890ad.feed.monitor.C13115b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.widget.InterfaceC15648g;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13133r extends AbstractDialogInterfaceOnDismissListenerC14206b<AdResultData, AdTemplate> implements InterfaceC15645d {

    /* JADX INFO: renamed from: ce */
    private KsAdVideoPlayConfig f55631ce;

    /* JADX INFO: renamed from: dp */
    private C14119o f55632dp;

    /* JADX INFO: renamed from: fU */
    private C13767a.b f55633fU;

    /* JADX INFO: renamed from: go */
    private C14177i f55634go;

    /* JADX INFO: renamed from: hC */
    private C13110d.b f55635hC;

    /* JADX INFO: renamed from: hD */
    private C13110d.d f55636hD;

    /* JADX INFO: renamed from: hP */
    private long f55637hP;

    /* JADX INFO: renamed from: hQ */
    private float f55638hQ;

    /* JADX INFO: renamed from: hR */
    private float f55639hR;

    /* JADX INFO: renamed from: jB */
    private KSFrameLayout f55640jB;

    /* JADX INFO: renamed from: jC */
    private C14059az f55641jC;

    /* JADX INFO: renamed from: jD */
    private InterfaceC15242c f55642jD;

    /* JADX INFO: renamed from: jE */
    private a f55643jE;

    /* JADX INFO: renamed from: jF */
    private FrameLayout.LayoutParams f55644jF;

    /* JADX INFO: renamed from: jg */
    private AbstractDialogInterfaceOnDismissListenerC14206b f55645jg;

    /* JADX INFO: renamed from: jh */
    private boolean f55646jh;

    /* JADX INFO: renamed from: jr */
    private AbstractDialogInterfaceOnDismissListenerC14206b.a f55647jr;
    private C13609d mApkDownloadHelper;
    private int mHeight;
    private boolean mIsNative;
    private int mWidth;

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.widget.r$a */
    public interface a {
        /* JADX INFO: renamed from: e */
        void mo59553e(int i, String str);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
    }

    public C13133r(@NonNull Context context) {
        this(context, null);
    }

    private C13133r(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    private C13133r(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.mWidth = getContext().getResources().getDisplayMetrics().widthPixels;
        this.mIsNative = false;
        this.f55647jr = new AbstractDialogInterfaceOnDismissListenerC14206b.a() { // from class: com.kwad.components.ad.feed.widget.r.9
            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onAdClicked() {
                if (C13133r.this.avs != null) {
                    C13133r.this.avs.onAdClicked();
                }
                C13115b.m59594a(C13133r.this.mAdTemplate, 1, C13133r.this.getStayTime());
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onAdShow() {
                if (C13133r.this.mIsNative) {
                    if (C13133r.this.avs != null) {
                        C13133r.this.avs.onAdShow();
                    }
                    C14554b c14554b = new C14554b();
                    C14543a.a aVar = new C14543a.a();
                    FeedType feedTypeFromInt = FeedType.fromInt(C13133r.this.mAdTemplate.type, C13133r.this.mAdTemplate.defaultType);
                    if (feedTypeFromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        feedTypeFromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    aVar.templateId = String.valueOf(feedTypeFromInt.getType());
                    aVar.aLh = String.valueOf(feedTypeFromInt.getFeedDefaultType() == null ? 0 : feedTypeFromInt.getFeedDefaultType().getDefaultType());
                    c14554b.m67223b(aVar);
                    c14554b.m67247z(C13133r.this.getHeight(), C13133r.this.mWidth);
                    C13959b.m64682wF().m64683a(C13133r.this.mAdTemplate, null, c14554b);
                    C13115b.m59608i(C13133r.this.mAdTemplate, 1, 3);
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDislikeClicked() {
                if (C13133r.this.avs != null) {
                    C13133r.this.avs.onDislikeClicked();
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDownloadTipsDialogShow() {
                if (C13133r.this.avs != null) {
                    C13133r.this.avs.onDownloadTipsDialogShow();
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDownloadTipsDialogDismiss() {
                if (C13133r.this.avs != null) {
                    C13133r.this.avs.onDownloadTipsDialogDismiss();
                }
            }
        };
        init(context);
    }

    private void init(Context context) {
        int iM68205a = C14969e.m68205a(C14967c.aPw);
        final WeakReference weakReference = new WeakReference(C15668m.getActivityFromContext(context));
        this.f55634go = new C14177i(context, iM68205a, iM68205a);
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.ad.feed.widget.r.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                C13133r.this.onRelease();
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRelease() {
        C14177i c14177i = this.f55634go;
        if (c14177i != null) {
            c14177i.mo61203kV();
        }
        C14059az c14059az = this.f55641jC;
        if (c14059az != null) {
            c14059az.onDestroy();
        }
        C13110d.d dVar = this.f55636hD;
        if (dVar != null) {
            C13110d.m59559a(dVar);
        }
        C13110d.b bVar = this.f55635hC;
        if (bVar != null) {
            C13110d.m59558a(bVar);
        }
        C13110d.m59554D(this.mContext);
        C13110d.m59555E(this.mContext);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: bC */
    public final void mo59625bC() {
        this.f55640jB = (KSFrameLayout) findViewById(C14385R.id.ksad_container);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cT */
    public void m59931cT() {
        if (this.f55640jB != null) {
            this.f55644jF = new FrameLayout.LayoutParams(this.f55640jB.getLayoutParams());
        }
    }

    public final void setWidth(int i) {
        if (i <= 0) {
            i = getContext().getResources().getDisplayMetrics().widthPixels;
        }
        this.mWidth = i;
    }

    public final void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.f55631ce = ksAdVideoPlayConfig;
        m59933cV();
        m59934cW();
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        super.mo59300bz();
        C13767a.m63956tm().m63957a(getCurrentVoiceItem());
        C14059az c14059az = this.f55641jC;
        if (c14059az != null) {
            c14059az.m65090yB();
        }
        setLifeStatue("pageVisiable");
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        super.mo59299bA();
        C14059az c14059az = this.f55641jC;
        if (c14059az != null) {
            c14059az.m65091yC();
            C13767a.m63956tm().m63958c(this.f55633fU);
        }
        setLifeStatue("pageInvisiable");
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: d */
    public final void mo59628d(@NonNull AdResultData adResultData) {
        super.mo59628d(adResultData);
        C13609d c13609d = new C13609d(this.mAdTemplate);
        this.mApkDownloadHelper = c13609d;
        c13609d.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
        this.f55637hP = SystemClock.elapsedRealtime();
        if (C15133b.m69004dB(this.mAdTemplate) > 0.0d) {
            this.mHeight = (int) (((double) this.mWidth) * C15133b.m69004dB(this.mAdTemplate));
        } else {
            this.mHeight = this.f55640jB.getHeight();
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f55634go.mo61195a(C15668m.getActivityFromContext(this.mContext), adResultData, new InterfaceC14178j() { // from class: com.kwad.components.ad.feed.widget.r.5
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
            /* JADX INFO: renamed from: g */
            public final void mo59204g(AdTemplate adTemplate) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final InterfaceC15648g getTouchCoordsView() {
                return null;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final String getTkTemplateId() {
                return C15133b.m69131ew(C13133r.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final String getTKReaderScene() {
                return "tk_feed_tk_card";
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final FrameLayout getTKContainer() {
                C13133r.this.m59931cT();
                return C13133r.this.f55640jB;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
                C13133r.this.m59935cX();
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: aE */
            public final void mo59193aE() {
                if (C13133r.this.f55643jE != null) {
                    C13133r.this.f55643jE.mo59553e(3, "");
                }
                C14994c.m68247d("TKFeedView", "TK load success, cost time: " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
                if (C13133r.this.f55634go.m65375yV()) {
                    return;
                }
                interfaceC14529t.mo65540c(new C14118n() { // from class: com.kwad.components.ad.feed.widget.r.5.1
                    @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
                    /* JADX INFO: renamed from: a */
                    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                        super.mo59961a(str, interfaceC15242c);
                        C13133r.this.f55642jD = interfaceC15242c;
                        C13133r.this.m59933cV();
                    }
                });
                interfaceC14529t.mo65540c(new C14093x() { // from class: com.kwad.components.ad.feed.widget.r.5.2
                    @Override // com.kwad.components.core.webview.jshandler.C14093x
                    /* JADX INFO: renamed from: b */
                    public final void mo59963b(C14155y c14155y) {
                        super.mo59963b(c14155y);
                        if (C13958a.m64675aO(C13133r.this.mContext).m64679wD() && C13133r.this.f55632dp != null) {
                            C14144n c14144n = new C14144n();
                            c14144n.aut = true;
                            C13133r.this.f55632dp.m65181c(c14144n);
                        }
                        C13767a.m63956tm().m63957a(C13133r.this.getCurrentVoiceItem());
                        C13115b.m59593a(C13133r.this.mAdTemplate, 1, 1, C15132a.m68775M(C13133r.this.mAdInfo), null, SystemClock.elapsedRealtime() - C13133r.this.f55637hP);
                    }

                    @Override // com.kwad.components.core.webview.jshandler.C14093x
                    /* JADX INFO: renamed from: a */
                    public final void mo59962a(C14155y c14155y) {
                        super.mo59962a(c14155y);
                        C13115b.m59593a(C13133r.this.mAdTemplate, 2, 1, C15132a.m68775M(C13133r.this.mAdInfo), c14155y.errorReason, SystemClock.elapsedRealtime() - C13133r.this.f55637hP);
                        C13823a.m64115vL().m64142m(C13133r.this.mAdTemplate, c14155y.errorCode, c14155y.m65198zw());
                    }

                    @Override // com.kwad.components.core.webview.jshandler.C14093x
                    /* JADX INFO: renamed from: c */
                    public final void mo59964c(C14155y c14155y) {
                        super.mo59964c(c14155y);
                        C13767a.m63956tm().m63958c(C13133r.this.f55633fU);
                    }
                });
                C14062bb c14062bb = new C14062bb(new C14062bb.a() { // from class: com.kwad.components.ad.feed.widget.r.5.3
                    @Override // com.kwad.components.core.webview.jshandler.C14062bb.a
                    /* JADX INFO: renamed from: cR */
                    public final void mo59859cR() {
                        C13133r.this.m59929cL();
                    }
                });
                C14057ax c14057ax = new C14057ax(new C14057ax.a() { // from class: com.kwad.components.ad.feed.widget.r.5.4
                    @Override // com.kwad.components.core.webview.jshandler.C14057ax.a
                    /* JADX INFO: renamed from: c */
                    public final void mo59965c(InterfaceC14171d interfaceC14171d) {
                        C13133r.this.m59899a(interfaceC14171d);
                    }

                    @Override // com.kwad.components.core.webview.jshandler.C14057ax.a
                    /* JADX INFO: renamed from: d */
                    public final void mo59966d(InterfaceC14171d interfaceC14171d) {
                        C13133r.this.m59925b(interfaceC14171d);
                    }

                    @Override // com.kwad.components.core.webview.jshandler.C14057ax.a
                    /* JADX INFO: renamed from: e */
                    public final void mo59967e(InterfaceC14171d interfaceC14171d) {
                        C13133r.this.m59899a(interfaceC14171d);
                        C13133r.this.m59925b(interfaceC14171d);
                    }
                });
                interfaceC14529t.mo65540c(c14062bb);
                interfaceC14529t.mo65540c(c14057ax);
                interfaceC14529t.mo65540c(new C14095z(c15229b, C13133r.this.mApkDownloadHelper, (InterfaceC15249a) C13133r.this.f55634go, true));
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59201a(@Nullable C15252a c15252a) {
                if (C13133r.this.avs != null) {
                    C13133r.this.avs.onAdClicked();
                }
                C13133r.this.m59930cM();
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59187a(C14038ae.a aVar) {
                aVar.width = C14445a.px2dip(C13133r.this.mContext, C13133r.this.mWidth);
                aVar.height = C14445a.px2dip(C13133r.this.mContext, C13133r.this.mHeight);
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59190a(C14119o c14119o) {
                C13133r.this.f55632dp = c14119o;
                C13133r.this.f55632dp.m65180a(new C14119o.a() { // from class: com.kwad.components.ad.feed.widget.r.5.5
                    @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14119o.a
                    public final boolean isMuted() {
                        return C13133r.this.getMuteStatus();
                    }
                });
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59191a(WebCloseStatus webCloseStatus) {
                if (C13133r.this.f55641jC != null) {
                    C13133r.this.f55641jC.m65094yz();
                    C13133r.this.f55641jC.m65089yA();
                }
                C13133r.this.setLifeStatue("hideStart");
                C13133r.this.setLifeStatue("hideEnd");
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.r.5.6
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13133r.this.m65478zO();
                    }
                });
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59188a(C14059az c14059az) {
                C13133r.this.f55641jC = c14059az;
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: a */
            public final void mo59197a(C14027a.a aVar) {
                if (C13133r.this.avs != null) {
                    String str = aVar.aps;
                    str.hashCode();
                    switch (str) {
                        case "adShowCallback":
                            C13133r.this.avs.onAdShow();
                            break;
                        case "adDownloadConfirmTipCancel":
                        case "adDownloadConfirmTipDismiss":
                            C13133r.this.avs.onDownloadTipsDialogDismiss();
                            break;
                        case "adCloseCallback":
                            C13133r.this.avs.onDislikeClicked();
                            break;
                        case "adDownloadConfirmTipShow":
                            C13133r.this.avs.onDownloadTipsDialogShow();
                            break;
                        case "adClickCallback":
                            C13133r.this.avs.onAdClicked();
                            break;
                    }
                }
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            /* JADX INFO: renamed from: aG */
            public final void mo59203aG() {
                C13133r.this.f55634go.m65369a("setSensorMotionType", (String) null, new InterfaceC14522m() { // from class: com.kwad.components.ad.feed.widget.r.5.7
                    @Override // com.kwad.sdk.components.InterfaceC14522m
                    public final Object call(@Nullable Object... objArr) {
                        if (objArr != null && objArr.length != 0) {
                            try {
                                Object obj = objArr[0];
                                if (obj instanceof Integer) {
                                    int iIntValue = ((Integer) obj).intValue();
                                    if (iIntValue == 1) {
                                        C13133r.this.m59936cY();
                                    } else if (iIntValue == 2) {
                                        C13133r.this.m59937cZ();
                                    } else if (iIntValue == 3) {
                                        C13133r.this.m59936cY();
                                        C13133r.this.m59937cZ();
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        return null;
                    }
                });
                C13133r.this.m59934cW();
                C13133r.this.m59932cU();
                C13133r.this.m59927bT();
            }

            @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
            public final String getRegisterViewKey() {
                return "ksad-feed-card";
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bT */
    public void m59927bT() {
        C14144n c14144n = new C14144n();
        c14144n.aut = getMuteStatus();
        this.f55634go.m65369a("setVideoMuteStateListener", c14144n.toJson().toString(), (InterfaceC14522m) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cU */
    public void m59932cU() {
        this.f55634go.m65369a("setVideoPlayStatusCallback", (String) null, new AbstractC14103g() { // from class: com.kwad.components.ad.feed.widget.r.6
            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
            /* JADX INFO: renamed from: bV */
            public final void mo59497bV() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
            /* JADX INFO: renamed from: bW */
            public final void mo59498bW() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
            /* JADX INFO: renamed from: a */
            public final void mo59496a(C14155y c14155y) {
                C13115b.m59593a(C13133r.this.mAdTemplate, 2, 1, C15132a.m68775M(C13133r.this.mAdInfo), c14155y.errorReason, SystemClock.elapsedRealtime() - C13133r.this.f55637hP);
                C13823a.m64115vL().m64142m(C13133r.this.mAdTemplate, c14155y.errorCode, c14155y.m65198zw());
            }

            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
            /* JADX INFO: renamed from: bX */
            public final void mo59499bX() {
                C13767a.m63956tm().m63958c(C13133r.this.f55633fU);
            }

            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
            /* JADX INFO: renamed from: bY */
            public final void mo59500bY() {
                if (C13958a.m64675aO(C13133r.this.mContext).m64679wD() && C13133r.this.f55634go != null) {
                    C14144n c14144n = new C14144n();
                    c14144n.aut = C13133r.this.getMuteStatus();
                    C13133r.this.f55634go.m65369a("setVideoMuteStateListener", c14144n.toJson().toString(), (InterfaceC14522m) null);
                }
                C13767a.m63956tm().m63957a(C13133r.this.getCurrentVoiceItem());
                C13115b.m59593a(C13133r.this.mAdTemplate, 1, 1, C15132a.m68775M(C13133r.this.mAdInfo), null, SystemClock.elapsedRealtime() - C13133r.this.f55637hP);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0044 A[PHI: r1
  0x0044: PHI (r1v3 boolean) = (r1v0 boolean), (r1v1 boolean), (r1v0 boolean), (r1v0 boolean) binds: [B:18:0x0040, B:20:0x0043, B:10:0x0021, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean getMuteStatus() {
        boolean z;
        boolean z2 = true;
        if (C14969e.m68219hO() || !C13958a.m64675aO(this.mContext).m64679wD()) {
            if (this.f55633fU != null) {
                C13767a.m63956tm();
                if (C13767a.m63955b(this.f55633fU)) {
                    KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f55631ce;
                    if ((ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) && ((KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig).getVideoSoundValue() != 0) {
                        z = !this.f55631ce.isVideoSoundEnable();
                    } else {
                        if (C15132a.m68934ch(this.mAdInfo)) {
                            z2 = false;
                        }
                        z = z2;
                    }
                } else {
                    z = z2;
                }
            }
        }
        R r = this.mAdTemplate;
        if (r != 0) {
            r.mIsAudioEnable = !z;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cV */
    public void m59933cV() {
        if (this.f55642jD == null) {
            return;
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.r.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14134d c14134d = new C14134d();
                boolean zIsNetworkConnected = C15562aq.isNetworkConnected(C13133r.this.mContext);
                boolean zIsWifiConnected = C15562aq.isWifiConnected(C13133r.this.mContext);
                if (C13133r.this.f55631ce instanceof KSAdVideoPlayConfigImpl) {
                    KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) C13133r.this.f55631ce;
                    c14134d.auk = C13133r.this.m59902a(zIsNetworkConnected, zIsWifiConnected, kSAdVideoPlayConfigImpl, kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
                } else {
                    c14134d.auk = C13133r.this.m59926b(zIsNetworkConnected, zIsWifiConnected);
                }
                C13133r.this.f55642jD.mo64925b(c14134d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cW */
    public void m59934cW() {
        C14177i c14177i = this.f55634go;
        if (c14177i == null || c14177i.m65377zl() == null) {
            return;
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.widget.r.8
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14134d c14134d = new C14134d();
                boolean zIsNetworkConnected = C15562aq.isNetworkConnected(C13133r.this.mContext);
                boolean zIsWifiConnected = C15562aq.isWifiConnected(C13133r.this.mContext);
                if (C13133r.this.f55631ce instanceof KSAdVideoPlayConfigImpl) {
                    KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) C13133r.this.f55631ce;
                    c14134d.auk = C13133r.this.m59902a(zIsNetworkConnected, zIsWifiConnected, kSAdVideoPlayConfigImpl, kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
                } else {
                    c14134d.auk = C13133r.this.m59926b(zIsNetworkConnected, zIsWifiConnected);
                }
                if (C13133r.this.f55634go != null) {
                    C13133r.this.f55634go.m65369a("setVideoAutoPlayListener", c14134d.toJson().toString(), (InterfaceC14522m) null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m59902a(boolean z, boolean z2, KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl, int i) {
        if (i == 1) {
            return z;
        }
        if (i == 2) {
            return z2;
        }
        if (i == 3) {
            return false;
        }
        if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
            return kSAdVideoPlayConfigImpl.isDataFlowAutoStart() ? z : z2;
        }
        return m59926b(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m59926b(boolean z, boolean z2) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        if (C15132a.m68936cj(adInfoM69168eO)) {
            return z;
        }
        if (C15132a.m68937ck(adInfoM69168eO)) {
            return z2;
        }
        if (C15132a.m68938cl(adInfoM69168eO)) {
            return false;
        }
        return C14969e.m68128JW() ? z : z2;
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    /* JADX INFO: renamed from: aa */
    public final void mo59849aa() {
        if (this.mAdTemplate.mPvReported || this.mAdTemplate.mHasAdShow) {
            return;
        }
        C14059az c14059az = this.f55641jC;
        if (c14059az != null) {
            c14059az.m65092yx();
            this.f55641jC.m65093yy();
            C13115b.m59608i(this.mAdTemplate, 3, 3);
        }
        if (this.f55634go.m65377zl() != null) {
            setLifeStatue("showStart");
            setLifeStatue("showEnd");
            C13115b.m59608i(this.mAdTemplate, 3, 3);
        }
        AbstractDialogInterfaceOnDismissListenerC14206b.a aVar = this.avs;
        if (aVar != null) {
            aVar.onAdShow();
            this.mAdTemplate.mHasAdShow = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cX */
    public void m59935cX() {
        if (this.f55645jg == null) {
            this.mIsNative = true;
            int iM68881bk = C15132a.m68881bk(this.mAdInfo);
            Context context = this.mContext;
            R r = this.mAdTemplate;
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206bM59534a = C13108b.m59534a(context, FeedType.fromInt(r.type, r.defaultType), iM68881bk);
            this.f55645jg = abstractDialogInterfaceOnDismissListenerC14206bM59534a;
            if (abstractDialogInterfaceOnDismissListenerC14206bM59534a != null) {
                int iM66635a = C14445a.m66635a(this.mContext, 16.0f);
                FrameLayout.LayoutParams layoutParams = this.f55644jF;
                if (layoutParams != null) {
                    this.f55640jB.setLayoutParams(layoutParams);
                }
                this.f55645jg.setMargin(iM66635a);
                this.f55640jB.removeAllViews();
                this.f55645jg.setInnerAdInteractionListener(this.f55647jr);
                this.f55640jB.addView(this.f55645jg);
                a aVar = this.f55643jE;
                if (aVar != null) {
                    aVar.mo59553e(1, "");
                }
                this.f55645jg.mo59628d(this.mAdResultData);
                AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = this.f55645jg;
                if (abstractDialogInterfaceOnDismissListenerC14206b instanceof AbstractViewOnClickListenerC13118c) {
                    ((AbstractViewOnClickListenerC13118c) abstractDialogInterfaceOnDismissListenerC14206b).m59667b(this.f55631ce);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cM */
    public void m59930cM() {
        if (this.f55646jh) {
            return;
        }
        this.f55646jh = true;
        C13115b.m59594a(this.mAdTemplate, 3, getStayTime());
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b
    public final int getLayoutId() {
        return C14385R.layout.ksad_feed_tkview;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (!C14969e.m68183Ki() || !C15135d.m69152eD(this.mAdTemplate)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (C15133b.m68994cR(this.mAdTemplate) == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        m59923b(motionEvent);
        if ((action == 2 || action == 3) && this.f55640jB != null && !this.mIsNative && Math.abs(motionEvent.getX() - this.f55638hQ) > 0.0f) {
            this.f55640jB.requestDisallowInterceptTouchEvent(true);
            double dAbs = Math.abs(motionEvent.getX() - this.f55638hQ);
            double dAbs2 = Math.abs(motionEvent.getY() - this.f55639hR);
            if (Math.tan(r1.maxRange) * dAbs < dAbs2 || Math.tan(r1.minRange) * dAbs < dAbs2) {
                this.f55640jB.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        super.mo59080ae();
    }

    @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
    }

    /* JADX INFO: renamed from: b */
    private void m59923b(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.f55638hQ = motionEvent.getX();
            this.f55639hR = motionEvent.getY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13767a.b getCurrentVoiceItem() {
        if (this.f55633fU == null) {
            this.f55633fU = new C13767a.b(new C13767a.c() { // from class: com.kwad.components.ad.feed.widget.r.10
                @Override // com.kwad.components.core.p1003l.C13767a.c
                /* JADX INFO: renamed from: bL */
                public final void mo59447bL() {
                }
            });
        }
        return this.f55633fU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cL */
    public void m59929cL() {
        float fM69071dy = C15133b.m69071dy(this.mAdTemplate);
        if (this.f55636hD == null) {
            this.f55636hD = new C13110d.d() { // from class: com.kwad.components.ad.feed.widget.r.11
                @Override // com.kwad.components.p890ad.feed.C13110d.d
                /* JADX INFO: renamed from: b */
                public final boolean mo59577b(final double d) {
                    if (!C15609cb.m71322r(C13133r.this.f55640jB, (int) (C14969e.m68178Kd() * 100.0f)) || !C13133r.this.m65476fx() || !C13110d.m59564ce()) {
                        return false;
                    }
                    C13606a.m63178a(new C13606a.a(C13133r.this.getContext()).m63206aJ(C13133r.this.mAdTemplate).m63229b(C13133r.this.mApkDownloadHelper).m63210aN(2).m63221as(false).m63223au(false).m63209aM(157).m63208aL(5).m63225aw(true).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.feed.widget.r.11.1
                        @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                        public final void onAdClicked() {
                            C14994c.m68247d("TKFeedView", "convertEnable End" + C15136e.m69178eY(C13133r.this.mAdTemplate));
                            C14554b c14554b = new C14554b();
                            c14554b.m67246j(d);
                            c14554b.m67225ec(157);
                            C13133r.this.m65475c(c14554b);
                        }
                    }));
                    return true;
                }
            };
        }
        C13110d.m59562a(C15133b.m69012dI(this.mAdInfo), fM69071dy, this.mContext, this.f55636hD, C15133b.m69013dJ(this.mAdInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cY */
    public void m59936cY() {
        AdMatrixInfo.RotateInfo rotateInfoM69019dM = C15133b.m69019dM(this.mAdTemplate);
        if (this.f55635hC == null) {
            this.f55635hC = new C13110d.b() { // from class: com.kwad.components.ad.feed.widget.r.12
                @Override // com.kwad.components.p890ad.feed.C13110d.b
                /* JADX INFO: renamed from: u */
                public final boolean mo59574u(String str) {
                    if (!C15609cb.m71322r(C13133r.this.f55640jB, (int) (C14969e.m68178Kd() * 100.0f)) || !C13133r.this.m65476fx() || !C13110d.m59564ce()) {
                        return false;
                    }
                    C13133r.this.f55634go.m65369a("setSensorParams", new C14139i(1, str).toJson().toString(), (InterfaceC14522m) null);
                    return true;
                }
            };
        }
        C13110d.m59561a(rotateInfoM69019dM, this.mContext, this.f55635hC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cZ */
    public void m59937cZ() {
        float fM69071dy = C15133b.m69071dy(this.mAdTemplate);
        if (this.f55636hD == null) {
            this.f55636hD = new C13110d.d() { // from class: com.kwad.components.ad.feed.widget.r.2
                @Override // com.kwad.components.p890ad.feed.C13110d.d
                /* JADX INFO: renamed from: b */
                public final boolean mo59577b(double d) {
                    if (!C15609cb.m71322r(C13133r.this.f55640jB, (int) (C14969e.m68178Kd() * 100.0f)) || !C13133r.this.m65476fx() || !C13110d.m59564ce()) {
                        return false;
                    }
                    C13133r.this.f55634go.m65369a("setSensorParams", new C14139i(2, Double.toString(d)).toJson().toString(), (InterfaceC14522m) null);
                    return true;
                }
            };
        }
        C13110d.m59562a(C15133b.m69012dI(this.mAdInfo), fM69071dy, this.mContext, this.f55636hD, C15133b.m69013dJ(this.mAdInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m59899a(final InterfaceC14171d interfaceC14171d) {
        float fM69071dy = C15133b.m69071dy(this.mAdTemplate);
        if (this.f55636hD == null) {
            this.f55636hD = new C13110d.d() { // from class: com.kwad.components.ad.feed.widget.r.3
                @Override // com.kwad.components.p890ad.feed.C13110d.d
                /* JADX INFO: renamed from: b */
                public final boolean mo59577b(double d) {
                    if (!C15609cb.m71322r(C13133r.this.f55640jB, (int) (C14969e.m68178Kd() * 100.0f)) || !C13133r.this.m65476fx() || !C13110d.m59564ce()) {
                        return false;
                    }
                    interfaceC14171d.mo65084u(2, Double.toString(d));
                    return true;
                }
            };
        }
        C13110d.m59562a(C15133b.m69012dI(this.mAdInfo), fM69071dy, this.mContext, this.f55636hD, C15133b.m69013dJ(this.mAdInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m59925b(final InterfaceC14171d interfaceC14171d) {
        AdMatrixInfo.RotateInfo rotateInfoM69019dM = C15133b.m69019dM(this.mAdTemplate);
        if (this.f55635hC == null) {
            this.f55635hC = new C13110d.b() { // from class: com.kwad.components.ad.feed.widget.r.4
                @Override // com.kwad.components.p890ad.feed.C13110d.b
                /* JADX INFO: renamed from: u */
                public final boolean mo59574u(String str) {
                    if (!C15609cb.m71322r(C13133r.this.f55640jB, (int) (C14969e.m68178Kd() * 100.0f)) || !C13133r.this.m65476fx() || !C13110d.m59564ce()) {
                        return false;
                    }
                    interfaceC14171d.mo65084u(1, str);
                    return true;
                }
            };
        }
        C13110d.m59561a(rotateInfoM69019dM, this.mContext, this.f55635hC);
    }

    public final void setLifeStatue(String str) {
        C14177i c14177i = this.f55634go;
        if (c14177i != null) {
            c14177i.m65369a("setLifeStatus", str, (InterfaceC14522m) null);
        }
    }

    public final void setTKLoadListener(a aVar) {
        a aVar2 = this.f55643jE;
        if (aVar2 != null) {
            aVar2.mo59553e(this.mIsNative ? 1 : 3, "");
        }
        this.f55643jE = aVar;
    }
}
