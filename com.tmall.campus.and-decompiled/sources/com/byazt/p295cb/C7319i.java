package com.byazt.p295cb;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p259aj.DownloadShortInfo;
import com.byazt.p295cb.C7327y;
import com.byazt.p314cw.C7436dt;
import com.byazt.p314cw.C7446z;
import com.byazt.p314cw.InterfaceC7445y;
import com.byazt.p347ei.C7634dt;
import com.byazt.p347ei.C7635t;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p356et.C7703w;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p382g.C7941a;
import com.byazt.p382g.C7947w;
import com.byazt.p382g.InterfaceC7948y;
import com.byazt.p390gk.C7985t;
import com.byazt.p403ha.AbstractAsyncTaskC8096a;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8278y;
import com.byazt.p453j.C8487a;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8757t;
import com.byazt.p493kx.C8759w;
import com.byazt.p493kx.C8760y;
import com.byazt.p495l.C8763vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9025a;
import com.byazt.p533my.C9027fo;
import com.byazt.p533my.C9028g;
import com.byazt.p533my.C9030i;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9037y;
import com.byazt.p533my.C9038z;
import com.byazt.p533my.HandlerC9029h;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.DownloadHandlerService;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p648sd.C9894y;
import com.byazt.p669t.InterfaceC10085i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.C10578vf;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.byazt.p756ww.InterfaceC10574ot;
import com.byazt.p756ww.OnItemClickListener;
import com.byazt.p757wx.InterfaceC10586t;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, 73})
public class C7319i implements InterfaceC7323mj, HandlerC9029h.vf {

    /* JADX INFO: renamed from: vf */
    public static final String f30828vf = "i";

    /* JADX INFO: renamed from: a */
    public final HandlerC9029h f30829a;

    /* JADX INFO: renamed from: c */
    public final boolean f30830c;

    /* JADX INFO: renamed from: cz */
    public DownloadController f30831cz;

    /* JADX INFO: renamed from: dt */
    public C7315dt f30832dt;

    /* JADX INFO: renamed from: fo */
    public final IDownloadListener f30833fo;

    /* JADX INFO: renamed from: g */
    public t f30834g;

    /* JADX INFO: renamed from: h */
    public long f30835h;

    /* JADX INFO: renamed from: i */
    public WeakReference<Context> f30836i;

    /* JADX INFO: renamed from: jq */
    public SoftReference<OnItemClickListener> f30837jq;

    /* JADX INFO: renamed from: ju */
    public String f30838ju;

    /* JADX INFO: renamed from: l */
    public long f30839l;

    /* JADX INFO: renamed from: lg */
    public DownloadModel f30840lg;

    /* JADX INFO: renamed from: mj */
    public DownloadShortInfo f30841mj;

    /* JADX INFO: renamed from: ot */
    public SoftReference<IDownloadButtonClickListener> f30842ot;

    /* JADX INFO: renamed from: qa */
    public DownloadEventConfig f30843qa;

    /* JADX INFO: renamed from: t */
    public C7327y f30844t;

    /* JADX INFO: renamed from: tn */
    public boolean f30845tn;

    /* JADX INFO: renamed from: w */
    public final Map<Integer, Object> f30846w;

    /* JADX INFO: renamed from: y */
    public DownloadInfo f30847y;

    /* JADX INFO: renamed from: z */
    public boolean f30848z;

