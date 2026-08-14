package com.byazt.p609ql;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p259aj.DeepLink;
import com.byazt.p295cb.C7317g;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.InterfaceC7633a;
import com.byazt.p359ez.AdDownloadController;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p390gk.C7985t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8272g;
import com.byazt.p453j.C8487a;
import com.byazt.p493kx.C8755i;
import com.byazt.p493kx.C8756mj;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p526mq.C8961t;
import com.byazt.p526mq.C8962vf;
import com.byazt.p533my.C9028g;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9032l;
import com.byazt.p533my.C9036w;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10561c;
import com.byazt.p756ww.InterfaceC10576t;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ql.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 791, 16})
public class C9615vf {

    /* JADX INFO: renamed from: vf */
    public static final String f43196vf = "vf";

    /* JADX INFO: renamed from: vf */
    public static boolean m46065vf(@NonNull C8755i c8755i) {
        boolean z;
        DeepLink deepLink = c8755i.f38849a.getDeepLink();
        String openUrl = deepLink == null ? null : deepLink.getOpenUrl();
        JSONObject jSONObjectM42449vf = C9036w.m42449vf(new JSONObject(), c8755i);
        C9031ju.m42418vf(jSONObjectM42449vf, "applink_source", "click_by_sdk");
        C8962vf.m41961vf().m41969a("applink_click", jSONObjectM42449vf, c8755i);
        C8756mj c8756mjM42360vf = C9028g.m42360vf(openUrl, c8755i);
        if (c8756mjM42360vf.getType() == 2) {
            if (!TextUtils.isEmpty(openUrl)) {
                m46057a("by_url", c8756mjM42360vf, jSONObjectM42449vf, c8755i);
            }
            c8756mjM42360vf = C9028g.m42357vf(C7321l.getContext(), c8755i.f38849a.getPackageName(), c8755i);
        }
        boolean z2 = false;
        if (m46064vf(c8755i.f38853vf) && C7321l.m30801g().optInt("link_ad_click_event") == 1) {
            DownloadModel downloadModel = c8755i.f38849a;
            if (downloadModel instanceof AdDownloadModel) {
                ((AdDownloadModel) downloadModel).setFunnelType(4);
            }
            C8962vf.m41961vf().m41970vf(c8755i.f38853vf, 0);
            z = true;
        } else {
            z = false;
        }
        int type = c8756mjM42360vf.getType();
        if (type == 1) {
            m46058a("by_url", jSONObjectM42449vf, c8755i);
        } else if (type == 3) {
            m46063vf("by_package", jSONObjectM42449vf, c8755i);
        } else {
            if (type == 4) {
                m46061vf("by_package", c8756mjM42360vf, jSONObjectM42449vf, c8755i);
            } else {
                C7985t.m35686vf().m35688a("AppLinkClick default");
            }
            if (z2 && !z && ((C8961t.m41956vf().m41957a() && !C8961t.m41956vf().m41958a(c8755i.f38853vf, c8755i.f38849a.getLogExtra())) || C8961t.m41956vf().m41959t())) {
                C8962vf.m41961vf().m41970vf(c8755i.f38853vf, 2);
            }
            return z2;
        }
        z2 = true;
        if (z2) {
            C8962vf.m41961vf().m41970vf(c8755i.f38853vf, 2);
        }
        return z2;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46060vf(@NonNull C8782a c8782a) {
        String strMo40695w = c8782a.mo40695w();
        JSONObject jSONObjectM42449vf = C9036w.m42449vf(new JSONObject(), c8782a);
        C9031ju.m42418vf(jSONObjectM42449vf, "applink_source", "notify_click_by_sdk");
        C8962vf.m41961vf().m41969a("applink_click", jSONObjectM42449vf, c8782a);
        C8756mj c8756mjM42360vf = C9028g.m42360vf(strMo40695w, c8782a);
        if (c8756mjM42360vf.getType() == 2) {
            if (!TextUtils.isEmpty(strMo40695w)) {
                m46057a("notify_by_url", c8756mjM42360vf, jSONObjectM42449vf, c8782a);
            }
            c8756mjM42360vf = C9028g.m42357vf(C7321l.getContext(), c8782a.mo40682i(), c8782a);
        }
        int type = c8756mjM42360vf.getType();
        if (type == 1) {
            m46058a("notify_by_url", jSONObjectM42449vf, c8782a);
            return;
        }
        if (type == 3) {
            m46063vf("notify_by_package", jSONObjectM42449vf, c8782a);
        } else if (type == 4) {
            m46061vf("notify_by_package", c8756mjM42360vf, jSONObjectM42449vf, c8782a);
        } else {
            C7985t.m35686vf().m35688a("AppLinkClickNotification default");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m46056a(C8782a c8782a) {
        if (c8782a == null) {
            return;
        }
        String strMo40695w = C8187vf.m37100t().m37110a("app_link_opt") == 1 ? c8782a.mo40695w() : null;
        JSONObject jSONObjectM42449vf = C9036w.m42449vf(new JSONObject(), c8782a);
        C9031ju.m42418vf(jSONObjectM42449vf, "applink_source", "dialog_click_by_sdk");
        C8962vf.m41961vf().m41969a("applink_click", jSONObjectM42449vf, c8782a);
        C8756mj c8756mjM42360vf = C9028g.m42360vf(strMo40695w, c8782a);
        if (c8756mjM42360vf.getType() == 2) {
            if (!TextUtils.isEmpty(strMo40695w)) {
                m46057a("dialog_by_url", c8756mjM42360vf, jSONObjectM42449vf, c8782a);
            }
            c8756mjM42360vf = C9028g.m42357vf(C7321l.getContext(), c8782a.mo40682i(), c8782a);
        }
        int type = c8756mjM42360vf.getType();
        if (type == 1) {
            m46058a("dialog_by_url", jSONObjectM42449vf, c8782a);
            return;
        }
        if (type == 3) {
            m46063vf("dialog_by_package", jSONObjectM42449vf, c8782a);
        } else if (type == 4) {
            m46061vf("dialog_by_package", c8756mjM42360vf, jSONObjectM42449vf, c8782a);
        } else {
            C7985t.m35686vf().m35688a("AppLinkClickDialog default");
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46067vf(String str, @NonNull C8782a c8782a) {
        if (!C7317g.m30705a(c8782a.m40822k())) {
            return false;
        }
        if (TextUtils.isEmpty(c8782a.mo40695w()) && TextUtils.isEmpty(str)) {
            return false;
        }
        C8487a.m38822vf().m38832w(c8782a.mo40693tn());
        JSONObject jSONObject = new JSONObject();
        C9036w.m42449vf(jSONObject, c8782a);
        C9031ju.m42418vf(jSONObject, "applink_source", "auto_click");
        C8962vf.m41961vf().m41968a("applink_click", c8782a);
        C8756mj c8756mjM42358vf = C9028g.m42358vf(c8782a, c8782a.mo40695w(), c8782a.mo40682i());
        int type = c8756mjM42358vf.getType();
        if (type == 1) {
            m46058a("auto_by_url", jSONObject, c8782a);
            return true;
        }
        if (type == 2) {
            m46057a("auto_by_url", c8756mjM42358vf, jSONObject, c8782a);
            return false;
        }
        if (type == 3) {
            m46063vf("auto_by_package", jSONObject, c8782a);
            return true;
        }
        if (type != 4) {
            return false;
        }
        m46061vf("auto_by_package", c8756mjM42358vf, jSONObject, c8782a);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46063vf(String str, @NonNull final JSONObject jSONObject, @NonNull final InterfaceC8783vf interfaceC8783vf) {
        C9031ju.m42418vf(jSONObject, "applink_source", str);
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(interfaceC8783vf.mo40674c()));
        C8962vf.m41961vf().m41969a("deeplink_app_open", jSONObject, interfaceC8783vf);
        str.hashCode();
        switch (str) {
            case "notify_by_package":
            case "auto_by_package":
            case "by_package":
            case "dialog_by_package":
                if ((C7321l.m30801g().optInt("check_applink_mode") & 1) != 0) {
                    C9031ju.m42418vf(jSONObject, "check_applink_result_by_sdk", (Object) 1);
                    C9612i.m46050vf().m46052vf(new InterfaceC9609dt() { // from class: com.byazt.ql.vf.1
                        @Override // com.byazt.p609ql.InterfaceC9609dt
                        /* JADX INFO: renamed from: vf */
                        public void mo30851vf(boolean z) {
                            C8962vf.m41961vf().m41969a(z ? "deeplink_success" : "deeplink_failed", jSONObject, interfaceC8783vf);
                            if (z) {
                                C7321l.m30809ot().mo30836vf(C7321l.getContext(), interfaceC8783vf.mo40688ot(), interfaceC8783vf.mo40689p(), interfaceC8783vf.mo40675cp(), interfaceC8783vf.mo40682i(), 0);
                            }
                        }
                    });
                    break;
                } else {
                    C7321l.m30793a().mo30833vf(C7321l.getContext(), interfaceC8783vf.mo40688ot(), interfaceC8783vf.mo40689p(), interfaceC8783vf.mo40675cp(), interfaceC8783vf.mo40682i(), str);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m46058a(String str, @NonNull final JSONObject jSONObject, @NonNull final InterfaceC8783vf interfaceC8783vf) {
        C9031ju.m42418vf(jSONObject, "applink_source", str);
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(interfaceC8783vf.mo40674c()));
        C8962vf.m41961vf().m41969a("deeplink_url_open", jSONObject, interfaceC8783vf);
        str.hashCode();
        switch (str) {
            case "auto_by_url":
            case "by_url":
            case "notify_by_url":
            case "dialog_by_url":
                if ((C7321l.m30801g().optInt("check_applink_mode") & 1) != 0) {
                    C9031ju.m42418vf(jSONObject, "check_applink_result_by_sdk", (Object) 1);
                    C9612i.m46050vf().m46052vf(new InterfaceC9609dt() { // from class: com.byazt.ql.vf.2
                        @Override // com.byazt.p609ql.InterfaceC9609dt
                        /* JADX INFO: renamed from: vf */
                        public void mo30851vf(boolean z) {
                            C8962vf.m41961vf().m41969a(z ? "deeplink_success" : "deeplink_failed", jSONObject, interfaceC8783vf);
                            if (z) {
                                C7321l.m30809ot().mo30836vf(C7321l.getContext(), interfaceC8783vf.mo40688ot(), interfaceC8783vf.mo40689p(), interfaceC8783vf.mo40675cp(), interfaceC8783vf.mo40682i(), 0);
                            }
                        }
                    });
                    break;
                } else {
                    C7321l.m30793a().mo30833vf(C7321l.getContext(), interfaceC8783vf.mo40688ot(), interfaceC8783vf.mo40689p(), interfaceC8783vf.mo40675cp(), interfaceC8783vf.mo40682i(), str);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46061vf(String str, @NonNull C8756mj c8756mj, @NonNull JSONObject jSONObject, @NonNull InterfaceC8783vf interfaceC8783vf) {
        C9031ju.m42418vf(jSONObject, "applink_source", str);
        C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(c8756mj.m40699vf()));
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(interfaceC8783vf.mo40674c()));
        C8962vf.m41961vf().m41969a("deeplink_app_open_fail", jSONObject, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: a */
    public static void m46057a(String str, @NonNull C8756mj c8756mj, @NonNull JSONObject jSONObject, @NonNull InterfaceC8783vf interfaceC8783vf) {
        C9031ju.m42418vf(jSONObject, "applink_source", str);
        C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(c8756mj.m40699vf()));
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(interfaceC8783vf.mo40674c()));
        C8962vf.m41961vf().m41969a("deeplink_url_open_fail", jSONObject, interfaceC8783vf);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46066vf(@NonNull C8755i c8755i, int i) {
        JSONObject jSONObject = new JSONObject();
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755i.mo40674c()));
        InterfaceC7633a marketStatusChangeListener = c8755i.f38850dt.getMarketStatusChangeListener();
        C8962vf.m41961vf().m41969a("market_click_open", jSONObject, c8755i);
        DownloadController downloadController = c8755i.f38850dt;
        Context context = C7321l.getContext();
        if (downloadController instanceof AdDownloadController) {
            AdDownloadController adDownloadController = (AdDownloadController) downloadController;
            if (adDownloadController.getWeakActivity() != null) {
                context = adDownloadController.getWeakActivity();
            }
        }
        C8756mj c8756mjM42355vf = C9028g.m42355vf(context, c8755i, c8755i.f38849a.getPackageName());
        String strM42414vf = C9031ju.m42414vf(c8756mjM42355vf.m40698a(), "open_market");
        int type = c8756mjM42355vf.getType();
        if (type == 5) {
            m46062vf(strM42414vf, jSONObject, c8755i, true);
        } else {
            if (type == 6) {
                C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(c8756mjM42355vf.m40699vf()));
                C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755i.mo40674c()));
                if (marketStatusChangeListener != null) {
                    marketStatusChangeListener.mo33068a();
                }
                C8962vf.m41961vf().m41969a("market_open_failed", jSONObject, c8755i);
                return false;
            }
            if (type != 7) {
                return false;
            }
        }
        C8962vf.m41961vf().m41970vf(c8755i.f38853vf, i);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46062vf(final String str, @Nullable final JSONObject jSONObject, final C8755i c8755i, boolean z) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                C7985t.m35686vf().mo30835vf(e, "onMarketSuccess");
                return;
            }
        }
        C9031ju.m42418vf(jSONObject, "applink_source", str);
        C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755i.mo40674c()));
        if (z) {
            InterfaceC7633a marketStatusChangeListener = c8755i.f38850dt.getMarketStatusChangeListener();
            if (marketStatusChangeListener != null) {
                marketStatusChangeListener.mo33069vf();
            }
            C8962vf.m41961vf().m41969a("market_open_success", jSONObject, c8755i);
        }
        if ((C7321l.m30801g().optInt("check_applink_mode") & 4) != 0) {
            C9612i.m46050vf().m46051a(new InterfaceC9609dt() { // from class: com.byazt.ql.vf.3
                @Override // com.byazt.p609ql.InterfaceC9609dt
                /* JADX INFO: renamed from: vf */
                public void mo30851vf(boolean z2) {
                    if (!z2 && !"open_market".equals(str)) {
                        C9615vf.m46059vf(C9028g.m42354vf(C7321l.getContext(), Uri.parse(BaseConstants.MARKET_PREFIX + c8755i.mo40682i())), c8755i, false);
                    }
                    C8962vf.m41961vf().m41983vf(z2 ? "market_delay_success" : "market_delay_failed", jSONObject, c8755i);
                    if (z2) {
                        InterfaceC10561c interfaceC10561cM30809ot = C7321l.m30809ot();
                        Context context = C7321l.getContext();
                        C8755i c8755i2 = c8755i;
                        DownloadModel downloadModel = c8755i2.f38849a;
                        interfaceC10561cM30809ot.mo30836vf(context, downloadModel, c8755i2.f38850dt, c8755i2.f38852t, downloadModel.getPackageName(), 2);
                    }
                }
            });
        } else {
            InterfaceC10576t interfaceC10576tM30793a = C7321l.m30793a();
            Context context = C7321l.getContext();
            DownloadModel downloadModel = c8755i.f38849a;
            interfaceC10576tM30793a.mo30833vf(context, downloadModel, c8755i.f38850dt, c8755i.f38852t, downloadModel.getPackageName(), str);
        }
        C8782a c8782aM40721vf = C8759w.m40707vf().m40721vf(c8755i.f38849a.getPackageName());
        if (c8782aM40721vf != null) {
            C9032l.m42428vf().m42430vf(f43196vf, "onMarketSuccess", "商店场景,缓存中已有NativeDownloadModel记录,进行复用");
        } else {
            C9032l.m42428vf().m42430vf(f43196vf, "onMarketSuccess", "商店场景,缓存中没有相应的NativeDownloadModel,需要新建");
            c8782aM40721vf = new C8782a(c8755i.f38849a, c8755i.f38852t, c8755i.f38850dt);
        }
        c8782aM40721vf.m40813i(2);
        c8782aM40721vf.m40862w(System.currentTimeMillis());
        c8782aM40721vf.m40869y(4);
        c8782aM40721vf.m40806g(2);
        C8759w.m40707vf().m40726vf(c8782aM40721vf);
        C9032l.m42428vf().m42430vf(f43196vf, "onMarketSuccess", "检测到跳商店成功事件,准备开始检测安装行为");
        C8272g.m37756vf().m37758vf(c8755i, c8782aM40721vf);
    }

    /* JADX INFO: renamed from: vf */
    public static void m46059vf(C8756mj c8756mj, C8755i c8755i, boolean z) {
        String strM42414vf = C9031ju.m42414vf(c8756mj.m40698a(), "open_market");
        JSONObject jSONObject = new JSONObject();
        C9031ju.m42418vf(jSONObject, "ttdownloader_type", LiveConfigKey.BACKUP);
        int type = c8756mj.getType();
        if (type == 5) {
            m46062vf(strM42414vf, jSONObject, c8755i, z);
        } else {
            if (type != 6) {
                return;
            }
            C9031ju.m42418vf(jSONObject, "error_code", Integer.valueOf(c8756mj.m40699vf()));
            C9031ju.m42418vf(jSONObject, "download_scene", Integer.valueOf(c8755i.mo40674c()));
            c8755i.f38850dt.getMarketStatusChangeListener();
            C8962vf.m41961vf().m41969a("market_open_failed", jSONObject, c8755i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46064vf(long j) {
        return C8759w.m40707vf().m40714dt(j) == null;
    }
}
