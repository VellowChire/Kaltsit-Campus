package com.byazt.p526mq;

import android.os.Build;
import androidx.annotation.NonNull;
import com.byazt.p259aj.C6985t;
import com.byazt.p295cb.C7321l;
import com.byazt.p334dt.C7555a;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p356et.C7703w;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p360f.C7734i;
import com.byazt.p390gk.C7985t;
import com.byazt.p402h.C8093dt;
import com.byazt.p432ie.C8276vf;
import com.byazt.p493kx.C8754g;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9036w;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 778, 16})
public class C8962vf {

    /* JADX INFO: renamed from: com.byazt.mq.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 778, 303})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C8962vf f39803vf = new C8962vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C8962vf m41961vf() {
        return vf.f39803vf;
    }

    private C8962vf() {
    }

    /* JADX INFO: renamed from: vf */
    public void m41970vf(long j, int i) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        if (c8755iM40715i.m40678e()) {
            C7985t.m35686vf().m35690vf("sendClickEvent ModelBox notValid");
            return;
        }
        if (c8755iM40715i.f38852t.isEnableClickEvent()) {
            int i2 = 1;
            DownloadEventConfig downloadEventConfig = c8755iM40715i.f38852t;
            String clickItemTag = i == 1 ? downloadEventConfig.getClickItemTag() : downloadEventConfig.getClickButtonTag();
            String strM42414vf = C9031ju.m42414vf(c8755iM40715i.f38852t.getClickLabel(), "click");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_click_type", Integer.valueOf(i));
                jSONObject.putOpt("permission_notification", Integer.valueOf(C8093dt.m36342vf() ? 1 : 2));
                if (!C7703w.m33510t(C7321l.getContext())) {
                    i2 = 2;
                }
                jSONObject.putOpt("network_available", Integer.valueOf(i2));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            m41981vf(clickItemTag, strM42414vf, jSONObject, c8755iM40715i);
            if (!"click".equals(strM42414vf) || c8755iM40715i.f38849a == null) {
                return;
            }
            C8961t.m41956vf().m41960vf(j, c8755iM40715i.f38849a.getLogExtra());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41971vf(long j, int i, DownloadInfo downloadInfo) {
        String strM42414vf;
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        if (c8755iM40715i.m40678e()) {
            C7985t.m35686vf().m35690vf("sendEvent ModelBox notValid");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755iM40715i.mo40674c()));
        if (i == 1) {
            strM42414vf = C9031ju.m42414vf(c8755iM40715i.f38852t.getStorageDenyLabel(), "storage_deny");
        } else if (i == 2) {
            strM42414vf = C9031ju.m42414vf(c8755iM40715i.f38852t.getClickStartLabel(), "click_start");
            C9036w.m42451vf(downloadInfo, jSONObject);
        } else if (i == 3) {
            strM42414vf = C9031ju.m42414vf(c8755iM40715i.f38852t.getClickPauseLabel(), "click_pause");
            C9036w.m42447a(downloadInfo, jSONObject);
        } else if (i == 4) {
            strM42414vf = C9031ju.m42414vf(c8755iM40715i.f38852t.getClickContinueLabel(), "click_continue");
            C9036w.m42448t(downloadInfo, jSONObject);
        } else if (i != 5) {
            strM42414vf = null;
        } else {
            if (downloadInfo != null) {
                try {
                    C9036w.m42453vf(jSONObject, downloadInfo.getId());
                    C8276vf.m37782a(jSONObject, downloadInfo);
                } catch (Throwable unused) {
                }
            }
            strM42414vf = C9031ju.m42414vf(c8755iM40715i.f38852t.getClickInstallLabel(), "click_install");
        }
        m41964vf(null, strM42414vf, jSONObject, 0L, 1, c8755iM40715i);
    }