    /* JADX INFO: renamed from: com.byazt.cb.i$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo30699vf(long j);
    }

    /* JADX INFO: renamed from: com.byazt.cb.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo30780vf();
    }

    public C7319i() {
        HandlerC9029h handlerC9029h = new HandlerC9029h(Looper.getMainLooper(), this);
        this.f30829a = handlerC9029h;
        this.f30846w = new ConcurrentHashMap();
        this.f30833fo = new C7327y.vf(handlerC9029h);
        this.f30835h = -1L;
        this.f30840lg = null;
        this.f30843qa = null;
        this.f30831cz = null;
        this.f30844t = new C7327y(this);
        this.f30832dt = new C7315dt(handlerC9029h);
        this.f30830c = C8187vf.m37100t().m37119vf("ttdownloader_callback_twice");
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7319i mo30748a(Context context) {
        if (context != null) {
            this.f30836i = new WeakReference<>(context);
        }
        C7321l.m30794a(context);
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7319i mo30747a(int i, DownloadStatusChangeListener downloadStatusChangeListener) {
        if (downloadStatusChangeListener != null) {
            if (C7321l.m30801g().optInt("back_use_softref_listener") == 1) {
                this.f30846w.put(Integer.valueOf(i), downloadStatusChangeListener);
            } else if (C7321l.m30801g().optInt("use_weakref_listener") == 1) {
                this.f30846w.put(Integer.valueOf(i), new WeakReference(downloadStatusChangeListener));
            } else {
                this.f30846w.put(Integer.valueOf(i), new SoftReference(downloadStatusChangeListener));
            }
        }
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7319i mo30751a(DownloadModel downloadModel) {
        if (downloadModel != null) {
            if (downloadModel.isAd()) {
                if (downloadModel.getId() <= 0 || TextUtils.isEmpty(downloadModel.getLogExtra())) {
                    C7985t.m35686vf().m35690vf("setDownloadModel ad error");
                }
            } else if (downloadModel.getId() == 0 && (downloadModel instanceof AdDownloadModel)) {
                C7985t.m35686vf().m35691vf(false, "setDownloadModel id=0");
                if (C8187vf.m37100t().m37119vf("fix_model_id")) {
                    ((AdDownloadModel) downloadModel).setId(downloadModel.getDownloadUrl().hashCode());
                }
            }
            C8759w.m40707vf().m40725vf(downloadModel);
            this.f30835h = downloadModel.getId();
            this.f30840lg = downloadModel;
            if (C7317g.m30714vf(downloadModel)) {
                ((AdDownloadModel) downloadModel).setExtraValue(3L);
                C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(this.f30835h);
                if (c8782aM40714dt != null && c8782aM40714dt.mo40685l() != 3) {
                    c8782aM40714dt.m40814i(3L);
                    C8754g.m40667vf().m40669vf(c8782aM40714dt);
                }
            }
        }
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7319i mo30749a(DownloadController downloadController) {
        JSONObject extra;
        this.f30831cz = downloadController;
        if (C9030i.m42363a(this.f30840lg).m37110a("force_auto_open") == 1) {
            m30728ju().setLinkMode(1);
        }
        if (C8187vf.m37100t().m37119vf("fix_show_dialog") && (extra = this.f30840lg.getExtra()) != null && extra.optInt("subprocess") > 0) {
            m30728ju().setEnableNewActivity(false);
        }
        C8759w.m40707vf().m40723vf(this.f30835h, m30728ju());
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7319i mo30750a(DownloadEventConfig downloadEventConfig) {
        this.f30843qa = downloadEventConfig;
        this.f30845tn = m30729l().getDownloadScene() == 0;
        C8759w.m40707vf().m40724vf(this.f30835h, m30729l());
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public InterfaceC7323mj mo30769vf(OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            this.f30837jq = null;
        } else {
            this.f30837jq = new SoftReference<>(onItemClickListener);
        }
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public void mo30771vf() {
        this.f30848z = true;
        C8759w.m40707vf().m40724vf(this.f30835h, m30729l());
        C8759w.m40707vf().m40723vf(this.f30835h, m30728ju());
        this.f30844t.m30880vf(this.f30835h);
        m30733qa();
        if (C7321l.m30801g().optInt("enable_empty_listener", 1) == 1 && this.f30846w.get(Integer.MIN_VALUE) == null) {
            mo30747a(Integer.MIN_VALUE, new C10578vf());
        }
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public boolean mo30775vf(int i) {
        if (i == 0) {
            this.f30846w.clear();
        } else {
            this.f30846w.remove(Integer.valueOf(i));
        }
        if (this.f30846w.isEmpty()) {
            this.f30848z = false;
            this.f30839l = System.currentTimeMillis();
            if (this.f30847y != null) {
                Downloader.getInstance(C7321l.getContext()).removeTaskMainListener(this.f30847y.getId());
            }
            t tVar = this.f30834g;
            if (tVar != null && tVar.getStatus() != AsyncTask.Status.FINISHED) {
                this.f30834g.cancel(true);
            }
            this.f30844t.m30882vf(this.f30847y);
            String str = f30828vf;
            StringBuilder sb = new StringBuilder("onUnbind removeCallbacksAndMessages, downloadUrl:");
            DownloadInfo downloadInfo = this.f30847y;
            sb.append(downloadInfo == null ? "" : downloadInfo.getUrl());
            C9038z.m42501vf(str, sb.toString(), null);
            this.f30829a.removeCallbacksAndMessages(null);
            this.f30841mj = null;
            this.f30847y = null;
            return true;
        }
        if (this.f30846w.size() == 1 && this.f30846w.containsKey(Integer.MIN_VALUE)) {
            this.f30844t.m30875a(this.f30847y);
        }
        return false;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public void mo30773vf(boolean z) {
        if (this.f30847y != null) {
            if (z) {
                InterfaceC10085i interfaceC10085iM46311t = C9693dt.m46296z().m46311t();
                if (interfaceC10085iM46311t != null) {
                    interfaceC10085iM46311t.mo47807vf(this.f30847y);
                }
                Downloader.getInstance(C9018t.m42238k()).cancel(this.f30847y.getId(), true);
                return;
            }
            Intent intent = new Intent(C7321l.getContext(), (Class<?>) DownloadHandlerService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_DELETE");
            intent.putExtra("extra_click_download_ids", this.f30847y.getId());
            C7321l.getContext().startService(intent);
        }
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: a */
    public boolean mo30754a() {
        return this.f30848z;
    }

