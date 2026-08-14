package android.taobao.windvane.export.network;

import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.text.TextUtils;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class WebViewRequestInterceptor {

    public static class ResponseBuilder {
        public final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        public boolean done = false;
        public String encoding;
        public String mimeType;

        public ResponseBuilder setMimeType(String str) {
            this.mimeType = str;
            return this;
        }

        public ResponseBuilder setEncoding(String str) {
            this.encoding = str;
            return this;
        }

        public synchronized ResponseBuilder writeBytes(byte[] bArr) {
            if (this.done) {
                return this;
            }
            try {
                this.byteArrayOutputStream.write(bArr);
                return this;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public synchronized WebResourceResponse build() {
            if (this.done) {
                return null;
            }
            this.done = true;
            byte[] byteArray = this.byteArrayOutputStream.toByteArray();
            try {
                this.byteArrayOutputStream.close();
                return new WebResourceResponse(this.mimeType, this.encoding, new ByteArrayInputStream(byteArray, 0, byteArray.length));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if ((webView instanceof WVUCWebView) && webView.getCurrentViewCoreType() != 3 && !TextUtils.isEmpty(str)) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final ResponseBuilder responseBuilder = new ResponseBuilder();
            if (NetworkService.consumePrefetchResponseWithUrl(str, new RequestCallback() { // from class: android.taobao.windvane.export.network.WebViewRequestInterceptor.1
                /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
                
                    r0 = r4[1];
                 */
                @Override // android.taobao.windvane.export.network.RequestCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void onResponse(int i, Map<String, List<String>> map) {
                    String str2;
                    String str3;
                    String key;
                    Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
                    while (true) {
                        str2 = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry<String, List<String>> next = it.next();
                        if (next != null && (key = next.getKey()) != null && key.equalsIgnoreCase("Content-Type")) {
                            List<String> value = next.getValue();
                            if (value == null || value.size() <= 0) {
                                break;
                            }
                            String str4 = value.get(0);
                            if (TextUtils.isEmpty(str4)) {
                                break;
                            }
                            try {
                                String[] strArrSplit = str4.split(";");
                                str3 = strArrSplit[0];
                                int i2 = 1;
                                while (true) {
                                    try {
                                        if (i2 >= strArrSplit.length) {
                                            break;
                                        }
                                        String[] strArrSplit2 = strArrSplit[i2].trim().split("=");
                                        if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            } catch (Exception unused2) {
                                str3 = null;
                            }
                        }
                    }
                    str3 = null;
                    responseBuilder.setEncoding(str2);
                    responseBuilder.setMimeType(str3);
                }

                @Override // android.taobao.windvane.export.network.RequestCallback
                public void onReceiveData(byte[] bArr) {
                    responseBuilder.writeBytes(bArr);
                }

                @Override // android.taobao.windvane.export.network.RequestCallback
                public void onFinish() {
                    countDownLatch.countDown();
                }

                @Override // android.taobao.windvane.export.network.RequestCallback
                public void onError(int i, String str2) {
                    countDownLatch.countDown();
                }
            }, null)) {
                try {
                    boolean zAwait = countDownLatch.await(10L, TimeUnit.SECONDS);
                    WebResourceResponse webResourceResponseBuild = responseBuilder.build();
                    if (zAwait) {
                        return webResourceResponseBuild;
                    }
                    RVLLog.build(RVLLevel.Error, "Themis/Performance/RequestPrefetch").event("interceptTimeout").append("url", str).done();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return null;
    }
}