    /* JADX INFO: renamed from: a */
    public void m41965a(long j, int i) {
        m41971vf(j, i, (DownloadInfo) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m41976vf(String str, int i, C8755i c8755i) {
        m41964vf(null, str, null, i, 0, c8755i);
    }

    /* JADX INFO: renamed from: vf */
    public void m41973vf(long j, boolean z, int i) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        if (c8755iM40715i.m40678e()) {
            C7985t.m35686vf().m35690vf("sendQuickAppEvent ModelBox notValid");
            return;
        }
        if (c8755iM40715i.f38849a.getQuickAppModel() == null) {
            return;
        }
        DownloadModel downloadModel = c8755iM40715i.f38849a;
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_click_type", Integer.valueOf(i));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m41969a(z ? "deeplink_quickapp_success" : "deeplink_quickapp_failed", jSONObject, c8755iM40715i);
    }

    /* JADX INFO: renamed from: vf */
    public void m41972vf(long j, BaseException baseException) {
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(MUSMonitor.KEY_DOWNLOAD_TIME, 0);
            if (baseException != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m41969a("download_failed", jSONObject, c8755iM40715i);
    }

    /* JADX INFO: renamed from: vf */
    public void m41974vf(DownloadInfo downloadInfo) {
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            C9036w.m42448t(downloadInfo, jSONObject);
            c8782aM40720vf.m40857vf(System.currentTimeMillis());
            m41981vf(c8782aM40720vf.mo40679fo(), "download_resume", jSONObject, c8782aM40720vf);
            C8754g.m40667vf().m40669vf(c8782aM40720vf);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41984vf(JSONObject jSONObject, @NonNull C8782a c8782a) {
        m41981vf(c8782a.mo40679fo(), "install_finish", jSONObject, c8782a);
    }

    /* JADX INFO: renamed from: vf */
    public void m41975vf(DownloadInfo downloadInfo, BaseException baseException) {
        C8782a c8782aM40720vf;
        if (downloadInfo == null || (c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo)) == null || c8782aM40720vf.f38961t.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            C8276vf.m37789vf(jSONObject, downloadInfo);
            jSONObject.putOpt("fail_status", Integer.valueOf(c8782aM40720vf.m40837n()));
            jSONObject.putOpt("fail_msg", c8782aM40720vf.m40845r());
            jSONObject.put("download_failed_times", c8782aM40720vf.m40798e());
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            jSONObject.put("download_status", downloadInfo.getRealStatus());
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c8782aM40720vf.m40867xj() > 0) {
                jSONObject.put("time_from_start_download", jCurrentTimeMillis - c8782aM40720vf.m40867xj());
            }
            if (c8782aM40720vf.m40875yz() > 0) {
                jSONObject.put("time_from_download_resume", jCurrentTimeMillis - c8782aM40720vf.m40875yz());
            }
            jSONObject.put("is_update_download", c8782aM40720vf.m40819jr() ? 1 : 2);
            jSONObject.put("can_show_notification", C8093dt.m36342vf() ? 1 : 2);
            jSONObject.put("has_send_download_failed_finally", c8782aM40720vf.f38925dt.get() ? 1 : 2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m41981vf(c8782aM40720vf.mo40679fo(), "download_cancel", jSONObject, c8782aM40720vf);
    }

    /* JADX INFO: renamed from: a */
    public void m41966a(DownloadInfo downloadInfo, BaseException baseException) {
        if (downloadInfo == null) {
            return;
        }
        C8782a c8782aM40720vf = C8759w.m40707vf().m40720vf(downloadInfo);
        if (c8782aM40720vf == null) {
            C7985t.m35686vf().m35690vf("sendDownloadFailedEvent nativeModel null");
            return;
        }
        if (c8782aM40720vf.f38961t.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            C9036w.m42448t(downloadInfo, jSONObject);
            C8276vf.m37789vf(jSONObject, downloadInfo);
            if (baseException != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
                c8782aM40720vf.m40794dt(baseException.getErrorCode());
                c8782aM40720vf.m40858vf(baseException.getErrorMessage());
            }
            c8782aM40720vf.m40843pw();
            jSONObject.put("download_failed_times", c8782aM40720vf.m40798e());
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            jSONObject.put("has_send_download_failed_finally", c8782aM40720vf.f38925dt.get() ? 1 : 2);
            C9036w.m42450vf(c8782aM40720vf, jSONObject);
            jSONObject.put("is_update_download", c8782aM40720vf.m40819jr() ? 1 : 2);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m41981vf(c8782aM40720vf.mo40679fo(), "download_failed", jSONObject, c8782aM40720vf);
        C8754g.m40667vf().m40669vf(c8782aM40720vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m41977vf(String str, long j) {
        m41982vf(str, (JSONObject) null, j);
    }

    /* JADX INFO: renamed from: vf */
    public void m41979vf(String str, InterfaceC8783vf interfaceC8783vf) {
        m41983vf(str, (JSONObject) null, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m41982vf(String str, JSONObject jSONObject, long j) {
        InterfaceC8783vf interfaceC8783vfM40714dt = C8759w.m40707vf().m40714dt(j);
        if (interfaceC8783vfM40714dt != null) {
            m41983vf(str, jSONObject, interfaceC8783vfM40714dt);
            return;
        }
        C8755i c8755iM40715i = C8759w.m40707vf().m40715i(j);
        if (c8755iM40715i.m40678e()) {
            C7985t.m35686vf().m35690vf("sendUnityEvent ModelBox notValid");
        } else {
            m41983vf(str, jSONObject, c8755iM40715i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41983vf(String str, JSONObject jSONObject, InterfaceC8783vf interfaceC8783vf) {
        JSONObject jSONObject2 = new JSONObject();
        C9031ju.m42418vf(jSONObject2, "unity_label", str);
        m41981vf(C7555a.AD_TAG_FEED, "ttdownloader_unity", C9031ju.m42416vf(jSONObject, jSONObject2), interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m41978vf(String str, @NonNull DownloadModel downloadModel, @NonNull DownloadEventConfig downloadEventConfig, @NonNull DownloadController downloadController) {
        m41968a(str, new C8755i(downloadModel.getId(), downloadModel, downloadEventConfig, downloadController));
    }

    /* JADX INFO: renamed from: a */
    public void m41967a(String str, long j) {
        C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(j);
        if (c8782aM40714dt != null) {
            m41968a(str, c8782aM40714dt);
        } else {
            m41968a(str, C8759w.m40707vf().m40715i(j));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41968a(String str, InterfaceC8783vf interfaceC8783vf) {
        m41980vf((String) null, str, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: a */
    public void m41969a(String str, JSONObject jSONObject, InterfaceC8783vf interfaceC8783vf) {
        m41981vf((String) null, str, jSONObject, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m41980vf(String str, String str2, InterfaceC8783vf interfaceC8783vf) {
        m41981vf(str, str2, (JSONObject) null, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m41981vf(String str, String str2, JSONObject jSONObject, InterfaceC8783vf interfaceC8783vf) {
        m41964vf(str, str2, jSONObject, 0L, 0, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    private void m41964vf(String str, String str2, JSONObject jSONObject, long j, int i, InterfaceC8783vf interfaceC8783vf) {
        if (interfaceC8783vf == null) {
            C7985t.m35686vf().m35690vf("onEvent data null");
            return;
        }
        if ((interfaceC8783vf instanceof C8755i) && ((C8755i) interfaceC8783vf).m40678e()) {
            C7985t.m35686vf().m35690vf("onEvent ModelBox notValid");
            return;
        }
        try {
            C6985t.vf vfVarM26804t = new C6985t.vf().m26808vf(C9031ju.m42414vf(str, interfaceC8783vf.mo40679fo(), C7555a.AD_TAG_FEED)).m26800a(str2).m26802a(interfaceC8783vf.mo40692t()).m26806vf(interfaceC8783vf.mo40673a()).m26804t(interfaceC8783vf.mo40677dt());
            if (j <= 0) {
                j = interfaceC8783vf.mo40685l();
            }
            C6985t.vf vfVarM26807vf = vfVarM26804t.m26799a(j).m26803dt(interfaceC8783vf.mo40680g()).m26809vf(interfaceC8783vf.mo40681h()).m26810vf(C9031ju.m42417vf(m41962vf(interfaceC8783vf), jSONObject)).m26801a(interfaceC8783vf.mo40697z()).m26807vf(interfaceC8783vf.mo40686lg());
            if (i <= 0) {
                i = 2;
            }
            m41963vf(vfVarM26807vf.m26805vf(i).m26811vf(interfaceC8783vf.mo40684ju()).m26812vf());
        } catch (Exception e) {
            C7985t.m35686vf().mo30835vf(e, "onEvent");
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m41962vf(InterfaceC8783vf interfaceC8783vf) {
        JSONObject jSONObject = new JSONObject();
        try {
            C9031ju.m42416vf(interfaceC8783vf.mo40687mj(), jSONObject);
            C9031ju.m42416vf(interfaceC8783vf.mo40691qa(), jSONObject);
            jSONObject.putOpt("download_url", interfaceC8783vf.mo40694vf());
            jSONObject.putOpt("package_name", interfaceC8783vf.mo40682i());
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("rom_name", C7734i.m33799y());
            jSONObject.putOpt("rom_version", C7734i.m33784g());
            jSONObject.putOpt("ttdownloader", 1);
            jSONObject.putOpt("funnel_type", Integer.valueOf(interfaceC8783vf.mo40696y()));
            if (interfaceC8783vf.mo40696y() == 2) {
                C9036w.m42446a(jSONObject, interfaceC8783vf);
            }
            if (C7734i.m33792qa()) {
                C9036w.m42452vf(jSONObject);
            }
        } catch (Exception e) {
            C7321l.m30795c().mo30835vf(e, "getBaseJson");
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private void m41963vf(C6985t c6985t) {
        if (C7321l.m30814vf() == null) {
            return;
        }
        if (c6985t.m26774ju()) {
            C7321l.m30814vf().mo46892vf(c6985t);
        } else {
            C7321l.m30814vf().mo46891a(c6985t);
        }
    }
}