    /* JADX INFO: renamed from: t */
    public boolean m30761t() {
        DownloadInfo downloadInfo = this.f30847y;
        return (downloadInfo == null || downloadInfo.getStatus() == 0) ? false : true;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: dt */
    public long mo30755dt() {
        return this.f30839l;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public InterfaceC7323mj mo30767vf(long j) {
        if (j != 0) {
            DownloadModel downloadModelM40718vf = C8759w.m40707vf().m40718vf(j);
            if (downloadModelM40718vf != null) {
                this.f30840lg = downloadModelM40718vf;
                this.f30835h = j;
                this.f30844t.m30880vf(j);
            }
        } else {
            C7985t.m35686vf().m35691vf(false, "setModelId");
        }
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: a */
    public void mo30752a(final int i) {
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("error actionType");
        }
        this.f30844t.m30880vf(this.f30835h);
        if (!C8759w.m40707vf().m40715i(this.f30835h).m40690pw()) {
            C7985t.m35686vf().m35690vf("handleDownload ModelBox !isStrictValid");
        }
        if (this.f30844t.m30887vf(i, this.f30840lg)) {
            C7947w.m35296vf().m35307vf(this.f30844t.f30925vf, new InterfaceC7948y() { // from class: com.byazt.cb.i.1
                @Override // com.byazt.p382g.InterfaceC7948y
                /* JADX INFO: renamed from: vf */
                public void mo30779vf(String str) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("download_miui_new_market", 1);
                        jSONObject.putOpt("download_miui_market_deeplink", str);
                        if (!C9037y.m42495vf(C7319i.this.getContext(), C7319i.this.f30844t.f30925vf, str, jSONObject, true, i)) {
                            jSONObject.putOpt("download_miui_jump_market_success", 0);
                            C7947w.m35296vf().m35306vf(1, C7319i.this.f30844t.f30925vf, jSONObject);
                            int i2 = i;
                            if (i2 == 1) {
                                C8763vf.m40743vf(C7319i.f30828vf, "miui new rollback fail: handleDownload id:" + C7319i.this.f30835h + ",tryPerformButtonClick:", null);
                                C7319i.this.m30760t(true);
                                return;
                            }
                            if (i2 != 2) {
                                return;
                            }
                            C8763vf.m40743vf(C7319i.f30828vf, "miui new rollback fail: handleDownload id:" + C7319i.this.f30835h + ",tryPerformButtonClick:", null);
                            C7319i.this.m30753a(true);
                            return;
                        }
                        jSONObject.putOpt("download_miui_jump_market_success", 1);
                        C7947w.m35296vf().m35306vf(0, C7319i.this.f30844t.f30925vf, jSONObject);
                    } catch (Exception e) {
                        C7985t.m35686vf().mo30835vf(e, "generate miui new market param error");
                    }
                }

                @Override // com.byazt.p382g.InterfaceC7948y
                /* JADX INFO: renamed from: vf */
                public void mo30778vf() {
                    int i2 = i;
                    if (i2 == 1) {
                        C8763vf.m40743vf(C7319i.f30828vf, "miui new get miui deeplink fail: handleDownload id:" + C7319i.this.f30835h + ",tryPerformButtonClick:", null);
                        C7319i.this.m30760t(true);
                        return;
                    }
                    if (i2 != 2) {
                        return;
                    }
                    C8763vf.m40743vf(C7319i.f30828vf, "miui new get miui deeplink fail: handleDownload id:" + C7319i.this.f30835h + ",tryPerformButtonClick:", null);
                    C7319i.this.m30753a(true);
                }
            });
            return;
        }
        if (this.f30844t.m30888vf(getContext(), i, this.f30845tn)) {
            return;
        }
        boolean zM30735t = m30735t(i);
        if (i == 1) {
            if (zM30735t) {
                return;
            }
            C9038z.m42501vf(f30828vf, "handleDownload id:" + this.f30835h + ",pIC:", null);
            m30760t(true);
            return;
        }
        if (i == 2 && !zM30735t) {
            C9038z.m42501vf(f30828vf, "handleDownload id:" + this.f30835h + ",pBC:", null);
            m30753a(true);
        }
    }

