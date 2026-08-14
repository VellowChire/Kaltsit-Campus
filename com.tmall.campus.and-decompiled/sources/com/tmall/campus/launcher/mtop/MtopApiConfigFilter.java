package com.tmall.campus.launcher.mtop;

import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.tmall.campus.apicenter.MTopApiTimeOutConfig;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.intf.MtopBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MtopApiConfigFilter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0002\u0015\u0016B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002J.\u0010\u000b\u001a(\u0012\f\u0012\n \r*\u0004\u0018\u00010\t0\t\u0018\u0001 \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u00010\t0\t\u0018\u00010\u000e0\fH\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/launcher/mtop/MtopApiConfigFilter;", "Lmtopsdk/framework/filter/IBeforeFilter;", "Lcom/tmall/campus/configcenter/IConfigListener;", "()V", "doBefore", "", "mtopContext", "Lmtopsdk/framework/domain/MtopContext;", "getApiConfig", "Lcom/tmall/campus/launcher/mtop/MtopApiConfigFilter$ApiConfig;", "api", "getApiMtopConfigs", "", "kotlin.jvm.PlatformType", "", "getName", "onConfigChanged", "", WeexContainerFragment.KEY_CONFIG, "value", "transfer2Map", "ApiConfig", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMtopApiConfigFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MtopApiConfigFilter.kt\ncom/tmall/campus/launcher/mtop/MtopApiConfigFilter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1#2:86\n1855#3,2:87\n*S KotlinDebug\n*F\n+ 1 MtopApiConfigFilter.kt\ncom/tmall/campus/launcher/mtop/MtopApiConfigFilter\n*L\n74#1:87,2\n*E\n"})
public final class MtopApiConfigFilter implements IBeforeFilter, IConfigListener {
    public static final int connectTimeOut = ConfigUtils.readIntConfig("config_connect_timeout", 10000);
    public static final int socketTimeOut = ConfigUtils.readIntConfig("config_socket_timeout", 10000);

    @NotNull
    public static final Map<String, ApiConfig> apiConfigMap = new ConcurrentHashMap();

