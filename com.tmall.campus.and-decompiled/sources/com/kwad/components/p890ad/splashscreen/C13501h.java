package com.kwad.components.p890ad.splashscreen;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.tachikoma.p1046e.C14164a;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.components.p890ad.splashscreen.local.C13502a;
import com.kwad.components.p890ad.splashscreen.monitor.C13504a;
import com.kwad.components.p890ad.splashscreen.monitor.C13505b;
import com.kwad.components.p890ad.splashscreen.monitor.C13506c;
import com.kwad.components.p890ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.p890ad.splashscreen.p969d.C13493a;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.InterfaceC15065a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15598bx;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13501h extends AbstractC15470a {

    /* JADX INFO: renamed from: GB */
    private KsSplashScreenAd.SplashScreenAdInteractionListener f57889GB;

    /* JADX INFO: renamed from: GN */
    @Nullable
    public C13493a f57890GN;

    /* JADX INFO: renamed from: GO */
    public StyleTemplate f57891GO;

    /* JADX INFO: renamed from: GP */
    public InterfaceC15065a f57892GP;

    /* JADX INFO: renamed from: GX */
    public int f57900GX;

    /* JADX INFO: renamed from: GY */
    public int f57901GY;

    /* JADX INFO: renamed from: GZ */
    public long f57902GZ;

    /* JADX INFO: renamed from: Ha */
    public long f57903Ha;

    /* JADX INFO: renamed from: Hb */
    public long f57904Hb;

    /* JADX INFO: renamed from: Hc */
    public long f57905Hc;

    /* JADX INFO: renamed from: Hd */
    public long f57906Hd;

    /* JADX INFO: renamed from: He */
    public long f57907He;

    /* JADX INFO: renamed from: Hf */
    public long f57908Hf;
    public AdResultData mAdResultData;

    @NonNull
    public SceneImpl mAdScene;
    public C13609d mApkDownloadHelper;

    @NonNull
    public AdBaseFrameLayout mRootContainer;
    public long mStartRenderTime;
    public C15598bx mTimerHelper;

    @NonNull
    public KsVideoPlayConfig mVideoPlayConfig;

    /* JADX INFO: renamed from: GQ */
    private List<InterfaceC13500g> f57893GQ = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: GR */
    private List<InterfaceC13499f> f57894GR = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: GS */
    public boolean f57895GS = false;

    /* JADX INFO: renamed from: GT */
    private boolean f57896GT = false;

    /* JADX INFO: renamed from: GU */
    public boolean f57897GU = false;

    /* JADX INFO: renamed from: GV */
    public boolean f57898GV = false;

    /* JADX INFO: renamed from: bY */
    public boolean f57909bY = false;

    /* JADX INFO: renamed from: GW */
    public long f57899GW = SystemClock.elapsedRealtime();
    public boolean isWebTimeout = false;

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.h$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo62353b(@NonNull C14554b c14554b);
    }

    /* JADX INFO: renamed from: a */
    public final void m62332a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m62327s(AdInfo adInfo) {
        return C15133b.m69018dL(adInfo) && C15132a.m68880bj(adInfo);
    }

    /* JADX INFO: renamed from: aj */
    public static boolean m62321aj(AdTemplate adTemplate) {
        AdMatrixInfo.SplashPlayCardTKInfo splashPlayCardTKInfoM69039dW;
        return C14969e.m68118JM() && (splashPlayCardTKInfoM69039dW = C15133b.m69039dW(adTemplate)) != null && !TextUtils.isEmpty(splashPlayCardTKInfoM69039dW.templateId) && splashPlayCardTKInfoM69039dW.renderType == 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m62338c(int i, Context context, int i2, int i3) {
        m62329a(i, context, i2, i3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m62329a(final int i, Context context, final int i2, int i3, final a aVar) {
        C15136e.m69168eO(this.mAdTemplate);
        C13606a.m63178a(new C13606a.a(context).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(i3).m63221as(i3 == 1).m63209aM(i2).m63208aL(i).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.splashscreen.h.1
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                C13504a.m62360mt().m62364an(C13501h.this.mAdTemplate);
                if (C13501h.this.f57889GB != null) {
                    C13501h.this.f57889GB.onAdClicked();
                }
                C13504a.m62360mt().m62362al(C13501h.this.mAdTemplate);
                JSONObject jSONObject = new JSONObject();
                try {
                    C13493a c13493a = C13501h.this.f57890GN;
                    if (c13493a != null) {
                        jSONObject.put("duration", c13493a.getCurrentPosition());
                    }
                } catch (JSONException e) {
                    C14994c.printStackTrace(e);
                }
                C14554b c14554bM67245f = new C14554b().m67225ec(i2).m67245f(C13501h.this.mRootContainer.getTouchCoords());
                if (i == 2) {
                    c14554bM67245f.m67238el(6);
                }
                C14552c.m67132a(C13501h.this.mAdTemplate, c14554bM67245f, jSONObject);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo62353b(c14554bM67245f);
                }
            }
        }));
    }

    public final void setSplashScreenAdListener(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.f57889GB = splashScreenAdInteractionListener;
    }

    @MainThread
    /* JADX INFO: renamed from: ab */
    public final void m62333ab() {
        this.mAdTemplate.converted = true;
        C13504a.m62360mt().m62364an(this.mAdTemplate);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdClicked();
        }
        C13504a.m62360mt().m62362al(this.mAdTemplate);
    }

    @MainThread
    /* JADX INFO: renamed from: ag */
    public final void m62334ag(boolean z) {
        if (this.f57896GT) {
            return;
        }
        this.f57896GT = true;
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowStart();
        }
        if (z && C14969e.m68159KK()) {
            C13959b.m64682wF().m64683a(this.mAdTemplate, null, null);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mAdTemplate.showTime = jElapsedRealtime;
        C13505b.m62406mv();
        AdTemplate adTemplate = this.mAdTemplate;
        C13505b.m62373a(adTemplate, jElapsedRealtime - adTemplate.showStartTime, jElapsedRealtime - adTemplate.addStartTime, jElapsedRealtime - adTemplate.requestStartTime);
        C13506c.m62412ax(this.mAdTemplate);
        C13504a.m62360mt().m62367z(this.mAdTemplate);
        C14391c.m66332Hl().m66356bB(true);
        C15598bx c15598bx = this.mTimerHelper;
        if (c15598bx != null) {
            c15598bx.startTiming();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: md */
    public final void m62340md() {
        C13504a.m62360mt().m62365ao(this.mAdTemplate);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
        C13504a.m62360mt().m62361A(this.mAdTemplate);
    }

    /* JADX INFO: renamed from: me */
    public final void m62341me() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowError(0, "onMediaPlayError");
        }
    }

    /* JADX INFO: renamed from: mf */
    public final void m62342mf() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowStart();
        }
    }

    /* JADX INFO: renamed from: mg */
    public final void m62343mg() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
    }

    /* JADX INFO: renamed from: mh */
    public final void m62344mh() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onSkippedAd();
        }
    }

    /* JADX INFO: renamed from: mi */
    public final void m62345mi() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdClicked();
        }
    }

    /* JADX INFO: renamed from: mj */
    public final void m62346mj() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            try {
                splashScreenAdInteractionListener.onDownloadTipsDialogShow();
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    /* JADX INFO: renamed from: mk */
    public final void m62347mk() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            try {
                splashScreenAdInteractionListener.onDownloadTipsDialogCancel();
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    /* JADX INFO: renamed from: ml */
    public final void m62348ml() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            try {
                splashScreenAdInteractionListener.onDownloadTipsDialogDismiss();
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
    }

    @MainThread
    /* JADX INFO: renamed from: mm */
    public final void m62349mm() {
        if (this.f57895GS) {
            return;
        }
        this.f57895GS = true;
        if (!m62327s(C15136e.m69168eO(this.mAdTemplate)) || this.mAdTemplate.converted) {
            C14543a.a aVar = new C14543a.a();
            C15598bx c15598bx = this.mTimerHelper;
            if (c15598bx != null) {
                aVar.duration = c15598bx.getTime();
            }
            C14552c.m67143b(this.mAdTemplate, new C14554b().m67227ed(14).m67238el(22).m67223b(aVar), (JSONObject) null);
            C13504a.m62360mt().m62365ao(this.mAdTemplate);
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
            if (splashScreenAdInteractionListener != null) {
                splashScreenAdInteractionListener.onAdShowEnd();
            }
            C13504a.m62360mt().m62361A(this.mAdTemplate);
        } else {
            m62325mr();
        }
        m62323mp();
    }

    @MainThread
    /* JADX INFO: renamed from: mn */
    public final void m62350mn() {
        C13504a.m62360mt().m62365ao(this.mAdTemplate);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
        C13504a.m62360mt().m62361A(this.mAdTemplate);
    }

    @MainThread
    /* JADX INFO: renamed from: mo */
    public final void m62351mo() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onSkippedAd();
        }
        C13504a.m62360mt().m62361A(this.mAdTemplate);
        m62323mp();
    }

    @MainThread
    /* JADX INFO: renamed from: c */
    public final void m62339c(int i, String str) {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.f57889GB;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowError(i, str);
        }
        C13505b.m62406mv();
        C13505b.m62399e(this.mAdTemplate, i, String.valueOf(str));
        m62323mp();
    }

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public final void release() {
        C13493a c13493a = this.f57890GN;
        if (c13493a != null) {
            c13493a.release();
        }
        InterfaceC15065a interfaceC15065a = this.f57892GP;
        if (interfaceC15065a != null) {
            interfaceC15065a.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62331a(InterfaceC13500g interfaceC13500g) {
        this.f57893GQ.add(interfaceC13500g);
    }

    /* JADX INFO: renamed from: b */
    public final void m62337b(InterfaceC13500g interfaceC13500g) {
        this.f57893GQ.remove(interfaceC13500g);
    }

    /* JADX INFO: renamed from: mp */
    private void m62323mp() {
        m62324mq();
        Iterator<InterfaceC13500g> it = this.f57893GQ.iterator();
        while (it.hasNext()) {
            it.next().mo62320mc();
        }
    }

    /* JADX INFO: renamed from: ax */
    public final void m62335ax(int i) {
        Iterator<InterfaceC13500g> it = this.f57893GQ.iterator();
        while (it.hasNext()) {
            it.next().mo62319aw(i);
        }
    }

    /* JADX INFO: renamed from: mq */
    private void m62324mq() {
        long jM69033dT;
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        SplashMonitorInfo elementTypes = new SplashMonitorInfo().setLoadType(this.mAdTemplate.splashAdLoadType).setStatus(8).setElementTypes(C14164a.m65237zA().m65240zB());
        C15598bx c15598bx = this.mTimerHelper;
        SplashMonitorInfo rotateComposeTimeout = elementTypes.setShowEndTime(c15598bx != null ? c15598bx.getTime() : -1L).setRotateComposeTimeout(this.f57909bY);
        if (m62321aj(this.mAdTemplate)) {
            jM69033dT = C15133b.m69041dX(this.mAdTemplate);
        } else {
            jM69033dT = C15133b.m69033dT(C15136e.m69168eO(this.mAdTemplate));
        }
        C14471c.m66815m(rotateComposeTimeout.setTkDefaultTimeout(jM69033dT).setSoSource(this.f57900GX).setSoLoadTime(this.f57902GZ).setOfflineSource(this.f57901GY).setOfflineLoadTime(this.f57903Ha).setTkFileLoadTime(this.f57904Hb).setTkInitTime(this.f57905Hc).setTkRenderTime(this.f57906Hd).setNativeLoadTime(this.f57907He).setWebTimeout(this.isWebTimeout).setWebLoadTime(this.f57908Hf).setInteractiveStyle(C15133b.m69094ee(adInfoM69168eO)).setInteractivityDefaultStyle(C15133b.m69096ef(adInfoM69168eO)).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setAdTemplate(this.mAdTemplate));
        C14164a.m65237zA().m65241zC();
    }

    /* JADX INFO: renamed from: a */
    public final void m62330a(InterfaceC13499f interfaceC13499f) {
        if (interfaceC13499f == null) {
            return;
        }
        this.f57894GR.add(interfaceC13499f);
    }

    /* JADX INFO: renamed from: b */
    public final void m62336b(InterfaceC13499f interfaceC13499f) {
        if (interfaceC13499f == null) {
            return;
        }
        this.f57894GR.remove(interfaceC13499f);
    }

    /* JADX INFO: renamed from: mr */
    private void m62325mr() {
        Iterator<InterfaceC13499f> it = this.f57894GR.iterator();
        while (it.hasNext()) {
            it.next().mo62318lY();
        }
    }

    /* JADX INFO: renamed from: ms */
    public final void m62352ms() {
        this.mRootContainer.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.h.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (AlertDialogC13602b.m63143pG()) {
                    C13501h.this.mRootContainer.postDelayed(this, 1000L);
                } else {
                    C13501h.this.m62350mn();
                }
            }
        });
    }

    /* JADX INFO: renamed from: U */
    public final void m62328U(Context context) {
        if (this.mAdTemplate.mPvReported) {
            return;
        }
        C13502a.m62354V(context);
        if (!C14969e.m68159KK()) {
            C13959b.m64682wF().m64683a(this.mAdTemplate, null, null);
        }
        C14477c.m66872ch(this.mAdTemplate);
        m62334ag(true);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m62326o(@NonNull AdInfo adInfo) {
        return adInfo.adSplashInfo.fullScreenClickSwitch == 1;
    }
}
