package com.tmall.campus.bizwebview;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.taobao.themis.inside.TMSSDK;
import com.tmall.campus.and.share.ShareJsBridge;
import com.tmall.campus.bill.plugin.AIBookkeeping;
import com.tmall.campus.bizwebview.campat.CWVCamera;
import com.tmall.campus.bizwebview.cookie.CookieProcessor;
import com.tmall.campus.bizwebview.interceptor.Interceptors;
import com.tmall.campus.bizwebview.interceptor.impl.WebHookInterceptor;
import com.tmall.campus.bizwebview.openapi.WebOpenApi;
import com.tmall.campus.bizwebview.plugin.CampusWebAppJsBridge;
import com.tmall.campus.bizwebview.plugin.CashierJsBridge;
import com.tmall.campus.bizwebview.plugin.ClipboardJsBridge;
import com.tmall.campus.bizwebview.plugin.DeviceJsBridge;
import com.tmall.campus.bizwebview.plugin.FeedbackJsBridge;
import com.tmall.campus.bizwebview.plugin.MessageJsBridge;
import com.tmall.campus.bizwebview.plugin.NFCJsBridge;
import com.tmall.campus.bizwebview.plugin.NavigatorJsBridge;
import com.tmall.campus.bizwebview.plugin.PayJsBridge;
import com.tmall.campus.bizwebview.plugin.ReceivedCardJsBridge;
import com.tmall.campus.bizwebview.plugin.TCWVPhoto;
import com.tmall.campus.bizwebview.plugin.VocLockBridge;
import com.tmall.campus.bizwebview.plugin.WVBluetooth;
import com.tmall.campus.bizwebview.plugin.WidgetJsBridge;
import com.tmall.campus.bizwebview.plugin.WindVaneDevelopTool;
import com.tmall.campus.bizwebview.plugin.ZMUnlockJsBridge;
import com.tmall.campus.bizwebview.push.CollectCardPushProcessor;
import com.tmall.campus.bizwebview.push.GooseProcessor;
import com.tmall.campus.bizwebview.push.WebPushProcessor;
import com.tmall.campus.bizwebview.storage.StorageJsBridge;
import com.tmall.campus.community.post.plugin.PostJsBridge;
import com.tmall.campus.flower.FlowerJsBridge;
import com.tmall.campus.home.plugin.CalendarBridge;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.map.MapPluginManager;
import com.tmall.campus.map.widget.EmbedMapView;
import com.tmall.campus.mesh.plugin.MeshDeviceJsBridge;
import com.tmall.campus.p1481ad.plugin.AdBridge;
import com.tmall.campus.p1481ad.plugin.EmbedAdView;
import com.tmall.campus.scancode.widget.EmbedCameraView;
import com.tmall.campus.school.plugin.SchoolJsBridge;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.webview.WebContainer;
import com.tmall.campus.webview.inspect.JSIInspector;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WebViewInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "webview", priority = 4, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/BizWebViewInitJob;", "Ljava/lang/Runnable;", "()V", "initBizPlugins", "", "initWebContainer", "run", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BizWebViewInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        initWebContainer();
    }

    public final void initWebContainer() {
        WebContainer.INSTANCE.initWindVane(new WebHookInterceptor(), new Function0<Unit>() { // from class: com.tmall.campus.bizwebview.BizWebViewInitJob.initWebContainer.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BizWebViewInitJob.this.initBizPlugins();
            }
        });
    }

    public final void initBizPlugins() {
        WVPluginManager.registerPlugin("Navigator", NavigatorJsBridge.class);
        WVPluginManager.registerPlugin("DeviceJsBridge", DeviceJsBridge.class);
        WVPluginManager.registerPlugin("WVBluetooth", WVBluetooth.class);
        WVPluginManager.registerPlugin("WVCamera", CWVCamera.class);
        WVPluginManager.registerPlugin("ShareJsBridge", ShareJsBridge.class);
        WVPluginManager.registerPlugin("FlowerJsBridge", FlowerJsBridge.class);
        WVPluginManager.registerPlugin("Cashier", CashierJsBridge.class);
        WVPluginManager.registerPlugin("PayJsBridge", PayJsBridge.class);
        WVPluginManager.registerPlugin("SchoolJsBridge", SchoolJsBridge.class);
        WVPluginManager.registerPlugin("FeedbackJsBridge", FeedbackJsBridge.class);
        WVPluginManager.registerPlugin("WVDevelopTool", WindVaneDevelopTool.class);
        WVPluginManager.registerPlugin("CalendarBridge", CalendarBridge.class);
        WVPluginManager.registerPlugin("StorageJsBridge", StorageJsBridge.class);
        WVPluginManager.registerPlugin("AdBridge", AdBridge.class);
        WVPluginManager.registerPlugin("MessageJsBridge", MessageJsBridge.class);
        WVPluginManager.registerPlugin("TCWVPhoto", TCWVPhoto.class);
        WVPluginManager.registerPlugin("ClipboardJsBridge", ClipboardJsBridge.class);
        WVPluginManager.registerPlugin("PostJsBridge", PostJsBridge.class);
        WVPluginManager.registerPlugin("CampusWebApp", CampusWebAppJsBridge.class);
        WVPluginManager.registerPlugin("WidgetJsBridge", WidgetJsBridge.class);
        WVPluginManager.registerPlugin("NFCJsBridge", NFCJsBridge.class);
        WVPluginManager.registerPlugin("ZMUnlockJsBridge", ZMUnlockJsBridge.class);
        WVPluginManager.registerPlugin("ReceivedCardJsBridge", ReceivedCardJsBridge.class);
        WVPluginManager.registerPlugin("VocLockJsBridge", VocLockBridge.class);
        WVPluginManager.registerPlugin("MeshDeviceJsBridge", MeshDeviceJsBridge.class);
        WVPluginManager.registerPlugin("AIBookkeeping", AIBookkeeping.class);
        MapPluginManager.INSTANCE.init();
        EmbedCameraView.INSTANCE.register();
        EmbedMapView.INSTANCE.register();
        EmbedAdView.INSTANCE.register();
        WebOpenApi.INSTANCE.initOpenApi();
        Interceptors.INSTANCE.init();
        JSIInspector.INSTANCE.loadLatestJs();
        WebPushProcessor.INSTANCE.init();
        CollectCardPushProcessor.INSTANCE.init();
        GooseProcessor.INSTANCE.init();
        CookieProcessor.INSTANCE.prepareCookie();
        try {
            TMSSDK.init(AppInfo.getAppContext(), new TMSSDK.InitListener() { // from class: com.tmall.campus.bizwebview.BizWebViewInitJob.initBizPlugins.1
                @Override // com.taobao.themis.inside.TMSSDK.InitListener
                public void onNecessaryInitSuccess() {
                    Logger.i$default(Logger.INSTANCE, "BizWebViewInitJob", "onNecessaryInitSuccess", null, 4, null);
                }

                @Override // com.taobao.themis.inside.TMSSDK.InitListener
                public void onCompleteInitSuccess() {
                    Logger.i$default(Logger.INSTANCE, "BizWebViewInitJob", "onCompleteInitSuccess", null, 4, null);
                }
            });
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "BizWebViewInitJob", "TMSSDK.init error " + e.getMessage(), null, 4, null);
        }
    }
}