    /* JADX INFO: renamed from: i */
    public boolean m30758i() {
        return C7321l.m30801g().optInt("quick_app_enable_switch", 0) == 0 && this.f30840lg.getQuickAppModel() != null && !TextUtils.isEmpty(this.f30840lg.getQuickAppModel().m26762vf()) && C7324t.m30847vf(this.f30847y) && C9031ju.m42421vf(getContext(), new Intent("android.intent.action.VIEW", Uri.parse(this.f30840lg.getQuickAppModel().m26762vf())));
    }

    /* JADX INFO: renamed from: t */
    private boolean m30735t(int i) {
        if (!m30758i()) {
            return false;
        }
        String strM26762vf = this.f30840lg.getQuickAppModel().m26762vf();
        int i2 = i != 1 ? i != 2 ? -1 : 4 : 5;
        DownloadModel downloadModel = this.f30840lg;
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        boolean zM42353t = C9028g.m42353t(C7321l.getContext(), strM26762vf);
        if (zM42353t) {
            C8962vf.m41961vf().m41970vf(this.f30835h, i);
            Message messageObtain = Message.obtain();
            messageObtain.what = i2;
            messageObtain.obj = Long.valueOf(this.f30840lg.getId());
            C7324t.m30845vf().m30849vf(this, i2, this.f30840lg);
        } else {
            C8962vf.m41961vf().m41973vf(this.f30835h, false, 0);
        }
        return zM42353t;
    }

    /* JADX INFO: renamed from: a */
    public void m30753a(boolean z) {
        m30727i(z);
    }

