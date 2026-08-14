package com.byazt.p432ie;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p259aj.C6983a;
import com.byazt.p295cb.C7317g;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.C7634dt;
import com.byazt.p347ei.C7635t;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p347ei.InterfaceC7633a;
import com.byazt.p359ez.AdDownloadController;
import com.byazt.p359ez.AdDownloadEventConfig;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p382g.C7941a;
import com.byazt.p390gk.C7984a;
import com.byazt.p425hx.C8187vf;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8756mj;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p526mq.C8962vf;
import com.byazt.p528ms.C8992vf;
import com.byazt.p533my.C9028g;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9038z;
import com.byazt.p609ql.C9615vf;
import com.byazt.p618qx.InterfaceC9680a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.IDownloadButtonClickListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ie.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 63})
public class C8269a implements InterfaceC9680a {

    /* JADX INFO: renamed from: a */
    public static volatile C8269a f36299a = null;

    /* JADX INFO: renamed from: vf */
    public static String f36300vf = "a";

    /* JADX INFO: renamed from: t */
    public C8271fo f36301t = C8271fo.m37735vf(C7321l.getContext());

    private C8269a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8269a m37716vf() {
        if (f36299a == null) {
            synchronized (C8269a.class) {
                try {
                    if (f36299a == null) {
                        f36299a = new C8269a();
                    }
                } finally {
                }
            }
        }
        return f36299a;
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public Dialog mo37721vf(Context context, String str, boolean z, @NonNull DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        return m37723vf(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, false);
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public Dialog mo37722vf(Context context, String str, boolean z, @NonNull DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return m37724vf(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, false, iDownloadButtonClickListener);
    }

    /* JADX INFO: renamed from: vf */
    public Dialog m37723vf(Context context, String str, boolean z, @NonNull DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2) {
        return m37724vf(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, null);
    }

    /* JADX INFO: renamed from: vf */
    public Dialog m37724vf(final Context context, final String str, final boolean z, @NonNull final DownloadModel downloadModel, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final DownloadStatusChangeListener downloadStatusChangeListener, final int i, final boolean z2, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        return (Dialog) C7984a.m35679vf(new C7984a.vf<Dialog>() { // from class: com.byazt.ie.a.1
            @Override // com.byazt.p390gk.C7984a.vf
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Dialog mo35682a() {
                return C8269a.this.m37719a(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, iDownloadButtonClickListener);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public Dialog m37719a(Context context, String str, boolean z, final DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2, IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (mo37726vf(downloadModel.getId())) {
            if (z2) {
                m37725vf(downloadModel.getId(), downloadEventConfig, downloadController);
            } else {
                m37720a(downloadModel.getId());
            }
            return null;
        }
        if (context == null || TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            return null;
        }
        this.f36301t.m37747vf(context, i, downloadStatusChangeListener, downloadModel);
        final DownloadEventConfig downloadEventConfig2 = (DownloadEventConfig) C9031ju.m42411vf(downloadEventConfig, m37714t());
        final DownloadController downloadController2 = (DownloadController) C9031ju.m42411vf(downloadController, m37712a());
        downloadEventConfig2.setDownloadScene(1);
        boolean z3 = z | (C7321l.m30801g().optInt("disable_lp_dialog", 0) == 1);
        if ((downloadController2.enableShowComplianceDialog() && C7941a.m35202vf().m35208vf(downloadModel)) || z3) {
            this.f36301t.m37751vf(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig2, downloadController2, iDownloadButtonClickListener);
            return null;
        }
        C9038z.m42501vf(f36300vf, "tryStartDownload show dialog appName:" + downloadModel.getDownloadUrl(), null);
        Dialog dialogMo39043a = C7321l.m30812t().mo39043a(new C6983a.vf(context).m26759vf(downloadModel.getName()).m26753a("确认要下载此应用吗？").m26755t("确认").m26754dt("取消").m26758vf(new C6983a.a() { // from class: com.byazt.ie.a.2
            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: vf */
            public void mo26744vf(DialogInterface dialogInterface) {
                C8269a.this.f36301t.m37750vf(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig2, downloadController2);
                C8962vf.m41961vf().m41978vf("landing_download_dialog_confirm", downloadModel, downloadEventConfig2, downloadController2);
                dialogInterface.dismiss();
            }

            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: a */
            public void mo26742a(DialogInterface dialogInterface) {
                C8962vf.m41961vf().m41978vf("landing_download_dialog_cancel", downloadModel, downloadEventConfig2, downloadController2);
                dialogInterface.dismiss();
            }

            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: t */
            public void mo26743t(DialogInterface dialogInterface) {
                C8962vf.m41961vf().m41978vf("landing_download_dialog_cancel", downloadModel, downloadEventConfig2, downloadController2);
            }
        }).m26756vf(0).m26761vf());
        C8962vf.m41961vf().m41978vf("landing_download_dialog_show", downloadModel, downloadEventConfig2, downloadController2);
        return dialogMo39043a;
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public boolean mo37728vf(Context context, long j, String str, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
        if (c8782aM40714dt != null) {
            this.f36301t.m37747vf(context, i, downloadStatusChangeListener, c8782aM40714dt.m40840or());
            return true;
        }
        DownloadModel downloadModelM40718vf = C8759w.m40707vf().m40718vf(j);
        if (downloadModelM40718vf == null) {
            return false;
        }
        this.f36301t.m37747vf(context, i, downloadStatusChangeListener, downloadModelM40718vf);
        return true;
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public boolean mo37727vf(long j, int i) {
        DownloadModel downloadModelM40718vf = C8759w.m40707vf().m40718vf(j);
        if (downloadModelM40718vf == null) {
            return false;
        }
        this.f36301t.m37749vf(downloadModelM40718vf.getDownloadUrl(), i);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m37725vf(long j, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        DownloadModel downloadModelM40718vf = C8759w.m40707vf().m40718vf(j);
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
        if (downloadModelM40718vf == null && c8782aM40714dt != null) {
            downloadModelM40718vf = c8782aM40714dt.m40840or();
        }
        if (downloadModelM40718vf == null) {
            return;
        }
        if (downloadEventConfig == null || downloadController == null || (downloadEventConfig instanceof C7634dt) || (downloadController instanceof C7635t)) {
            m37720a(j);
        } else {
            downloadEventConfig.setDownloadScene(1);
            this.f36301t.m37750vf(downloadModelM40718vf.getDownloadUrl(), j, 2, downloadEventConfig, downloadController);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37720a(long j) {
        DownloadModel downloadModelM40718vf = C8759w.m40707vf().m40718vf(j);
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
        if (downloadModelM40718vf == null && c8782aM40714dt != null) {
            downloadModelM40718vf = c8782aM40714dt.m40840or();
        }
        if (downloadModelM40718vf == null) {
            return;
        }
        DownloadEventConfig downloadEventConfigM40710a = C8759w.m40707vf().m40710a(j);
        DownloadController downloadControllerM40716t = C8759w.m40707vf().m40716t(j);
        if (downloadEventConfigM40710a instanceof C7634dt) {
            downloadEventConfigM40710a = null;
        }
        if (downloadControllerM40716t instanceof C7635t) {
            downloadControllerM40716t = null;
        }
        if (c8782aM40714dt == null) {
            if (downloadEventConfigM40710a == null) {
                downloadEventConfigM40710a = m37714t();
            }
            if (downloadControllerM40716t == null) {
                downloadControllerM40716t = m37712a();
            }
        } else {
            if (downloadEventConfigM40710a == null) {
                downloadEventConfigM40710a = new AdDownloadEventConfig.Builder().setClickButtonTag(c8782aM40714dt.mo40679fo()).setRefer(c8782aM40714dt.mo40680g()).setIsEnableV3Event(c8782aM40714dt.mo40684ju()).setIsEnableClickEvent(false).setClickStartLabel("click_start_detail").setClickPauseLabel("click_pause_detail").setClickContinueLabel("click_continue_detail").setClickInstallLabel("click_install_detail").setStorageDenyLabel("storage_deny_detail").build();
            }
            if (downloadControllerM40716t == null) {
                downloadControllerM40716t = c8782aM40714dt.m40823kn();
            }
        }
        DownloadEventConfig downloadEventConfig = downloadEventConfigM40710a;
        DownloadController downloadController = downloadControllerM40716t;
        downloadEventConfig.setDownloadScene(1);
        this.f36301t.m37750vf(downloadModelM40718vf.getDownloadUrl(), j, 2, downloadEventConfig, downloadController);
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public boolean mo37726vf(long j) {
        return (C8759w.m40707vf().m40718vf(j) == null && C8759w.m40707vf().m40714dt(j) == null) ? false : true;
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public boolean mo37729vf(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return mo37730vf(context, uri, downloadModel, downloadEventConfig, downloadController, null);
    }

    @Override // com.byazt.p618qx.InterfaceC9680a
    /* JADX INFO: renamed from: vf */
    public boolean mo37730vf(final Context context, final Uri uri, final DownloadModel downloadModel, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        return ((Boolean) C7984a.m35679vf(new C7984a.vf<Boolean>() { // from class: com.byazt.ie.a.3
            @Override // com.byazt.p390gk.C7984a.vf
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean mo35682a() {
                return Boolean.valueOf(C8269a.this.m37713a(context, uri, downloadModel, downloadEventConfig, downloadController, iDownloadButtonClickListener));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m37713a(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        DownloadController downloadControllerM37712a = downloadController;
        if (!C8992vf.m42087vf(uri) || C7321l.m30801g().optInt("disable_market") == 1) {
            return false;
        }
        Context context2 = context == null ? C7321l.getContext() : context;
        String strM42085a = C8992vf.m42085a(uri);
        if (downloadModel == null) {
            return C9028g.m42356vf(context2, strM42085a).getType() == 5;
        }
        if (!TextUtils.isEmpty(strM42085a) && (downloadModel instanceof AdDownloadModel)) {
            ((AdDownloadModel) downloadModel).setPackageName(strM42085a);
        }
        if (downloadControllerM37712a != null) {
            downloadControllerM37712a.setDownloadMode(2);
        } else if ((downloadModel instanceof AdDownloadModel) && TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            ((AdDownloadModel) downloadModel).setDownloadUrl(uri.toString());
            downloadControllerM37712a = m37715vf(true);
        } else if (downloadModel.getDownloadUrl().startsWith("market")) {
            downloadControllerM37712a = m37715vf(true);
        } else {
            downloadControllerM37712a = m37712a();
        }
        C8755i c8755i = new C8755i(downloadModel.getId(), downloadModel, (DownloadEventConfig) C9031ju.m42411vf(downloadEventConfig, m37714t()), downloadControllerM37712a);
        C8759w.m40707vf().m40725vf(c8755i.f38849a);
        C8759w.m40707vf().m40724vf(c8755i.f38853vf, c8755i.f38852t);
        C8759w.m40707vf().m40723vf(c8755i.f38853vf, c8755i.f38850dt);
        if (C9031ju.m42423vf(downloadModel) && C8187vf.m37100t().m37110a("app_link_opt") == 1 && C9615vf.m46065vf(c8755i)) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        C9031ju.m42418vf(jSONObject, "market_url", uri.toString());
        C9031ju.m42418vf(jSONObject, "download_scene", (Object) 1);
        InterfaceC7633a marketStatusChangeListener = c8755i.f38850dt.getMarketStatusChangeListener();
        C8962vf.m41961vf().m41969a("market_click_open", jSONObject, c8755i);
        C8756mj c8756mjM42355vf = C9028g.m42355vf(context2, c8755i, strM42085a);
        String strM42414vf = C9031ju.m42414vf(c8756mjM42355vf.m40698a(), "open_market");
        if (c8756mjM42355vf.getType() == 5) {
            C9615vf.m46062vf(strM42414vf, jSONObject, c8755i, true);
            return true;
        }
        if (c8756mjM42355vf.getType() != 6) {
            return true;
        }
        C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(c8756mjM42355vf.m40699vf()));
        if (marketStatusChangeListener != null) {
            marketStatusChangeListener.mo33068a();
        }
        C8962vf.m41961vf().m41969a("market_open_failed", jSONObject, c8755i);
        if (C7317g.m30715vf(downloadModel, iDownloadButtonClickListener)) {
            iDownloadButtonClickListener.handleMarketFailedComplianceDialog();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static DownloadController m37712a() {
        return m37715vf(false);
    }

    /* JADX INFO: renamed from: vf */
    public static DownloadController m37715vf(boolean z) {
        AdDownloadController.Builder shouldUseNewWebView = new AdDownloadController.Builder().setLinkMode(0).setIsEnableBackDialog(true).setIsEnableMultipleDownload(false).setShouldUseNewWebView(false);
        if (z) {
            shouldUseNewWebView.setDownloadMode(2);
        } else {
            shouldUseNewWebView.setDownloadMode(0);
        }
        return shouldUseNewWebView.build();
    }

    /* JADX INFO: renamed from: t */
    public static DownloadEventConfig m37714t() {
        return new AdDownloadEventConfig.Builder().setClickButtonTag("landing_h5_download_ad_button").setClickItemTag("landing_h5_download_ad_button").setClickStartLabel("click_start_detail").setClickPauseLabel("click_pause_detail").setClickContinueLabel("click_continue_detail").setClickInstallLabel("click_install_detail").setClickOpenLabel("click_open_detail").setStorageDenyLabel("storage_deny_detail").setDownloadScene(1).setIsEnableClickEvent(false).setIsEnableNoChargeClickEvent(true).setIsEnableV3Event(false).build();
    }
}
