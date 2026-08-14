package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import com.alibaba.android.umbrella.link.export.UMUserData;
import com.alibaba.android.umbrella.link.util.UMLinkLogUtils;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public final class UMLinkLog {
    public static volatile LinkLogManager linkLogManager;

    public static LinkLogManager getLinkLogManager() {
        if (linkLogManager == null) {
            synchronized (UMLinkLog.class) {
                try {
                    if (linkLogManager == null) {
                        linkLogManager = new LinkLogManager();
                    }
                } finally {
                }
            }
        }
        return linkLogManager;
    }

    public static UMRefContext logSimpleInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, str3)) {
            return null;
        }
        return getLinkLogManager().createAndLog(str, str2, str3, null, 0, null, null, null, LinkLogExtData.fromUserData(UMUserData.fromMsg(str4)));
    }

    public static UMRefContext logInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, str3)) {
            return null;
        }
        return getLinkLogManager().createAndLog(str, str2, str3, uMRefContext, 0, null, null, map, LinkLogExtData.fromUserData(uMUserData));
    }

    public static UMRefContext logError(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, str3)) {
            return null;
        }
        return getLinkLogManager().createAndLog(str, str2, str3, uMRefContext, 0, str4, str5, map, LinkLogExtData.fromUserData(uMUserData));
    }

    public static UMRefContext logBegin(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, str3)) {
            return null;
        }
        return getLinkLogManager().createAndLog(str, str2, str3, uMRefContext, 1, null, null, map, LinkLogExtData.fromUserData(uMUserData));
    }

    public static UMRefContext logEnd(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, str3)) {
            return null;
        }
        return getLinkLogManager().createAndLog(str, str2, str3, uMRefContext, 2, str4, str5, map, LinkLogExtData.fromUserData(uMUserData));
    }

    public static void fillTagToDimMap(@NonNull Map<UMDimKey, Object> map, @Nullable Map<UMTagKey, String> map2) {
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry<UMTagKey, String> entry : map2.entrySet()) {
            map.put(entry.getKey().getDimKey(), entry.getValue());
        }
    }

    public static UMRefContext logPageLifecycle(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, "Page")) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, str3);
        map2.put(UMDimKey.DIM_2, str4);
        fillTagToDimMap(map2, map);
        return getLinkLogManager().createAndLog(str, str2, "Page", uMRefContext, 0, str5, str6, map2, LinkLogExtData.fromUserData(uMUserData));
    }

    @Deprecated
    public static UMRefContext logUIAction(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable String str6, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        return logUIAction2(str, str2, uMRefContext, str3, "", str4, str5, str6, map, uMUserData);
    }

    public static UMRefContext logUIAction2(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable String str7, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, "UIEvent")) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, str3);
        map2.put(UMDimKey.DIM_2, str4);
        map2.put(UMDimKey.DIM_3, str5);
        map2.put(UMDimKey.DIM_4, str6);
        fillTagToDimMap(map2, map);
        return getLinkLogManager().createAndLog(str, str2, "UIEvent", uMRefContext, 0, null, null, map2, LinkLogExtData.fromUserData(uMUserData).putKV("args", str7));
    }

    public static UMRefContext logMtopReq(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, "Mtop")) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, str3);
        map2.put(UMDimKey.DIM_2, str4);
        fillTagToDimMap(map2, map);
        return getLinkLogManager().createAndLog(str, str2, "Mtop", uMRefContext, 1, null, null, map2, LinkLogExtData.fromUserData(uMUserData).putKV("requestParams", str5));
    }

    public static UMRefContext logMtopResponse(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull MtopResponse mtopResponse, @NonNull String str3, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        String retCode;
        String retMsg;
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str, "Mtop") || mtopResponse == null) {
            return null;
        }
        String traceIds = UMLinkLogUtils.getTraceIds(mtopResponse);
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, mtopResponse.getApi());
        map2.put(UMDimKey.DIM_2, mtopResponse.getV());
        map2.put(UMDimKey.DIM_3, UMLinkLogUtils.ensureText(traceIds));
        map2.put(UMDimKey.DIM_4, mtopResponse.getRetCode());
        map2.put(UMDimKey.DIM_5, Integer.valueOf(mtopResponse.getResponseCode()));
        fillTagToDimMap(map2, map);
        if (mtopResponse.isApiSuccess()) {
            retCode = "";
            retMsg = retCode;
        } else {
            retCode = mtopResponse.getRetCode();
            retMsg = mtopResponse.getRetMsg();
        }
        return getLinkLogManager().createAndLog(str, str2, "Mtop", uMRefContext, 2, retCode, retMsg, map2, LinkLogExtData.fromUserData(uMUserData).putKV("responseString", mtopResponse.getDataJsonObject().toString()).putKV("responseHeaders", mtopResponse.getHeaderFields()).putKV("requestParams", str3));
    }

    public static void commitSuccess(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str4, str)) {
            return;
        }
        getLinkLogManager().triggerCommitSuccess(str, str2, str3, str4, str5, map);
    }

    public static void commitFailure(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        if (getLinkLogManager().getLinkLogSwitcher().isSkipAllPoint(str4, str)) {
            return;
        }
        getLinkLogManager().triggerCommitFailure(str, str2, str3, str4, str5, map, str6, str7);
    }
}
