package com.kwad.sdk.core.network;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.network.idc.DomainException;
import com.kwad.sdk.core.network.p1122b.C15079c;
import com.kwad.sdk.core.network.p1122b.InterfaceC15078b;
import com.kwad.sdk.core.network.p1123c.C15083b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.p1155ip.direct.C15368a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15599by;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.l */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15096l<R extends InterfaceC15086f, T extends BaseResultData> extends AbstractC15071a<R> {
    public static String HTTP_CODE_ERROR_MSG = "网络错误";
    private static final String TAG = "Networking";

    @Nullable
    private InterfaceC15087g<R, T> mListener = null;
    private final InterfaceC15078b mMonitorRecorder = C15079c.m68598MD();

    public void afterParseData(T t) {
    }

    public boolean enableCrashReport() {
        return true;
    }

    public boolean enableMonitorReport() {
        return true;
    }

    public boolean isPostByJson() {
        return true;
    }

    @NonNull
    public abstract T parseData(String str);

    public void request(@NonNull InterfaceC15087g<R, T> interfaceC15087g) {
        try {
            onRequest(interfaceC15087g);
            fetch();
        } catch (Throwable th) {
            notifyOnErrorListener((InterfaceC15086f) null, C15085e.aTj.errorCode, C15599by.m71284y(th));
            reportSdkCaughtException(th);
        }
    }

    private void onRequest(@NonNull InterfaceC15087g<R, T> interfaceC15087g) {
        this.mMonitorRecorder.mo68584Mw();
        this.mListener = interfaceC15087g;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    public void cancel() {
        super.cancel();
        this.mListener = null;
    }

    private void setMonitorRequestId(@NonNull InterfaceC15086f interfaceC15086f) {
        Map<String, String> header = interfaceC15086f.getHeader();
        if (header != null) {
            String str = header.get(AbstractC15084d.TRACK_ID_KEY);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mMonitorRecorder.mo68594eX(str);
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    @WorkerThread
    public void fetchImpl() {
        R r = null;
        C15081c c15081cDoPost = null;
        try {
            this.mMonitorRecorder.mo68581MA();
            R rCreateRequest = createRequest();
            try {
                notifyOnStartRequest(rCreateRequest);
                this.mMonitorRecorder.mo68590eT(rCreateRequest.getUrl()).mo68591eU(rCreateRequest.getUrl());
                setMonitorRequestId(rCreateRequest);
                if (!C15562aq.isNetworkConnected(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext())) {
                    C15085e c15085e = C15085e.aTc;
                    notifyOnErrorListener(rCreateRequest, c15085e.errorCode, c15085e.msg);
                    this.mMonitorRecorder.mo68595ex(C15085e.aTc.errorCode).mo68592eV(C15085e.aTc.msg);
                } else {
                    try {
                        String url = rCreateRequest.getUrl();
                        AdHttpProxy adHttpProxyM69943EG = C15349h.m69943EG();
                        if (adHttpProxyM69943EG instanceof C15083b) {
                            this.mMonitorRecorder.mo68593eW("ok_http").mo68587Mz();
                        } else {
                            this.mMonitorRecorder.mo68593eW("http").mo68587Mz();
                        }
                        if (isPostByJson()) {
                            c15081cDoPost = adHttpProxyM69943EG.doPost(url, rCreateRequest.getHeader(), rCreateRequest.getBody());
                        } else {
                            c15081cDoPost = adHttpProxyM69943EG.doPost(url, rCreateRequest.getHeader(), rCreateRequest.getBodyMap());
                        }
                        C14994c.m68254i(TAG, "url: " + url + ", response: " + c15081cDoPost);
                    } catch (Exception e) {
                        notifyOnErrorListener(rCreateRequest, C15085e.aTj.errorCode, C15599by.m71284y(e));
                        C14994c.printStackTraceOnly(e);
                        this.mMonitorRecorder.mo68592eV("requestError:" + e.getMessage());
                    }
                    this.mMonitorRecorder.mo68585Mx().mo68586My().mo68589eA(C15368a.getType());
                    try {
                        onResponse(rCreateRequest, c15081cDoPost);
                    } catch (Exception e2) {
                        notifyOnErrorListener(rCreateRequest, C15085e.aTj.errorCode, C15599by.m71284y(e2));
                        this.mMonitorRecorder.mo68592eV("onResponseError:" + e2.getMessage());
                        C14994c.m68256w(TAG, "jky onResponseError: " + rCreateRequest.getUrl());
                        C14994c.printStackTraceOnly(e2);
                    }
                }
            } catch (Throwable th) {
                th = th;
                r = rCreateRequest;
                try {
                    try {
                        this.mMonitorRecorder.mo68592eV("requestError:" + th.getMessage());
                    } catch (Exception unused) {
                    }
                    notifyOnErrorListener(r, C15085e.aTj.errorCode, C15599by.m71284y(th));
                    C14994c.printStackTrace(th);
                    try {
                        if (enableMonitorReport()) {
                            this.mMonitorRecorder.report();
                        }
                    } catch (Exception unused2) {
                    }
                } finally {
                    try {
                        if (enableMonitorReport()) {
                            this.mMonitorRecorder.report();
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    public void onResponse(R r, C15081c c15081c) {
        if (c15081c == null) {
            C15085e c15085e = C15085e.aTc;
            notifyOnErrorListener(r, c15085e.errorCode, c15085e.msg);
            this.mMonitorRecorder.mo68592eV("responseBase is null");
            C14994c.m68249e(TAG, "request responseBase is null");
            return;
        }
        this.mMonitorRecorder.mo68595ex(c15081c.code);
        checkIpDirect(c15081c);
        if (TextUtils.isEmpty(c15081c.aSY) || !c15081c.m68624Mf()) {
            notifyOnErrorListener(r, c15081c, HTTP_CODE_ERROR_MSG);
            this.mMonitorRecorder.mo68592eV("httpCodeError:" + c15081c.code + SymbolExpUtil.SYMBOL_COLON + c15081c.aSY);
            StringBuilder sb = new StringBuilder("request responseBase httpCodeError:");
            sb.append(c15081c.code);
            C14994c.m68256w(TAG, sb.toString());
            return;
        }
        try {
            parseCommonData(r.getUrl(), c15081c.aSY);
            BaseResultData data = parseData(c15081c.aSY);
            afterParseData(data);
            if (c15081c.aSY != null) {
                this.mMonitorRecorder.mo68588aE(r7.length()).mo68582MB().mo68597ez(data.result);
            }
            if (!data.isResultOk()) {
                this.mMonitorRecorder.mo68592eV("serverCodeError:" + data.result + SymbolExpUtil.SYMBOL_COLON + data.errorMsg);
                if (data.notifyFailOnResultError()) {
                    notifyOnErrorListener(r, data.result, data.errorMsg);
                    return;
                }
            }
            if (data.isDataEmpty()) {
                notifyOnErrorListener(r, C15085e.aTe.errorCode, !TextUtils.isEmpty(data.testErrorMsg) ? data.testErrorMsg : C15085e.aTe.msg);
            } else {
                checkAndSetHasData(data);
                notifyOnSuccess(r, data);
            }
        } catch (Exception e) {
            C15085e c15085e2 = C15085e.aTd;
            notifyOnErrorListener(r, c15085e2.errorCode, c15085e2.msg);
            C14994c.printStackTraceOnly(e);
            this.mMonitorRecorder.mo68592eV("parseDataError:" + e.getMessage());
        }
    }

    private void checkIpDirect(C15081c c15081c) {
        InterfaceC15528f interfaceC15528f;
        if (c15081c == null || c15081c.m68624Mf() || (interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)) == null || !C15562aq.isNetworkConnected(interfaceC15528f.getContext())) {
            return;
        }
        C15368a.m70069Rs();
    }

    private void checkAndSetHasData(BaseResultData baseResultData) {
        if (baseResultData.hasData()) {
            this.mMonitorRecorder.mo68596ey(1);
        }
    }

    private void parseCommonData(String str, String str2) {
        try {
            C15101q.m68673Mj().m68674X(str, new JSONObject(str2).optString("requestSessionData"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void notifyOnStartRequest(@NonNull R r) {
        InterfaceC15087g<R, T> interfaceC15087g = this.mListener;
        if (interfaceC15087g == null) {
            return;
        }
        interfaceC15087g.onStartRequest(r);
    }

    private void notifyOnErrorListener(@NonNull R r, C15081c c15081c, String str) {
        String url = r.getUrl();
        DomainException domainException = new DomainException(c15081c.aSW, c15081c.aSX);
        C15090a.m68628Mo().m68648a(url, getHostTypeByUrl(url), domainException);
        notifyOnErrorListener(r, c15081c.code, str);
    }

    private String getHostTypeByUrl(@NonNull String str) {
        if (str.contains("/rest/zt/emoticon/package/list")) {
            return "zt";
        }
        return "api";
    }

    private void notifyOnErrorListener(@NonNull R r, int i, String str) {
        try {
            C15088h.m68625Mg().m68627b(r, i);
        } catch (Throwable th) {
            reportSdkCaughtException(th);
        }
        InterfaceC15087g<R, T> interfaceC15087g = this.mListener;
        if (interfaceC15087g == null) {
            return;
        }
        interfaceC15087g.onError(r, i, str);
        this.mMonitorRecorder.mo68583MC();
    }

    private void reportSdkCaughtException(Throwable th) {
        if (enableCrashReport()) {
            ServiceProvider.reportSdkCaughtException(th);
        } else {
            C14994c.printStackTrace(th);
        }
    }

    private void notifyOnSuccess(@NonNull R r, T t) {
        if (C15090a.m68628Mo().m68644Mq()) {
            String hostTypeByUrl = getHostTypeByUrl(r.getUrl());
            if ("api".equals(hostTypeByUrl)) {
                C15090a.m68628Mo().m68650eN(hostTypeByUrl);
            }
        }
        InterfaceC15087g<R, T> interfaceC15087g = this.mListener;
        if (interfaceC15087g == null) {
            return;
        }
        interfaceC15087g.onSuccess(r, t);
        this.mMonitorRecorder.mo68583MC();
    }
}
