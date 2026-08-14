package com.taobao.themis.kernel.metaInfo.manifest.request;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.adapter.ITransportAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.network.http.RVHttpRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManifestRequestClient.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ManifestRequestClient {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: ManifestRequestClient.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    @NotNull
    public final Result syncRequestWithUrl(@NotNull String manifestUrl, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(manifestUrl, "manifestUrl");
        return syncRequest(manifestUrl, jSONObject);
    }

    public final Result syncRequest(String str, JSONObject jSONObject) {
        ITransportAdapter iTransportAdapter = (ITransportAdapter) TMSAdapterManager.get(ITransportAdapter.class);
        if (iTransportAdapter == null) {
            TMSLogger.m78603e("ManifestRequestClient", "sendRequest, httpService is null");
            return new Result("TMS_ERR_MT", "httpService is null");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("accept", "application/tms-manifest+json");
        RVHttpRequest rVHttpRequestBuild = RVHttpRequest.newBuilder().url(str).headers(linkedHashMap).method("GET").requestData(null).build();
        Intrinsics.checkNotNullExpressionValue(rVHttpRequestBuild, "newBuilder()\n           …ull)\n            .build()");
        try {
            Result.Companion companion = kotlin.Result.INSTANCE;
            ITransportAdapter.DefaultImpls.httpRequest$default(iTransportAdapter, rVHttpRequestBuild, null, 2, null);
            return new Result("TMS_ERR_MT", "response is null");
        } catch (Throwable th) {
            Result.Companion companion2 = kotlin.Result.INSTANCE;
            Throwable thM87514exceptionOrNullimpl = kotlin.Result.m87514exceptionOrNullimpl(kotlin.Result.m87511constructorimpl(ResultKt.createFailure(th)));
            if (thM87514exceptionOrNullimpl != null) {
                TMSLogger.m78604e("ManifestRequestClient", "request with exception", thM87514exceptionOrNullimpl);
                String message = thM87514exceptionOrNullimpl.getMessage();
                return new Result("TMS_ERR_MT", message != null ? message : "");
            }
            return new Result("", "");
        }
    }

    /* JADX INFO: compiled from: ManifestRequestClient.kt */
    public static final class Result {

        @Nullable
        public String errorCode;

        @Nullable
        public String errorMsg;

        @Nullable
        public Map<String, String> extraParam;

        @Nullable
        public Map<String, String> headers;
        public boolean success;

        @Nullable
        public AppManifest successData;

        public final boolean getSuccess() {
            return this.success;
        }

        @Nullable
        public final AppManifest getSuccessData() {
            return this.successData;
        }

        @Nullable
        public final Map<String, String> getExtraParam() {
            return this.extraParam;
        }

        public Result(@NotNull AppManifest successData, @NotNull Map<String, String> headers, @NotNull Map<String, String> extraParam) {
            Intrinsics.checkNotNullParameter(successData, "successData");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(extraParam, "extraParam");
            this.success = true;
            this.successData = successData;
            this.headers = headers;
            this.extraParam = extraParam;
        }

        public Result(@NotNull String errorCode, @NotNull String errorMsg) {
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.success = false;
            this.errorMsg = errorMsg;
            this.errorCode = errorCode;
        }

        @Nullable
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @Nullable
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        @Nullable
        public final String getErrorCode() {
            return this.errorCode;
        }
    }
}
