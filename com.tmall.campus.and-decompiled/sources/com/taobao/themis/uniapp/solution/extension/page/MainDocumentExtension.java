package com.taobao.themis.uniapp.solution.extension.page;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.entity.TMSPageParams;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.preload.UniAppDocumentLoadInfo;
import com.taobao.themis.uniapp.solution.UniAppDocumentClient;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainDocumentExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b>\u0010\u001cJK\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u001cJ\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0011J3\u0010*\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%2\u001a\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020(\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00104R\u0016\u00105\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010.R\u0016\u00106\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010.R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0012078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0016078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R8\u0010<\u001a$\u0012\u0004\u0012\u00020%\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020(\u0018\u00010'\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension;", "", "url", "version", "renderer", "", "isPreset", "Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension$RequestCallback;", "callback", "withManifest", "", "request", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension$RequestCallback;Ljava/lang/Boolean;)V", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "loadInfo", "setDocumentLoadInfo", "(Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;)V", "Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension$MainDocumentListener;", "listener", "getDocumentLoadInfoAsync", "(Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension$MainDocumentListener;)V", "Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension$MainDocumentHeaderListener;", "getHeaderResponseAsync", "(Lcom/taobao/themis/kernel/extension/page/IMainDocumentExtension$MainDocumentHeaderListener;)V", "hasRequested", "()Z", "invalid", "()V", "setRenderer", "(Ljava/lang/String;)V", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "onRegister", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "onUnRegister", "handleLoadInfoResponse", "", "code", "", "", ProtocolConst.VAL_POSITION_HEADER, "handleHeaderResponse", "(ILjava/util/Map;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mHasRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient;", "mRequestClient", "Lcom/taobao/themis/uniapp/solution/UniAppDocumentClient;", "mLoadInfo", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "Lcom/taobao/themis/kernel/page/ITMSPage;", "mHasResponded", "mHasHeaderResponded", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mLoadInfoListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mHeaderListeners", "Lkotlin/Pair;", "mHeadersResponse", "Lkotlin/Pair;", "<init>", "Companion", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MainDocumentExtension implements IMainDocumentExtension {

    @Nullable
    public Pair<Integer, ? extends Map<String, List<String>>> mHeadersResponse;

    @Nullable
    public UniAppDocumentLoadInfo mLoadInfo;

    @Nullable
    public ITMSPage page;

    @NotNull
    public final AtomicBoolean mHasRequested = new AtomicBoolean(false);

    @NotNull
    public final UniAppDocumentClient mRequestClient = new UniAppDocumentClient();

    @NotNull
    public AtomicBoolean mHasResponded = new AtomicBoolean(false);

    @NotNull
    public AtomicBoolean mHasHeaderResponded = new AtomicBoolean(false);

    @NotNull
    public final CopyOnWriteArrayList<IMainDocumentExtension.MainDocumentListener> mLoadInfoListeners = new CopyOnWriteArrayList<>();

    @NotNull
    public final CopyOnWriteArrayList<IMainDocumentExtension.MainDocumentHeaderListener> mHeaderListeners = new CopyOnWriteArrayList<>();

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IMainDocumentExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension
    public void request(@Nullable String url, @Nullable String version, @Nullable String renderer, @Nullable Boolean isPreset, @Nullable final IMainDocumentExtension.RequestCallback callback, @Nullable Boolean withManifest) {
        String url2;
        String version2;
        String renderer2;
        TMSInstance iTMSPage;
        TMSMetaInfoWrapper metaInfo;
        AppManifest manifest;
        TMSPageParams pageParams;
        PageModel pageModel;
        TMSPageParams pageParams2;
        PageModel pageModel2;
        TMSPageParams pageParams3;
        PageModel pageModel3;
        if (this.mHasRequested.get()) {
            return;
        }
        Boolean boolValueOf = null;
        if (url == null) {
            ITMSPage iTMSPage2 = this.page;
            url2 = (iTMSPage2 == null || (pageParams3 = iTMSPage2.getPageParams()) == null || (pageModel3 = pageParams3.getPageModel()) == null) ? null : pageModel3.getUrl();
        } else {
            url2 = url;
        }
        if (url2 == null) {
            return;
        }
        if (version == null) {
            ITMSPage iTMSPage3 = this.page;
            version2 = (iTMSPage3 == null || (pageParams2 = iTMSPage3.getPageParams()) == null || (pageModel2 = pageParams2.getPageModel()) == null) ? null : pageModel2.getVersion();
        } else {
            version2 = version;
        }
        if (renderer == null) {
            ITMSPage iTMSPage4 = this.page;
            renderer2 = (iTMSPage4 == null || (pageParams = iTMSPage4.getPageParams()) == null || (pageModel = pageParams.getPageModel()) == null) ? null : pageModel.getRenderer();
        } else {
            renderer2 = renderer;
        }
        this.mHasRequested.set(true);
        UniAppDocumentClient uniAppDocumentClient = this.mRequestClient;
        if (isPreset == null) {
            ITMSPage iTMSPage5 = this.page;
            if (iTMSPage5 != null && (iTMSPage = iTMSPage5.getInstance()) != null && (metaInfo = iTMSPage.getMetaInfo()) != null && (manifest = metaInfo.getManifest()) != null) {
                boolValueOf = Boolean.valueOf(manifest.getPreset());
            }
        } else {
            boolValueOf = isPreset;
        }
        uniAppDocumentClient.request(url2, (20 & 2) != 0 ? null : version2, (20 & 4) != 0 ? null : null, (20 & 8) != 0 ? null : renderer2, (20 & 16) != 0 ? false : false, (20 & 32) != 0 ? false : boolValueOf == null ? false : boolValueOf.booleanValue(), (20 & 64) != 0 ? Boolean.FALSE : withManifest, new UniAppDocumentClient.Callback() { // from class: com.taobao.themis.uniapp.solution.extension.page.MainDocumentExtension.request.1
            @Override // com.taobao.themis.uniapp.solution.UniAppDocumentClient.Callback
            public void onNetworkFinish() {
                UniAppDocumentClient.Callback.DefaultImpls.onNetworkFinish(this);
            }

            @Override // com.taobao.themis.uniapp.solution.UniAppDocumentClient.Callback
            public void onResponse(int i, @Nullable Map<String, List<String>> map) {
                UniAppDocumentClient.Callback.DefaultImpls.onResponse(this, i, map);
            }

            @Override // com.taobao.themis.uniapp.solution.UniAppDocumentClient.Callback
            public void onNetWorkResponse(int code, @Nullable Map<String, List<String>> header) {
                MainDocumentExtension.this.handleHeaderResponse(code, header);
                if (200 > code || code >= 300) {
                    MainDocumentExtension.this.mLoadInfo = new UniAppDocumentLoadInfo();
                }
                IMainDocumentExtension.RequestCallback requestCallback = callback;
                if (requestCallback == null) {
                    return;
                }
                requestCallback.onNetWorkResponse(code, header);
            }

            @Override // com.taobao.themis.uniapp.solution.UniAppDocumentClient.Callback
            public void onError(int code, @Nullable String msg) {
                MainDocumentExtension.this.handleLoadInfoResponse(new UniAppDocumentLoadInfo());
                IMainDocumentExtension.RequestCallback requestCallback = callback;
                if (requestCallback == null) {
                    return;
                }
                requestCallback.onError(code, msg);
            }

            @Override // com.taobao.themis.uniapp.solution.UniAppDocumentClient.Callback
            public void onFinish(@NotNull UniAppDocumentLoadInfo loadInfo) {
                Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
                MainDocumentExtension.this.handleLoadInfoResponse(loadInfo);
                IMainDocumentExtension.RequestCallback requestCallback = callback;
                if (requestCallback == null) {
                    return;
                }
                requestCallback.onFinish(loadInfo);
            }
        });
    }

    public void setDocumentLoadInfo(@NotNull UniAppDocumentLoadInfo loadInfo) {
        Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
        this.mHasRequested.set(true);
        handleLoadInfoResponse(loadInfo);
    }

    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension
    public void getDocumentLoadInfoAsync(@NotNull IMainDocumentExtension.MainDocumentListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mHasResponded.get()) {
            UniAppDocumentLoadInfo uniAppDocumentLoadInfo = this.mLoadInfo;
            Intrinsics.checkNotNull(uniAppDocumentLoadInfo);
            listener.onDocumentLoadInfo(uniAppDocumentLoadInfo);
            return;
        }
        this.mLoadInfoListeners.add(listener);
    }

    public void getHeaderResponseAsync(@NotNull IMainDocumentExtension.MainDocumentHeaderListener listener) {
        Pair<Integer, ? extends Map<String, List<String>>> pair;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mHasHeaderResponded.get() && (pair = this.mHeadersResponse) != null) {
            Intrinsics.checkNotNull(pair);
            int iIntValue = pair.getFirst().intValue();
            Pair<Integer, ? extends Map<String, List<String>>> pair2 = this.mHeadersResponse;
            Intrinsics.checkNotNull(pair2);
            listener.onHeaderResponse(iIntValue, pair2.getSecond());
            return;
        }
        this.mHeaderListeners.add(listener);
    }

    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension
    public boolean hasRequested() {
        return this.mHasRequested.get();
    }

    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension
    public void invalid() {
        if (hasRequested()) {
            this.mRequestClient.invalid();
        }
    }

    public void setRenderer(@NotNull String renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        this.mRequestClient.setRenderer(renderer);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        this.mRequestClient.invalid();
        this.mLoadInfoListeners.clear();
        this.mHeaderListeners.clear();
    }

    public final void handleLoadInfoResponse(UniAppDocumentLoadInfo loadInfo) {
        this.mLoadInfo = loadInfo;
        this.mHasResponded.set(true);
        Iterator<T> it = this.mLoadInfoListeners.iterator();
        while (it.hasNext()) {
            ((IMainDocumentExtension.MainDocumentListener) it.next()).onDocumentLoadInfo(loadInfo);
        }
        this.mLoadInfoListeners.clear();
    }

    public final void handleHeaderResponse(int code, Map<String, List<String>> header) {
        this.mHeadersResponse = new Pair<>(Integer.valueOf(code), header);
        this.mHasHeaderResponded.set(true);
        Iterator<T> it = this.mHeaderListeners.iterator();
        while (it.hasNext()) {
            ((IMainDocumentExtension.MainDocumentHeaderListener) it.next()).onHeaderResponse(code, header);
        }
        this.mHeaderListeners.clear();
    }
}