    public MtopApiConfigFilter() {
        Configuration.INSTANCE.observe("api_mtop_configs", this);
        transfer2Map();
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NotNull
    public String getName() {
        return "mtop-biz-config";
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    @NotNull
    public String doBefore(@Nullable MtopContext mtopContext) {
        MtopRequest mtopRequest;
        String apiName = (mtopContext == null || (mtopRequest = mtopContext.mtopRequest) == null) ? null : mtopRequest.getApiName();
        CashierRequestRedirect.process(mtopContext);
        MtopBuilder mtopBuilder = mtopContext != null ? mtopContext.mtopBuilder : null;
        MtopBusiness mtopBusiness = mtopBuilder instanceof MtopBusiness ? (MtopBusiness) mtopBuilder : null;
        if (mtopBusiness != null) {
            mtopBusiness.showLoginUI(false);
        }
        MtopLogger mtopLogger = MtopLogger.INSTANCE;
        mtopLogger.m78657d("MtopApiConfigFilter, api: " + apiName);
        ApiConfig apiConfig = getApiConfig(apiName);
        if (apiConfig != null) {
            mtopLogger.m78657d(apiConfig.toString());
        }
        if (apiConfig != null) {
            int retryTimes = apiConfig.getRetryTimes();
            MtopNetworkProp mtopNetworkProp = mtopContext != null ? mtopContext.property : null;
            if (mtopNetworkProp != null) {
                mtopNetworkProp.retryTimes = retryTimes;
            }
        }
        if (apiConfig != null) {
            int connTimeout = apiConfig.getConnTimeout();
            MtopNetworkProp mtopNetworkProp2 = mtopContext != null ? mtopContext.property : null;
            if (mtopNetworkProp2 != null) {
                mtopNetworkProp2.connTimeout = connTimeout;
            }
        }
        if (apiConfig != null) {
            int socketTimeout = apiConfig.getSocketTimeout();
            MtopNetworkProp mtopNetworkProp3 = mtopContext != null ? mtopContext.property : null;
            if (mtopNetworkProp3 != null) {
                mtopNetworkProp3.socketTimeout = socketTimeout;
            }
        }
        MTopApiTimeOutConfig mTopApiTimeOutConfig = MTopApiTimeOutConfig.INSTANCE;
        if (mTopApiTimeOutConfig.getConfigMap().containsKey(apiName)) {
            MTopApiTimeOutConfig.Config config = mTopApiTimeOutConfig.getConfigMap().get(apiName);
            MtopNetworkProp mtopNetworkProp4 = mtopContext != null ? mtopContext.property : null;
            if (mtopNetworkProp4 != null) {
                mtopNetworkProp4.connTimeout = config != null ? config.getConnectTimeOut() : connectTimeOut;
            }
            MtopNetworkProp mtopNetworkProp5 = mtopContext != null ? mtopContext.property : null;
            if (mtopNetworkProp5 != null) {
                mtopNetworkProp5.socketTimeout = config != null ? config.getSocketTimeOut() : socketTimeOut;
            }
            mtopLogger.m78657d("MtopApiConfigFilter, api: " + apiName + ", config: " + config);
            return FilterResult.CONTINUE;
        }
        return FilterResult.CONTINUE;
    }

    public final ApiConfig getApiConfig(String api) {
        if (api != null) {
            return apiConfigMap.get(api);
        }
        return null;
    }

    /* JADX INFO: compiled from: MtopApiConfigFilter.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/launcher/mtop/MtopApiConfigFilter$ApiConfig;", "", "api", "", "retryTimes", "", "connTimeout", "socketTimeout", "(Ljava/lang/String;III)V", "getApi", "()Ljava/lang/String;", "getConnTimeout", "()I", "getRetryTimes", "getSocketTimeout", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ApiConfig {

        @NotNull
        private final String api;
        private final int connTimeout;
        private final int retryTimes;
        private final int socketTimeout;

        public static /* synthetic */ ApiConfig copy$default(ApiConfig apiConfig, String str, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = apiConfig.api;
            }
            if ((i4 & 2) != 0) {
                i = apiConfig.retryTimes;
            }
            if ((i4 & 4) != 0) {
                i2 = apiConfig.connTimeout;
            }
            if ((i4 & 8) != 0) {
                i3 = apiConfig.socketTimeout;
            }
            return apiConfig.copy(str, i, i2, i3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApi() {
            return this.api;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRetryTimes() {
            return this.retryTimes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getConnTimeout() {
            return this.connTimeout;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSocketTimeout() {
            return this.socketTimeout;
        }

        @NotNull
        public final ApiConfig copy(@NotNull String api, int retryTimes, int connTimeout, int socketTimeout) {
            Intrinsics.checkNotNullParameter(api, "api");
            return new ApiConfig(api, retryTimes, connTimeout, socketTimeout);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApiConfig)) {
                return false;
            }
            ApiConfig apiConfig = (ApiConfig) other;
            return Intrinsics.areEqual(this.api, apiConfig.api) && this.retryTimes == apiConfig.retryTimes && this.connTimeout == apiConfig.connTimeout && this.socketTimeout == apiConfig.socketTimeout;
        }

        public int hashCode() {
            return (((((this.api.hashCode() * 31) + Integer.hashCode(this.retryTimes)) * 31) + Integer.hashCode(this.connTimeout)) * 31) + Integer.hashCode(this.socketTimeout);
        }

        @NotNull
        public String toString() {
            return "ApiConfig(api=" + this.api + ", retryTimes=" + this.retryTimes + ", connTimeout=" + this.connTimeout + ", socketTimeout=" + this.socketTimeout + DinamicTokenizer.TokenRPR;
        }

        public ApiConfig(@NotNull String api, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(api, "api");
            this.api = api;
            this.retryTimes = i;
            this.connTimeout = i2;
            this.socketTimeout = i3;
        }

        public /* synthetic */ ApiConfig(String str, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 10000 : i2, (i4 & 8) != 0 ? 10000 : i3);
        }

        @NotNull
        public final String getApi() {
            return this.api;
        }

        public final int getConnTimeout() {
            return this.connTimeout;
        }

        public final int getRetryTimes() {
            return this.retryTimes;
        }

        public final int getSocketTimeout() {
            return this.socketTimeout;
        }
    }

    public final List<ApiConfig> getApiMtopConfigs() {
        try {
            String stringConfig = ConfigUtils.readStringConfig("api_mtop_configs", "");
            if (stringConfig.length() > 0) {
                return JSON.parseArray(stringConfig, ApiConfig.class);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void transfer2Map() {
        List<ApiConfig> apiMtopConfigs = getApiMtopConfigs();
        if (apiMtopConfigs != null) {
            for (ApiConfig apiConfig : apiMtopConfigs) {
                Map<String, ApiConfig> map = apiConfigMap;
                String api = apiConfig.getApi();
                Intrinsics.checkNotNull(apiConfig);
                map.put(api, apiConfig);
            }
        }
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "api_mtop_configs")) {
            apiConfigMap.clear();
            transfer2Map();
        }
    }
}
