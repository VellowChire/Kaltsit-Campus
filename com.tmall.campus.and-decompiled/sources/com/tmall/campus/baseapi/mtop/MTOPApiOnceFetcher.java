package com.tmall.campus.baseapi.mtop;

import com.ali.user.mobile.rpc.ApiConstants;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MTOPApiOnceFetcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J]\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher;", "", "", "apiName", "", "requestHeaders", "requestData", "", "responseHeaders", "responseData", "", "process", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "apiFullName", "Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$OnceFetchCallback;", "callback", "registerFetchTargetApiCallback", "(Ljava/lang/String;Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$OnceFetchCallback;)V", "unregisterFetchTargetApiCallback", "(Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$OnceFetchCallback;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "pendingFetchApiCallbackMap", "Ljava/util/concurrent/ConcurrentHashMap;", "callbackMap", "<init>", "()V", "MTOPDetailInfo", "OnceFetchCallback", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MTOPApiOnceFetcher {

    @NotNull
    public static final MTOPApiOnceFetcher INSTANCE = new MTOPApiOnceFetcher();

    @NotNull
    public static final ConcurrentHashMap<String, OnceFetchCallback> pendingFetchApiCallbackMap = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<OnceFetchCallback, String> callbackMap = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MTOPApiOnceFetcher.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$OnceFetchCallback;", "", "onFetched", "", ApiConstants.ApiField.INFO, "Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$MTOPDetailInfo;", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnceFetchCallback {
        void onFetched(@Nullable MTOPDetailInfo info);
    }

    public final void process(@Nullable String apiName, @Nullable Map<String, String> requestHeaders, @Nullable String requestData, @Nullable Map<String, ? extends List<String>> responseHeaders, @Nullable String responseData) {
        Logger.d$default(Logger.INSTANCE, "MTOPApiOnceFetcher", "process: " + apiName, null, 4, null);
        OnceFetchCallback onceFetchCallback = (OnceFetchCallback) TypeIntrinsics.asMutableMap(pendingFetchApiCallbackMap).remove(apiName);
        if (onceFetchCallback == null) {
            return;
        }
        onceFetchCallback.onFetched(new MTOPDetailInfo(apiName, requestHeaders, requestData, responseHeaders, responseData));
        callbackMap.remove(onceFetchCallback);
    }

    public final void registerFetchTargetApiCallback(@NotNull String apiFullName, @NotNull OnceFetchCallback callback) {
        Intrinsics.checkNotNullParameter(apiFullName, "apiFullName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        pendingFetchApiCallbackMap.put(apiFullName, callback);
        callbackMap.put(callback, apiFullName);
    }

    public final void unregisterFetchTargetApiCallback(@NotNull OnceFetchCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strRemove = callbackMap.remove(callback);
        if (strRemove == null || strRemove.length() == 0) {
            return;
        }
        pendingFetchApiCallbackMap.remove(strRemove);
    }

    /* JADX INFO: compiled from: MTOPApiOnceFetcher.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0016\u0018\u00010\u000f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004R+\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0016\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/baseapi/mtop/MTOPApiOnceFetcher$MTOPDetailInfo;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "apiName", "Ljava/lang/String;", "getApiName", "", "requestHeaders", "Ljava/util/Map;", "getRequestHeaders", "()Ljava/util/Map;", "requestBody", "getRequestBody", "", "responseHeaders", "getResponseHeaders", "responseBody", "getResponseBody", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class MTOPDetailInfo {

        @Nullable
        public final String apiName;

        @Nullable
        public final String requestBody;

        @Nullable
        public final Map<String, String> requestHeaders;

        @Nullable
        public final String responseBody;

        @Nullable
        public final Map<String, List<String>> responseHeaders;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MTOPDetailInfo)) {
                return false;
            }
            MTOPDetailInfo mTOPDetailInfo = (MTOPDetailInfo) other;
            return Intrinsics.areEqual(this.apiName, mTOPDetailInfo.apiName) && Intrinsics.areEqual(this.requestHeaders, mTOPDetailInfo.requestHeaders) && Intrinsics.areEqual(this.requestBody, mTOPDetailInfo.requestBody) && Intrinsics.areEqual(this.responseHeaders, mTOPDetailInfo.responseHeaders) && Intrinsics.areEqual(this.responseBody, mTOPDetailInfo.responseBody);
        }

        public int hashCode() {
            String str = this.apiName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Map<String, String> map = this.requestHeaders;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            String str2 = this.requestBody;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, List<String>> map2 = this.responseHeaders;
            int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
            String str3 = this.responseBody;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MTOPDetailInfo(apiName=" + this.apiName + ", requestHeaders=" + this.requestHeaders + ", requestBody=" + this.requestBody + ", responseHeaders=" + this.responseHeaders + ", responseBody=" + this.responseBody + DinamicTokenizer.TokenRPR;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MTOPDetailInfo(@Nullable String str, @Nullable Map<String, String> map, @Nullable String str2, @Nullable Map<String, ? extends List<String>> map2, @Nullable String str3) {
            this.apiName = str;
            this.requestHeaders = map;
            this.requestBody = str2;
            this.responseHeaders = map2;
            this.responseBody = str3;
        }

        @Nullable
        public final String getApiName() {
            return this.apiName;
        }

        @Nullable
        public final Map<String, String> getRequestHeaders() {
            return this.requestHeaders;
        }

        @Nullable
        public final String getRequestBody() {
            return this.requestBody;
        }

        @Nullable
        public final Map<String, List<String>> getResponseHeaders() {
            return this.responseHeaders;
        }

        @Nullable
        public final String getResponseBody() {
            return this.responseBody;
        }
    }
}
