package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.WebView;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class INetworkHostingService implements IExtender {

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class IDelegate implements IExtender {
        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public void onDataReceived(byte[] bArr, int i) {
        }

        public void onError(int i, String str) {
        }

        public void onFinished() {
        }

        public void onResponseReceived(String str, String[] strArr, String[] strArr2) {
        }
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class ITransaction implements IExtender {
        public void cancel() {
        }

        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public void setDelegate(IDelegate iDelegate) {
        }

        public void setExtraInfo(String str, String str2) {
        }

        public void setHeader(String str, String str2) {
        }

        public void setMethod(String str) {
        }

        public void setRequestFlags(int i) {
        }

        public void setUploadStream(IUploadStream iUploadStream) {
        }

        public void start() {
        }
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class IUploadStream implements IExtender {

        /* JADX INFO: compiled from: U4Source */
        @Api
        public static class IClient implements IExtender {
            public void OnDestroyed(IUploadStream iUploadStream) {
            }

            public void OnReadCompleted(IUploadStream iUploadStream, int i) {
            }

            public void OnRewindCompleted(IUploadStream iUploadStream, int i) {
            }

            @Override // com.p1574uc.webview.base.IExtender
            public Object invoke(int i, Object[] objArr) {
                return null;
            }
        }

        public void destroy() {
        }

        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public int read(byte[] bArr) {
            return 0;
        }

        public int readAsync(byte[] bArr) {
            return -1;
        }

        public void rewind() {
        }

        public void rewindAsync() {
        }

        public void setStreamClient(IClient iClient) {
        }
    }

    public int RequestPreconnection(int i, String str) {
        return -1;
    }

    @Deprecated
    public ITransaction createTransaction(int i, String str, WebView webView) {
        return null;
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public int type() {
        return 0;
    }

    public String version() {
        return null;
    }

    public ITransaction createTransaction(WebView webView, int i, String str) {
        return createTransaction(i, str, webView);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile INetworkHostingService sInstance;

        public static void set(INetworkHostingService iNetworkHostingService) {
            sInstance = iNetworkHostingService;
            Sdk2CoreHost.impl().setNetworkHostingService(iNetworkHostingService);
        }

        public static INetworkHostingService get() {
            return sInstance;
        }
    }
}
