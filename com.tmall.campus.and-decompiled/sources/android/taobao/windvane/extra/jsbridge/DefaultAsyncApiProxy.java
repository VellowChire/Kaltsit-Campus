package android.taobao.windvane.extra.jsbridge;

import android.os.Handler;
import android.os.HandlerThread;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.jsbridge.AsyncApiProxy;
import android.util.Log;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DefaultAsyncApiPorxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Landroid/taobao/windvane/extra/jsbridge/DefaultAsyncApiProxy;", "Landroid/taobao/windvane/jsbridge/AsyncApiProxy;", "Ljava/io/Serializable;", "()V", "asyncApiHandler", "Landroid/os/Handler;", "ucWebView", "Landroid/taobao/windvane/extra/uc/WVUCWebView;", "apiCall", "", "call", "Ljava/lang/Runnable;", "injectAsyncApiEvn", "releaseProxy", "setUCWebView", "webViewObject", "", "Companion", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DefaultAsyncApiProxy implements AsyncApiProxy, Serializable {
    private static final Handler apiHandler;
    private static final HandlerThread apiThread;
    private Handler asyncApiHandler = apiHandler;
    private WVUCWebView ucWebView;

    @Override // android.taobao.windvane.jsbridge.AsyncApiProxy
    public void releaseProxy() {
    }

    static {
        HandlerThread handlerThread = new HandlerThread("wvAsyncApiThread");
        handlerThread.start();
        apiThread = handlerThread;
        apiHandler = new Handler(handlerThread.getLooper());
    }

    @Override // android.taobao.windvane.jsbridge.AsyncApiProxy
    public void apiCall(@Nullable Runnable call) {
        Handler handler = this.asyncApiHandler;
        if (call != null) {
            handler.post(call);
        }
    }

    @Override // android.taobao.windvane.jsbridge.AsyncApiProxy
    public void injectAsyncApiEvn() {
        Log.e("DefaultAsyncApiProxy", "enable async api");
        WVUCWebView wVUCWebView = this.ucWebView;
        if (wVUCWebView != null) {
            Intrinsics.checkNotNull(wVUCWebView);
            wVUCWebView.addJavascriptInterface(new CommonAsyncJSAPIBridge(wVUCWebView), "__windvane_async__");
        }
    }

    @Override // android.taobao.windvane.jsbridge.AsyncApiProxy
    public void setUCWebView(@Nullable Object webViewObject) {
        if (webViewObject instanceof WVUCWebView) {
            this.ucWebView = (WVUCWebView) webViewObject;
        }
    }
}