    /* JADX INFO: renamed from: z */
    private void m30746z() {
        SoftReference<OnItemClickListener> softReference = this.f30837jq;
        if (softReference != null && softReference.get() != null) {
            this.f30837jq.get().onItemClick(this.f30840lg, m30729l(), m30728ju());
            this.f30837jq = null;
        } else {
            C7321l.m30793a();
            getContext();
            m30728ju();
            m30729l();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m30760t(boolean z) {
        if (z) {
            C8962vf.m41961vf().m41970vf(this.f30835h, 1);
        }
        m30725h();
    }

    /* JADX INFO: renamed from: i */
    private void m30727i(boolean z) {
        if (C9030i.m42363a(this.f30840lg).m37110a("notification_opt_2") == 1 && this.f30847y != null) {
            C8487a.m38822vf().m38832w(this.f30847y.getId());
        }
        m30743w(z);
    }

    /* JADX INFO: renamed from: w */
    public void m30776w() {
        this.f30829a.post(new Runnable() { // from class: com.byazt.cb.i.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator<DownloadStatusChangeListener> it = C7327y.m30871vf((Map<Integer, Object>) C7319i.this.f30846w).iterator();
                while (it.hasNext()) {
                    it.next().onInstalled(C7319i.this.m30720cz());
                }
            }
        });
    }

    @Override // com.byazt.p533my.HandlerC9029h.vf
    /* JADX INFO: renamed from: vf */
    public void mo30772vf(Message message) {
        if (message != null && this.f30848z && message.what == 3) {
            this.f30847y = (DownloadInfo) message.obj;
            this.f30844t.m30881vf(message, m30720cz(), this.f30846w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        WeakReference<Context> weakReference = this.f30836i;
        if (weakReference != null && weakReference.get() != null) {
            return this.f30836i.get();
        }
        return C7321l.getContext();
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    private DownloadEventConfig m30729l() {
        DownloadEventConfig downloadEventConfig = this.f30843qa;
        return downloadEventConfig == null ? new C7634dt.vf().m33087vf() : downloadEventConfig;
    }

    @NonNull
    /* JADX INFO: renamed from: ju */
    private DownloadController m30728ju() {
        if (this.f30831cz == null) {
            this.f30831cz = new C7635t();
        }
        return this.f30831cz;
    }

    /* JADX INFO: renamed from: h */
    private void m30725h() {
        String str = f30828vf;
        C9038z.m42501vf(str, "pICD", null);
        if (this.f30844t.m30876dt(this.f30847y)) {
            C9038z.m42501vf(str, "pICD BC", null);
            m30743w(false);
        } else {
            C9038z.m42501vf(str, "pICD IC", null);
            m30746z();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m30743w(final boolean z) {
        DownloadModel downloadModel;
        DownloadController downloadController;
        DownloadController downloadController2;
        String str = f30828vf;
        C9038z.m42501vf(str, "pBCD", null);
        if (m30730lg()) {
            C8755i c8755iM40715i = C8759w.m40707vf().m40715i(this.f30835h);
            if (this.f30845tn) {
                if (m30757g()) {
                    if (m30756dt(false) && (downloadController2 = c8755iM40715i.f38850dt) != null && downloadController2.isAutoDownloadOnCardShow()) {
                        m30774vf(z, true);
                        return;
                    }
                    return;
                }
                m30774vf(z, true);
                return;
            }
            if (this.f30840lg.isAd() && (downloadController = c8755iM40715i.f38850dt) != null && downloadController.enableShowComplianceDialog() && c8755iM40715i.f38849a != null && C7941a.m35202vf().m35208vf(c8755iM40715i.f38849a) && C7941a.m35202vf().m35209vf(c8755iM40715i)) {
                return;
            }
            m30774vf(z, true);
            return;
        }
        C9038z.m42501vf(str, "pBCD continue download, status:" + this.f30847y.getStatus(), null);
        DownloadInfo downloadInfo = this.f30847y;
        if (downloadInfo != null && (downloadModel = this.f30840lg) != null) {
            downloadInfo.setOnlyWifi(downloadModel.isNeedWifi());
        }
        final int status = this.f30847y.getStatus();
        final int id = this.f30847y.getId();
        final C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(this.f30847y);
        if (status == -2 || status == -1) {
            this.f30844t.m30884vf(this.f30847y, z);
            if (c8782aM40720vf != null) {
                c8782aM40720vf.m40870y(System.currentTimeMillis());
                c8782aM40720vf.m40807g(this.f30847y.getCurBytes());
            }
            this.f30847y.setDownloadFromReserveWifi(false);
            this.f30832dt.m30696vf(new C8755i(this.f30835h, this.f30840lg, m30729l(), m30728ju()));
            this.f30832dt.m30695vf(id, this.f30847y.getCurBytes(), this.f30847y.getTotalBytes(), new vf() { // from class: com.byazt.cb.i.3
                @Override // com.byazt.p295cb.C7319i.vf
                /* JADX INFO: renamed from: vf */
                public void mo30780vf() {
                    if (C7319i.this.f30832dt.m30698vf()) {
                        return;
                    }
                    C7319i c7319i = C7319i.this;
                    c7319i.m30738vf(id, status, c7319i.f30847y);
                }
            });
            if (status == -2 && C9030i.m42383vf((InterfaceC8783vf) c8782aM40720vf).m37116vf("show_pause_continue_toast", 0) == 1) {
                C8278y.m37832vf().m37835a().postDelayed(new Runnable() { // from class: com.byazt.cb.i.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C7321l.m30812t().mo39044vf(13, C7321l.getContext(), C7319i.this.f30840lg, "已恢复下载", null, 0);
                    }
                }, 500L);
                return;
            }
            return;
        }
        if (C7322lg.m30841vf(status)) {
            if (this.f30840lg.enablePause()) {
                this.f30832dt.m30697vf(true);
                C9894y.m47812vf().m47815a(C8759w.m40707vf().m40714dt(this.f30835h));
                if (C9030i.m42383vf((InterfaceC8783vf) c8782aM40720vf).m37116vf("cancel_pause_optimise_switch", 0) == 1) {
                    C7436dt.m31357vf().m31358vf(c8782aM40720vf, status, new InterfaceC7445y() { // from class: com.byazt.cb.i.6
                        @Override // com.byazt.p314cw.InterfaceC7445y
                        /* JADX INFO: renamed from: vf */
                        public void mo30781vf(C8782a c8782a) {
                            if (C7319i.this.f30847y == null && C8187vf.m37100t().m37119vf("fix_handle_pause")) {
                                C7319i.this.f30847y = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(id);
                            }
                            C7319i.this.f30844t.m30884vf(C7319i.this.f30847y, z);
                            if (C7319i.this.f30847y == null || !C7703w.m33475a(C7321l.getContext()) || !C7319i.this.f30847y.isPauseReserveOnWifi()) {
                                C7328z.m30896vf().m30902vf(C7319i.this.f30840lg, C7319i.this.f30847y);
                                c8782a.m40877z(System.currentTimeMillis());
                                C7319i c7319i = C7319i.this;
                                c7319i.m30738vf(id, status, c7319i.f30847y);
                                return;
                            }
                            C7319i.this.f30847y.stopPauseReserveOnWifi();
                            C8962vf.m41961vf().m41979vf("cancel_pause_reserve_wifi_cancel_on_wifi", c8782aM40720vf);
                        }
                    }, new InterfaceC10586t() { // from class: com.byazt.cb.i.5
                        @Override // com.byazt.p757wx.InterfaceC10586t
                        public void delete() {
                            C7319i.this.mo30773vf(true);
                        }
                    });
                    return;
                } else {
                    C7446z.m31378vf().m31379vf(c8782aM40720vf, status, new InterfaceC7445y() { // from class: com.byazt.cb.i.7
                        @Override // com.byazt.p314cw.InterfaceC7445y
                        /* JADX INFO: renamed from: vf */
                        public void mo30781vf(C8782a c8782a) {
                            if (C7319i.this.f30847y == null && C8187vf.m37100t().m37119vf("fix_handle_pause")) {
                                C7319i.this.f30847y = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(id);
                            }
                            C7319i.this.f30844t.m30884vf(C7319i.this.f30847y, z);
                            if (C7319i.this.f30847y == null || !C7703w.m33475a(C7321l.getContext()) || !C7319i.this.f30847y.isPauseReserveOnWifi()) {
                                C7328z.m30896vf().m30902vf(C7319i.this.f30840lg, C7319i.this.f30847y);
                                c8782a.m40877z(System.currentTimeMillis());
                                C7319i c7319i = C7319i.this;
                                c7319i.m30738vf(id, status, c7319i.f30847y);
                                return;
                            }
                            C7319i.this.f30847y.stopPauseReserveOnWifi();
                            C8962vf.m41961vf().m41968a("pause_reserve_wifi_cancel_on_wifi", c8782aM40720vf);
                        }
                    });
                    return;
                }
            }
            return;
        }
        this.f30844t.m30884vf(this.f30847y, z);
        m30738vf(id, status, this.f30847y);
    }

    /* JADX INFO: renamed from: vf */
    public void m30774vf(boolean z, final boolean z2) {
        if (z) {
            C8962vf.m41961vf().m41970vf(this.f30835h, 2);
        }
        if (!C9031ju.m42419vf()) {
            if (!C9027fo.m42346a("android.permission.WRITE_EXTERNAL_STORAGE") && !m30728ju().enableNewActivity()) {
                this.f30840lg.setFilePath(this.f30844t.m30874a());
            }
        } else if (!C9027fo.m42346a(PermissionConfig.READ_MEDIA_IMAGES) && !C9027fo.m42346a(PermissionConfig.READ_MEDIA_AUDIO) && !C9027fo.m42346a(PermissionConfig.READ_MEDIA_VIDEO) && !m30728ju().enableNewActivity()) {
            this.f30840lg.setFilePath(this.f30844t.m30874a());
        }
        if (C9030i.m42375t(this.f30840lg) == 0) {
            C9038z.m42501vf(f30828vf, "pBCD not start", null);
            this.f30844t.m30885vf(new InterfaceC10574ot() { // from class: com.byazt.cb.i.8
                @Override // com.byazt.p756ww.InterfaceC10574ot
                /* JADX INFO: renamed from: vf */
                public void mo30782vf() {
                    C9038z.m42501vf(C7319i.f30828vf, "pBCD start download", null);
                    C7319i.this.m30732mj(z2);
                }

                @Override // com.byazt.p756ww.InterfaceC10574ot
                /* JADX INFO: renamed from: vf */
                public void mo30783vf(String str) {
                    C9038z.m42501vf(C7319i.f30828vf, "pBCD onDenied", null);
                }
            });
        } else {
            m30732mj(z2);
        }
    }

    /* JADX INFO: renamed from: lg */
    private boolean m30730lg() {
        if (C8187vf.m37100t().m37119vf("fix_click_start")) {
            DownloadInfo downloadInfo = this.f30847y;
            if (downloadInfo == null) {
                return true;
            }
            if ((downloadInfo.getStatus() == -3 && this.f30847y.getCurBytes() <= 0) || this.f30847y.getStatus() == 0 || this.f30847y.getStatus() == -4) {
                return true;
            }
            return C7703w.m33551vf(this.f30847y.getStatus(), this.f30847y.getSavePath(), this.f30847y.getName());
        }
        DownloadInfo downloadInfo2 = this.f30847y;
        if (downloadInfo2 == null) {
            return true;
        }
        return !(downloadInfo2.getStatus() == -3 || Downloader.getInstance(C7321l.getContext()).canResume(this.f30847y.getId())) || this.f30847y.getStatus() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m30738vf(int i, int i2, @NonNull DownloadInfo downloadInfo) {
        if (C8187vf.m37100t().m37119vf("fix_click_start")) {
            if (i2 != -3 && !C9006dt.m42128vf().m42149i(i)) {
                m30774vf(false, false);
                return;
            } else {
                C9693dt.m46296z().m46318vf(C7321l.getContext(), i, i2);
                return;
            }
        }
        C9693dt.m46296z().m46318vf(C7321l.getContext(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public void m30732mj(final boolean z) {
        this.f30832dt.m30696vf(new C8755i(this.f30835h, this.f30840lg, m30729l(), m30728ju()));
        this.f30832dt.m30695vf(0, 0L, 0L, new vf() { // from class: com.byazt.cb.i.9
            @Override // com.byazt.p295cb.C7319i.vf
            /* JADX INFO: renamed from: vf */
            public void mo30780vf() {
                if (C7319i.this.f30832dt.m30698vf()) {
                    return;
                }
                C7319i.this.m30745y(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m30745y(boolean z) {
        Iterator<DownloadStatusChangeListener> it = C7327y.m30871vf(this.f30846w).iterator();
        while (it.hasNext()) {
            it.next().onDownloadStart(this.f30840lg, m30728ju());
        }
        int iM30878vf = this.f30844t.m30878vf(C7321l.getContext(), this.f30833fo);
        String str = f30828vf;
        C9038z.m42501vf(str, "beginDown id:" + iM30878vf, null);
        if (iM30878vf != 0) {
            if (this.f30847y != null && !C8187vf.m37100t().m37119vf("fix_click_start")) {
                this.f30844t.m30884vf(this.f30847y, false);
            } else if (z) {
                this.f30844t.m30879vf();
            }
        } else {
            DownloadInfo downloadInfoM47560vf = new DownloadInfo.C9873vf(this.f30840lg.getDownloadUrl()).m47560vf();
            downloadInfoM47560vf.setStatus(-1);
            m30741vf(downloadInfoM47560vf);
            C8962vf.m41961vf().m41972vf(this.f30835h, new BaseException(2, "start download failed, id=0"));
            C7985t.m35686vf().m35688a("beginDown");
        }
        if (this.f30844t.m30889vf(m30761t())) {
            C9038z.m42501vf(str, "beginDown IC id:" + iM30878vf, null);
            m30746z();
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m30759mj() {
        if (this.f30846w.size() == 0) {
            return;
        }
        Iterator<DownloadStatusChangeListener> it = C7327y.m30871vf(this.f30846w).iterator();
        while (it.hasNext()) {
            it.next().onIdle();
        }
        DownloadInfo downloadInfo = this.f30847y;
        if (downloadInfo != null) {
            downloadInfo.setStatus(-4);
        }
    }

    /* JADX INFO: renamed from: com.byazt.cb.i$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 2, 1329})
    public class t extends AbstractAsyncTaskC8096a<String, Void, DownloadInfo> {
        private t() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public DownloadInfo doInBackground(String... strArr) {
            String str;
            DownloadInfo downloadInfo = null;
            if (strArr == null) {
                return null;
            }
            if (strArr.length > 0 && TextUtils.isEmpty(strArr[0])) {
                return null;
            }
            if (strArr.length >= 3 && !TextUtils.isEmpty(strArr[2])) {
                str = strArr[2];
            } else {
                str = "";
            }
            String str2 = strArr[0];
            if (C7319i.this.f30840lg != null && !TextUtils.isEmpty(C7319i.this.f30840lg.getFilePath())) {
                if (!TextUtils.isEmpty(str)) {
                    downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(Downloader.getInstance(C7321l.getContext()).getDownloadId(str, C7319i.this.f30840lg.getFilePath()));
                } else {
                    downloadInfo = Downloader.getInstance(C7321l.getContext()).getDownloadInfo(str2, C7319i.this.f30840lg.getFilePath());
                }
            }
            if (downloadInfo != null) {
                return downloadInfo;
            }
            if (!TextUtils.isEmpty(str)) {
                return C9693dt.m46296z().m46313vf(C7321l.getContext(), str);
            }
            return C9693dt.m46296z().m46313vf(C7321l.getContext(), str2);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(DownloadInfo downloadInfo) {
            super.onPostExecute(downloadInfo);
            if (isCancelled() || C7319i.this.f30840lg == null) {
                return;
            }
            try {
                C8757t c8757tM42410vf = C9031ju.m42410vf(C7319i.this.f30840lg.getPackageName(), C7319i.this.f30840lg.getVersionCode(), C7319i.this.f30840lg.getVersionName());
                C8760y.m40730vf().m40731vf(C7319i.this.f30840lg.getVersionCode(), c8757tM42410vf.m40700a(), C8759w.m40707vf().m40720vf(downloadInfo));
                boolean zM40703vf = c8757tM42410vf.m40703vf();
                if (downloadInfo != null && downloadInfo.getId() != 0 && (zM40703vf || !Downloader.getInstance(C7321l.getContext()).isDownloadSuccessAndFileNotExist(downloadInfo))) {
                    Downloader.getInstance(C7321l.getContext()).removeTaskMainListener(downloadInfo.getId());
                    if (C7319i.this.f30847y == null || C7319i.this.f30847y.getStatus() != -4) {
                        C7319i.this.f30847y = downloadInfo;
                        if (C7319i.this.f30830c) {
                            Downloader.getInstance(C7321l.getContext()).setMainThreadListener(C7319i.this.f30847y.getId(), C7319i.this.f30833fo, false);
                        } else {
                            Downloader.getInstance(C7321l.getContext()).setMainThreadListener(C7319i.this.f30847y.getId(), C7319i.this.f30833fo);
                        }
                    } else {
                        C7319i.this.f30847y = null;
                    }
                    C7319i.this.f30844t.m30883vf(C7319i.this.f30847y, C7319i.this.m30720cz(), C7327y.m30871vf((Map<Integer, Object>) C7319i.this.f30846w), zM40703vf);
                } else {
                    if (downloadInfo != null && Downloader.getInstance(C7321l.getContext()).isDownloadSuccessAndFileNotExist(downloadInfo)) {
                        C8487a.m38822vf().m38832w(downloadInfo.getId());
                        C7319i.this.f30847y = null;
                    }
                    if (C7319i.this.f30847y != null) {
                        Downloader.getInstance(C7321l.getContext()).removeTaskMainListener(C7319i.this.f30847y.getId());
                        if (C7319i.this.f30830c) {
                            Downloader.getInstance(C7319i.this.getContext()).setMainThreadListener(C7319i.this.f30847y.getId(), C7319i.this.f30833fo, false);
                        } else {
                            Downloader.getInstance(C7319i.this.getContext()).setMainThreadListener(C7319i.this.f30847y.getId(), C7319i.this.f30833fo);
                        }
                    }
                    if (!zM40703vf) {
                        Iterator<DownloadStatusChangeListener> it = C7327y.m30871vf((Map<Integer, Object>) C7319i.this.f30846w).iterator();
                        while (it.hasNext()) {
                            it.next().onIdle();
                        }
                        C7319i.this.f30847y = null;
                    } else {
                        C7319i c7319i = C7319i.this;
                        c7319i.f30847y = new DownloadInfo.C9873vf(c7319i.f30840lg.getDownloadUrl()).m47560vf();
                        C7319i.this.f30847y.setStatus(-3);
                        C7319i.this.f30844t.m30883vf(C7319i.this.f30847y, C7319i.this.m30720cz(), C7327y.m30871vf((Map<Integer, Object>) C7319i.this.f30846w), zM40703vf);
                    }
                }
                C7319i.this.f30844t.m30877t(C7319i.this.f30847y);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m30741vf(DownloadInfo downloadInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = downloadInfo;
        this.f30829a.sendMessage(messageObtain);
    }

    /* JADX INFO: renamed from: qa */
    private void m30733qa() {
        t tVar = this.f30834g;
        if (tVar != null && tVar.getStatus() != AsyncTask.Status.FINISHED) {
            this.f30834g.cancel(true);
        }
        this.f30834g = new t();
        if (!TextUtils.isEmpty(this.f30838ju)) {
            C9025a.m42343vf(this.f30834g, this.f30840lg.getDownloadUrl(), this.f30840lg.getPackageName(), this.f30838ju);
        } else {
            C9025a.m42343vf(this.f30834g, this.f30840lg.getDownloadUrl(), this.f30840lg.getPackageName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public DownloadShortInfo m30720cz() {
        if (this.f30841mj == null) {
            this.f30841mj = new DownloadShortInfo();
        }
        return this.f30841mj;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: y */
    public void mo30777y() {
        C8759w.m40707vf().m40728w(this.f30835h);
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public InterfaceC7323mj mo30770vf(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30838ju = str;
        }
        return this;
    }

    @Override // com.byazt.p295cb.InterfaceC7323mj
    /* JADX INFO: renamed from: vf */
    public InterfaceC7323mj mo30768vf(IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (iDownloadButtonClickListener == null) {
            this.f30842ot = null;
        } else {
            this.f30842ot = new SoftReference<>(iDownloadButtonClickListener);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public boolean m30757g() {
        SoftReference<IDownloadButtonClickListener> softReference = this.f30842ot;
        if (softReference == null) {
            return false;
        }
        return C7317g.m30715vf(this.f30840lg, softReference.get());
    }

    /* JADX INFO: renamed from: dt */
    public boolean m30756dt(boolean z) {
        SoftReference<IDownloadButtonClickListener> softReference = this.f30842ot;
        if (softReference != null && softReference.get() != null) {
            try {
                if (!z) {
                    this.f30842ot.get().handleComplianceDialog(true);
                } else {
                    this.f30842ot.get().handleMarketFailedComplianceDialog();
                }
                this.f30842ot = null;
                return true;
            } catch (Exception unused) {
                C7985t.m35686vf().m35688a("mDownloadButtonClickListener has recycled");
                return false;
            }
        }
        C7985t.m35686vf().m35688a("mDownloadButtonClickListener has recycled");
        return false;
    }
}
