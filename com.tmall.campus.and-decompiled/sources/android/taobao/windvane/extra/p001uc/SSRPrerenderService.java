package android.taobao.windvane.extra.p001uc;

import android.net.Uri;
import android.os.Handler;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.p001uc.prefetch.ResourcePrefetch;
import android.taobao.windvane.extra.p001uc.prefetch.ResourceRequest;
import android.taobao.windvane.extra.p001uc.prefetch.UCDefaultUserAgent;
import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrAdapter;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class SSRPrerenderService implements IssrService {
    public final IssrService mService;

    public SSRPrerenderService() {
        if (WVCommonConfig.commonConfig.enableFixSSRDowngradeError) {
            this.mService = new DowngradableSSRService();
        } else {
            this.mService = SsrAdapter.getService();
        }
    }

    @Override // com.taobao.mtop.IssrService
    public boolean asyncSend(SsrRequest ssrRequest, final IssrRequestCallback issrRequestCallback, Handler handler) {
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        return this.mService.asyncSend(ssrRequest, new IssrRequestCallback() { // from class: android.taobao.windvane.extra.uc.SSRPrerenderService.1
            @Override // com.taobao.mtop.IssrRequestCallback
            public void onResponse(SsrRequest ssrRequest2, int i, Map<String, List<String>> map) {
                int i2;
                if (map != null) {
                    try {
                        List<String> list = map.get("x-s-prerender-assets-length");
                        if (list != null) {
                            String str = list.get(0);
                            if (!TextUtils.isEmpty(str) && (i2 = Integer.parseInt(str)) >= 0) {
                                atomicInteger.set(i2);
                            }
                        }
                    } catch (Exception unused) {
                        RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRPrerender", "failed to parse x-s-prerender-assets-length");
                    }
                }
                RVLLog.build(RVLLevel.Info, "WindVane/NetworkSSRPrerender").event("response").append("preRenderAssetsLength", Integer.valueOf(atomicInteger.get())).append("isPrerenderRequest", Boolean.valueOf(atomicInteger.get() > 0)).done();
                issrRequestCallback.onResponse(ssrRequest2, i, map);
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onReceiveData(SsrRequest ssrRequest2, byte[] bArr) {
                if (bArr == null) {
                    return;
                }
                if (atomicInteger.get() > 0 && !atomicBoolean.get()) {
                    try {
                        byteArrayOutputStream.write(bArr);
                    } catch (IOException unused) {
                        RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRPrerender", "failed to write bytes");
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                        Charset charset = StandardCharsets.UTF_8;
                        String string = byteArrayOutputStream2.toString(charset.name());
                        if (string.length() >= atomicInteger.get()) {
                            String strSubstring = string.substring(0, atomicInteger.get());
                            SSRPrerenderService.this.prefetchResourceList(ssrRequest2.url, strSubstring);
                            byte[] bytes = strSubstring.getBytes(charset);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (bytes.length < byteArray.length) {
                                issrRequestCallback.onReceiveData(ssrRequest2, Arrays.copyOfRange(byteArray, bytes.length, byteArray.length));
                            }
                            atomicBoolean.set(true);
                            return;
                        }
                        return;
                    } catch (Exception unused2) {
                        RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSRPrerender", "failed to parse resource list.");
                        return;
                    }
                }
                issrRequestCallback.onReceiveData(ssrRequest2, bArr);
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onError(SsrRequest ssrRequest2, SsrResponse ssrResponse) {
                issrRequestCallback.onError(ssrRequest2, ssrResponse);
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onFinish(SsrRequest ssrRequest2) {
                issrRequestCallback.onFinish(ssrRequest2);
            }
        }, handler);
    }

    public final void prefetchResource(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ResourcePrefetch.getInstance().prefetch(new ResourceRequest.Builder().setUrl(str).setMethod("GET").setHeader(RequestParamsUtils.USER_AGENT_KEY, UCDefaultUserAgent.VALUE).build());
    }

    public final void prefetchResourceList(String str, String str2) {
        if (str2 != null) {
            try {
                String[] strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COMMA);
                for (int i = 0; i < strArrSplit.length && i < WVCommonConfig.commonConfig.wvPrerenderResourceLimit; i++) {
                    String str3 = strArrSplit[i];
                    if (str3 != null) {
                        try {
                            Uri uri = Uri.parse(str3);
                            if (uri != null) {
                                if (TextUtils.isEmpty(uri.getScheme())) {
                                    prefetchResource(makeAbsoluteURL(str, str3));
                                } else {
                                    prefetchResource(str3);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static String makeAbsoluteURL(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        Uri uri = Uri.parse(str2);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            return str2;
        }
        if (str == null) {
            return null;
        }
        Uri uri2 = Uri.parse(str);
        if (!TextUtils.isEmpty(uri.getAuthority())) {
            return uri.buildUpon().scheme(uri2.getScheme()).toString();
        }
        if (str2.startsWith("/")) {
            return uri.buildUpon().scheme(uri2.getScheme()).encodedAuthority(uri2.getEncodedAuthority()).toString();
        }
        String encodedPath = uri2.getEncodedPath();
        if (encodedPath != null) {
            encodedPath = encodedPath.substring(0, encodedPath.lastIndexOf(47) + 1);
        }
        return uri.buildUpon().scheme(uri2.getScheme()).encodedAuthority(uri2.getEncodedAuthority()).encodedPath(encodedPath).appendEncodedPath(uri.getEncodedPath()).encodedQuery(uri.getEncodedQuery()).encodedFragment(uri.getEncodedFragment()).toString();
    }
}
