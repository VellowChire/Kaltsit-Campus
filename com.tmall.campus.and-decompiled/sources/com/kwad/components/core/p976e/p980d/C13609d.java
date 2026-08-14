package com.kwad.components.core.p976e.p980d;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.kwad.components.core.p1004m.C13770b;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.p976e.p977a.C13594e;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p981e.DialogFragmentC13616e;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.page.DownloadLandPageActivity;
import com.kwad.components.p888a.p889a.InterfaceC13016a;
import com.kwad.sdk.api.KsApkDownloadListener;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.commercial.p1088a.C14466a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.C14534a;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.ApkCacheManager;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.download.C15013e;
import com.kwad.sdk.core.download.InterfaceC15011c;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.InterfaceC15225a;
import com.kwad.sdk.p1079a.p1080a.C14390b;
import com.kwad.sdk.p1079a.p1080a.C14391c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15552ag;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15618f;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15634v;
import com.kwad.sdk.wrapper.C15668m;
import com.taobao.android.dinamicx.DXError;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.e.d.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13609d implements NetworkMonitor.InterfaceC14533a, InterfaceC15011c, InterfaceC15225a {

    /* JADX INFO: renamed from: Rn */
    @NonNull
    private AdTemplate f58709Rn;

    /* JADX INFO: renamed from: Ro */
    private boolean f58710Ro;

    /* JADX INFO: renamed from: Rp */
    private a f58711Rp;

    /* JADX INFO: renamed from: Rq */
    private DialogInterface.OnShowListener f58712Rq;

    /* JADX INFO: renamed from: Rr */
    private List<KsAppDownloadListener> f58713Rr;
    private boolean downloadPauseEnable;

    /* JADX INFO: renamed from: jk */
    private Handler f58714jk;

    @NonNull
    private AdInfo mAdInfo;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private JSONObject mReportExtData;

    /* JADX INFO: renamed from: com.kwad.components.core.e.d.d$a */
    public interface a {
        boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener);
    }

    public C13609d(@NonNull AdTemplate adTemplate, JSONObject jSONObject, KsAppDownloadListener ksAppDownloadListener) {
        this.f58714jk = new Handler(Looper.getMainLooper());
        this.f58713Rr = new ArrayList();
        this.f58709Rn = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.mReportExtData = jSONObject;
        if (ksAppDownloadListener != null) {
            m63299b(ksAppDownloadListener);
        }
        m63283qm();
        this.downloadPauseEnable = C15132a.m68915cO(C15136e.m69168eO(this.f58709Rn));
        m63312ql();
        C14391c.m66332Hl().m66357bv(this.f58709Rn);
    }

    /* JADX INFO: renamed from: ql */
    public final void m63312ql() {
        C15007b.m68362Lz().m68375a(this, this.f58709Rn);
        if (C14969e.m68177Kc()) {
            NetworkMonitor.getInstance().m67023a(ServiceProvider.getContext(), this, this.f58709Rn);
        }
    }

    /* JADX INFO: renamed from: qm */
    private void m63283qm() {
        C15007b.m68362Lz();
        int iM68371ey = C15007b.m68371ey(mo63314qo());
        if (iM68371ey != 0) {
            this.mAdInfo.status = iM68371ey;
        }
        m63316qs();
        m63285qr();
    }

    /* JADX INFO: renamed from: aS */
    public final void m63298aS(int i) {
        this.f58709Rn.downloadSource = i;
    }

    /* JADX INFO: renamed from: e */
    public final void m63307e(JSONObject jSONObject) {
        this.mReportExtData = jSONObject;
    }

    /* JADX INFO: renamed from: qn */
    public final int m63313qn() {
        m63316qs();
        int i = this.mAdInfo.status;
        if (i == 3) {
            return 2;
        }
        return i;
    }

    public C13609d(@NonNull AdTemplate adTemplate, @NonNull KsAppDownloadListener ksAppDownloadListener) {
        this(adTemplate, null, ksAppDownloadListener);
    }

    public C13609d(@NonNull AdTemplate adTemplate, JSONObject jSONObject) {
        this(adTemplate, jSONObject, null);
    }

    public C13609d(@NonNull AdTemplate adTemplate) {
        this(adTemplate, null, null);
    }

    public C13609d(@NonNull AdTemplate adTemplate, KsAppDownloadListener ksAppDownloadListener, String str, String str2) {
        this(adTemplate, null, null);
        AdInfo adInfo = this.mAdInfo;
        adInfo.adConversionInfo.appDownloadUrl = str;
        adInfo.adBaseInfo.appPackageName = str2;
        adInfo.downloadId = C15559an.md5(str);
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: qo */
    public final String mo63314qo() {
        return this.mAdInfo.downloadId;
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: qp */
    public final String mo63315qp() {
        return this.mAdInfo.adBaseInfo.appPackageName;
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63295a(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 1;
            m63285qr();
            if (c15013e.m68439LD()) {
                this.mAdInfo.mStartDownloadTime = SystemClock.elapsedRealtime();
                C14552c.m67155co(this.f58709Rn);
                c15013e.m68438LC();
                C14466a.m66735B(this.f58709Rn);
            }
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63293a(String str, int i, int i2, int i3) {
        if (this.mAdInfo.downloadId.equals(str)) {
            AdInfo adInfo = this.mAdInfo;
            adInfo.status = 3;
            adInfo.progress = i;
            adInfo.soFarBytes = i2;
            adInfo.totalBytes = i3;
            m63285qr();
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63296a(String str, String str2, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            AdInfo adInfo = this.mAdInfo;
            adInfo.downloadFilePath = str2;
            adInfo.progress = 100;
            adInfo.status = 8;
            m63285qr();
            if (c15013e.m68439LD()) {
                c15013e.m68438LC();
                C14552c.m67149c(this.f58709Rn, this.mReportExtData);
                C14466a.m66747k(this.f58709Rn, SystemClock.elapsedRealtime() - this.mAdInfo.mStartDownloadTime);
                C14534a.m67025IH().m67031e(str, this.f58709Rn);
                C15621i.execute(new Runnable() { // from class: com.kwad.components.core.e.d.d.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C14513d.m67002f(InterfaceC13016a.class);
                    }
                });
                C14391c.m66332Hl().m66359bx(this.f58709Rn);
                C14391c.m66332Hl().m66357bv(this.f58709Rn);
                C14390b.m66315Hi().m66328bq(this.f58709Rn);
                ApkCacheManager.getInstance().m68269Lm();
            }
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63294a(String str, int i, String str2, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 7;
            m63285qr();
            if (c15013e.m68439LD()) {
                C14552c.a aVar = new C14552c.a(i, str2);
                C14552c.m67127a(this.f58709Rn, aVar);
                C13823a.m64115vL().m64120a(this.f58709Rn, this.mAdInfo.adConversionInfo.appDownloadUrl, aVar.toJson().toString());
                c15013e.m68438LC();
                C14466a.m66745i(this.f58709Rn, i, str2);
            }
            if (this.mAdInfo.adConversionInfo.retryH5TimeStep <= 0 || this.f58710Ro) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AdInfo adInfo = this.mAdInfo;
            if (jElapsedRealtime - adInfo.mStartDownloadTime >= adInfo.adConversionInfo.retryH5TimeStep || TextUtils.isEmpty(C15132a.m68815aY(adInfo))) {
                return;
            }
            AdWebViewActivityProxy.launch(ServiceProvider.getContext(), this.f58709Rn);
            this.f58710Ro = true;
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: b */
    public final void mo63300b(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            if (this.mAdInfo.status != 4 && c15013e.m68439LD()) {
                C14552c.m67136a(this.f58709Rn, this.mReportExtData);
                c15013e.m68438LC();
                C14466a.m66738bC(this.f58709Rn);
            }
            this.mAdInfo.status = 4;
            m63285qr();
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: c */
    public final void mo63303c(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            WeakHashMap<String, Integer> weakHashMap = C15007b.aRY;
            Integer num = weakHashMap.get(str);
            if (num != null && num.intValue() == 2) {
                this.f58709Rn.downLoadType = 2;
                weakHashMap.remove(str);
            }
            if (this.mAdInfo.status != 2 && c15013e.m68439LD()) {
                C14552c.m67145b(this.f58709Rn, this.mReportExtData);
                c15013e.m68438LC();
                C14466a.m66739bD(this.f58709Rn);
            }
            this.mAdInfo.status = 2;
            m63285qr();
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: d */
    public final void mo63305d(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            if (this.mAdInfo.status != 5 && c15013e.m68439LD()) {
                C14552c.m67170d(this.f58709Rn, this.mReportExtData);
                c15013e.m68438LC();
                C14466a.m66740bE(this.f58709Rn);
            }
            C14391c.m66332Hl().m66358bw(this.f58709Rn);
            C14390b.m66315Hi().m66329br(this.f58709Rn);
            this.mAdInfo.status = 5;
            m63285qr();
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: e */
    public final void mo63306e(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 9;
            m63285qr();
            if (c15013e.m68439LD()) {
                C14552c.m67183l(this.f58709Rn, 2);
                c15013e.m68438LC();
                C14466a.m66742bG(this.f58709Rn);
            }
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: b */
    public final void mo63301b(String str, String str2, C15013e c15013e) {
        final boolean zM63284qq;
        this.mAdInfo.status = 12;
        m63285qr();
        if (c15013e.m68439LD()) {
            C14552c.m67172e(this.f58709Rn, this.mReportExtData);
            c15013e.m68438LC();
            C14466a.m66743bH(this.f58709Rn);
            zM63284qq = m63284qq();
            C14391c.m66332Hl().m66360by(this.f58709Rn);
            C14391c.m66332Hl().m66358bw(this.f58709Rn);
            C14390b.m66315Hi().m66329br(this.f58709Rn);
            C13594e.m63099pu().m63102aE(this.f58709Rn);
            C14534a.m67025IH().m67030dV(mo63314qo());
        } else {
            zM63284qq = false;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.d.d.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14513d.m67002f(InterfaceC13016a.class);
            }
        });
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: f */
    public final void mo63308f(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            m63316qs();
            if (c15013e.m68439LD()) {
                c15013e.m68438LC();
                C14466a.m66744bI(this.f58709Rn);
            }
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: a */
    public final void mo63297a(String str, Throwable th, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str)) {
            this.mAdInfo.status = 11;
            m63285qr();
            if (c15013e.m68439LD()) {
                c15013e.m68438LC();
                C14466a.m66746j(this.f58709Rn, DXError.DX_ERROR_CODE_AST_EVENT_HANDLER_NOT_FOUND, Log.getStackTraceString(th));
            }
        }
    }

    @Override // com.kwad.sdk.core.download.InterfaceC15011c
    /* JADX INFO: renamed from: g */
    public final void mo63309g(String str, C15013e c15013e) {
        if (this.mAdInfo.downloadId.equals(str) && c15013e.m68439LD()) {
            c15013e.m68438LC();
            C14552c.m67156cp(this.f58709Rn);
            C14466a.m66741bF(this.f58709Rn);
        }
    }

    /* JADX INFO: renamed from: qq */
    private boolean m63284qq() {
        if (Build.VERSION.SDK_INT < 29) {
            if (this.f58709Rn.mIsFromContent && C14969e.m68132Jj()) {
                zM63287qw = m63287qw();
                if (zM63287qw) {
                    C14552c.m67158cr(this.f58709Rn);
                }
            } else if (!this.f58709Rn.mIsFromContent && C14969e.m68122JQ()) {
                boolean zM63963aA = C13770b.m63963aA(ServiceProvider.getContext());
                C14994c.m68247d("ApkDownloadHelper", "handleForceOpenApp enableForceOpen: " + zM63963aA);
                zM63287qw = zM63963aA ? m63287qw() : false;
                if (zM63287qw) {
                    C14552c.m67159cs(this.f58709Rn);
                }
            }
        }
        return zM63287qw;
    }

    /* JADX INFO: renamed from: qr */
    private void m63285qr() {
        this.f58714jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.d.d.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ArrayList<KsAppDownloadListener> arrayList = new ArrayList(C13609d.this.f58713Rr.size());
                arrayList.addAll(C13609d.this.f58713Rr);
                for (KsAppDownloadListener ksAppDownloadListener : arrayList) {
                    if (ksAppDownloadListener != null) {
                        C13609d.this.m63277a(ksAppDownloadListener);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63277a(@NonNull KsAppDownloadListener ksAppDownloadListener) {
        int iM68101Gj = C14969e.m68101Gj();
        boolean zM68100Gi = C14969e.m68100Gi();
        C14994c.m68247d("ApkDownloadHelper", "DownloadProgressTransformUtil  go in updateDownloadProgress");
        AdInfo adInfo = this.mAdInfo;
        int iM71436a = C15634v.m71436a(adInfo.soFarBytes, adInfo.totalBytes, zM68100Gi, iM68101Gj);
        switch (this.mAdInfo.status) {
            case 0:
            case 5:
                ksAppDownloadListener.onIdle();
                break;
            case 1:
                ksAppDownloadListener.onProgressUpdate(0);
                if (ksAppDownloadListener instanceof AbstractC15004a) {
                    ((AbstractC15004a) ksAppDownloadListener).onDownloadStarted();
                } else {
                    try {
                        ksAppDownloadListener.onDownloadStarted();
                    } catch (Throwable th) {
                        C14994c.printStackTraceOnly(th);
                        return;
                    }
                }
                break;
            case 2:
            case 3:
                ksAppDownloadListener.onProgressUpdate(iM71436a);
                break;
            case 4:
                if (ksAppDownloadListener instanceof AbstractC15004a) {
                    ((AbstractC15004a) ksAppDownloadListener).onPaused(iM71436a);
                }
                try {
                    if (ksAppDownloadListener instanceof KsApkDownloadListener) {
                        ((KsApkDownloadListener) ksAppDownloadListener).onPaused(iM71436a);
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 7:
                ksAppDownloadListener.onDownloadFailed();
                break;
            case 8:
            case 9:
                ksAppDownloadListener.onDownloadFinished();
                break;
            case 12:
                ksAppDownloadListener.onInstalled();
                break;
        }
    }

    /* JADX INFO: renamed from: qs */
    public final void m63316qs() {
        if (C15566au.m71036ax(ServiceProvider.getContext(), this.mAdInfo.adBaseInfo.appPackageName)) {
            this.mAdInfo.status = 12;
            return;
        }
        AdInfo adInfo = this.mAdInfo;
        if (adInfo.status == 12) {
            adInfo.status = 0;
            adInfo.progress = 0;
        }
        int i = adInfo.status;
        if (i == 8 || i == 9) {
            String str = adInfo.downloadFilePath;
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                AdInfo adInfo2 = this.mAdInfo;
                adInfo2.status = 0;
                adInfo2.progress = 0;
            }
        }
        AdInfo adInfo3 = this.mAdInfo;
        if (adInfo3.status == 0) {
            String strM68340J = C15003a.m68340J(adInfo3);
            if (TextUtils.isEmpty(strM68340J) || !new File(strM68340J).exists()) {
                return;
            }
            AdInfo adInfo4 = this.mAdInfo;
            adInfo4.downloadFilePath = strM68340J;
            adInfo4.status = 8;
        }
    }

    /* JADX INFO: renamed from: u */
    public final int m63322u(C13606a.a aVar) {
        int i = this.mAdInfo.status;
        if (i != 0 && i != 1) {
            switch (i) {
                case 4:
                case 5:
                case 6:
                case 7:
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                    return m63319qx();
                case 12:
                    return m63274D(aVar);
                default:
                    return 0;
            }
        }
        return m63288x(aVar) ? 11 : 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: v */
    public final int m63323v(C13606a.a aVar) {
        this.f58710Ro = false;
        m63316qs();
        switch (this.mAdInfo.status) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 7:
                return m63289y(aVar);
            case 2:
            case 3:
                if (aVar.m63245pW() && this.downloadPauseEnable) {
                    return m63321qz();
                }
                return 0;
            case 4:
                return m63310qA();
            case 8:
            case 9:
            case 11:
                return m63319qx();
            case 10:
            default:
                return 0;
            case 12:
                return m63274D(aVar);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: qt */
    public final AdTemplate m63317qt() {
        return this.f58709Rn;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m63324w(C13606a.a aVar) {
        return this.mAdInfo.status == 0 && m63288x(aVar);
    }

    /* JADX INFO: renamed from: x */
    private boolean m63288x(C13606a.a aVar) {
        boolean zM71338l = C15618f.m71338l(aVar.getContext(), this.f58709Rn);
        if (zM71338l) {
            C14552c.m67192o(this.f58709Rn, 0);
        }
        return zM71338l;
    }

    /* JADX INFO: renamed from: y */
    private int m63289y(C13606a.a aVar) {
        Context context = aVar.getContext();
        if (C15618f.m71336a(context, C15132a.m68964dd(this.mAdInfo), this.f58709Rn)) {
            C14552c.m67192o(this.f58709Rn, 1);
            return 11;
        }
        if (m63288x(aVar)) {
            return 11;
        }
        if (m63286qu()) {
            return 10;
        }
        if (!C15562aq.isNetworkConnected(context)) {
            C15550ae.m70825V(context, C15552ag.m70837dl(context));
            return 2;
        }
        if (aVar.m63254qf() && C14969e.m68108JC()) {
            return m63290z(aVar);
        }
        if (C15136e.m69183fd(this.f58709Rn) && aVar.m63256qh() != 2) {
            return m63279d(aVar.getContext(), aVar.getAdTemplate());
        }
        if (aVar.m63250qb()) {
            return m63271A(aVar);
        }
        if (m63272B(aVar)) {
            return 8;
        }
        return m63320qy();
    }

    /* JADX INFO: renamed from: z */
    private int m63290z(C13606a.a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        int iM63255qg = aVar.m63255qg();
        if (iM63255qg == 1) {
            return m63320qy();
        }
        if (iM63255qg != 2) {
            return 1;
        }
        if (!C15133b.m69028dQ(adTemplate)) {
            return 8;
        }
        AlertDialogC13602b.m63142a(context, new AlertDialogC13602b.a().m63152aH(adTemplate).m63153ao(C15133b.m69025dP(adTemplate)).m63151a(this.f58712Rq).m63154c(this.mOnDismissListener).m63155pJ());
        return 8;
    }

    /* JADX INFO: renamed from: A */
    private int m63271A(C13606a.a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        int iM63275E = m63275E(aVar);
        if (iM63275E == 1) {
            if (C15133b.m69028dQ(adTemplate)) {
                AlertDialogC13602b.m63142a(context, new AlertDialogC13602b.a().m63152aH(adTemplate).m63153ao(C15133b.m69025dP(adTemplate)).m63151a(this.f58712Rq).m63154c(this.mOnDismissListener).m63155pJ());
            }
            return 8;
        }
        if (iM63275E == 2) {
            return m63279d(aVar.getContext(), aVar.getAdTemplate());
        }
        if (iM63275E == 3) {
            return 1;
        }
        if (m63272B(aVar)) {
            return 8;
        }
        return m63320qy();
    }

    /* JADX INFO: renamed from: B */
    private boolean m63272B(C13606a.a aVar) {
        if (aVar.m63247pY() || this.mAdInfo.status == 4 || !C15133b.m69034dT(this.f58709Rn) || !m63273C(aVar)) {
            return false;
        }
        return AlertDialogC13602b.m63142a(aVar.getContext(), new AlertDialogC13602b.a().m63152aH(this.f58709Rn).m63153ao(C15133b.m69032dS(this.f58709Rn)).m63151a(this.f58712Rq).m63154c(this.mOnDismissListener).m63155pJ());
    }

    /* JADX INFO: renamed from: C */
    private static boolean m63273C(C13606a.a aVar) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(aVar.getAdTemplate());
        if (C15132a.m68847bC(adInfoM69168eO) && (DownloadLandPageActivity.showingAdWebViewLandPage || AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity || aVar.getAdTemplate().isWebViewDownload)) {
            return true;
        }
        return C15132a.m68848bD(adInfoM69168eO) && !C15562aq.isWifiConnected(aVar.getContext());
    }

    /* JADX INFO: renamed from: qu */
    private boolean m63286qu() {
        a aVar = this.f58711Rp;
        if (aVar != null) {
            return aVar.handleDownloadDialog(new DialogInterface.OnClickListener() { // from class: com.kwad.components.core.e.d.d.4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    if (i == -1) {
                        switch (C13609d.this.mAdInfo.status) {
                            case 0:
                            case 1:
                            case 5:
                            case 6:
                            case 7:
                                C13609d.this.m63320qy();
                                break;
                            case 4:
                                C13609d.this.m63310qA();
                                break;
                            case 8:
                            case 9:
                            case 11:
                                C13609d.this.m63319qx();
                                break;
                            case 12:
                                C13609d.this.m63318qv();
                                break;
                        }
                    }
                }
            });
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    private int m63274D(C13606a.a aVar) {
        Activity activityFromContext = C15668m.getActivityFromContext(aVar.getContext());
        if (activityFromContext != null && C15132a.m68786W(this.mAdInfo) && !aVar.m63238pP() && !aVar.m63243pU()) {
            aVar.m63207aK(1);
            DialogFragmentC13616e.m63359a(activityFromContext, aVar);
            return 18;
        }
        return m63318qv();
    }

    /* JADX INFO: renamed from: qv */
    public final int m63318qv() {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.d.d.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14513d.m67002f(InterfaceC13016a.class);
            }
        });
        if (!C15566au.m71038az(ServiceProvider.getContext(), C15132a.m68795aE(this.mAdInfo))) {
            return 6;
        }
        C14552c.m67157cq(this.f58709Rn);
        return 6;
    }

    /* JADX INFO: renamed from: qw */
    private boolean m63287qw() {
        Context context = ServiceProvider.getContext();
        if (C13610e.m63328a(new C13606a.a(context).m63206aJ(this.f58709Rn), 1) == 1) {
            return true;
        }
        boolean zM71038az = C15566au.m71038az(context, C15132a.m68795aE(this.mAdInfo));
        if (zM71038az) {
            C14552c.m67157cq(this.f58709Rn);
        }
        return zM71038az;
    }

    /* JADX INFO: renamed from: qx */
    public final int m63319qx() {
        C15566au.m71032a(this.mAdInfo.downloadFilePath, new C15566au.a() { // from class: com.kwad.components.core.e.d.d.6
            @Override // com.kwad.sdk.utils.C15566au.a
            /* JADX INFO: renamed from: qD */
            public final void mo63326qD() {
                C14552c.m67183l(C13609d.this.f58709Rn, 1);
                C14466a.m66742bG(C13609d.this.f58709Rn);
            }

            @Override // com.kwad.sdk.utils.C15566au.a
            /* JADX INFO: renamed from: d */
            public final void mo63325d(Throwable th) {
                C14466a.m66746j(C13609d.this.f58709Rn, DXError.DX_ERROR_CODE_AST_EVENT_HANDLER_NOT_FOUND, Log.getStackTraceString(th));
            }
        });
        return 7;
    }

    /* JADX INFO: renamed from: qy */
    public final int m63320qy() {
        C15003a.m68341K(this.mAdInfo);
        return 3;
    }

    /* JADX INFO: renamed from: qz */
    public final int m63321qz() {
        C15003a.m68351ev(this.mAdInfo.downloadId);
        return 4;
    }

    /* JADX INFO: renamed from: qA */
    public final int m63310qA() {
        this.f58709Rn.downLoadType = 2;
        m63320qy();
        return 5;
    }

    /* JADX INFO: renamed from: qB */
    private int m63282qB() {
        this.f58709Rn.downLoadType = 1;
        m63320qy();
        return 5;
    }

    @UiThread
    /* JADX INFO: renamed from: b */
    public final void m63299b(final KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (!this.f58713Rr.contains(ksAppDownloadListener)) {
                this.f58713Rr.add(0, ksAppDownloadListener);
            }
        } else {
            this.f58714jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.d.d.7
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C13609d.this.f58713Rr.contains(ksAppDownloadListener)) {
                        return;
                    }
                    C13609d.this.f58713Rr.add(0, ksAppDownloadListener);
                }
            });
        }
        m63316qs();
        m63277a(ksAppDownloadListener);
    }

    /* JADX INFO: renamed from: c */
    public final void m63302c(final KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f58713Rr.remove(ksAppDownloadListener);
        } else {
            this.f58714jk.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.d.d.8
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13609d.this.f58713Rr.remove(ksAppDownloadListener);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m63304d(KsAppDownloadListener ksAppDownloadListener) {
        if (ksAppDownloadListener == null) {
            return;
        }
        m63316qs();
        m63277a(ksAppDownloadListener);
    }

    /* JADX INFO: renamed from: E */
    public static int m63275E(C13606a.a aVar) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(aVar.getAdTemplate());
        if (adInfoM69168eO.downloadSafeInfo.complianceInfo == null) {
            return 0;
        }
        int iM63232ed = aVar.m63232ed();
        if (iM63232ed == 2) {
            return adInfoM69168eO.downloadSafeInfo.complianceInfo.describeBarType;
        }
        if (iM63232ed == 3) {
            return adInfoM69168eO.downloadSafeInfo.complianceInfo.materialJumpType;
        }
        return adInfoM69168eO.downloadSafeInfo.complianceInfo.actionBarType;
    }

    /* JADX INFO: renamed from: d */
    private static int m63279d(Context context, AdTemplate adTemplate) {
        if (context == null || adTemplate == null) {
            return 9;
        }
        DownloadLandPageActivity.launch(context, adTemplate, false);
        return 9;
    }

    public final void clear() {
        mo63311qC();
    }

    @Override // com.kwad.sdk.core.webview.InterfaceC15225a
    /* JADX INFO: renamed from: qC */
    public final void mo63311qC() {
        List<KsAppDownloadListener> list = this.f58713Rr;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m63291a(a aVar) {
        this.f58711Rp = aVar;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.f58712Rq = onShowListener;
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    @Override // com.kwad.sdk.core.NetworkMonitor.InterfaceC14533a
    /* JADX INFO: renamed from: a */
    public final void mo63292a(NetworkMonitor.NetworkState networkState) {
        if (this.mAdInfo.status == 7 && networkState == NetworkMonitor.NetworkState.NETWORK_WIFI) {
            m63282qB();
        }
    }
}
