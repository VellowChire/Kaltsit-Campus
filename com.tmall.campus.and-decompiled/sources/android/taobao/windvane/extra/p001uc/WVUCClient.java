package android.taobao.windvane.extra.p001uc;

import android.net.Uri;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.embed.Empty;
import android.taobao.windvane.embed.WVEVManager;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.preRender.PreRenderWebView;
import android.taobao.windvane.extra.performance2.IPerformance;
import android.taobao.windvane.extra.performance2.WVWPData;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.p002ha.UCHAReporter;
import android.taobao.windvane.startup.UCInitializerInfo;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.utils.TimeUtils;
import android.taobao.windvane.webview.IPreRenderWebView;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.extension.EmbedViewConfig;
import com.p1574uc.webview.export.extension.IEmbedView;
import com.p1574uc.webview.export.extension.IEmbedViewContainer;
import com.p1574uc.webview.export.extension.UCClient;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVUCClient extends UCClient {
    public String tStart = "0";
    public IWVWebView webView;

    public WVUCClient(IWVWebView iWVWebView) {
        this.webView = iWVWebView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    @Override // com.p1574uc.webview.export.extension.UCClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onWebViewEvent(final WebView webView, int i, Object obj) {
        Integer numValueOf;
        String str;
        String strOptString;
        String str2;
        WVWPData wVWPData;
        boolean z = true;
        String str3 = null;
        if (i == 9) {
            try {
                WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
                if (wVCommonConfigData.fixWhitePageBug) {
                    if (obj instanceof String) {
                        numValueOf = Integer.valueOf((String) obj);
                    } else if (obj instanceof Integer) {
                        numValueOf = (Integer) obj;
                    } else {
                        TaoLog.m19e("WVUCClient", "error unknow o:" + obj);
                        numValueOf = null;
                    }
                } else {
                    numValueOf = (Integer) obj;
                }
                if (!numValueOf.equals(3)) {
                    return;
                }
                String url = webView.getUrl();
                String str4 = "TYPEA_";
                if (wVCommonConfigData.skipPreRenderBackgroundWhitePage) {
                    if (!TextUtils.isEmpty(url)) {
                        z = false;
                    } else if (webView instanceof WVUCWebView) {
                        url = ((WVUCWebView) webView).getCurrentUrl();
                    }
                    if (webView instanceof PreRenderWebView) {
                        PreRenderWebView preRenderWebView = (PreRenderWebView) webView;
                        if (!TextUtils.isEmpty(url) && url.contains("_wv_preload=true") && preRenderWebView.isPreRender()) {
                            TaoLog.m19e("WVUCClient", "preRenderWebView skip upload white page");
                        } else {
                            str3 = url;
                        }
                        TaoLog.m17d("WVUCClient", "url = [" + str3 + "]");
                        if (!TextUtils.isEmpty(str3)) {
                            if (!z) {
                                str4 = "TYPEB_" + numValueOf.toString();
                            }
                            AppMonitorUtil.commitEmptyPage(str3, str4);
                        }
                    }
                } else if (TextUtils.isEmpty(url)) {
                    if (webView instanceof WVUCWebView) {
                        String currentUrl = ((WVUCWebView) webView).getCurrentUrl();
                        if (!TextUtils.isEmpty(currentUrl)) {
                            AppMonitorUtil.commitEmptyPage(currentUrl, "TYPEA_" + numValueOf.toString());
                        }
                    }
                } else {
                    AppMonitorUtil.commitEmptyPage(url, "TYPEB_" + numValueOf.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else if (i == 107) {
            UCInitializerInfo.getInstance().markStage(9);
            TaoLog.m22i("sandbox", "onRenderProcessReady");
            if ((webView instanceof WVUCWebView) && webView.getUCExtension() != null) {
                webView.getUCExtension().getCoreStatus(1, new ValueCallback<Object>() { // from class: android.taobao.windvane.extra.uc.WVUCClient.1
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(Object obj2) {
                        WVUCWebViewClient wVUCWebViewClient = ((WVUCWebView) webView).webViewClient;
                        if (obj2 instanceof Integer) {
                            int iIntValue = ((Integer) obj2).intValue();
                            if (WVMonitorService.getWvMonitorInterface() != null) {
                                WVMonitorService.getWvMonitorInterface().commitWebMultiType(webView.getUrl(), WVCore.getInstance().getUsedWebMulti(), iIntValue);
                            }
                            TaoLog.m22i("sandbox", "process mode: " + iIntValue);
                        }
                    }
                });
            }
        } else if (i != 4) {
            str = "0";
            if (i == 6) {
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    if (map.containsKey(TimeDisplaySetting.TIME_DISPLAY_SETTING)) {
                        str = (String) map.get(TimeDisplaySetting.TIME_DISPLAY_SETTING);
                    }
                }
                long j = Long.parseLong(str);
                try {
                    ((WVUCWebView) webView).wvh5PPManager.recordUCT1(j);
                    ((WVUCWebView) webView).pageTracker.onPageReceivedT1(j);
                } catch (Throwable unused) {
                }
                TaoLog.m22i("AIT", "UC_T1: " + j);
            } else if (i == 14) {
                if (obj instanceof Map) {
                    Map map2 = (Map) obj;
                    str = map2.containsKey(TimeDisplaySetting.TIME_DISPLAY_SETTING) ? (String) map2.get(TimeDisplaySetting.TIME_DISPLAY_SETTING) : "0";
                    if (map2.containsKey("time")) {
                        String str5 = (String) map2.get("time");
                        if ((webView instanceof WVUCWebView) && (wVWPData = ((WVUCWebView) webView).wpData) != null) {
                            wVWPData.f4t2 = str5;
                        }
                    }
                    if (map2.containsKey("url")) {
                    }
                }
                long j2 = Long.parseLong(str);
                try {
                    if (webView instanceof WVUCWebView) {
                        ((WVUCWebView) webView).wpData.setPageCurrentStatus("UC_T2");
                    }
                    ((WVUCWebView) webView).wvh5PPManager.recordUCT2(j2);
                    ((WVUCWebView) webView).pageTracker.onPageReceivedT2(j2);
                    long jGenerateUptimeFromCurrentTime = TimeUtils.generateUptimeFromCurrentTime(j2);
                    Long lValueOf = Long.valueOf(jGenerateUptimeFromCurrentTime);
                    if ((webView instanceof IPerformance) && ((IPerformance) webView).isPreInit()) {
                        return;
                    }
                    if ((webView instanceof IPreRenderWebView) && ((IPreRenderWebView) webView).isPreRender()) {
                        return;
                    }
                    ((WVUCWebView) webView).getWebViewContext().getWebViewPageModel().onStageIfAbsent("H5_UC_T2", jGenerateUptimeFromCurrentTime);
                    TaoLog.m19e("WVUCClient", "H5_UC_T2 time:" + lValueOf);
                } catch (Throwable th2) {
                    TaoLog.m19e("WVUCClient", CommonUtils.getStackTrace(th2));
                }
                TaoLog.m22i("AIT", "UC_T2: " + str);
            } else if (i == 20) {
                String strOptString2 = "";
                if (obj instanceof String) {
                    try {
                        JSONObject jSONObject = new JSONObject(String.valueOf(obj));
                        strOptString = jSONObject.optString("url");
                        try {
                            strOptString2 = jSONObject.optString("linkId");
                        } catch (Throwable unused2) {
                        }
                    } catch (Throwable unused3) {
                        strOptString = "";
                    }
                } else if (obj instanceof Map) {
                    Map map3 = (Map) obj;
                    strOptString = map3.containsKey("url") ? (String) map3.get("url") : "";
                    if (map3.containsKey("linkId")) {
                        strOptString2 = (String) map3.get("linkId");
                    }
                } else {
                    str2 = "";
                    if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(str2)) {
                        UCHAReporter.getInstance().putLinkIdWithUrl(str2, strOptString2);
                    }
                    TaoLog.m22i("UCHA", "linkId: " + str2 + ", url: " + strOptString2);
                }
                str2 = strOptString2;
                strOptString2 = strOptString;
                if (!TextUtils.isEmpty(strOptString2)) {
                    UCHAReporter.getInstance().putLinkIdWithUrl(str2, strOptString2);
                }
                TaoLog.m22i("UCHA", "linkId: " + str2 + ", url: " + strOptString2);
            } else if (i == 106) {
                TaoLog.m19e("GPU", "page use webgl, url = [" + webView.getUrl() + "]");
                if (WVMonitorService.getWvMonitorInterface() != null) {
                    WVMonitorService.getWvMonitorInterface().commitUseWebgl(webView.getUrl());
                }
            } else if (i == 21) {
                if (obj instanceof String) {
                    TaoLog.m19e("DECODER", "no match img decoder url = [" + obj + "]");
                    AppMonitorUtil.commitFail("DecodeImgFailURL", 0, null, (String) obj);
                } else {
                    TaoLog.m19e("DECODER", "no match img decoder no param ,webview.url = [" + webView.getUrl() + "]");
                }
                ExtImgDecoder.markDecodeError();
            } else if (i == 110) {
                UCInitializerInfo.getInstance().markStage(10);
                TaoLog.m19e("WVUCClient", "gpu process ready");
            }
        } else if (obj instanceof Map) {
            Map map4 = (Map) obj;
            if (map4.containsKey("time")) {
                this.tStart = (String) map4.get("time");
            }
        }
        super.onWebViewEvent(webView, i, obj);
    }

    @Override // com.p1574uc.webview.export.extension.UCClient
    public void onGpuProcessGone(WebView webView, int i) {
        TaoLog.m22i("sandbox", "onGpuProcessGone");
        if ((i & 2) != 0) {
            Uri uri = Uri.parse(this.webView.getUrl());
            String str = uri.getHost() + uri.getPath();
            if (!GlobalConfig.isBackground) {
                TaoLog.m19e("GPU", "gpu process is killed, url = [" + str + "] , upload information!");
                AppMonitorUtil.commitFail("GpuProcessGone", 1, null, str);
            }
            WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
            if (wVCommonConfigData.ucParam.glLostUnreloadList.contains(str)) {
                TaoLog.m19e("GPU", "gpu process error, need not reload page, url = [" + str + "]");
                return;
            }
            WVCommonConfig.getInstance();
            if (wVCommonConfigData.enableGpuGoneReload) {
                IWVWebView iWVWebView = this.webView;
                if (iWVWebView instanceof WVUCWebView) {
                    ((WVUCWebView) iWVWebView).refreshWhenForeground();
                } else {
                    iWVWebView.refresh();
                }
                TaoLog.m19e("GPU", "gpu process error, reload page, url = [" + str + "]");
            }
        }
    }

    @Override // com.p1574uc.webview.export.extension.UCClient
    public IEmbedView getEmbedView(EmbedViewConfig embedViewConfig, IEmbedViewContainer iEmbedViewContainer) {
        BaseEmbedView baseEmbedViewCreateEV;
        Map map = embedViewConfig.mObjectParam;
        if (map.containsKey("viewType")) {
            String str = (String) map.get("viewType");
            String str2 = map.containsKey("bridgeId") ? (String) map.get("bridgeId") : "";
            if (WVCommonConfig.commonConfig.enableCreateEVWithContainerV2) {
                baseEmbedViewCreateEV = WVEVManager.createEV(str2, str, this.webView, embedViewConfig, iEmbedViewContainer);
            } else {
                baseEmbedViewCreateEV = WVEVManager.createEV(str2, str, this.webView, embedViewConfig);
            }
            if (baseEmbedViewCreateEV == null) {
                TaoLog.m19e("EmbedView", "failed to create embedView");
            } else {
                iEmbedViewContainer.setOnParamChangedListener(baseEmbedViewCreateEV);
                iEmbedViewContainer.setOnStateChangedListener(baseEmbedViewCreateEV);
                iEmbedViewContainer.setOnVisibilityChangedListener(baseEmbedViewCreateEV);
                return baseEmbedViewCreateEV;
            }
        } else {
            TaoLog.m19e("EmbedView", "viewType should not be lost");
        }
        Empty empty = new Empty();
        empty.init("", DXRecyclerLayout.LOAD_MORE_EMPTY, this.webView, null);
        return empty;
    }

    @Override // com.p1574uc.webview.export.extension.UCClient
    public void onPageStartedEx(WebView webView, String str) {
        WVUCWebViewClient webViewClient;
        super.onPageStartedEx(webView, str);
        if (!(webView instanceof WVUCWebView) || (webViewClient = ((WVUCWebView) webView).getWebViewClient()) == null) {
            return;
        }
        webViewClient.setPageStartUrl(str);
    }
}
