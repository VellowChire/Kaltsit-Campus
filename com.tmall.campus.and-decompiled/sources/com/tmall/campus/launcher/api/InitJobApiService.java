package com.tmall.campus.launcher.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.p1499ui.expression.bean.ManifestData;
import com.tmall.campus.utils.bean.ConfigInfo;
import com.tmall.campus.utils.bean.GXZConfigInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitJobApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'J&\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH'J\u0012\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0003H'¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/launcher/api/InitJobApiService;", "", "getConfig", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/utils/bean/ConfigInfo;", "getGxzData", "Lcom/tmall/campus/utils/bean/GXZConfigInfo;", "resourceId", "", "resourceFrameId", "getManifest", "Lcom/tmall/campus/ui/expression/bean/ManifestData;", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface InitJobApiService {
    @API(value = "mtop.tmall.campus.guide.app.common.template.get", version = "1.0")
    @Nullable
    APICall<ConfigInfo> getConfig();

    @API(value = "mtop.tmall.campus.guide.delivering.recall.general.data.query", version = "1.0")
    @Nullable
    APICall<GXZConfigInfo> getGxzData(@Field("resourceId") @NotNull String resourceId, @Field("resourceFrameId") @NotNull String resourceFrameId);

    @API(value = "mtop.tmall.campus.content.sticker.get", version = "1.0")
    @Nullable
    APICall<ManifestData> getManifest();
}
