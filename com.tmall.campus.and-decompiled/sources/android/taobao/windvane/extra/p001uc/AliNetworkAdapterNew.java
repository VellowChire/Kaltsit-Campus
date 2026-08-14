package android.taobao.windvane.extra.p001uc;

import android.content.Context;
import android.os.SystemClock;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.network.IStageRecorder;
import android.taobao.windvane.export.network.NetworkService;
import android.taobao.windvane.export.network.PrefetchInfo;
import android.taobao.windvane.export.network.RequestCallback;
import android.taobao.windvane.extra.p001uc.interfaces.EventHandler;
import android.taobao.windvane.extra.p001uc.interfaces.INetwork;
import android.taobao.windvane.extra.p001uc.interfaces.IRequest;
import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrFilter;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AliNetworkAdapterNew implements INetwork, InterfaceC0121ID {
    public final AliNetworkAdapter mAliNetworkAdapter;
    public final MtopSsrNetworkAdapter mMtopSsrNetworkAdapter;
    public WVUCWebView mWebView;

    public AliNetworkAdapterNew(Context context, String str, WVUCWebView wVUCWebView) {
        AliNetworkAdapter aliNetworkAdapter = new AliNetworkAdapter(context, str, wVUCWebView);
        this.mAliNetworkAdapter = aliNetworkAdapter;
        MtopSsrNetworkAdapter mtopSsrNetworkAdapter = new MtopSsrNetworkAdapter(aliNetworkAdapter, wVUCWebView);
        this.mMtopSsrNetworkAdapter = mtopSsrNetworkAdapter;
        this.mWebView = wVUCWebView;
        if (!WVCommonConfig.commonConfig.enableMtopSsrRequest || wVUCWebView == null) {
            return;
        }
        mtopSsrNetworkAdapter.setParentId(wVUCWebView.pageTracker.getPageIdentifier());
    }

    public AliNetworkAdapterNew(Context context) {
        AliNetworkAdapter aliNetworkAdapter = new AliNetworkAdapter(context);
        this.mAliNetworkAdapter = aliNetworkAdapter;
        this.mMtopSsrNetworkAdapter = new MtopSsrNetworkAdapter(aliNetworkAdapter, null);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public String getVersion() {
        return this.mAliNetworkAdapter.getVersion();
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        if (WVCommonConfig.commonConfig.enableMtopSsrRequest && SsrFilter.validate(str)) {
            return this.mMtopSsrNetworkAdapter.requestURL(eventHandler, str, str2, z, map, map2, map3, map4, j, i, i2);
        }
        return this.mAliNetworkAdapter.requestURL(eventHandler, str, str2, z, map, map2, map3, map4, j, i, i2);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        if (WVCommonConfig.commonConfig.enableMtopSsrRequest && SsrFilter.validate(str)) {
            return this.mMtopSsrNetworkAdapter.formatRequest(eventHandler, str, str2, z, map, map2, map3, map4, j, i, i2);
        }
        return this.mAliNetworkAdapter.formatRequest(eventHandler, str, str2, z, map, map2, map3, map4, j, i, i2);
    }

    public final boolean consumePrefetchRequest(IRequest iRequest) {
        WVUCWebView wVUCWebView;
        if (iRequest == null || (wVUCWebView = this.mWebView) == null) {
            return false;
        }
        PrefetchInfo prefetchInfo = wVUCWebView.getPrefetchInfo();
        String url = iRequest.getUrl();
        final EventHandler eventHandler = iRequest.getEventHandler();
        RequestCallback requestCallback = new RequestCallback() { // from class: android.taobao.windvane.extra.uc.AliNetworkAdapterNew.1
            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onResponse(int i, Map<String, List<String>> map) {
                if (map != null) {
                    if (map.containsKey("x-protocol")) {
                        List<String> list = map.get("x-protocol");
                        if (list != null && list.size() > 0) {
                            String str = list.get(0);
                            if (!"http".equals(str) && !"https".equals(str)) {
                                eventHandler.status(2, 0, i, "");
                            } else {
                                eventHandler.status(0, 0, i, "");
                            }
                        }
                    } else if (map.containsKey(":status")) {
                        eventHandler.status(2, 0, i, "");
                    } else {
                        eventHandler.status(0, 0, i, "");
                    }
                }
                eventHandler.headers(map);
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onReceiveData(byte[] bArr) {
                eventHandler.data(bArr, bArr.length);
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onError(int i, String str) {
                eventHandler.error(i, str);
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onFinish() {
                eventHandler.endData();
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onCustomCallback(int i, Object... objArr) {
                WVUCWebView wVUCWebView2;
                if (i == 0) {
                    if (objArr == null || objArr.length != 1) {
                        return;
                    }
                    Object obj = objArr[0];
                    WVUCWebView wVUCWebView3 = AliNetworkAdapterNew.this.mWebView;
                    if (!(obj instanceof Integer) || wVUCWebView3 == null) {
                        return;
                    }
                    wVUCWebView3.getWebViewContext().getWebViewPageModel().onPropertyIfAbsent("H5_snapshotMatchType", obj);
                    return;
                }
                if (i == 1) {
                    if (objArr == null || objArr.length != 1) {
                        return;
                    }
                    Object obj2 = objArr[0];
                    WVUCWebView wVUCWebView4 = AliNetworkAdapterNew.this.mWebView;
                    if (!(obj2 instanceof Boolean) || wVUCWebView4 == null) {
                        return;
                    }
                    wVUCWebView4.getWebViewContext().setHitSnapshot(((Boolean) obj2).booleanValue());
                    return;
                }
                if (i == 2 && WVCommonConfig.commonConfig.enableReportFirstChunkTS && (wVUCWebView2 = AliNetworkAdapterNew.this.mWebView) != null) {
                    wVUCWebView2.getWebViewContext().getWebViewPageModel().onStageIfAbsent("H5_firstChunkReceived", SystemClock.uptimeMillis());
                }
            }
        };
        IStageRecorder stageRecorder = getStageRecorder();
        if (prefetchInfo == null || eventHandler == null || TextUtils.isEmpty(url) || !TextUtils.equals(url, prefetchInfo.url) || !NetworkService.consumePrefetchResponse(prefetchInfo.fetchId, requestCallback, stageRecorder)) {
            return NetworkService.consumePrefetchResponseWithUrl(url, requestCallback, stageRecorder);
        }
        return true;
    }

    @NonNull
    public final IStageRecorder getStageRecorder() {
        final WVUCWebView wVUCWebView = this.mWebView;
        return new IStageRecorder() { // from class: android.taobao.windvane.extra.uc.AliNetworkAdapterNew.2
            @Override // android.taobao.windvane.export.network.IStageRecorder
            public void recordStage(String str, long j) {
                WVUCWebView wVUCWebView2 = wVUCWebView;
                if (wVUCWebView2 != null) {
                    wVUCWebView2.getWebViewContext().getWebViewPageModel().onStage(str, j);
                }
            }

            @Override // android.taobao.windvane.export.network.IStageRecorder
            public void recordProperty(String str, String str2) {
                WVUCWebView wVUCWebView2 = wVUCWebView;
                if (wVUCWebView2 != null) {
                    wVUCWebView2.getWebViewContext().getWebViewPageModel().onPropertyIfAbsent(str, str2);
                }
            }
        };
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public boolean sendRequest(IRequest iRequest) {
        if (consumePrefetchRequest(iRequest)) {
            try {
                WVUCWebView wVUCWebView = this.mWebView;
                if (wVUCWebView == null) {
                    return true;
                }
                wVUCWebView.getWebViewContext().getWebViewPageModel().onProperty("documentPrefetchHit", Boolean.TRUE);
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        if (iRequest instanceof MTopSSRRequest) {
            return this.mMtopSsrNetworkAdapter.sendRequest(iRequest);
        }
        return this.mAliNetworkAdapter.sendRequest(iRequest);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public int getNetworkType() {
        return this.mAliNetworkAdapter.getNetworkType();
    }

    public void destoryWebView() {
        this.mAliNetworkAdapter.destoryWebView();
    }

    public void setBizCode(String str) {
        this.mAliNetworkAdapter.setBizCode(str);
    }

    public void setId(InterfaceC0121ID interfaceC0121ID) {
        this.mAliNetworkAdapter.setId(interfaceC0121ID);
    }

    @Override // android.taobao.windvane.p003id.InterfaceC0121ID
    public String getCurId() {
        return this.mAliNetworkAdapter.getCurId();
    }
}
