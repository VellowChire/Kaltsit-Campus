package com.tmall.campus.launcher.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.p1499ui.expression.bean.ManifestData;
import com.tmall.campus.utils.bean.ConfigInfo;
import com.tmall.campus.utils.bean.GXZConfigInfo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitJobRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\tJ(\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/launcher/api/InitJobRepository;", "", "()V", "apiService", "Lcom/tmall/campus/launcher/api/InitJobApiService;", "kotlin.jvm.PlatformType", "getConfig", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/utils/bean/ConfigInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGxzData", "Lcom/tmall/campus/utils/bean/GXZConfigInfo;", "resourceId", "", "resourceFrameId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getManifest", "Lcom/tmall/campus/apicenter/APIResponse;", "Lcom/tmall/campus/ui/expression/bean/ManifestData;", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class InitJobRepository {

    @NotNull
    public static final InitJobRepository INSTANCE = new InitJobRepository();
    public static final InitJobApiService apiService = (InitJobApiService) APICenter.get().create(InitJobApiService.class);

    @Nullable
    public final APIResponse<ManifestData> getManifest() {
        APICall<ManifestData> manifest = apiService.getManifest();
        if (manifest != null) {
            return manifest.execute();
        }
        return null;
    }

    @Nullable
    public final Object getConfig(@NotNull Continuation<? super BaseResponse<ConfigInfo>> continuation) {
        APICall<ConfigInfo> config = apiService.getConfig();
        if (config == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(config, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object getGxzData(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseResponse<GXZConfigInfo>> continuation) {
        APICall<GXZConfigInfo> gxzData = apiService.getGxzData(str, str2);
        if (gxzData == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(gxzData, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
