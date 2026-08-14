package com.kwad.components.core.webview.tachikoma;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c;
import com.kwad.components.core.offline.p1008a.p1014f.p1015a.C13784a;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p1034s.p1035a.C13954a;
import com.kwad.components.core.p1037t.C13968k;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.p976e.p981e.C13618g;
import com.kwad.components.core.p976e.p981e.InterfaceC13617f;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.proxy.launchdialog.C13927e;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14034aa;
import com.kwad.components.core.webview.jshandler.C14035ab;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14039af;
import com.kwad.components.core.webview.jshandler.C14042ai;
import com.kwad.components.core.webview.jshandler.C14045al;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14051ar;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14056aw;
import com.kwad.components.core.webview.jshandler.C14058ay;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14063bc;
import com.kwad.components.core.webview.jshandler.C14064bd;
import com.kwad.components.core.webview.jshandler.C14072c;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.C14086q;
import com.kwad.components.core.webview.jshandler.C14087r;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.jshandler.p1041a.C14028a;
import com.kwad.components.core.webview.jshandler.p1041a.C14031d;
import com.kwad.components.core.webview.jshandler.p1041a.C14032e;
import com.kwad.components.core.webview.jshandler.p1041a.C14033f;
import com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14098b;
import com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14099c;
import com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14100d;
import com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14102f;
import com.kwad.components.core.webview.tachikoma.p1042a.C14097a;
import com.kwad.components.core.webview.tachikoma.p1042a.C14101e;
import com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14108d;
import com.kwad.components.core.webview.tachikoma.p1043b.C14105a;
import com.kwad.components.core.webview.tachikoma.p1043b.C14107c;
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.components.core.webview.tachikoma.p1043b.C14114j;
import com.kwad.components.core.webview.tachikoma.p1043b.C14115k;
import com.kwad.components.core.webview.tachikoma.p1043b.C14116l;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1043b.C14122r;
import com.kwad.components.core.webview.tachikoma.p1043b.C14123s;
import com.kwad.components.core.webview.tachikoma.p1043b.C14124t;
import com.kwad.components.core.webview.tachikoma.p1043b.C14126v;
import com.kwad.components.core.webview.tachikoma.p1043b.C14128x;
import com.kwad.components.core.webview.tachikoma.p1044c.C14132b;
import com.kwad.components.core.webview.tachikoma.p1044c.C14137g;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14145o;
import com.kwad.components.core.webview.tachikoma.p1044c.C14149s;
import com.kwad.components.core.webview.tachikoma.p1044c.C14150t;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14156z;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1046e.C14165b;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14173f;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.components.offline.api.OfflineHostProvider;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompo;
import com.kwad.components.offline.api.p1051tk.TKDownloadListener;
import com.kwad.components.offline.api.p1051tk.TkLoggerReporter;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.components.offline.api.p1051tk.model.report.TKPerformMsg;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.api.proxy.app.FeedDownloadActivity;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.commercial.p1091d.C14481a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.components.InterfaceC14518i;
import com.kwad.sdk.components.InterfaceC14519j;
import com.kwad.sdk.components.InterfaceC14520k;
import com.kwad.sdk.components.InterfaceC14521l;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.components.InterfaceC14523n;
import com.kwad.sdk.components.InterfaceC14524o;
import com.kwad.sdk.components.InterfaceC14526q;
import com.kwad.sdk.components.InterfaceC14527r;
import com.kwad.sdk.components.InterfaceC14528s;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.download.C15012d;
import com.kwad.sdk.core.download.C15013e;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.core.view.InterfaceC15216c;
import com.kwad.sdk.core.view.InterfaceC15218e;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.C15256e;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15246g;
import com.kwad.sdk.core.webview.p1139d.C15248a;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.export.proxy.AdHttpBodyBuilder;
import com.kwad.sdk.export.proxy.AdHttpFormDataBuilder;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15624l;
import com.kwad.sdk.utils.C15637y;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tao.log.statistics.TLogEventConst;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Future;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.i */
/* JADX INFO: loaded from: classes5.dex */
public class C14177i implements InterfaceC13617f, InterfaceC14526q, InterfaceC15216c, InterfaceC15249a {
    private static Map<Integer, WeakReference<DialogFragmentC14162e>> asQ = new HashMap();

    /* JADX INFO: renamed from: AN */
    private final C14156z f59506AN;

    /* JADX INFO: renamed from: Cj */
    protected long f59507Cj;

    /* JADX INFO: renamed from: Kk */
    private long f59508Kk;
    private StyleTemplate akN;
    private long alK;
    private long alL;
    private C14056aw aoB;
    private C15012d aoC;
    private InterfaceC13786c asA;
    private Future<?> asB;
    private InterfaceC14529t asC;
    private C14120p asD;
    private C14058ay asE;
    private C14063bc asF;
    private InterfaceC15218e asG;
    private TextView asH;
    private boolean asI;
    private boolean asJ;
    private boolean asK;
    private boolean asL;
    private boolean asM;
    private int asN;
    private long asO;
    private Map<String, Object> asP;
    private int asR;
    private int asS;
    private boolean asT;
    private String asU;
    private String asV;
    private boolean asW;
    protected C15256e asX;
    private InterfaceC14524o asY;
    private int asZ;

    @Nullable
    private WeakReference<Activity> asw;
    private DialogFragmentC14162e asx;
    protected InterfaceC14178j asy;
    private InterfaceC15246g asz;
    private long ata;
    private long atb;
    private long atc;
    private long atd;
    private long ate;
    private C14101e atf;
    private KsAdWebView.InterfaceC15221b atg;
    private a ath;
    private InterfaceC14527r ati;
    private InterfaceC14520k atj;
    private final Runnable atk;
    private final Runnable atl;

    /* JADX INFO: renamed from: fk */
    private C14059az f59509fk;

    /* JADX INFO: renamed from: kf */
    private final C14012m f59510kf;

    @NonNull
    private AdResultData mAdResultData;
    protected final Context mContext;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.i$a */
    public interface a {
        void onFailed();

        void onSuccess();
    }

