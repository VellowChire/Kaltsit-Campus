package com.taobao.themis.uniapp.solution;

import android.taobao.windvane.export.network.IResponseValidator;
import android.taobao.windvane.export.network.NetworkService;
import android.taobao.windvane.export.network.Request;
import android.taobao.windvane.export.network.RequestCallback;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.themis.kernel.adapter.IWeexAdapter;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.preload.UniAppDocumentLoadInfo;
import com.taobao.themis.kernel.utils.TMSAssertUtils;
import com.taobao.themis.uniapp.solution.UniAppDocumentClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UniAppDocumentClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b#\u0010\u0014Jm\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient;", "", "", "url", "version", "", ProtocolConst.VAL_POSITION_HEADER, "renderer", "", "directCallback", "isPreset", "withManifest", "Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient$Callback;", "callback", "", "request", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZZLjava/lang/Boolean;Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient$Callback;)V", "setRenderer", "(Ljava/lang/String;)V", "invalid", "()V", "tryFinishBeforeAllReceive", DAttrConstant.VIEW_EVENT_FINISH, "isStreamType", "Z", "hasInvalid", "hasRequested", "hasFinishCallback", "Ljava/io/ByteArrayOutputStream;", "mDataStream", "Ljava/io/ByteArrayOutputStream;", "Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient$Callback;", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "loadInfo", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "<init>", "Callback", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class UniAppDocumentClient {

    @Nullable
    public Callback callback;
    public boolean hasFinishCallback;
    public boolean hasInvalid;
    public boolean hasRequested;
    public boolean isStreamType;

    @NotNull
    public final UniAppDocumentLoadInfo loadInfo = new UniAppDocumentLoadInfo();

    @Nullable
    public ByteArrayOutputStream mDataStream;

    /* JADX INFO: compiled from: UniAppDocumentClient.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J,\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e\u0018\u00010\rH&J\b\u0010\u000f\u001a\u00020\u0003H\u0016J,\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e\u0018\u00010\rH\u0016¨\u0006\u0011"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient$Callback;", "", MessageID.onError, "", "code", "", "msg", "", DAttrConstant.VIEW_EVENT_FINISH, "loadInfo", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "onNetWorkResponse", ProtocolConst.VAL_POSITION_HEADER, "", "", "onNetworkFinish", "onResponse", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public interface Callback {

        /* JADX INFO: compiled from: UniAppDocumentClient.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
        public static final class DefaultImpls {
            public static void onNetworkFinish(@NotNull Callback callback) {
                Intrinsics.checkNotNullParameter(callback, "this");
            }

            public static void onResponse(@NotNull Callback callback, int i, @Nullable Map<String, List<String>> map) {
                Intrinsics.checkNotNullParameter(callback, "this");
            }
        }

        void onError(int code, @Nullable String msg);

        void onFinish(@NotNull UniAppDocumentLoadInfo loadInfo);

        void onNetWorkResponse(int code, @Nullable Map<String, List<String>> header);

        void onNetworkFinish();

        void onResponse(int code, @Nullable Map<String, List<String>> header);
    }

    public final void request(@NotNull String url, @Nullable final String version, @Nullable Map<String, String> header, @Nullable String renderer, boolean directCallback, boolean isPreset, @Nullable Boolean withManifest, @NotNull final Callback callback) {
        String strStringPlus;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        Map<String, String> mutableMap = header == null ? null : MapsKt__MapsKt.toMutableMap(header);
        if (mutableMap == null) {
            mutableMap = new LinkedHashMap<>();
        }
        if (isPreset) {
            mutableMap.put("x-manifest-preset", "true");
        }
        if (version != null) {
            mutableMap.put("x-page-version", version);
        }
        if (Intrinsics.areEqual(withManifest, Boolean.TRUE)) {
            mutableMap.put("x-wh-extend-fields", "uniapp-rapid-mode=true");
        }
        if (renderer == null || Intrinsics.areEqual(renderer, "weex")) {
            TMSAssertUtils tMSAssertUtils = TMSAssertUtils.INSTANCE;
            IWeexAdapter iWeexAdapter = (IWeexAdapter) TMSAdapterManager.get(IWeexAdapter.class);
            strStringPlus = Intrinsics.stringPlus(iWeexAdapter != null ? iWeexAdapter.getHttpAcceptHeader() : null, SymbolExpUtil.SYMBOL_COMMA);
        } else {
            strStringPlus = "";
        }
        mutableMap.put("Accept", Intrinsics.stringPlus(strStringPlus, "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8"));
        if (Intrinsics.areEqual(renderer, "web")) {
            this.isStreamType = true;
        }
        if (this.hasInvalid) {
            return;
        }
        this.hasRequested = true;
        this.loadInfo.setStreamLoadId(Integer.valueOf(NetworkService.prefetch(new Request.Builder().setUrl(url).setHeaders(mutableMap).setMethod("GET").setResponseValidator(new IResponseValidator() { // from class: com.taobao.themis.uniapp.solution.UniAppDocumentClient$request$request$1
            @Override // android.taobao.windvane.export.network.IResponseValidator
            public final boolean isValid(Map<String, String> map) {
                String str;
                if (version == null || (str = map.get("x-page-version")) == null) {
                    return true;
                }
                return Intrinsics.areEqual(version, str);
            }
        }).build(), new RequestCallback() { // from class: com.taobao.themis.uniapp.solution.UniAppDocumentClient$request$fetchId$1
            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onResponse(int code, @Nullable Map<String, List<String>> header2) {
                super.onResponse(code, header2);
                callback.onResponse(code, header2);
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onNetworkResponse(int code, @Nullable Map<String, List<String>> header2) {
                String lowerCase;
                List<String> value;
                String str;
                super.onNetworkResponse(code, header2);
                if (header2 != null) {
                    UniAppDocumentClient uniAppDocumentClient = this;
                    for (Map.Entry<String, List<String>> entry : header2.entrySet()) {
                        String key = entry.getKey();
                        if (key == null) {
                            lowerCase = null;
                        } else {
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            lowerCase = key.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        }
                        if (Intrinsics.areEqual(lowerCase, "content-type") && (value = entry.getValue()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(value, 0)) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "text/html", false, 2, (Object) null)) {
                            uniAppDocumentClient.isStreamType = true;
                        }
                    }
                }
                callback.onNetWorkResponse(code, header2);
                this.tryFinishBeforeAllReceive();
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onReceiveData(@Nullable byte[] data) throws IOException {
                super.onReceiveData(data);
                if (this.isStreamType || this.hasInvalid) {
                    return;
                }
                if (this.mDataStream == null) {
                    this.mDataStream = new ByteArrayOutputStream();
                }
                ByteArrayOutputStream byteArrayOutputStream = this.mDataStream;
                Intrinsics.checkNotNull(byteArrayOutputStream);
                byteArrayOutputStream.write(data);
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onError(int code, @Nullable String msg) {
                super.onError(code, msg);
                callback.onError(code, msg);
            }

            @Override // android.taobao.windvane.export.network.RequestCallback
            public void onFinish() {
                super.onFinish();
                if (this.mDataStream != null && !this.isStreamType) {
                    UniAppDocumentLoadInfo uniAppDocumentLoadInfo = this.loadInfo;
                    ByteArrayOutputStream byteArrayOutputStream = this.mDataStream;
                    Intrinsics.checkNotNull(byteArrayOutputStream);
                    uniAppDocumentLoadInfo.setLoadData(byteArrayOutputStream.toByteArray());
                }
                UniAppDocumentClient.Callback callback2 = this.callback;
                if (callback2 != null) {
                    callback2.onNetworkFinish();
                }
                this.onFinish();
            }
        })));
        this.loadInfo.setStreamType(this.isStreamType);
        if (directCallback || this.isStreamType) {
            onFinish();
        }
    }

    public final void setRenderer(@NotNull String renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        if (Intrinsics.areEqual("web", renderer)) {
            this.isStreamType = true;
            if (this.hasRequested) {
                tryFinishBeforeAllReceive();
            }
        }
    }

    public final void invalid() {
        this.hasInvalid = true;
        this.loadInfo.setLoadData(null);
        Integer streamLoadId = this.loadInfo.getStreamLoadId();
        if (streamLoadId == null) {
            return;
        }
        NetworkService.remove(streamLoadId.intValue());
    }

    public final void tryFinishBeforeAllReceive() {
        if (this.isStreamType) {
            onFinish();
        }
    }

    public final void onFinish() {
        if (this.hasFinishCallback) {
            return;
        }
        Callback callback = this.callback;
        if (callback != null) {
            callback.onFinish(this.loadInfo);
        }
        this.hasFinishCallback = true;
    }
}
