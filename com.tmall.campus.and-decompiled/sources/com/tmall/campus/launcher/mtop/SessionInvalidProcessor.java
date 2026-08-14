package com.tmall.campus.launcher.mtop;

import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.framework.domain.MtopContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SessionInvalidProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/launcher/mtop/SessionInvalidProcessor;", "", "()V", "processSessionInValid", "", "mtopContext", "Lmtopsdk/framework/domain/MtopContext;", "sendSessionInvalidBroadcast", "api", "", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SessionInvalidProcessor {

    @NotNull
    public static final SessionInvalidProcessor INSTANCE = new SessionInvalidProcessor();

    public final void processSessionInValid(@NotNull MtopContext mtopContext) {
        Intrinsics.checkNotNullParameter(mtopContext, "mtopContext");
        if (mtopContext.mtopResponse.isSessionInvalid()) {
            String apiName = mtopContext.mtopRequest.getApiName();
            Intrinsics.checkNotNullExpressionValue(apiName, "getApiName(...)");
            sendSessionInvalidBroadcast(apiName);
        }
    }

    public final void sendSessionInvalidBroadcast(String api) {
        Intent intent = new Intent("campus.mtop.session.invalid");
        intent.putExtra("api", api);
        LocalBroadcastManager.getInstance(AppInfo.getAppContext()).sendBroadcast(intent);
    }
}