    /* JADX INFO: renamed from: a */
    public void mo60140a(C15229b c15229b, C13609d c13609d, InterfaceC14529t interfaceC14529t, ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: f */
    public void mo59195f(String str, String str2) {
    }

    /* JADX INFO: renamed from: g */
    public void mo59196g(String str, String str2) {
    }

    /* JADX INFO: renamed from: pz */
    public boolean mo63113pz() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m65298a(C14177i c14177i, boolean z) {
        c14177i.asI = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m65307b(C14177i c14177i, boolean z) {
        c14177i.asJ = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m65319c(C14177i c14177i, boolean z) {
        c14177i.asM = true;
        return true;
    }

    public C14177i(Context context) {
        this(context, true);
    }

    public C14177i(Context context, boolean z) {
        this.asI = false;
        this.asJ = false;
        this.asK = false;
        this.asL = false;
        this.asM = false;
        this.asN = 0;
        this.f59507Cj = -1L;
        this.asR = 1000;
        this.asS = 0;
        this.asT = true;
        this.asX = new C15256e();
        this.atg = new KsAdWebView.InterfaceC15221b() { // from class: com.kwad.components.core.webview.tachikoma.i.1
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onSuccess() {
                if (C14177i.this.aoB != null) {
                    C14177i.this.aoB.onSuccess();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onFailed() {
                if (C14177i.this.aoB != null) {
                    C14177i.this.aoB.onFailed();
                }
            }
        };
        this.ath = new a() { // from class: com.kwad.components.core.webview.tachikoma.i.47
            @Override // com.kwad.components.core.webview.tachikoma.C14177i.a
            public final void onSuccess() {
                C14994c.m68247d("TKLoadController", "JS执行成功");
            }

            @Override // com.kwad.components.core.webview.tachikoma.C14177i.a
            public final void onFailed() {
                C14177i.this.m65315c(TKRenderFailReason.RENDER_ERROR);
                C14994c.m68247d("TKLoadController", "JS执行失败");
            }
        };
        this.ati = new InterfaceC14527r() { // from class: com.kwad.components.core.webview.tachikoma.i.4
            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: a */
            public final void mo65381a(InterfaceC14521l interfaceC14521l) {
                StyleTemplate styleTemplate;
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN == null) {
                    C14962b.m68046LW();
                    activityM65346yN = C14962b.getCurrentActivity();
                }
                if (activityM65346yN == null || activityM65346yN.isFinishing()) {
                    interfaceC14521l.callbackPageStatus(false, "no host activity");
                    return;
                }
                final String viewKey = interfaceC14521l.getViewKey();
                if (viewKey == null) {
                    styleTemplate = new StyleTemplate();
                    try {
                        styleTemplate.parseJson(styleTemplate, new JSONObject(interfaceC14521l.getStyleTemplate()));
                    } catch (Throwable th) {
                        C14994c.printStackTrace(th);
                        interfaceC14521l.callbackPageStatus(false, "template parse failed");
                        return;
                    }
                } else {
                    styleTemplate = null;
                }
                DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
                bVar.m65223a(C14177i.this.mAdResultData);
                bVar.m65227c(interfaceC14521l);
                if (styleTemplate != null) {
                    bVar.m65222a(styleTemplate);
                }
                if (viewKey != null) {
                    bVar.m65221a(new AbstractC14179k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.1
                        @Override // com.kwad.components.core.webview.tachikoma.AbstractC14179k
                        /* JADX INFO: renamed from: a */
                        public final InterfaceC14524o mo65384a(Object... objArr) {
                            if (C14177i.this.asC != null) {
                                return C14177i.this.asC.mo65535a(viewKey, objArr);
                            }
                            return null;
                        }
                    });
                }
                DialogFragmentC14162e dialogFragmentC14162eM65209b = DialogFragmentC14162e.m65209b(bVar);
                dialogFragmentC14162eM65209b.show(activityM65346yN.getFragmentManager(), "");
                C14177i.asQ.put(Integer.valueOf(interfaceC14521l.getDialogId()), new WeakReference(dialogFragmentC14162eM65209b));
            }

            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: b */
            public final void mo65383b(InterfaceC14521l interfaceC14521l) {
                WeakReference weakReference = (WeakReference) C14177i.asQ.get(Integer.valueOf(interfaceC14521l.getDialogId()));
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((DialogFragmentC14162e) weakReference.get()).dismiss();
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo65382a(InterfaceC14523n interfaceC14523n) {
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN != null) {
                    C14962b.m68046LW();
                    if (activityM65346yN != C14962b.getCurrentActivity()) {
                        C14962b.m68046LW();
                        activityM65346yN = C14962b.getCurrentActivity();
                    }
                }
                if (activityM65346yN == null) {
                    interfaceC14523n.callbackPageStatus(false, "no host activity");
                    return;
                }
                Intent intent = interfaceC14523n.getIntent();
                if (!TextUtils.isEmpty(interfaceC14523n.getTemplateString()) || !TextUtils.isEmpty(interfaceC14523n.getViewKey())) {
                    C15534c.putComponentProxy(FeedDownloadActivity.class, C13954a.class);
                    int iM64663ww = C13954a.m64663ww();
                    C13954a.m64658a(iM64663ww, "native_intent", interfaceC14523n);
                    if (C14177i.this.mAdResultData != null) {
                        intent.putExtra("ad_result_cache_idx", C13579f.m63023oU().m63027l(C14177i.this.mAdResultData));
                    }
                    if (!TextUtils.isEmpty(interfaceC14523n.getTemplateString())) {
                        intent.putExtra("tk_style_template", interfaceC14523n.getTemplateString());
                    } else {
                        final String viewKey = interfaceC14523n.getViewKey();
                        C13954a.m64658a(iM64663ww, "tk_view_holder", new AbstractC14179k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.2
                            @Override // com.kwad.components.core.webview.tachikoma.AbstractC14179k
                            /* JADX INFO: renamed from: a */
                            public final InterfaceC14524o mo65384a(Object... objArr) {
                                if (C14177i.this.asC != null) {
                                    return C14177i.this.asC.mo65535a(viewKey, objArr);
                                }
                                return null;
                            }
                        });
                    }
                    intent.putExtra("tk_id", iM64663ww);
                    intent.setClass(C14177i.this.mContext, FeedDownloadActivity.class);
                } else if (!TextUtils.isEmpty(interfaceC14523n.getClassName())) {
                    try {
                        C15534c.putComponentProxy(FeedDownloadActivity.class, Class.forName(interfaceC14523n.getClassName()));
                        intent.setClass(C14177i.this.mContext, FeedDownloadActivity.class);
                    } catch (ClassNotFoundException e) {
                        interfaceC14523n.callbackPageStatus(false, e.getMessage());
                        return;
                    }
                }
                if (!TextUtils.isEmpty(interfaceC14523n.getUrl())) {
                    intent.setData(Uri.parse(interfaceC14523n.getUrl()));
                    int intExtra = intent.getIntExtra("adCacheId", 0);
                    if (intExtra > 0) {
                        C13927e.m64580vJ().m64583ba(C15134c.m69145r(C13784a.m63974bp(intExtra)));
                    }
                }
                try {
                    activityM65346yN.startActivity(intent);
                    interfaceC14523n.callbackPageStatus(true, null);
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    interfaceC14523n.callbackPageStatus(false, th.getMessage());
                }
            }
        };
        this.atj = new InterfaceC14520k() { // from class: com.kwad.components.core.webview.tachikoma.i.5
            @Override // com.kwad.sdk.components.InterfaceC14520k
            /* JADX INFO: renamed from: ch */
            public final InterfaceC14519j mo65386ch(int i) {
                return C14177i.this.m65312bj(C15134c.m69145r(C13784a.m63974bp(i)));
            }

            @Override // com.kwad.sdk.components.InterfaceC14520k
            /* JADX INFO: renamed from: bO */
            public final InterfaceC14519j mo65385bO(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    AdTemplate adTemplate = new AdTemplate();
                    adTemplate.parseJson(jSONObject);
                    return C14177i.this.m65312bj(adTemplate);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                    return null;
                }
            }
        };
        this.atk = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.7
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("TKLoadController", "mDownloadTimeoutRunnable 已经超时" + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65365zi();
                C14177i.m65298a(C14177i.this, true);
                C14177i.this.m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.atl = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.8
            @Override // java.lang.Runnable
            public final void run() {
                C14177i.m65307b(C14177i.this, true);
                C14994c.m68247d("TKLoadController", "mTKLoadTotalTimeoutRunnable run: " + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.f59510kf = new C14012m() { // from class: com.kwad.components.core.webview.tachikoma.i.39
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPreparing() {
                m65379e(0.0d);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j, long j2) {
                m65379e(j2);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                m65379e(0.0d);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C14177i.this.f59506AN.ajf = true;
                C14177i.this.f59506AN.auB = false;
                C14177i.this.f59506AN.f59497rq = C15132a.m68776N(C15136e.m69168eO(C14177i.this.m65376zb()));
                m65380kq();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                C14177i.this.f59506AN.auB = true;
                C14177i.this.f59506AN.ajf = false;
                m65380kq();
            }

            /* JADX INFO: renamed from: e */
            private void m65379e(double d) {
                C14177i.this.f59506AN.auB = false;
                C14177i.this.f59506AN.ajf = false;
                C14177i.this.f59506AN.f59497rq = (int) ((d / 1000.0d) + 0.5d);
                m65380kq();
            }

            /* JADX INFO: renamed from: kq */
            private void m65380kq() {
                if (C14177i.this.asD == null || C14177i.this.f59506AN == null) {
                    return;
                }
                C14177i.this.asD.m65182a(C14177i.this.f59506AN);
            }
        };
        this.mContext = context;
        this.f59507Cj = -1L;
        this.asR = 1000;
        this.asT = z;
        this.f59506AN = new C14156z();
    }

    public C14177i(long j, Context context) {
        this.asI = false;
        this.asJ = false;
        this.asK = false;
        this.asL = false;
        this.asM = false;
        this.asN = 0;
        this.f59507Cj = -1L;
        this.asR = 1000;
        this.asS = 0;
        this.asT = true;
        this.asX = new C15256e();
        this.atg = new KsAdWebView.InterfaceC15221b() { // from class: com.kwad.components.core.webview.tachikoma.i.1
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onSuccess() {
                if (C14177i.this.aoB != null) {
                    C14177i.this.aoB.onSuccess();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onFailed() {
                if (C14177i.this.aoB != null) {
                    C14177i.this.aoB.onFailed();
                }
            }
        };
        this.ath = new a() { // from class: com.kwad.components.core.webview.tachikoma.i.47
            @Override // com.kwad.components.core.webview.tachikoma.C14177i.a
            public final void onSuccess() {
                C14994c.m68247d("TKLoadController", "JS执行成功");
            }

            @Override // com.kwad.components.core.webview.tachikoma.C14177i.a
            public final void onFailed() {
                C14177i.this.m65315c(TKRenderFailReason.RENDER_ERROR);
                C14994c.m68247d("TKLoadController", "JS执行失败");
            }
        };
        this.ati = new InterfaceC14527r() { // from class: com.kwad.components.core.webview.tachikoma.i.4
            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: a */
            public final void mo65381a(InterfaceC14521l interfaceC14521l) {
                StyleTemplate styleTemplate;
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN == null) {
                    C14962b.m68046LW();
                    activityM65346yN = C14962b.getCurrentActivity();
                }
                if (activityM65346yN == null || activityM65346yN.isFinishing()) {
                    interfaceC14521l.callbackPageStatus(false, "no host activity");
                    return;
                }
                final String viewKey = interfaceC14521l.getViewKey();
                if (viewKey == null) {
                    styleTemplate = new StyleTemplate();
                    try {
                        styleTemplate.parseJson(styleTemplate, new JSONObject(interfaceC14521l.getStyleTemplate()));
                    } catch (Throwable th) {
                        C14994c.printStackTrace(th);
                        interfaceC14521l.callbackPageStatus(false, "template parse failed");
                        return;
                    }
                } else {
                    styleTemplate = null;
                }
                DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
                bVar.m65223a(C14177i.this.mAdResultData);
                bVar.m65227c(interfaceC14521l);
                if (styleTemplate != null) {
                    bVar.m65222a(styleTemplate);
                }
                if (viewKey != null) {
                    bVar.m65221a(new AbstractC14179k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.1
                        @Override // com.kwad.components.core.webview.tachikoma.AbstractC14179k
                        /* JADX INFO: renamed from: a */
                        public final InterfaceC14524o mo65384a(Object... objArr) {
                            if (C14177i.this.asC != null) {
                                return C14177i.this.asC.mo65535a(viewKey, objArr);
                            }
                            return null;
                        }
                    });
                }
                DialogFragmentC14162e dialogFragmentC14162eM65209b = DialogFragmentC14162e.m65209b(bVar);
                dialogFragmentC14162eM65209b.show(activityM65346yN.getFragmentManager(), "");
                C14177i.asQ.put(Integer.valueOf(interfaceC14521l.getDialogId()), new WeakReference(dialogFragmentC14162eM65209b));
            }

            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: b */
            public final void mo65383b(InterfaceC14521l interfaceC14521l) {
                WeakReference weakReference = (WeakReference) C14177i.asQ.get(Integer.valueOf(interfaceC14521l.getDialogId()));
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((DialogFragmentC14162e) weakReference.get()).dismiss();
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo65382a(InterfaceC14523n interfaceC14523n) {
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN != null) {
                    C14962b.m68046LW();
                    if (activityM65346yN != C14962b.getCurrentActivity()) {
                        C14962b.m68046LW();
                        activityM65346yN = C14962b.getCurrentActivity();
                    }
                }
                if (activityM65346yN == null) {
                    interfaceC14523n.callbackPageStatus(false, "no host activity");
                    return;
                }
                Intent intent = interfaceC14523n.getIntent();
                if (!TextUtils.isEmpty(interfaceC14523n.getTemplateString()) || !TextUtils.isEmpty(interfaceC14523n.getViewKey())) {
                    C15534c.putComponentProxy(FeedDownloadActivity.class, C13954a.class);
                    int iM64663ww = C13954a.m64663ww();
                    C13954a.m64658a(iM64663ww, "native_intent", interfaceC14523n);
                    if (C14177i.this.mAdResultData != null) {
                        intent.putExtra("ad_result_cache_idx", C13579f.m63023oU().m63027l(C14177i.this.mAdResultData));
                    }
                    if (!TextUtils.isEmpty(interfaceC14523n.getTemplateString())) {
                        intent.putExtra("tk_style_template", interfaceC14523n.getTemplateString());
                    } else {
                        final String viewKey = interfaceC14523n.getViewKey();
                        C13954a.m64658a(iM64663ww, "tk_view_holder", new AbstractC14179k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.2
                            @Override // com.kwad.components.core.webview.tachikoma.AbstractC14179k
                            /* JADX INFO: renamed from: a */
                            public final InterfaceC14524o mo65384a(Object... objArr) {
                                if (C14177i.this.asC != null) {
                                    return C14177i.this.asC.mo65535a(viewKey, objArr);
                                }
                                return null;
                            }
                        });
                    }
                    intent.putExtra("tk_id", iM64663ww);
                    intent.setClass(C14177i.this.mContext, FeedDownloadActivity.class);
                } else if (!TextUtils.isEmpty(interfaceC14523n.getClassName())) {
                    try {
                        C15534c.putComponentProxy(FeedDownloadActivity.class, Class.forName(interfaceC14523n.getClassName()));
                        intent.setClass(C14177i.this.mContext, FeedDownloadActivity.class);
                    } catch (ClassNotFoundException e) {
                        interfaceC14523n.callbackPageStatus(false, e.getMessage());
                        return;
                    }
                }
                if (!TextUtils.isEmpty(interfaceC14523n.getUrl())) {
                    intent.setData(Uri.parse(interfaceC14523n.getUrl()));
                    int intExtra = intent.getIntExtra("adCacheId", 0);
                    if (intExtra > 0) {
                        C13927e.m64580vJ().m64583ba(C15134c.m69145r(C13784a.m63974bp(intExtra)));
                    }
                }
                try {
                    activityM65346yN.startActivity(intent);
                    interfaceC14523n.callbackPageStatus(true, null);
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    interfaceC14523n.callbackPageStatus(false, th.getMessage());
                }
            }
        };
        this.atj = new InterfaceC14520k() { // from class: com.kwad.components.core.webview.tachikoma.i.5
            @Override // com.kwad.sdk.components.InterfaceC14520k
            /* JADX INFO: renamed from: ch */
            public final InterfaceC14519j mo65386ch(int i) {
                return C14177i.this.m65312bj(C15134c.m69145r(C13784a.m63974bp(i)));
            }

            @Override // com.kwad.sdk.components.InterfaceC14520k
            /* JADX INFO: renamed from: bO */
            public final InterfaceC14519j mo65385bO(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    AdTemplate adTemplate = new AdTemplate();
                    adTemplate.parseJson(jSONObject);
                    return C14177i.this.m65312bj(adTemplate);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                    return null;
                }
            }
        };
        this.atk = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.7
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("TKLoadController", "mDownloadTimeoutRunnable 已经超时" + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65365zi();
                C14177i.m65298a(C14177i.this, true);
                C14177i.this.m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.atl = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.8
            @Override // java.lang.Runnable
            public final void run() {
                C14177i.m65307b(C14177i.this, true);
                C14994c.m68247d("TKLoadController", "mTKLoadTotalTimeoutRunnable run: " + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.f59510kf = new C14012m() { // from class: com.kwad.components.core.webview.tachikoma.i.39
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPreparing() {
                m65379e(0.0d);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j2, long j22) {
                m65379e(j22);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                m65379e(0.0d);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C14177i.this.f59506AN.ajf = true;
                C14177i.this.f59506AN.auB = false;
                C14177i.this.f59506AN.f59497rq = C15132a.m68776N(C15136e.m69168eO(C14177i.this.m65376zb()));
                m65380kq();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i, int i2) {
                C14177i.this.f59506AN.auB = true;
                C14177i.this.f59506AN.ajf = false;
                m65380kq();
            }

            /* JADX INFO: renamed from: e */
            private void m65379e(double d) {
                C14177i.this.f59506AN.auB = false;
                C14177i.this.f59506AN.ajf = false;
                C14177i.this.f59506AN.f59497rq = (int) ((d / 1000.0d) + 0.5d);
                m65380kq();
            }

            /* JADX INFO: renamed from: kq */
            private void m65380kq() {
                if (C14177i.this.asD == null || C14177i.this.f59506AN == null) {
                    return;
                }
                C14177i.this.asD.m65182a(C14177i.this.f59506AN);
            }
        };
        this.mContext = context;
        this.f59507Cj = j;
        this.f59506AN = new C14156z();
    }

    public C14177i(Context context, int i, int i2) {
        this.asI = false;
        this.asJ = false;
        this.asK = false;
        this.asL = false;
        this.asM = false;
        this.asN = 0;
        this.f59507Cj = -1L;
        this.asR = 1000;
        this.asS = 0;
        this.asT = true;
        this.asX = new C15256e();
        this.atg = new KsAdWebView.InterfaceC15221b() { // from class: com.kwad.components.core.webview.tachikoma.i.1
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onSuccess() {
                if (C14177i.this.aoB != null) {
                    C14177i.this.aoB.onSuccess();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onFailed() {
                if (C14177i.this.aoB != null) {
                    C14177i.this.aoB.onFailed();
                }
            }
        };
        this.ath = new a() { // from class: com.kwad.components.core.webview.tachikoma.i.47
            @Override // com.kwad.components.core.webview.tachikoma.C14177i.a
            public final void onSuccess() {
                C14994c.m68247d("TKLoadController", "JS执行成功");
            }

            @Override // com.kwad.components.core.webview.tachikoma.C14177i.a
            public final void onFailed() {
                C14177i.this.m65315c(TKRenderFailReason.RENDER_ERROR);
                C14994c.m68247d("TKLoadController", "JS执行失败");
            }
        };
        this.ati = new InterfaceC14527r() { // from class: com.kwad.components.core.webview.tachikoma.i.4
            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: a */
            public final void mo65381a(InterfaceC14521l interfaceC14521l) {
                StyleTemplate styleTemplate;
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN == null) {
                    C14962b.m68046LW();
                    activityM65346yN = C14962b.getCurrentActivity();
                }
                if (activityM65346yN == null || activityM65346yN.isFinishing()) {
                    interfaceC14521l.callbackPageStatus(false, "no host activity");
                    return;
                }
                final String viewKey = interfaceC14521l.getViewKey();
                if (viewKey == null) {
                    styleTemplate = new StyleTemplate();
                    try {
                        styleTemplate.parseJson(styleTemplate, new JSONObject(interfaceC14521l.getStyleTemplate()));
                    } catch (Throwable th) {
                        C14994c.printStackTrace(th);
                        interfaceC14521l.callbackPageStatus(false, "template parse failed");
                        return;
                    }
                } else {
                    styleTemplate = null;
                }
                DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
                bVar.m65223a(C14177i.this.mAdResultData);
                bVar.m65227c(interfaceC14521l);
                if (styleTemplate != null) {
                    bVar.m65222a(styleTemplate);
                }
                if (viewKey != null) {
                    bVar.m65221a(new AbstractC14179k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.1
                        @Override // com.kwad.components.core.webview.tachikoma.AbstractC14179k
                        /* JADX INFO: renamed from: a */
                        public final InterfaceC14524o mo65384a(Object... objArr) {
                            if (C14177i.this.asC != null) {
                                return C14177i.this.asC.mo65535a(viewKey, objArr);
                            }
                            return null;
                        }
                    });
                }
                DialogFragmentC14162e dialogFragmentC14162eM65209b = DialogFragmentC14162e.m65209b(bVar);
                dialogFragmentC14162eM65209b.show(activityM65346yN.getFragmentManager(), "");
                C14177i.asQ.put(Integer.valueOf(interfaceC14521l.getDialogId()), new WeakReference(dialogFragmentC14162eM65209b));
            }

            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: b */
            public final void mo65383b(InterfaceC14521l interfaceC14521l) {
                WeakReference weakReference = (WeakReference) C14177i.asQ.get(Integer.valueOf(interfaceC14521l.getDialogId()));
                if (weakReference == null || weakReference.get() == null) {
                    return;
                }
                ((DialogFragmentC14162e) weakReference.get()).dismiss();
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
            @Override // com.kwad.sdk.components.InterfaceC14527r
            /* JADX INFO: renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void mo65382a(InterfaceC14523n interfaceC14523n) {
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN != null) {
                    C14962b.m68046LW();
                    if (activityM65346yN != C14962b.getCurrentActivity()) {
                        C14962b.m68046LW();
                        activityM65346yN = C14962b.getCurrentActivity();
                    }
                }
                if (activityM65346yN == null) {
                    interfaceC14523n.callbackPageStatus(false, "no host activity");
                    return;
                }
                Intent intent = interfaceC14523n.getIntent();
                if (!TextUtils.isEmpty(interfaceC14523n.getTemplateString()) || !TextUtils.isEmpty(interfaceC14523n.getViewKey())) {
                    C15534c.putComponentProxy(FeedDownloadActivity.class, C13954a.class);
                    int iM64663ww = C13954a.m64663ww();
                    C13954a.m64658a(iM64663ww, "native_intent", interfaceC14523n);
                    if (C14177i.this.mAdResultData != null) {
                        intent.putExtra("ad_result_cache_idx", C13579f.m63023oU().m63027l(C14177i.this.mAdResultData));
                    }
                    if (!TextUtils.isEmpty(interfaceC14523n.getTemplateString())) {
                        intent.putExtra("tk_style_template", interfaceC14523n.getTemplateString());
                    } else {
                        final String viewKey = interfaceC14523n.getViewKey();
                        C13954a.m64658a(iM64663ww, "tk_view_holder", new AbstractC14179k() { // from class: com.kwad.components.core.webview.tachikoma.i.4.2
                            @Override // com.kwad.components.core.webview.tachikoma.AbstractC14179k
                            /* JADX INFO: renamed from: a */
                            public final InterfaceC14524o mo65384a(Object... objArr) {
                                if (C14177i.this.asC != null) {
                                    return C14177i.this.asC.mo65535a(viewKey, objArr);
                                }
                                return null;
                            }
                        });
                    }
                    intent.putExtra("tk_id", iM64663ww);
                    intent.setClass(C14177i.this.mContext, FeedDownloadActivity.class);
                } else if (!TextUtils.isEmpty(interfaceC14523n.getClassName())) {
                    try {
                        C15534c.putComponentProxy(FeedDownloadActivity.class, Class.forName(interfaceC14523n.getClassName()));
                        intent.setClass(C14177i.this.mContext, FeedDownloadActivity.class);
                    } catch (ClassNotFoundException e) {
                        interfaceC14523n.callbackPageStatus(false, e.getMessage());
                        return;
                    }
                }
                if (!TextUtils.isEmpty(interfaceC14523n.getUrl())) {
                    intent.setData(Uri.parse(interfaceC14523n.getUrl()));
                    int intExtra = intent.getIntExtra("adCacheId", 0);
                    if (intExtra > 0) {
                        C13927e.m64580vJ().m64583ba(C15134c.m69145r(C13784a.m63974bp(intExtra)));
                    }
                }
                try {
                    activityM65346yN.startActivity(intent);
                    interfaceC14523n.callbackPageStatus(true, null);
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    interfaceC14523n.callbackPageStatus(false, th.getMessage());
                }
            }
        };
        this.atj = new InterfaceC14520k() { // from class: com.kwad.components.core.webview.tachikoma.i.5
            @Override // com.kwad.sdk.components.InterfaceC14520k
            /* JADX INFO: renamed from: ch */
            public final InterfaceC14519j mo65386ch(int i3) {
                return C14177i.this.m65312bj(C15134c.m69145r(C13784a.m63974bp(i3)));
            }

            @Override // com.kwad.sdk.components.InterfaceC14520k
            /* JADX INFO: renamed from: bO */
            public final InterfaceC14519j mo65385bO(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    AdTemplate adTemplate = new AdTemplate();
                    adTemplate.parseJson(jSONObject);
                    return C14177i.this.m65312bj(adTemplate);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                    return null;
                }
            }
        };
        this.atk = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.7
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("TKLoadController", "mDownloadTimeoutRunnable 已经超时" + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65365zi();
                C14177i.m65298a(C14177i.this, true);
                C14177i.this.m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.atl = new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.8
            @Override // java.lang.Runnable
            public final void run() {
                C14177i.m65307b(C14177i.this, true);
                C14994c.m68247d("TKLoadController", "mTKLoadTotalTimeoutRunnable run: " + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            }
        };
        this.f59510kf = new C14012m() { // from class: com.kwad.components.core.webview.tachikoma.i.39
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPreparing() {
                m65379e(0.0d);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayProgress(long j2, long j22) {
                m65379e(j22);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                m65379e(0.0d);
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayCompleted() {
                C14177i.this.f59506AN.ajf = true;
                C14177i.this.f59506AN.auB = false;
                C14177i.this.f59506AN.f59497rq = C15132a.m68776N(C15136e.m69168eO(C14177i.this.m65376zb()));
                m65380kq();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayError(int i3, int i22) {
                C14177i.this.f59506AN.auB = true;
                C14177i.this.f59506AN.ajf = false;
                m65380kq();
            }

            /* JADX INFO: renamed from: e */
            private void m65379e(double d) {
                C14177i.this.f59506AN.auB = false;
                C14177i.this.f59506AN.ajf = false;
                C14177i.this.f59506AN.f59497rq = (int) ((d / 1000.0d) + 0.5d);
                m65380kq();
            }

            /* JADX INFO: renamed from: kq */
            private void m65380kq() {
                if (C14177i.this.asD == null || C14177i.this.f59506AN == null) {
                    return;
                }
                C14177i.this.asD.m65182a(C14177i.this.f59506AN);
            }
        };
        this.mContext = context;
        this.asR = i;
        this.f59506AN = new C14156z();
        this.asS = i2;
    }

    /* JADX INFO: renamed from: a */
    public final void m65370a(StyleTemplate styleTemplate) {
        this.akN = styleTemplate;
    }

    /* JADX INFO: renamed from: yM */
    public final C15229b m65374yM() {
        return this.asX;
    }

    /* JADX INFO: renamed from: a */
    public void mo61195a(@Nullable Activity activity, AdResultData adResultData, InterfaceC14178j interfaceC14178j) {
        this.asw = new WeakReference<>(activity);
        this.mAdResultData = adResultData;
        this.asX.m69502a(adResultData);
        this.asy = interfaceC14178j;
        this.asU = interfaceC14178j.getTkTemplateId();
        this.asV = this.asy.getTKReaderScene();
        m65354yW();
        FrameLayout tKContainer = this.asy.getTKContainer();
        if (tKContainer != null) {
            tKContainer.removeAllViews();
        }
        if (!C14969e.m68118JM()) {
            m65315c(TKRenderFailReason.SWITCH_CLOSE);
            return;
        }
        this.asA = (InterfaceC13786c) C14513d.m67002f(InterfaceC13786c.class);
        m65360zd();
        C14994c.m68247d("TKLoadController", "bind mTKPlugin: " + this.asA);
        if (TextUtils.isEmpty(this.asU)) {
            C14481a.m66901n(m65376zb(), this.asV);
        }
        if (this.asA != null) {
            if (m65353yU()) {
                m65347yO();
                return;
            } else {
                m65355yX();
                return;
            }
        }
        m65315c(TKRenderFailReason.PLUGIN_NOT_READY);
        mo59195f(this.asU, TKPerformMsg.ERROR_REASON.KSAD_TK_OFFLINE_FAILED);
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asN).setRenderState(4).setErrorReason(TKPerformMsg.ERROR_REASON.KSAD_TK_OFFLINE_FAILED).setTemplateId(this.asU).toJson());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: yN */
    public Activity m65346yN() {
        WeakReference<Activity> weakReference = this.asw;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.asw.get();
    }

    /* JADX INFO: renamed from: yO */
    private void m65347yO() {
        StyleTemplate styleTemplateM65357yZ = m65357yZ();
        if (styleTemplateM65357yZ == null) {
            m65308bK("no template");
            return;
        }
        int iM65300b = m65300b(styleTemplateM65357yZ);
        this.asZ = iM65300b;
        try {
            InterfaceC14529t interfaceC14529tM64703a = C13968k.m64703a(Integer.valueOf(iM65300b));
            if (interfaceC14529tM64703a != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.asO = jElapsedRealtime;
                this.atd = jElapsedRealtime;
                m65296a(interfaceC14529tM64703a);
                return;
            }
            if (C14165b.m65245zE().m65248cm(this.asZ)) {
                m65355yX();
            } else {
                this.ata = SystemClock.elapsedRealtime();
                C14165b.m65245zE().m65246a(this.asZ, new InterfaceC14173f() { // from class: com.kwad.components.core.webview.tachikoma.i.12
                    @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14173f
                    /* JADX INFO: renamed from: zo */
                    public final void mo65262zo() {
                        C14177i.this.m65321d(TKRenderFailReason.RENDER_ERROR);
                        C14177i.this.m65311bN(TKPerformMsg.ERROR_REASON.KSAD_TK_RENDER_FAIL);
                    }

                    @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14173f
                    /* JADX INFO: renamed from: zp */
                    public final void mo65263zp() {
                        C13968k.a aVarM64705b = C13968k.m64705b(Integer.valueOf(C14177i.this.asZ));
                        InterfaceC14529t interfaceC14529tM64720wR = aVarM64705b.m64720wR();
                        C14177i.this.alK = aVarM64705b.m64716wN();
                        C14177i.this.alL = aVarM64705b.m64718wP();
                        C14177i.this.f59508Kk = aVarM64705b.m64717wO();
                        C14177i.this.atb = aVarM64705b.m64719wQ();
                        C14177i.this.asO = SystemClock.elapsedRealtime();
                        C14177i c14177i = C14177i.this;
                        c14177i.atd = c14177i.asO;
                        C14177i.this.m65348yP();
                        C14177i.this.m65296a(interfaceC14529tM64720wR);
                    }
                });
            }
        } catch (Exception e) {
            m65315c(TKRenderFailReason.RENDER_ERROR);
            m65311bN(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: yP */
    public void m65348yP() {
        long j = this.ata;
        long j2 = this.atb;
        if (j >= j2) {
            this.alK = 0L;
            this.alL = 0L;
            this.f59508Kk = 0L;
            this.atc = 0L;
            return;
        }
        long j3 = this.alL;
        long j4 = this.alK;
        if (j >= j3 + j4) {
            this.alK = 0L;
            this.alL = 0L;
            this.f59508Kk = 0L;
            this.atc = j2 - j;
            this.asO = j2;
            return;
        }
        if (j3 >= j && j >= this.f59508Kk) {
            this.f59508Kk = j;
        } else if (j3 + j4 > j) {
            this.alK = (j3 + j4) - this.f59508Kk;
            this.alL = 0L;
            this.f59508Kk = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m65296a(InterfaceC14529t interfaceC14529t) {
        try {
            C14994c.m68247d("TKLoadController", "renderTKTemplate start tachikomaContext: " + interfaceC14529t);
            if (this.akN == null) {
                this.akN = m65357yZ();
            }
        } catch (Exception e) {
            C13968k.m64706c(Integer.valueOf(this.asZ));
            m65315c(TKRenderFailReason.RENDER_ERROR);
            m65311bN(e.getMessage());
            ServiceProvider.reportSdkCaughtException(e);
        }
        if (interfaceC14529t == null) {
            return;
        }
        this.asC = interfaceC14529t;
        m65361ze();
        int iHashCode = this.mAdResultData.hashCode();
        C13784a.m63973a(iHashCode, this.mAdResultData);
        this.mAdResultData.mAdCacheId = iHashCode;
        C14994c.m68247d("TKLoadController", "renderTKTemplate tachikomaContext is not null");
        InterfaceC14524o interfaceC14524oMo65535a = interfaceC14529t.mo65535a(this.asy.getRegisterViewKey(), new C14039af.a(this.mAdResultData).toJson().toString(), m65350yR(), m65349yQ());
        C14994c.m68247d("TKLoadController", "renderTKTemplate itkView: " + interfaceC14524oMo65535a);
        this.asY = interfaceC14524oMo65535a;
        m65351yS();
        View view = interfaceC14524oMo65535a.getView();
        C14994c.m68247d("TKLoadController", "renderTKTemplate itkView getView: " + view);
        if (view != null) {
            FrameLayout tKContainer = this.asy.getTKContainer();
            if (tKContainer != 0 && this.asT) {
                if (tKContainer instanceof InterfaceC15218e) {
                    InterfaceC15218e interfaceC15218e = (InterfaceC15218e) tKContainer;
                    this.asG = interfaceC15218e;
                    interfaceC15218e.getWindowFocusChangeHelper().m69457a(this);
                }
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                tKContainer.addView(view);
            }
            m65323d(m65357yZ());
            m65378zm();
            return;
        }
        C13968k.m64706c(Integer.valueOf(this.asZ));
        m65315c(TKRenderFailReason.RENDER_ERROR);
        m65311bN(TKPerformMsg.ERROR_REASON.KSAD_TK_RENDER_FAIL);
        C14994c.m68247d("TKLoadController", "renderTKTemplate start end: ");
    }

    /* JADX INFO: renamed from: yQ */
    private static String m65349yQ() {
        C14042ai.a aVar = new C14042ai.a();
        aVar.screenOrientation = !C15564as.isOrientationPortrait() ? 1 : 0;
        return aVar.toJson().toString();
    }

    /* JADX INFO: renamed from: yR */
    private String m65350yR() {
        C14038ae.a aVar = new C14038ae.a();
        InterfaceC14178j interfaceC14178j = this.asy;
        if (interfaceC14178j != null) {
            interfaceC14178j.mo59187a(aVar);
        } else {
            aVar.width = this.asX.adW.getWidth();
            aVar.height = this.asX.adW.getHeight();
        }
        return aVar.toJson().toString();
    }

    /* JADX INFO: renamed from: yS */
    private void m65351yS() {
        m65358za();
        this.asy.mo59203aG();
        m65352yT();
        m65369a("setCloseAction", (String) null, new AbstractC14098b() { // from class: com.kwad.components.core.webview.tachikoma.i.23
            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14098b
            /* JADX INFO: renamed from: c */
            public final void mo65163c(WebCloseStatus webCloseStatus) {
                InterfaceC14178j interfaceC14178j = C14177i.this.asy;
                if (interfaceC14178j != null) {
                    interfaceC14178j.mo59191a(webCloseStatus);
                }
            }
        });
        m65369a("setAdOutClickCallback", (String) null, new AbstractC14099c() { // from class: com.kwad.components.core.webview.tachikoma.i.34
            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14099c
            /* JADX INFO: renamed from: b */
            public final void mo65164b(C14027a.a aVar) {
                InterfaceC14178j interfaceC14178j = C14177i.this.asy;
                if (interfaceC14178j != null) {
                    interfaceC14178j.mo59197a(aVar);
                }
            }
        });
        m65369a("setUpdatePositionCallback", (String) null, new AbstractC14102f() { // from class: com.kwad.components.core.webview.tachikoma.i.43
            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14102f
            /* JADX INFO: renamed from: a */
            public final void mo65171a(C14045al.a aVar) {
                C14177i.this.m65302b(aVar);
            }
        });
        m65369a("setCancelDownloadCallback", (String) null, new AbstractC14100d() { // from class: com.kwad.components.core.webview.tachikoma.i.44
            @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14100d
            /* JADX INFO: renamed from: zq */
            public final AdTemplate mo65166zq() {
                return C14177i.this.m65376zb();
            }
        });
    }

    /* JADX INFO: renamed from: yT */
    private void m65352yT() {
        C13609d c13609d = m65376zb() != null ? new C13609d(m65376zb()) : null;
        this.atf = new C14101e(c13609d, this.asX, this.asY);
        m65369a("setClickAction", (String) null, new C14097a(m65374yM(), c13609d, this, true));
    }

    /* JADX INFO: renamed from: b */
    private static int m65300b(StyleTemplate styleTemplate) {
        if (styleTemplate == null) {
            return 0;
        }
        return (styleTemplate.templateId + TextNode.PADDING_TEXT + styleTemplate.templateVersionCode).hashCode();
    }

    /* JADX INFO: renamed from: a */
    public final Object m65369a(String str, String str2, InterfaceC14522m interfaceC14522m) {
        InterfaceC14524o interfaceC14524o = this.asY;
        if (interfaceC14524o != null) {
            return interfaceC14524o.mo65541b(str, str2, interfaceC14522m);
        }
        return null;
    }

    /* JADX INFO: renamed from: yU */
    private boolean m65353yU() {
        try {
            boolean z = (this.asV.equals("tk_feed_tk_card") && C14969e.m68157KI()) || this.asV.equals("tk_draw_card");
            this.asW = z;
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: yV */
    public final boolean m65375yV() {
        return this.asW;
    }

    /* JADX INFO: renamed from: a */
    public final void m65371a(InterfaceC15246g interfaceC15246g) {
        this.asz = interfaceC15246g;
    }

    /* JADX INFO: renamed from: yW */
    private void m65354yW() {
        this.asK = false;
        this.asL = false;
        this.asI = false;
        this.asJ = false;
        this.asM = false;
        this.f59508Kk = 0L;
        this.alL = 0L;
        this.alK = 0L;
        this.asO = 0L;
    }

    /* JADX INFO: renamed from: yX */
    private void m65355yX() {
        if (isLocalDebugEnable()) {
            this.asR = 2000;
            this.asS = 3000;
        }
        C15599by.runOnUiThreadDelay(this.atk, this.asR);
        int i = this.asS;
        if (i > 0) {
            C15599by.runOnUiThreadDelay(this.atl, i);
        }
        this.asB = GlobalThreadPools.m69221Od().submit(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.i.45
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14177i.this.f59508Kk = SystemClock.elapsedRealtime();
                C14994c.m68247d("TKLoadController", "开始读取模板 id: " + C14177i.this.asy.getTkTemplateId());
                C14177i.this.m65294a(new TKDownloadListener() { // from class: com.kwad.components.core.webview.tachikoma.i.45.1
                    @Override // com.kwad.components.offline.api.p1051tk.TKDownloadListener
                    public final void onSuccess(@NonNull StyleTemplate styleTemplate) {
                        C14177i.this.m65316c(styleTemplate);
                    }

                    @Override // com.kwad.components.offline.api.p1051tk.TKDownloadListener
                    public final void onFailed(String str) {
                        C14177i.this.m65308bK(str);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m65316c(final StyleTemplate styleTemplate) {
        C15624l.m71394b("", "renderType_tk", styleTemplate.templateId, styleTemplate.templateUrl);
        C14994c.m68247d("TKLoadController", "读取完毕，总耗时" + (SystemClock.elapsedRealtime() - this.f59508Kk) + ", 读取成功" + styleTemplate.templateId);
        if (this.asI) {
            return;
        }
        C14994c.m68247d("TKLoadController", "没有超时");
        C15599by.m71278b(this.atk);
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.i.46
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14177i c14177i = C14177i.this;
                c14177i.m65295a(styleTemplate, c14177i.ath);
            }
        });
        ViewParent tKContainer = this.asy.getTKContainer();
        if (tKContainer instanceof InterfaceC15218e) {
            InterfaceC15218e interfaceC15218e = (InterfaceC15218e) tKContainer;
            this.asG = interfaceC15218e;
            interfaceC15218e.getWindowFocusChangeHelper().m69457a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bK */
    public void m65308bK(String str) {
        m65315c(TKRenderFailReason.TK_FILE_LOAD_ERROR);
        m65310bM(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65294a(TKDownloadListener tKDownloadListener) {
        StyleTemplate styleTemplateM65357yZ = m65357yZ();
        if (styleTemplateM65357yZ == null) {
            tKDownloadListener.onFailed("no template");
            return;
        }
        if (!isLocalDebugEnable()) {
            String strM65279o = C14176h.m65277yK().m65279o(styleTemplateM65357yZ.templateId, styleTemplateM65357yZ.templateVersionCode);
            if (!TextUtils.isEmpty(strM65279o) && !isLocalDebugEnable()) {
                styleTemplateM65357yZ.jsStr = strM65279o;
                styleTemplateM65357yZ.tkSouce = 4;
                C14994c.m68247d("TKLoadController", "使用TK模板缓存");
                tKDownloadListener.onSuccess(styleTemplateM65357yZ);
                return;
            }
        }
        this.asA.loadTkFileByTemplateId(this.mContext, styleTemplateM65357yZ.templateId, styleTemplateM65357yZ.templateMd5, styleTemplateM65357yZ.templateUrl, styleTemplateM65357yZ.templateVersionCode, tKDownloadListener);
    }

    private static boolean isLocalDebugEnable() {
        C14513d.m67002f(DevelopMangerComponents.class);
        return false;
    }

    /* JADX INFO: renamed from: yY */
    private static boolean m65356yY() {
        C14513d.m67002f(DevelopMangerComponents.class);
        return false;
    }

    /* JADX INFO: renamed from: bL */
    private static StyleTemplate m65309bL(String str) {
        C14513d.m67002f(DevelopMangerComponents.class);
        return null;
    }

    /* JADX INFO: renamed from: yZ */
    private StyleTemplate m65357yZ() {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t;
        String tkTemplateId = this.asy.getTkTemplateId();
        StyleTemplate styleTemplate = this.akN;
        if (styleTemplate != null) {
            tkTemplateId = styleTemplate.templateId;
        }
        StyleTemplate styleTemplateM65309bL = m65309bL(tkTemplateId);
        if (styleTemplateM65309bL != null) {
            return styleTemplateM65309bL;
        }
        if (isLocalDebugEnable()) {
            StyleTemplate styleTemplate2 = new StyleTemplate();
            styleTemplate2.templateId = tkTemplateId;
            styleTemplate2.templateVersion = "1.0.4";
            styleTemplate2.templateVersionCode = 104;
            if (m65356yY()) {
                styleTemplate2.templateUrl = "http://" + OfflineHostProvider.getApi().env().localIpAddress() + ":24680/" + tkTemplateId + ".104.coverage.zip";
            } else {
                styleTemplate2.templateUrl = "http://" + OfflineHostProvider.getApi().env().localIpAddress() + ":24680/" + tkTemplateId + ".104.zip";
            }
            return styleTemplate2;
        }
        StyleTemplate styleTemplate3 = this.akN;
        if (styleTemplate3 != null) {
            return styleTemplate3;
        }
        AdTemplate adTemplateM65376zb = m65376zb();
        if (adTemplateM65376zb == null || (matrixTemplateM69139t = C15133b.m69139t(adTemplateM65376zb, this.asy.getTkTemplateId())) == null) {
            return null;
        }
        InterfaceC13786c interfaceC13786c = this.asA;
        if (interfaceC13786c == null) {
            StyleTemplate styleTemplate4 = new StyleTemplate();
            styleTemplate4.templateId = matrixTemplateM69139t.templateId;
            styleTemplate4.templateMd5 = matrixTemplateM69139t.templateMd5;
            styleTemplate4.templateUrl = matrixTemplateM69139t.templateUrl;
            styleTemplate4.templateVersionCode = (int) matrixTemplateM69139t.templateVersionCode;
            styleTemplate4.tkSouce = 0;
            return styleTemplate4;
        }
        return interfaceC13786c.checkStyleTemplateById(this.mContext, matrixTemplateM69139t.templateId, matrixTemplateM69139t.templateMd5, matrixTemplateM69139t.templateUrl, (int) matrixTemplateM69139t.templateVersionCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m65295a(StyleTemplate styleTemplate, a aVar) {
        this.akN = styleTemplate;
        C14994c.m68256w("TKLoadController", "addTKView mTKPlugin.getState(): " + this.asA.getState());
        if (this.asA.getState() == ITkOfflineCompo.TKState.SO_FAIL) {
            m65310bM(TKPerformMsg.ERROR_REASON.KSAD_TK_SO_FAIL);
            if (aVar != null) {
                aVar.onFailed();
                return;
            }
            return;
        }
        C14994c.m68256w("TKLoadController", "addTKView TextUtils.isEmpty(styleTemplate.jsStr) " + TextUtils.isEmpty(styleTemplate.jsStr));
        if (TextUtils.isEmpty(styleTemplate.jsStr)) {
            m65311bN(TKPerformMsg.ERROR_REASON.KSAD_TK_NO_TEMPLATE);
            if (aVar != null) {
                aVar.onFailed();
                return;
            }
            return;
        }
        try {
            C14994c.m68256w("TKLoadController", "addTKView isReuseTKContext: " + this.asW);
            if (this.asW) {
                m65305b(styleTemplate, aVar);
            } else {
                m65317c(styleTemplate, aVar);
            }
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            m65336m(th);
            if (aVar != null) {
                aVar.onFailed();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65305b(StyleTemplate styleTemplate, final a aVar) {
        C14994c.m68256w("TKLoadController", "registerTKViewNew start center1: ");
        m65361ze();
        this.alL = SystemClock.elapsedRealtime();
        InterfaceC14529t interfaceC14529tMo63977a = this.asA.mo63977a(this.mContext, styleTemplate.templateId, styleTemplate.templateVersionCode, styleTemplate.tkSouce, this.asT);
        C13784a.m63973a(this.mAdResultData.hashCode(), this.mAdResultData);
        interfaceC14529tMo63977a.mo65537a(this.ati);
        interfaceC14529tMo63977a.mo65536a(this.atj);
        if (this.akN != null) {
            m65366zj().put("styleTemplate", this.akN.toJson().toString());
        }
        m65366zj().put("appId", ServiceProvider.getAppId());
        m65366zj().put(TLogEventConst.PARAM_IS_DEBUG, C13568a.f58461pe);
        m65366zj().put("newRenderType", Boolean.valueOf(this.asW));
        interfaceC14529tMo63977a.setCustomEnv(m65366zj());
        this.asC = interfaceC14529tMo63977a;
        C14994c.m68256w("TKLoadController", "registerTKViewNew center1: ");
        C14962b.m68046LW();
        Activity currentActivity = C14962b.getCurrentActivity();
        if (currentActivity != null) {
            ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView();
            m65366zj().put("isImmersiveMode", Boolean.valueOf(C14445a.m66630J(viewGroup) && C14445a.m66643bA(currentActivity) == viewGroup.getHeight()));
        }
        interfaceC14529tMo63977a.setCustomEnv(m65366zj());
        InterfaceC15246g interfaceC15246g = this.asz;
        if (interfaceC15246g != null) {
            interfaceC14529tMo63977a.mo65539b(interfaceC15246g);
        }
        this.alK = SystemClock.elapsedRealtime() - this.alL;
        this.asO = SystemClock.elapsedRealtime();
        m65318c(interfaceC14529tMo63977a);
        File file = new File(this.asA.getJsBaseDir(this.mContext, this.asy.getTkTemplateId()));
        interfaceC14529tMo63977a.mo65538a(styleTemplate.jsStr, file.getAbsolutePath() + "/", new InterfaceC14528s() { // from class: com.kwad.components.core.webview.tachikoma.i.2
            @Override // com.kwad.sdk.components.InterfaceC14528s
            public final void onSuccess() {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onSuccess();
                }
            }

            @Override // com.kwad.sdk.components.InterfaceC14528s
            public final void onFailed(Throwable th) {
                C14994c.m68256w("TKLoadController", "registerTKViewNew onFailed: " + th.getMessage());
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onFailed();
                }
                C14177i.this.m65336m(th);
            }
        });
        C14994c.m68256w("TKLoadController", "registerTKViewNew end: ");
    }

    /* JADX INFO: renamed from: c */
    private void m65317c(StyleTemplate styleTemplate, final a aVar) {
        C14994c.m68256w("TKLoadController", "renderTKView start: ");
        m65361ze();
        this.alL = SystemClock.elapsedRealtime();
        InterfaceC14529t interfaceC14529tMo63977a = this.asA.mo63977a(this.mContext, styleTemplate.templateId, styleTemplate.templateVersionCode, styleTemplate.tkSouce, this.asT);
        C13784a.m63973a(interfaceC14529tMo63977a.getUniqId(), this.mAdResultData);
        interfaceC14529tMo63977a.mo65537a(this.ati);
        interfaceC14529tMo63977a.mo65536a(this.atj);
        AdResultData adResultData = this.mAdResultData;
        if (adResultData != null && C15134c.m69145r(adResultData).mAdScene != null) {
            m65366zj().put("adStyle", Integer.valueOf(C15134c.m69145r(this.mAdResultData).mAdScene.getAdStyle()));
            m65366zj().put("adScene", C15134c.m69145r(this.mAdResultData).mAdScene.toJson().toString());
        }
        if (this.akN != null) {
            m65366zj().put("styleTemplate", this.akN.toJson().toString());
        }
        m65366zj().put("adCacheId", Integer.valueOf(interfaceC14529tMo63977a.getUniqId()));
        m65366zj().put("appId", ServiceProvider.getAppId());
        m65366zj().put(TLogEventConst.PARAM_IS_DEBUG, C13568a.f58461pe);
        m65366zj().put("newRenderType", Boolean.valueOf(this.asW));
        interfaceC14529tMo63977a.setCustomEnv(m65366zj());
        this.asC = interfaceC14529tMo63977a;
        C14962b.m68046LW();
        Activity currentActivity = C14962b.getCurrentActivity();
        if (currentActivity != null) {
            ViewGroup viewGroup = (ViewGroup) currentActivity.getWindow().getDecorView();
            m65366zj().put("isImmersiveMode", Boolean.valueOf(C14445a.m66630J(viewGroup) && C14445a.m66643bA(currentActivity) == viewGroup.getHeight()));
        }
        interfaceC14529tMo63977a.setCustomEnv(m65366zj());
        InterfaceC15246g interfaceC15246g = this.asz;
        if (interfaceC15246g != null) {
            interfaceC14529tMo63977a.mo65539b(interfaceC15246g);
        }
        this.alK = SystemClock.elapsedRealtime() - this.alL;
        this.asO = SystemClock.elapsedRealtime();
        m65358za();
        C14994c.m68256w("TKLoadController", "renderTKView center1: ");
        m65306b(interfaceC14529tMo63977a);
        File file = new File(this.asA.getJsBaseDir(this.mContext, this.asy.getTkTemplateId()));
        interfaceC14529tMo63977a.mo65538a(styleTemplate.jsStr, file.getAbsolutePath() + "/", new InterfaceC14528s() { // from class: com.kwad.components.core.webview.tachikoma.i.3
            @Override // com.kwad.sdk.components.InterfaceC14528s
            public final void onSuccess() {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onSuccess();
                }
            }

            @Override // com.kwad.sdk.components.InterfaceC14528s
            public final void onFailed(Throwable th) {
                C14994c.m68256w("TKLoadController", "renderTKView onFailed: " + th.getMessage());
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onFailed();
                }
                C14177i.this.m65336m(th);
            }
        });
        FrameLayout tKContainer = this.asy.getTKContainer();
        if (tKContainer != null && this.asT) {
            View view = interfaceC14529tMo63977a.getView();
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            tKContainer.addView(view);
            m65323d(styleTemplate);
        }
        C14994c.m68256w("TKLoadController", "renderTKView end: ");
    }

    /* JADX INFO: renamed from: d */
    private void m65323d(StyleTemplate styleTemplate) {
        if (C13568a.f58461pe.booleanValue() && this.asy.getTKContainer() != null) {
            if (this.asH == null) {
                TextView textView = new TextView(this.mContext);
                this.asH = textView;
                textView.setTextSize(12.0f);
                this.asH.setTextColor(SupportMenu.CATEGORY_MASK);
                this.asy.getTKContainer().addView(this.asH);
            }
            this.asH.setText(styleTemplate.templateId + TextNode.PADDING_TEXT + styleTemplate.templateVersionCode);
            this.asH.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: za */
    private void m65358za() {
        this.asX.m69583a(!C15564as.m71004VM() ? 1 : 0, this.asy.getTouchCoordsView(), this.asy.getTKContainer(), this.asy.getTkTemplateId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bj */
    public InterfaceC14519j m65312bj(final AdTemplate adTemplate) {
        final C13609d c13609d = new C13609d(adTemplate);
        c13609d.m63316qs();
        return new InterfaceC14519j() { // from class: com.kwad.components.core.webview.tachikoma.i.6
            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void setCustomReportParam(String str) {
                try {
                    c13609d.m63307e(new JSONObject(str));
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            /* JADX INFO: renamed from: a */
            public final void mo65387a(final InterfaceC14518i interfaceC14518i) {
                c13609d.m63299b(new AbstractC15004a() { // from class: com.kwad.components.core.webview.tachikoma.i.6.1
                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onIdle() {
                        interfaceC14518i.onIdle();
                    }

                    @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a, com.kwad.sdk.api.KsAppDownloadListener
                    public final void onDownloadStarted() {
                        interfaceC14518i.onDownloadStarted();
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onProgressUpdate(int i) {
                        long j;
                        long j2;
                        AdTemplate adTemplate2 = C14177i.this.asX.getAdTemplate();
                        if (adTemplate2 != null) {
                            j = C15136e.m69168eO(adTemplate2).totalBytes;
                            j2 = C15136e.m69168eO(adTemplate2).soFarBytes;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        interfaceC14518i.onProgressUpdate(i, j, j2);
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onDownloadFinished() {
                        interfaceC14518i.onDownloadFinished();
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onInstalled() {
                        interfaceC14518i.onInstalled();
                    }

                    @Override // com.kwad.sdk.api.KsAppDownloadListener
                    public final void onDownloadFailed() {
                        interfaceC14518i.onDownloadFailed();
                    }

                    @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                    public final void onPaused(int i) {
                        long j;
                        long j2;
                        AdTemplate adTemplate2 = C14177i.this.asX.getAdTemplate();
                        if (adTemplate2 != null) {
                            j = C15136e.m69168eO(adTemplate2).totalBytes;
                            j2 = C15136e.m69168eO(adTemplate2).soFarBytes;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        interfaceC14518i.onPaused(i, j, j2);
                    }
                });
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void startDownload() {
                c13609d.m63320qy();
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void pauseDownload() {
                c13609d.m63321qz();
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void resumeDownload() {
                c13609d.m63310qA();
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void stopDownload() {
                c13609d.m63321qz();
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void cancelDownload() {
                C15003a.m68352ew(C15136e.m69171eR(adTemplate));
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void installApp() {
                c13609d.m63319qx();
            }

            @Override // com.kwad.sdk.components.InterfaceC14519j
            public final void openApp() {
                c13609d.m63318qv();
            }
        };
    }

    /* JADX INFO: renamed from: zb */
    public final AdTemplate m65376zb() {
        return this.asX.getAdTemplate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m65315c(final TKRenderFailReason tKRenderFailReason) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.i.9
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C14177i.this.asM) {
                    return;
                }
                C14177i.m65319c(C14177i.this, true);
                C14177i.this.asy.mo59189a(tKRenderFailReason);
                C13618g.m63360qK().m63362b(C14177i.this);
                C14166c.m65255zG().m65259x(C14177i.this.asU, C14177i.this.asV);
                C14165b.m65245zE().m65247b(C14177i.this.asZ, C14177i.this.asU, C14177i.this.asV);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m65321d(final TKRenderFailReason tKRenderFailReason) {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.tachikoma.i.10
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C14177i.this.asM) {
                    return;
                }
                C14177i.m65319c(C14177i.this, true);
                C14177i.this.asy.mo59189a(tKRenderFailReason);
                C13618g.m63360qK().m63362b(C14177i.this);
                C14166c.m65255zG().m65259x(C14177i.this.asU, C14177i.this.asV);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private void m65306b(InterfaceC14529t interfaceC14529t) {
        C13609d c13609d = m65376zb() != null ? new C13609d(m65376zb()) : null;
        this.asy.mo59192a(interfaceC14529t, this.asX);
        m65297a(interfaceC14529t, new C14086q());
        m65297a(interfaceC14529t, new C14087r());
        C14123s c14123s = new C14123s();
        c14123s.m65184a(new C14123s.a() { // from class: com.kwad.components.core.webview.tachikoma.i.11
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14123s.a
            /* JADX INFO: renamed from: a */
            public final void mo64962a(C14150t c14150t) {
                if (TextUtils.isEmpty(c14150t.message)) {
                    return;
                }
                C15550ae.m70831d(C14177i.this.mContext, c14150t.message, 0L);
            }
        });
        m65297a(interfaceC14529t, c14123s);
        m65297a(interfaceC14529t, mo61198c(this.asX));
        m65297a(interfaceC14529t, new C14083n(this.asX));
        m65297a(interfaceC14529t, new C14084o(this.asX));
        m65297a(interfaceC14529t, new C15248a());
        m65297a(interfaceC14529t, new C14110f());
        m65297a(interfaceC14529t, new C14128x());
        if (mo63113pz()) {
            C14095z c14095z = new C14095z(this.asX, c13609d, this);
            if (!this.asU.equals(C15133b.m69009dG(this.asX.getAdTemplate()))) {
                C13618g.m63360qK().m63361a(this);
            }
            m65297a(interfaceC14529t, c14095z);
        } else {
            m65297a(interfaceC14529t, new C14036ac(this.asX, c13609d, this, (byte) 0));
        }
        m65297a(interfaceC14529t, new C14035ab(this.asX));
        m65297a(interfaceC14529t, new C14115k());
        m65297a(interfaceC14529t, new C14039af(this.asX));
        m65297a(interfaceC14529t, new C14042ai(this.asX));
        m65297a(interfaceC14529t, new C14051ar(this.mContext, m65376zb()));
        C14038ae c14038ae = new C14038ae(this.asX);
        c14038ae.m65032a(new C14038ae.c() { // from class: com.kwad.components.core.webview.tachikoma.i.13
            @Override // com.kwad.components.core.webview.jshandler.C14038ae.c
            /* JADX INFO: renamed from: c */
            public final void mo64961c(C14038ae.a aVar) {
                C14177i.this.asy.mo59187a(aVar);
            }
        });
        m65297a(interfaceC14529t, c14038ae);
        m65297a(interfaceC14529t, new C14064bd(this.asX, new C14064bd.a() { // from class: com.kwad.components.core.webview.tachikoma.i.14
            @Override // com.kwad.components.core.webview.jshandler.C14064bd.a
            /* JADX INFO: renamed from: g */
            public final void mo65104g(AdTemplate adTemplate) {
                try {
                    C14177i.this.asX.m69500Pu().remove(0);
                    C14177i.this.asX.m69500Pu().add(adTemplate);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(adTemplate);
                    AdResultData adResultData = new AdResultData();
                    adResultData.setAdTemplateList(arrayList);
                    adResultData.llsid = adTemplate.llsid;
                    C14177i.this.mAdResultData = adResultData;
                    C14177i c14177i = C14177i.this;
                    c14177i.asy.mo59204g(C15134c.m69145r(c14177i.mAdResultData));
                    if (C14177i.this.asC != null) {
                        C13784a.m63973a(C14177i.this.asC.getUniqId(), C14177i.this.mAdResultData);
                    }
                    C14177i.this.asF.setApkDownloadHelper(new C13609d(adTemplate));
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        }));
        m65297a(interfaceC14529t, new C14045al(this.asX, new C14045al.b() { // from class: com.kwad.components.core.webview.tachikoma.i.15
            @Override // com.kwad.components.core.webview.jshandler.C14045al.b
            /* JADX INFO: renamed from: a */
            public final void mo59364a(C14045al.a aVar) {
                C14177i.this.m65302b(aVar);
            }
        }));
        m65297a(interfaceC14529t, new C14052as(new C14052as.b() { // from class: com.kwad.components.core.webview.tachikoma.i.16
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                if (aVar.status != 1) {
                    C14177i.this.m65315c(TKRenderFailReason.RENDER_ERROR);
                    C14177i.this.m65311bN(aVar.errorMsg);
                } else {
                    C14177i.this.m65378zm();
                }
            }
        }));
        C14059az c14059az = new C14059az();
        this.f59509fk = c14059az;
        m65297a(interfaceC14529t, c14059az);
        this.asy.mo59188a(this.f59509fk);
        C14058ay c14058ay = new C14058ay();
        this.asE = c14058ay;
        m65297a(interfaceC14529t, c14058ay);
        C14063bc c14063bc = new C14063bc(this.asX, c13609d);
        this.asF = c14063bc;
        m65297a(interfaceC14529t, c14063bc);
        C14120p c14120p = new C14120p();
        this.asD = c14120p;
        m65297a(interfaceC14529t, c14120p);
        this.asy.mo59198a(this.asD);
        m65297a(interfaceC14529t, new C14027a(new C14027a.b() { // from class: com.kwad.components.core.webview.tachikoma.i.17
            @Override // com.kwad.components.core.webview.jshandler.C14027a.b
            /* JADX INFO: renamed from: c */
            public final void mo65010c(C14027a.a aVar) {
                C14177i.this.asy.mo59197a(aVar);
            }
        }));
        if (m65376zb() != null && C15132a.m68802aL(C15136e.m69168eO(m65376zb()))) {
            final C14116l c14116l = new C14116l();
            m65297a(interfaceC14529t, c14116l);
            this.aoC = new C15012d(m65376zb()) { // from class: com.kwad.components.core.webview.tachikoma.i.18
                @Override // com.kwad.sdk.core.download.C15012d, com.kwad.sdk.core.download.InterfaceC15011c
                /* JADX INFO: renamed from: b */
                public final void mo63301b(String str, String str2, C15013e c15013e) {
                    super.mo63301b(str, str2, c15013e);
                    C14132b c14132b = new C14132b();
                    c14132b.aui = 1;
                    c14116l.m65178a(c14132b);
                }
            };
            C15007b.m68362Lz().m68375a(this.aoC, m65376zb());
        }
        C14124t c14124t = new C14124t();
        c14124t.m65185a(new C14124t.a() { // from class: com.kwad.components.core.webview.tachikoma.i.19
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14124t.a
            /* JADX INFO: renamed from: b */
            public final void mo65186b(C14151u c14151u) {
                C14177i.this.asy.mo59200a(c14151u);
            }
        });
        m65297a(interfaceC14529t, c14124t);
        C14126v c14126v = new C14126v();
        c14126v.m65188a(new C14126v.a() { // from class: com.kwad.components.core.webview.tachikoma.i.20
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14126v.a
            /* JADX INFO: renamed from: b */
            public final void mo65189b(C14144n c14144n) {
                C14177i.this.asy.mo59199a(c14144n);
            }
        });
        m65297a(interfaceC14529t, c14126v);
        C14119o c14119o = new C14119o();
        m65297a(interfaceC14529t, c14119o);
        this.asy.mo59190a(c14119o);
        m65297a(interfaceC14529t, new C14122r() { // from class: com.kwad.components.core.webview.tachikoma.i.21
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14122r
            /* JADX INFO: renamed from: a */
            public final void mo65183a(C14149s c14149s) {
                super.mo65183a(c14149s);
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN == null) {
                    C14962b.m68046LW();
                    activityM65346yN = C14962b.getCurrentActivity();
                }
                if (activityM65346yN == null || activityM65346yN.isFinishing()) {
                    return;
                }
                if (C14177i.this.asx != null) {
                    C14177i.this.asx.dismiss();
                }
                DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
                bVar.m65223a(C14177i.this.mAdResultData);
                bVar.m65224bP(c14149s.templateId);
                C14177i.this.asx = DialogFragmentC14162e.m65209b(bVar);
                C14177i.this.asx.show(activityM65346yN.getFragmentManager(), "");
            }
        });
        m65297a(interfaceC14529t, new C14107c() { // from class: com.kwad.components.core.webview.tachikoma.i.22
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14107c
            /* JADX INFO: renamed from: kt */
            public final void mo65173kt() {
                super.mo65173kt();
                if (C14177i.this.asx != null) {
                    C14177i.this.asx.dismiss();
                }
                InterfaceC14178j interfaceC14178j = C14177i.this.asy;
                if (interfaceC14178j != null) {
                    interfaceC14178j.mo59202aF();
                }
            }
        });
        m65297a(interfaceC14529t, new C14034aa(new InterfaceC15250b() { // from class: com.kwad.components.core.webview.tachikoma.i.24
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b
            /* JADX INFO: renamed from: b */
            public final void mo64152b(WebCloseStatus webCloseStatus) {
                C14177i.this.asy.mo59191a(webCloseStatus);
            }
        }));
        m65297a(interfaceC14529t, new AbstractC14108d() { // from class: com.kwad.components.core.webview.tachikoma.i.25
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14108d
            /* JADX INFO: renamed from: a */
            public final void mo64963a(C14137g c14137g) {
                int i = c14137g.apo;
                AdTemplate adTemplateM69143a = i >= 0 ? C15134c.m69143a(C13784a.m63974bp(i), c14137g.f59493PC) : null;
                if (adTemplateM69143a == null) {
                    adTemplateM69143a = C14177i.this.m65376zb();
                }
                C13823a.m64115vL().m64116a(c14137g.actionType, adTemplateM69143a, c14137g.f59494QY);
            }
        });
        m65297a(interfaceC14529t, new C14114j() { // from class: com.kwad.components.core.webview.tachikoma.i.26
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14114j
            /* JADX INFO: renamed from: a */
            public final void mo64960a(C14145o c14145o) {
                super.mo64960a(c14145o);
                AdWebViewActivityProxy.launch(C14177i.this.mContext, new AdWebViewActivityProxy.C13832a.a().m64179aY(c14145o.title).m64180aZ(c14145o.url).m64177aS(!c14145o.auu).m64183q(C14177i.this.mAdResultData).m64184ua());
            }
        });
        m65297a(interfaceC14529t, new C14105a(m65376zb()));
        m65297a(interfaceC14529t, new C14096a(m65376zb()));
        mo60140a(this.asX, c13609d, interfaceC14529t, this.asy.getTKContainer());
        m65297a(interfaceC14529t, new C14033f(this.mContext));
        m65297a(interfaceC14529t, new C14031d(this.mContext));
        m65297a(interfaceC14529t, new C14028a());
        m65297a(interfaceC14529t, new C14032e(this.mContext));
        C14056aw c14056aw = new C14056aw();
        this.aoB = c14056aw;
        m65297a(interfaceC14529t, c14056aw);
        m65297a(interfaceC14529t, new C14072c(this.asX));
    }

    /* JADX INFO: renamed from: c */
    private void m65318c(final InterfaceC14529t interfaceC14529t) {
        C13609d c13609d = m65376zb() != null ? new C13609d(m65376zb()) : null;
        this.asy.mo59192a(interfaceC14529t, this.asX);
        m65297a(interfaceC14529t, new C14086q());
        m65297a(interfaceC14529t, new C14087r());
        C14123s c14123s = new C14123s();
        c14123s.m65184a(new C14123s.a() { // from class: com.kwad.components.core.webview.tachikoma.i.27
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14123s.a
            /* JADX INFO: renamed from: a */
            public final void mo64962a(C14150t c14150t) {
                if (TextUtils.isEmpty(c14150t.message)) {
                    return;
                }
                C15550ae.m70831d(C14177i.this.mContext, c14150t.message, 0L);
            }
        });
        m65297a(interfaceC14529t, c14123s);
        m65297a(interfaceC14529t, mo61198c(this.asX));
        m65297a(interfaceC14529t, new C15248a());
        m65297a(interfaceC14529t, new C14110f());
        m65297a(interfaceC14529t, new C14128x());
        if (mo63113pz()) {
            C14095z c14095z = new C14095z(this.asX, c13609d, this);
            if (!this.asU.equals(C15133b.m69009dG(this.asX.getAdTemplate()))) {
                C13618g.m63360qK().m63361a(this);
            }
            m65297a(interfaceC14529t, c14095z);
        } else {
            m65297a(interfaceC14529t, new C14036ac(this.asX, c13609d, this, (byte) 0));
        }
        m65297a(interfaceC14529t, new C14035ab(this.asX));
        m65297a(interfaceC14529t, new C14115k());
        m65297a(interfaceC14529t, new C14051ar(this.mContext, m65376zb()));
        m65297a(interfaceC14529t, new C14064bd(this.asX, new C14064bd.a() { // from class: com.kwad.components.core.webview.tachikoma.i.28
            @Override // com.kwad.components.core.webview.jshandler.C14064bd.a
            /* JADX INFO: renamed from: g */
            public final void mo65104g(AdTemplate adTemplate) {
                try {
                    C14177i.this.asX.m69500Pu().remove(0);
                    C14177i.this.asX.m69500Pu().add(adTemplate);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(adTemplate);
                    AdResultData adResultData = new AdResultData();
                    adResultData.setAdTemplateList(arrayList);
                    adResultData.llsid = adTemplate.llsid;
                    C14177i.this.mAdResultData = adResultData;
                    C14177i c14177i = C14177i.this;
                    c14177i.asy.mo59204g(C15134c.m69145r(c14177i.mAdResultData));
                    if (C14177i.this.asC != null) {
                        C13784a.m63973a(C14177i.this.asC.getUniqId(), C14177i.this.mAdResultData);
                    }
                    C14177i.this.asF.setApkDownloadHelper(new C13609d(adTemplate));
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        }));
        m65297a(interfaceC14529t, new C14052as(new C14052as.b() { // from class: com.kwad.components.core.webview.tachikoma.i.29
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                if (aVar.status == 2 && C14177i.this.asW) {
                    try {
                        C14177i.this.atb = SystemClock.elapsedRealtime();
                        C14177i c14177i = C14177i.this;
                        c14177i.atd = c14177i.atb;
                        C14177i c14177i2 = C14177i.this;
                        c14177i2.atc = c14177i2.atb - C14177i.this.asO;
                        C14994c.m68247d("WebCardPageStatusHandler", "registerTKContext");
                        C13968k.m64704a(Integer.valueOf(C14177i.this.asZ), interfaceC14529t, C14177i.this.alK, C14177i.this.f59508Kk, C14177i.this.alL, C14177i.this.atb);
                        C14177i.this.m65296a(interfaceC14529t);
                        C14165b.m65245zE().m65249co(C14177i.this.asZ);
                        return;
                    } catch (Exception e) {
                        C13968k.m64706c(Integer.valueOf(C14177i.this.asZ));
                        C14177i.this.m65315c(TKRenderFailReason.RENDER_ERROR);
                        C14177i.this.m65311bN(e.getMessage());
                        return;
                    }
                }
                if (aVar.status == 0) {
                    C14177i.this.m65315c(TKRenderFailReason.RENDER_ERROR);
                    C14177i.this.m65311bN(aVar.errorMsg);
                }
            }
        }));
        C14058ay c14058ay = new C14058ay();
        this.asE = c14058ay;
        m65297a(interfaceC14529t, c14058ay);
        C14120p c14120p = new C14120p();
        this.asD = c14120p;
        m65297a(interfaceC14529t, c14120p);
        this.asy.mo59198a(this.asD);
        if (m65376zb() != null && C15132a.m68802aL(C15136e.m69168eO(m65376zb()))) {
            final C14116l c14116l = new C14116l();
            m65297a(interfaceC14529t, c14116l);
            this.aoC = new C15012d(m65376zb()) { // from class: com.kwad.components.core.webview.tachikoma.i.30
                @Override // com.kwad.sdk.core.download.C15012d, com.kwad.sdk.core.download.InterfaceC15011c
                /* JADX INFO: renamed from: b */
                public final void mo63301b(String str, String str2, C15013e c15013e) {
                    super.mo63301b(str, str2, c15013e);
                    C14132b c14132b = new C14132b();
                    c14132b.aui = 1;
                    c14116l.m65178a(c14132b);
                }
            };
            C15007b.m68362Lz().m68375a(this.aoC, m65376zb());
        }
        C14124t c14124t = new C14124t();
        c14124t.m65185a(new C14124t.a() { // from class: com.kwad.components.core.webview.tachikoma.i.31
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14124t.a
            /* JADX INFO: renamed from: b */
            public final void mo65186b(C14151u c14151u) {
                C14177i.this.asy.mo59200a(c14151u);
            }
        });
        m65297a(interfaceC14529t, c14124t);
        C14126v c14126v = new C14126v();
        c14126v.m65188a(new C14126v.a() { // from class: com.kwad.components.core.webview.tachikoma.i.32
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14126v.a
            /* JADX INFO: renamed from: b */
            public final void mo65189b(C14144n c14144n) {
                C14177i.this.asy.mo59199a(c14144n);
            }
        });
        m65297a(interfaceC14529t, c14126v);
        m65297a(interfaceC14529t, new C14122r() { // from class: com.kwad.components.core.webview.tachikoma.i.33
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14122r
            /* JADX INFO: renamed from: a */
            public final void mo65183a(C14149s c14149s) {
                super.mo65183a(c14149s);
                Activity activityM65346yN = C14177i.this.m65346yN();
                if (activityM65346yN == null) {
                    C14962b.m68046LW();
                    activityM65346yN = C14962b.getCurrentActivity();
                }
                if (activityM65346yN == null || activityM65346yN.isFinishing()) {
                    return;
                }
                if (C14177i.this.asx != null) {
                    C14177i.this.asx.dismiss();
                }
                DialogFragmentC14162e.b bVar = new DialogFragmentC14162e.b();
                bVar.m65223a(C14177i.this.mAdResultData);
                bVar.m65224bP(c14149s.templateId);
                C14177i.this.asx = DialogFragmentC14162e.m65209b(bVar);
                C14177i.this.asx.show(activityM65346yN.getFragmentManager(), "");
            }
        });
        m65297a(interfaceC14529t, new C14107c() { // from class: com.kwad.components.core.webview.tachikoma.i.35
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14107c
            /* JADX INFO: renamed from: kt */
            public final void mo65173kt() {
                super.mo65173kt();
                if (C14177i.this.asx != null) {
                    C14177i.this.asx.dismiss();
                }
                InterfaceC14178j interfaceC14178j = C14177i.this.asy;
                if (interfaceC14178j != null) {
                    interfaceC14178j.mo59202aF();
                }
            }
        });
        m65297a(interfaceC14529t, new C14034aa(new InterfaceC15250b() { // from class: com.kwad.components.core.webview.tachikoma.i.36
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15250b
            /* JADX INFO: renamed from: b */
            public final void mo64152b(WebCloseStatus webCloseStatus) {
                C14177i.this.asy.mo59191a(webCloseStatus);
            }
        }));
        m65297a(interfaceC14529t, new AbstractC14108d() { // from class: com.kwad.components.core.webview.tachikoma.i.37
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14108d
            /* JADX INFO: renamed from: a */
            public final void mo64963a(C14137g c14137g) {
                int i = c14137g.apo;
                AdTemplate adTemplateM69143a = i >= 0 ? C15134c.m69143a(C13784a.m63974bp(i), c14137g.f59493PC) : null;
                if (adTemplateM69143a == null) {
                    adTemplateM69143a = C14177i.this.m65376zb();
                }
                C13823a.m64115vL().m64116a(c14137g.actionType, adTemplateM69143a, c14137g.f59494QY);
            }
        });
        m65297a(interfaceC14529t, new C14114j() { // from class: com.kwad.components.core.webview.tachikoma.i.38
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14114j
            /* JADX INFO: renamed from: a */
            public final void mo64960a(C14145o c14145o) {
                super.mo64960a(c14145o);
                AdWebViewActivityProxy.launch(C14177i.this.mContext, new AdWebViewActivityProxy.C13832a.a().m64179aY(c14145o.title).m64180aZ(c14145o.url).m64177aS(!c14145o.auu).m64183q(C14177i.this.mAdResultData).m64184ua());
            }
        });
        m65297a(interfaceC14529t, new C14105a(m65376zb()));
        m65297a(interfaceC14529t, new C14096a(m65376zb()));
        mo60140a(this.asX, c13609d, interfaceC14529t, this.asy.getTKContainer());
        m65297a(interfaceC14529t, new C14033f(this.mContext));
        m65297a(interfaceC14529t, new C14031d(this.mContext));
        m65297a(interfaceC14529t, new C14028a());
        m65297a(interfaceC14529t, new C14032e(this.mContext));
        C14056aw c14056aw = new C14056aw();
        this.aoB = c14056aw;
        m65297a(interfaceC14529t, c14056aw);
    }

    /* JADX INFO: renamed from: a */
    private static void m65297a(InterfaceC14529t interfaceC14529t, InterfaceC15240a interfaceC15240a) {
        interfaceC14529t.mo65540c(interfaceC15240a);
    }

    /* JADX INFO: renamed from: c */
    public C14046am mo61198c(C15229b c15229b) {
        return new C14046am(c15229b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65302b(C14045al.a aVar) {
        FrameLayout tKContainer = this.asy.getTKContainer();
        if (tKContainer != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tKContainer.getLayoutParams();
            layoutParams.height = C14445a.m66635a(this.mContext, aVar.height);
            layoutParams.leftMargin = C14445a.m66635a(this.mContext, aVar.leftMargin);
            layoutParams.rightMargin = C14445a.m66635a(this.mContext, aVar.rightMargin);
            layoutParams.bottomMargin = C14445a.m66635a(this.mContext, aVar.bottomMargin);
            layoutParams.width = -1;
            tKContainer.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: zc */
    private int m65359zc() {
        String tkTemplateId = this.asy.getTkTemplateId();
        int i = m65357yZ() != null ? m65357yZ().templateVersionCode : 0;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(tkTemplateId);
        stringBuffer.append("#");
        stringBuffer.append(i);
        return C14969e.m68216cR(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: zd */
    private void m65360zd() {
        StyleTemplate styleTemplateM65357yZ = m65357yZ();
        if (styleTemplateM65357yZ == null) {
            return;
        }
        this.asN = styleTemplateM65357yZ.tkSouce;
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.APM_LOG, new TKPerformMsg(this.asN).setRenderState(-1).setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(styleTemplateM65357yZ.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    /* JADX INFO: renamed from: bM */
    private void m65310bM(String str) {
        mo59195f(this.asy.getTkTemplateId(), str);
        StyleTemplate styleTemplateM65357yZ = m65357yZ();
        if (styleTemplateM65357yZ == null) {
            return;
        }
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asN).setRenderState(4).setErrorReason(str).setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(styleTemplateM65357yZ.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    /* JADX INFO: renamed from: ze */
    private void m65361ze() {
        if (this.asK) {
            return;
        }
        this.asK = true;
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.APM_LOG, new TKPerformMsg(this.asN).setRenderState(0).setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(this.akN.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    /* JADX INFO: renamed from: zf */
    private void m65362zf() {
        StringBuilder sb = new StringBuilder("logTkRenderSuccess, templateId = ");
        sb.append(this.asy.getTkTemplateId());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        StyleTemplate styleTemplate = this.akN;
        sb.append(styleTemplate != null ? styleTemplate.templateVersionCode : 0);
        C14994c.m68247d("TKLoadController", sb.toString());
        if (!this.asK || this.asL) {
            return;
        }
        this.asL = true;
        long jElapsedRealtime = this.asO > 0 ? SystemClock.elapsedRealtime() - this.asO : 0L;
        C14994c.m68247d("TKLoadController", "render time, templateId = " + this.asy.getTkTemplateId() + " init:" + this.alK + " load:" + (this.alL - this.f59508Kk) + " render:" + jElapsedRealtime);
        if (this.asW) {
            this.ate = SystemClock.elapsedRealtime() - this.atd;
        }
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.APM_LOG, new TKPerformMsg(this.asN).setRenderState(1).setRenderTime(jElapsedRealtime).setTemplateId(this.asy.getTkTemplateId()).setLoadTime(this.alL - this.f59508Kk).setInitTime(this.alK).setRegisterEndTime(this.atc).setGetViewEndTime(this.ate).setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(this.akN.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    /* JADX INFO: renamed from: zg */
    private int m65363zg() {
        return this.asW ? 1 : 0;
    }

    /* JADX INFO: renamed from: zh */
    private long m65364zh() {
        if (m65363zg() == 1) {
            return C14969e.m68158KJ().longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bN */
    public void m65311bN(String str) {
        C14994c.m68247d("TKLoadController", "logTkRenderFail : " + str + ", templateId = " + this.asy.getTkTemplateId());
        mo59196g(this.asy.getTkTemplateId(), str);
        if (!this.asK || this.asL) {
            return;
        }
        this.asL = true;
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asN).setRenderState(2).setErrorReason(str).setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(this.akN.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zi */
    public void m65365zi() {
        C14994c.m68247d("TKLoadController", "logTkRenderFail : timeout, templateId = " + this.asy.getTkTemplateId());
        StyleTemplate styleTemplateM65357yZ = m65357yZ();
        if (styleTemplateM65357yZ == null) {
            return;
        }
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asN).setRenderState(3).setErrorReason("timeout").setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(styleTemplateM65357yZ.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m65336m(Throwable th) {
        C14994c.m68247d("TKLoadController", "logTkRenderFail : " + th + ", templateId = " + this.asy.getTkTemplateId());
        String tkTemplateId = this.asy.getTkTemplateId();
        StringBuilder sb = new StringBuilder("error:");
        sb.append(th.toString());
        mo59196g(tkTemplateId, sb.toString());
        TkLoggerReporter.get().reportTKPerform(ILoggerReporter.Category.ERROR_LOG, new TKPerformMsg(this.asN).setRenderState(3).setErrorReason(th.toString()).setTemplateId(this.asy.getTkTemplateId()).setVersionCode(String.valueOf(this.akN.templateVersionCode)).setTKPublishType(m65359zc()).setRenderType(m65363zg()).setRenderIdleTime(m65364zh()).toJson());
    }

    @Override // com.kwad.sdk.components.InterfaceC14526q
    public final void callJS(String str) {
        InterfaceC14529t interfaceC14529t = this.asC;
        if (interfaceC14529t != null) {
            interfaceC14529t.mo65538a(str, null, null);
        }
    }

    /* JADX INFO: renamed from: zj */
    private Map<String, Object> m65366zj() {
        if (this.asP == null) {
            HashMap map = new HashMap();
            this.asP = map;
            map.put("TKVersion", "6.2.3");
            this.asP.put("SDKVersion", BuildConfig.VERSION_NAME);
            this.asP.put("sdkType", 1);
        }
        return this.asP;
    }

    /* JADX INFO: renamed from: a */
    public final void m65372a(String str, Object obj) {
        m65366zj().put(str, obj);
    }

    @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
    /* JADX INFO: renamed from: a */
    public final void mo59194a(@Nullable C15252a c15252a) {
        InterfaceC14178j interfaceC14178j = this.asy;
        if (interfaceC14178j != null) {
            interfaceC14178j.mo59201a(c15252a);
        }
    }

    @Override // com.kwad.sdk.core.view.InterfaceC15216c
    /* JADX INFO: renamed from: i */
    public final void mo65373i(View view, boolean z) {
        C14058ay c14058ay;
        FrameLayout tKContainer = this.asy.getTKContainer();
        if (tKContainer == null || !tKContainer.equals(view) || (c14058ay = this.asE) == null) {
            return;
        }
        c14058ay.m65086bl(z);
    }

    @Override // com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public void show() {
        C14059az c14059az = this.f59509fk;
        if (c14059az != null) {
            c14059az.m65091yC();
        }
    }

    @Override // com.kwad.components.core.p976e.p981e.InterfaceC13617f
    public void dismiss() {
        C14059az c14059az = this.f59509fk;
        if (c14059az != null) {
            c14059az.m65090yB();
        }
    }

    /* JADX INFO: renamed from: kV */
    public void mo61203kV() {
        if (this.asw != null) {
            this.asw = null;
        }
        InterfaceC15218e interfaceC15218e = this.asG;
        if (interfaceC15218e != null) {
            interfaceC15218e.getWindowFocusChangeHelper().m69458b(this);
            this.asG = null;
        }
        Future<?> future = this.asB;
        if (future != null) {
            future.cancel(true);
        }
        C15599by.m71278b(this.atk);
        C15599by.m71278b(this.atl);
        C13618g.m63360qK().m63362b(this);
        if (this.aoC != null) {
            C15007b.m68362Lz().m68374a(this.aoC);
        }
        DialogFragmentC14162e dialogFragmentC14162e = this.asx;
        if (dialogFragmentC14162e != null) {
            dialogFragmentC14162e.dismiss();
        }
        if (C13568a.f58461pe.booleanValue()) {
            m65367zk();
        }
        InterfaceC13786c interfaceC13786c = this.asA;
        if (interfaceC13786c != null) {
            interfaceC13786c.onDestroy();
        }
        final InterfaceC14529t interfaceC14529t = this.asC;
        if (interfaceC14529t != null) {
            this.asC = null;
            if (this.asW) {
                C13968k.m64706c(Integer.valueOf(this.asZ));
            } else {
                C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.40
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC14529t interfaceC14529t2 = interfaceC14529t;
                        if (interfaceC14529t2 != null) {
                            interfaceC14529t2.onDestroy();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: zk */
    private void m65367zk() {
        if (this.asA == null || this.asC == null) {
            return;
        }
        File file = new File(new File(this.asA.getJsBaseDir(this.mContext, this.asy.getTkTemplateId())), "kcov.json");
        if (file.exists()) {
            try {
                String strM71454Y = C15637y.m71454Y(file);
                if (TextUtils.isEmpty(strM71454Y)) {
                    return;
                }
                C14994c.m68247d("TKLoadController", "kcov.json:" + strM71454Y);
                JSONObject jSONObject = new JSONObject(strM71454Y);
                final String string = jSONObject.getString("gitHeadCommit");
                final String string2 = jSONObject.getString("coverageApi");
                final String string3 = jSONObject.getString("coverageTaskId");
                final String string4 = jSONObject.getString("currentBranch");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                    StringBuilder sb = new StringBuilder("尝试获取覆盖率统计... ");
                    sb.append(this.akN);
                    C14994c.m68247d("TKLoadController", sb.toString() != null ? this.akN.templateId : "");
                    Object objExecute = this.asC.execute("JSON.stringify(this.__coverage__)");
                    if (objExecute instanceof String) {
                        final String str = (String) objExecute;
                        C15621i.execute(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.41
                            @Override // java.lang.Runnable
                            public final void run() {
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("coverage_task_id", Integer.valueOf(string3));
                                    jSONObject2.put("user", "");
                                    jSONObject2.put("timestamp", System.currentTimeMillis() / 1000);
                                    jSONObject2.put("branch_name", string4);
                                    jSONObject2.put("version", BuildConfig.VERSION_NAME);
                                    jSONObject2.put("tk_version", String.valueOf(C14177i.this.akN.templateVersionCode));
                                    jSONObject2.put("tk_template_ids", C14177i.this.akN.templateId);
                                } catch (JSONException e) {
                                    C14994c.printStackTrace(e);
                                }
                                C15081c c15081cDoPost = C15349h.m69943EG().doPost(string2 + "/analysis/add/pkg/info", (Map<String, String>) null, jSONObject2);
                                if (c15081cDoPost.m68624Mf()) {
                                    C14994c.m68247d("TKLoadController", "上传TK覆盖率pkg完成:" + c15081cDoPost.aSY);
                                } else {
                                    C14994c.m68247d("TKLoadController", "上传覆盖率pkg失败");
                                }
                                C15081c c15081cDoPost2 = C15349h.m69943EG().doPost(string2 + "/attachment/ec", (Map<String, String>) null, new AdHttpBodyBuilder() { // from class: com.kwad.components.core.webview.tachikoma.i.41.1
                                    @Override // com.kwad.sdk.export.proxy.AdHttpBodyBuilder
                                    public final void buildFormData(AdHttpFormDataBuilder adHttpFormDataBuilder) {
                                        adHttpFormDataBuilder.addFormDataPart("task_id", string3);
                                        adHttpFormDataBuilder.addFormDataPart("os_build_model", Build.MODEL);
                                        adHttpFormDataBuilder.addFormDataPart("os_build_serial", "unknown");
                                        adHttpFormDataBuilder.addFormDataPart("os_build_brand", Build.BRAND);
                                        adHttpFormDataBuilder.addFormDataPart("app_version", BuildConfig.VERSION_NAME);
                                        adHttpFormDataBuilder.addFormDataPart("git_head_commit", string);
                                        adHttpFormDataBuilder.addFormDataPart("execute_type", "manual_qa");
                                        adHttpFormDataBuilder.addFormDataPart("uid", "");
                                        adHttpFormDataBuilder.addFormDataPart("did", C15580bf.getDeviceId());
                                        adHttpFormDataBuilder.addFormDataPart("execute_user", "");
                                        adHttpFormDataBuilder.addFormDataPart("url_type", "transform");
                                        try {
                                            adHttpFormDataBuilder.addFormDataPart(FileSchemeHandler.SCHEME, UUID.randomUUID().toString() + ".json", "application/octet-stream", str.getBytes("UTF-8"));
                                        } catch (UnsupportedEncodingException e2) {
                                            C14994c.printStackTrace(e2);
                                        }
                                    }
                                });
                                if (c15081cDoPost2.m68624Mf()) {
                                    C14994c.m68247d("TKLoadController", "上传TK覆盖率完成:" + c15081cDoPost2.aSY);
                                    return;
                                }
                                C14994c.m68247d("TKLoadController", "上传TK覆盖率失败");
                            }
                        });
                        return;
                    }
                    return;
                }
                C14994c.m68247d("TKLoadController", "kcov.json数据不合法，缺少关键字段gitHeadCommit | coverageApi | coverageTaskId | currentBranch");
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    public final String getTkTemplateId() {
        InterfaceC14178j interfaceC14178j = this.asy;
        if (interfaceC14178j == null) {
            return null;
        }
        return interfaceC14178j.getTkTemplateId();
    }

    /* JADX INFO: renamed from: zl */
    public final InterfaceC14524o m65377zl() {
        return this.asY;
    }

    /* JADX INFO: renamed from: zm */
    public final void m65378zm() {
        C14994c.m68247d("TKLoadController", "judgeTKRenderResult tkHasTimeout： " + this.asJ);
        if (this.asJ) {
            C14994c.m68247d("TKLoadController", "judgeTKRenderResult: " + this.asy.getTkTemplateId());
            m65315c(TKRenderFailReason.TK_FILE_LOAD_TIMEOUT);
            return;
        }
        C15599by.m71278b(this.atl);
        m65362zf();
        if (this.asy != null) {
            C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.webview.tachikoma.i.42
                @Override // java.lang.Runnable
                public final void run() {
                    C14177i.this.asy.mo59193aE();
                }
            });
            C14166c.m65255zG().m65258c(this.asy.getTkTemplateId(), this.alL - this.f59508Kk, this.alK, this.asO > 0 ? SystemClock.elapsedRealtime() - this.asO : 0L);
        }
    }
}
