package com.alibaba.android.umbrella.link;

import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import com.alibaba.android.umbrella.link.export.UMUserData;
import com.alibaba.android.umbrella.link.util.UMLaunchId;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class UMLinkLogImp implements UMLinkLogInterface {
    private static final String TAG = "umbrella";

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public UMRefContext createLinkId(String str) {
        Log.e(TAG, "createLinkId");
        return new UMRefContext(UMLaunchId.createLinkId(str));
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logSimpleInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4) {
        Log.e(TAG, "logSimpleInfo");
        UMLinkLog.logSimpleInfo(str, str2, str3, str4);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logInfo");
        UMLinkLog.logInfo(str, str2, str3, uMRefContext, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logError(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logError");
        UMLinkLog.logError(str, str2, str3, uMRefContext, str4, str5, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logErrorRawDim(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @NonNull String str4, @NonNull String str5, @Nullable Map<String, Object> map, @Nullable UMUserData uMUserData) {
        UMDimKey uMDimKeyFindDimKey;
        Log.e(TAG, "logErrorRawDim");
        if (map == null || map.isEmpty()) {
            UMLinkLog.logError(str, str2, str3, uMRefContext, str4, str5, null, uMUserData);
            return;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                if (!UMStringUtils.isEmpty(key) && (uMDimKeyFindDimKey = UMDimKey.findDimKey(key)) != null) {
                    map2.put(uMDimKeyFindDimKey, entry.getValue());
                }
            }
        }
        UMLinkLog.logError(str, str2, str3, uMRefContext, str4, str5, map2, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logBegin(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logBegin");
        UMLinkLog.logBegin(str, str2, str3, uMRefContext, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logEnd(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logEnd");
        UMLinkLog.logEnd(str, str2, str3, uMRefContext, str4, str5, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logPageLifecycle(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, int i, int i2, @NonNull String str3, @NonNull String str4, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logPageLifecycle");
        UMLinkLog.logPageLifecycle(str, str2, uMRefContext, String.valueOf(i), String.valueOf(i2), str3, str4, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logPageLifecycle2(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logPageLifecycle2");
        UMLinkLog.logPageLifecycle(str, str2, uMRefContext, str3, str4, str5, str6, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logUIAction(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, int i, @NonNull String str3, @NonNull String str4, @Nullable String str5, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logUIAction");
        UMLinkLog.logUIAction2(str, str2, uMRefContext, String.valueOf(i), "", str3, str4, str5, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logUIAction2(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, int i, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable String str6, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logUIAction2");
        UMLinkLog.logUIAction2(str, str2, uMRefContext, String.valueOf(i), str3, str4, str5, str6, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logMtopReq(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logMtopReq");
        UMLinkLog.logMtopReq(str, str2, uMRefContext, str3, str4, str5, map, uMUserData);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logMtopResponse(@NonNull String str, @NonNull String str2, @Nullable UMRefContext uMRefContext, @NonNull Object obj, @NonNull String str3, @Nullable Map<UMTagKey, String> map, @Nullable UMUserData uMUserData) {
        Log.e(TAG, "logMtopResponse");
        if (obj instanceof MtopResponse) {
            UMLinkLog.logMtopResponse(str, str2, uMRefContext, (MtopResponse) obj, str3, map, uMUserData);
        }
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void commitSuccess(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Log.e(TAG, "commitSuccess");
        UMLinkLog.commitSuccess(str, str2, str3, str4, str5, map);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void commitFailure(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        Log.e(TAG, "commitFailure");
        UMLinkLog.commitFailure(str, str2, str3, str4, str5, map, str6, str7);
    }
}
