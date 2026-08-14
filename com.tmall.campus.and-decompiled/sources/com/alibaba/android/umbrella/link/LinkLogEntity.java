package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkLogEntity {
    public String mainBizName = "";
    public String childBizName = "";
    public String launchId = "";
    public UMRefContext refContext = null;
    public String pageName = "";
    public String threadId = "";
    public String featureType = "";
    public String errorCode = "";
    public String errorMsg = "";
    public int logLevel = 0;
    public int logStage = 0;
    public Map<UMDimKey, Object> dimMap = null;
    public LinkLogExtData extData = null;
    public String timestamp = String.valueOf(System.currentTimeMillis());

    public String getTimestamp() {
        return this.timestamp;
    }

    @NonNull
    public String getMainBizName() {
        return this.mainBizName;
    }

    @NonNull
    public String getChildBizName() {
        return this.childBizName;
    }

    @NonNull
    public String getLaunchId() {
        return this.launchId;
    }

    @Nullable
    public UMRefContext getRefContext() {
        return this.refContext;
    }

    @NonNull
    public String getLinkId() {
        UMRefContext uMRefContext = this.refContext;
        return uMRefContext == null ? "" : uMRefContext.getLinkId();
    }

    @NonNull
    public String getPageName() {
        return this.pageName;
    }

    @NonNull
    public String getThreadId() {
        return this.threadId;
    }

    @NonNull
    public String getFeatureType() {
        return this.featureType;
    }

    @NonNull
    public String getErrorCode() {
        return this.errorCode;
    }

    @NonNull
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public int getLogLevel() {
        return this.logLevel;
    }

    public int getLogStage() {
        return this.logStage;
    }

    @Nullable
    public Map<UMDimKey, Object> getDimMap() {
        return this.dimMap;
    }

    @Nullable
    public LinkLogExtData getExtData() {
        return this.extData;
    }

    @NonNull
    public LinkLogEntity setBizName(@NonNull String str, @Nullable String str2) {
        if (UMStringUtils.isEmpty(str)) {
            return this;
        }
        this.mainBizName = str;
        if (str2 == null) {
            return this;
        }
        this.childBizName = str2;
        return this;
    }

    @NonNull
    public LinkLogEntity setLaunchId(String str) {
        if (UMStringUtils.isEmpty(str)) {
            return this;
        }
        this.launchId = str;
        return this;
    }

    @NonNull
    public LinkLogEntity setRefContext(@Nullable UMRefContext uMRefContext) {
        if (uMRefContext == null) {
            return this;
        }
        this.refContext = uMRefContext;
        return this;
    }

    @NonNull
    public LinkLogEntity setPageName(String str) {
        if (UMStringUtils.isEmpty(str)) {
            return this;
        }
        this.pageName = str;
        return this;
    }

    @NonNull
    public LinkLogEntity setThreadId(String str) {
        if (UMStringUtils.isEmpty(str)) {
            return this;
        }
        this.threadId = str;
        return this;
    }

    @NonNull
    public LinkLogEntity setFeatureType(String str) {
        if (UMStringUtils.isEmpty(str)) {
            return this;
        }
        this.featureType = str;
        return this;
    }

    @NonNull
    public LinkLogEntity setErrorCode(@Nullable String str, @Nullable String str2) {
        if (UMStringUtils.isEmpty(str)) {
            return this;
        }
        this.errorCode = str;
        if (str2 == null) {
            return this;
        }
        this.errorMsg = str2;
        return this;
    }

    @NonNull
    public LinkLogEntity setLogLevel(int i) {
        this.logLevel = i;
        return this;
    }

    @NonNull
    public LinkLogEntity setLogStage(int i) {
        this.logStage = i;
        return this;
    }

    @NonNull
    public LinkLogEntity setDimMap(@Nullable Map<UMDimKey, Object> map) {
        if (map != null && !map.isEmpty()) {
            this.dimMap = map;
        }
        return this;
    }

    @NonNull
    public LinkLogEntity setExtData(@Nullable LinkLogExtData linkLogExtData) {
        if (linkLogExtData != null && !linkLogExtData.isEmpty()) {
            this.extData = linkLogExtData;
        }
        return this;
    }
}
