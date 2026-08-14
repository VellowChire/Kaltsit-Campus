package com.taobao.themis.kernel.utils;

import android.text.TextUtils;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSSessionContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\nJ\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSSessionContext;", "", "", "utdid", "generateSessionId", "(Ljava/lang/String;)Ljava/lang/String;", "url", "addUrlSessionId", "", "clearSessionId", "()V", ChannelProtocol.SessionId, "Ljava/lang/String;", "<init>", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSSessionContext {

    @NotNull
    public static final TMSSessionContext INSTANCE = new TMSSessionContext();

    @NotNull
    public static String sessionId = "";

    @JvmStatic
    @Nullable
    public static final String generateSessionId(@NotNull String utdid) {
        Intrinsics.checkNotNullParameter(utdid, "utdid");
        if (!TextUtils.isEmpty(sessionId)) {
            return sessionId;
        }
        if (TextUtils.isEmpty(utdid)) {
            return "";
        }
        String strStringToMD5 = TMSCommonUtils.stringToMD5(Intrinsics.stringPlus(utdid, Long.valueOf(System.currentTimeMillis())));
        Intrinsics.checkNotNullExpressionValue(strStringToMD5, "stringToMD5(utdid + System.currentTimeMillis())");
        sessionId = strStringToMD5;
        return strStringToMD5;
    }

    @JvmStatic
    @Nullable
    public static final String addUrlSessionId(@Nullable String url) {
        try {
            String strGenerateSessionId = generateSessionId("");
            if (TMSConfigUtils.enableAddSessionId(url) && !TextUtils.isEmpty(strGenerateSessionId)) {
                String string = TMSUrlUtils.parseUrl(url).buildUpon().appendQueryParameter("tms_session_id", sessionId).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "targetUri.buildUpon().ap…ionId).build().toString()");
                TMSLogger.m78603e(ChannelProtocol.SessionId, Intrinsics.stringPlus("newUrl is: ", string));
                return string;
            }
            return url;
        } catch (Exception e) {
            TMSLogger.m78603e("TMSSessionUtils", Intrinsics.stringPlus("addUrlSessionId error: ", e.getMessage()));
            return url;
        }
    }

    @JvmStatic
    public static final void clearSessionId() {
        sessionId = "";
    }
}
