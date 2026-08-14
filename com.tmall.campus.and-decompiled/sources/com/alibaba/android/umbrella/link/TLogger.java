package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.util.UMLinkLogUtils;
import com.taobao.android.AliLogInterface;
import com.taobao.android.AliLogServiceFetcher;
import java.io.Serializable;
import java.util.Map;
import java.util.Random;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes2.dex */
public final class TLogger {
    public static volatile AliLogInterface logService;
    public static final Random random = new Random();

    public static void logTLog(LinkLogEntity linkLogEntity) {
        AliLogInterface aliLogInterface = get();
        if (aliLogInterface == null) {
            return;
        }
        String unifiedString = UMLinkLogUtils.toUnifiedString(buildLinkLogDO(linkLogEntity));
        int iNextInt = random.nextInt(Integer.MAX_VALUE);
        int length = unifiedString.length();
        if (length < 20480) {
            writeTLogChunk(aliLogInterface, linkLogEntity, unifiedString, iNextInt, BiddingConst.ADN_ID.OTHER);
            return;
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 20480;
            writeTLogChunk(aliLogInterface, linkLogEntity, unifiedString.substring(i, Math.min(i3, length)), iNextInt, String.valueOf(i2));
            i2++;
            i = i3;
        }
    }

    public static void writeTLogChunk(@NonNull AliLogInterface aliLogInterface, LinkLogEntity linkLogEntity, String str, int i, String str2) {
        aliLogInterface.loge("umbrella", "umbrella", linkLogEntity.getMainBizName() + "↕︎" + linkLogEntity.getChildBizName() + "↕︎" + linkLogEntity.getFeatureType() + "↕︎" + i + "↕︎" + str2 + "↕︎" + str);
    }

    public static LinkLogTLogDO buildLinkLogDO(LinkLogEntity linkLogEntity) {
        LinkLogTLogDO linkLogTLogDO = new LinkLogTLogDO();
        linkLogTLogDO.umb1 = linkLogEntity.getMainBizName();
        linkLogTLogDO.umb2 = linkLogEntity.getChildBizName();
        linkLogTLogDO.umb3 = linkLogEntity.getLaunchId();
        linkLogTLogDO.umb4 = linkLogEntity.getLinkId();
        linkLogTLogDO.umb5 = linkLogEntity.getPageName();
        linkLogTLogDO.umb6 = linkLogEntity.getThreadId();
        linkLogTLogDO.umb7 = linkLogEntity.getFeatureType();
        linkLogTLogDO.umb8 = linkLogEntity.getErrorCode();
        linkLogTLogDO.umb9 = linkLogEntity.getErrorMsg();
        linkLogTLogDO.umb10 = String.valueOf(linkLogEntity.getLogLevel());
        linkLogTLogDO.umb11 = String.valueOf(linkLogEntity.getLogStage());
        linkLogTLogDO.umb12 = linkLogEntity.getTimestamp();
        linkLogTLogDO.umb20 = linkLogEntity.getExtData() == null ? "" : linkLogEntity.getExtData().getExtMap();
        Map<UMDimKey, Object> dimMap = linkLogEntity.getDimMap();
        if (dimMap == null) {
            return linkLogTLogDO;
        }
        linkLogTLogDO.umb21 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_1));
        linkLogTLogDO.umb22 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_2));
        linkLogTLogDO.umb23 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_3));
        linkLogTLogDO.umb24 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_4));
        linkLogTLogDO.umb25 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_5));
        linkLogTLogDO.umb26 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_6));
        linkLogTLogDO.umb27 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_7));
        linkLogTLogDO.umb28 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_8));
        linkLogTLogDO.umb29 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_9));
        linkLogTLogDO.umb30 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.DIM_10));
        linkLogTLogDO.umb31 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.TAG_1));
        linkLogTLogDO.umb32 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.TAG_2));
        linkLogTLogDO.umb33 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.TAG_3));
        linkLogTLogDO.umb34 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.TAG_4));
        linkLogTLogDO.umb35 = UMLinkLogUtils.toUnifiedString(dimMap.get(UMDimKey.TAG_5));
        return linkLogTLogDO;
    }

    @Nullable
    public static AliLogInterface get() {
        if (logService == null) {
            synchronized (TLogger.class) {
                try {
                    if (logService == null) {
                        logService = AliLogServiceFetcher.getLogService();
                    }
                } finally {
                }
            }
        }
        return logService;
    }

    public static final class LinkLogTLogDO implements Serializable {
        String umb1;
        String umb10;
        String umb11;
        String umb12;
        public String umb13;
        public String umb14;
        public String umb15;
        public String umb16;
        public String umb17;
        public String umb18;
        public String umb19;
        String umb2;
        Object umb20;
        String umb21;
        String umb22;
        String umb23;
        String umb24;
        String umb25;
        String umb26;
        String umb27;
        String umb28;
        String umb29;
        String umb3;
        String umb30;
        String umb31;
        String umb32;
        String umb33;
        String umb34;
        String umb35;
        String umb4;
        String umb5;
        String umb6;
        String umb7;
        String umb8;
        String umb9;

        public static void main(String[] strArr) {
            LinkLogTLogDO linkLogTLogDO = new LinkLogTLogDO();
            linkLogTLogDO.umb1 = "main";
            linkLogTLogDO.umb2 = "child";
        }
    }
}
