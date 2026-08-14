package android.taobao.windvane.extra.p001uc;

import android.content.Context;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.export.webview.ResponseInfo;
import android.taobao.windvane.extra.p001uc.interfaces.EventHandler;
import android.taobao.windvane.extra.p001uc.interfaces.IRequest;
import android.taobao.windvane.thread.WVThreadPool;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import anetwork.channel.IBodyHandler;
import anetwork.channel.Request;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.extension.INetworkHostingService;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes.dex */
public class AliNetworkHostingService extends INetworkHostingService {
    public final AliNetworkDecider mAliDecider = new AliNetworkDecider();
    public final Context mContext;

    public static int convertToOldRequestType(int i) {
        int i2 = 2;
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 6;
        }
        if (i != 6) {
            i2 = 13;
            if (i != 12) {
                if (i != 13) {
                    return i;
                }
                return 14;
            }
        }
        return i2;
    }

    @Override // com.p1574uc.webview.export.extension.INetworkHostingService
    public int type() {
        return 2;
    }

    public AliNetworkHostingService(Context context) {
        this.mContext = context;
    }

    @Override // com.p1574uc.webview.export.extension.INetworkHostingService
    public String version() {
        return "1.0.0.0";
    }

    @Override // com.p1574uc.webview.export.extension.INetworkHostingService
    public INetworkHostingService.ITransaction createTransaction(int i, String str, WebView webView) {
        if (shouldUseTaobaoNetwork(str)) {
            return new NetworkTransaction(webView, i, str);
        }
        return null;
    }

    public final boolean shouldUseTaobaoNetwork(String str) {
        return 2 == this.mAliDecider.chooseNetwork(str);
    }

    public class NetworkTransaction extends INetworkHostingService.ITransaction {
        public AliNetworkAdapterNew mAliNetwork;
        public INetworkHostingService.IDelegate mDelegate;
        public String mMethod;
        public IRequest mRequest;
        public int mRequestFlag;
        public final int mRequestType;
        public INetworkHostingService.IUploadStream mUploadStream;
        public final String mUrl;
        public WVUCWebView mWebView;
        public final Map<String, String> mHeaders = new ConcurrentHashMap();
        public final Map<String, String> mExtraInfo = new ConcurrentHashMap();

        public NetworkTransaction(WebView webView, int i, String str) {
            this.mRequestType = AliNetworkHostingService.convertToOldRequestType(i);
            this.mUrl = str;
            boolean z = i == 0;
            WVUCWebView wVUCWebView = webView instanceof WVUCWebView ? (WVUCWebView) webView : null;
            WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
            if (wVCommonConfigData.enableExportMainFrameResponse) {
                this.mWebView = wVUCWebView;
            }
            if (wVUCWebView != null && z) {
                String str2 = wVUCWebView.overrideBizId;
                AliNetworkAdapterNew aliNetworkAdapterNew = new AliNetworkAdapterNew(AliNetworkHostingService.this.mContext, str2 == null ? wVUCWebView.bizCode : str2, wVUCWebView);
                this.mAliNetwork = aliNetworkAdapterNew;
                aliNetworkAdapterNew.setId(wVUCWebView);
                wVUCWebView.setAliNetwork(this.mAliNetwork);
            } else {
                this.mAliNetwork = wVUCWebView != null ? wVUCWebView.getAliNetwork() : null;
            }
            if (this.mAliNetwork == null) {
                if (wVCommonConfigData.enableFixNetworkForWebView && wVUCWebView != null) {
                    String str3 = wVUCWebView.overrideBizId;
                    AliNetworkAdapterNew aliNetworkAdapterNew2 = new AliNetworkAdapterNew(AliNetworkHostingService.this.mContext, str3 == null ? wVUCWebView.bizCode : str3, wVUCWebView);
                    this.mAliNetwork = aliNetworkAdapterNew2;
                    aliNetworkAdapterNew2.setId(wVUCWebView);
                    wVUCWebView.setAliNetwork(this.mAliNetwork);
                    return;
                }
                this.mAliNetwork = new AliNetworkAdapterNew(AliNetworkHostingService.this.mContext);
            }
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void start() {
            String str;
            INetworkHostingService.IDelegate iDelegate = this.mDelegate;
            if (iDelegate == null) {
                TaoLog.m19e("alinetwork-service", "start failed: delegate is null");
                return;
            }
            EventHandlerAdapter eventHandlerAdapter = AliNetworkHostingService.this.new EventHandlerAdapter(this.mUrl, iDelegate);
            eventHandlerAdapter.setWebView(this.mWebView);
            IRequest request = this.mAliNetwork.formatRequest(eventHandlerAdapter, this.mUrl, this.mMethod, false, this.mHeaders, this.mExtraInfo, null, null, 0L, this.mRequestType, 0);
            eventHandlerAdapter.setRequest(request);
            eventHandlerAdapter.setResourceType(this.mRequestType);
            setupUploadStream(request);
            if (request == null || !this.mAliNetwork.sendRequest(request) || ((str = this.mMethod) != null && str.equalsIgnoreCase("OPTIONS"))) {
                TaoLog.m19e("alinetwork-service", "start failed: send failed req=" + request);
                WVThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.extra.uc.AliNetworkHostingService.NetworkTransaction.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkTransaction.this.mDelegate.onError(-2104, "req send failed");
                    }
                });
                return;
            }
            this.mRequest = request;
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void cancel() {
            IRequest iRequest = this.mRequest;
            if (iRequest != null) {
                iRequest.cancel();
            }
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void setMethod(String str) {
            this.mMethod = str;
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void setHeader(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (this.mHeaders.containsKey(str)) {
                synchronized (this.mHeaders) {
                    str2 = this.mHeaders.get(str) + "; " + str2;
                }
            }
            this.mHeaders.put(str, str2);
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void setExtraInfo(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            this.mExtraInfo.put(str, str2);
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void setRequestFlags(int i) {
            this.mRequestFlag = i;
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void setDelegate(INetworkHostingService.IDelegate iDelegate) {
            this.mDelegate = iDelegate;
        }

        @Override // com.uc.webview.export.extension.INetworkHostingService.ITransaction
        public void setUploadStream(INetworkHostingService.IUploadStream iUploadStream) {
            this.mUploadStream = iUploadStream;
        }

        public final void setupUploadStream(IRequest iRequest) {
            Request aliRequest;
            if (this.mUploadStream == null) {
                return;
            }
            if (iRequest instanceof AliRequestAdapter) {
                aliRequest = ((AliRequestAdapter) iRequest).getAliRequest();
            } else {
                if (iRequest instanceof MTopSSRRequest) {
                    TaoLog.m19e("alinetwork-service", "setupUploadStream: mtop has upload data");
                } else {
                    TaoLog.m19e("alinetwork-service", "setupUploadStream: unsupported request type " + iRequest);
                }
                aliRequest = null;
            }
            if (aliRequest != null) {
                aliRequest.setBodyHandler(AliNetworkHostingService.this.new BodyHandlerAdapter(this.mUploadStream));
            }
        }
    }

    public class BodyHandlerAdapter implements IBodyHandler {
        public boolean mIsCompleted = false;
        public final INetworkHostingService.IUploadStream mOriginalStream;
        public INetworkHostingService.IUploadStream mWorkingStream;

        public BodyHandlerAdapter(INetworkHostingService.IUploadStream iUploadStream) {
            this.mOriginalStream = iUploadStream;
            this.mWorkingStream = iUploadStream;
        }

        @Override // anetwork.channel.IBodyHandler
        public synchronized int read(byte[] bArr) {
            int i;
            try {
                if (this.mWorkingStream == null) {
                    this.mOriginalStream.rewind();
                    this.mWorkingStream = this.mOriginalStream;
                }
                int length = bArr.length;
                if (length >= 4096) {
                    length = 4096;
                }
                byte[] bArr2 = new byte[length];
                i = this.mWorkingStream.read(bArr2);
                if (i == 0) {
                    this.mIsCompleted = true;
                    this.mWorkingStream = null;
                } else if (i > 0) {
                    System.arraycopy(bArr2, 0, bArr, 0, i);
                }
            } catch (Throwable th) {
                TaoLog.m20e("alinetwork-service", "readUploadStream failed", th, new Object[0]);
                return 0;
            }
            return i;
        }

        @Override // anetwork.channel.IBodyHandler
        public boolean isCompleted() {
            boolean z = this.mIsCompleted;
            if (!z) {
                return z;
            }
            this.mIsCompleted = false;
            return true;
        }
    }

    public class EventHandlerAdapter implements EventHandler {
        public final INetworkHostingService.IDelegate mDelegate;
        public IRequest mRequest;
        public int mResourceType;
        public String mStatusLine;
        public final String mUrl;
        public WVUCWebView mWebView;

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public boolean isSynchronous() {
            return false;
        }

        public EventHandlerAdapter(String str, INetworkHostingService.IDelegate iDelegate) {
            this.mUrl = str;
            this.mDelegate = iDelegate;
        }

        public void setWebView(WVUCWebView wVUCWebView) {
            this.mWebView = wVUCWebView;
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void status(int i, int i2, int i3, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("HTTP/");
            sb.append(2 == i ? "2.0" : "1.1");
            sb.append(TextNode.PADDING_TEXT);
            sb.append(i3);
            sb.append(TextNode.PADDING_TEXT);
            sb.append(str);
            this.mStatusLine = sb.toString();
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void headers(Object obj) {
            throw new RuntimeException("UNSUPPORT");
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void headers(Map<String, List<String>> map) {
            WVUCWebView wVUCWebView;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            TaoLog.m17d("alinetwork-service", "[onResponseCode] in. url=" + this.mUrl + ",headers=" + map);
            String str = null;
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getKey().equalsIgnoreCase(HttpHeaderConstant.CONTENT_ENCODING) && entry.getValue() != null && entry.getValue().get(0).equalsIgnoreCase("gzip")) {
                    TaoLog.m17d("alinetwork-service", "[onResponseCode] has gzip header. url=" + this.mUrl);
                } else {
                    for (String str2 : entry.getValue()) {
                        if (entry.getKey() == null) {
                            str = entry.getValue().get(0);
                        } else {
                            arrayList.add(entry.getKey());
                            arrayList2.add(str2);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(str)) {
                this.mStatusLine = str;
            }
            String[] strArr = new String[arrayList.size()];
            String[] strArr2 = new String[arrayList2.size()];
            TaoLog.m17d("alinetwork-service", "[onResponseCode] in2.");
            this.mDelegate.onResponseReceived(this.mStatusLine, (String[]) arrayList.toArray(strArr), (String[]) arrayList2.toArray(strArr2));
            TaoLog.m17d("alinetwork-service", "[onResponseCode] in3.");
            if (WVCommonConfig.commonConfig.enableExportMainFrameResponse && this.mResourceType == 0 && (wVUCWebView = this.mWebView) != null) {
                ResponseInfo responseInfo = new ResponseInfo();
                responseInfo.url = this.mUrl;
                responseInfo.headers = map;
                wVUCWebView.getWebViewContext().setMainFrameResponseInfo(responseInfo);
            }
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void data(byte[] bArr, int i) {
            this.mDelegate.onDataReceived(bArr, i);
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void endData() {
            this.mDelegate.onFinished();
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void error(int i, String str) {
            this.mDelegate.onError(i, str);
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void setRequest(IRequest iRequest) {
            this.mRequest = iRequest;
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public int getResourceType() {
            return this.mResourceType;
        }

        @Override // android.taobao.windvane.extra.p001uc.interfaces.EventHandler
        public void setResourceType(int i) {
            this.mResourceType = i;
        }
    }
}
