package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.LinkLogCache;
import com.alibaba.android.umbrella.link.LinkLogWorker;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.util.UMLaunchId;
import com.alibaba.android.umbrella.link.util.UMLinkLogUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LinkLogManager {

    @NonNull
    public final LinkLogSwitcher linkLogSwitcher = new LinkLogSwitcher();
    public final LinkLogWorker linkLogWorker = new LinkLogWorker();
    public final LinkLogCache<LinkLogEntity> linkLogCache = new LinkLogCache<>();

    @NonNull
    public LinkLogSwitcher getLinkLogSwitcher() {
        return this.linkLogSwitcher;
    }

    @Nullable
    public UMRefContext createAndLog(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, int i, @Nullable String str4, @Nullable String str5, @Nullable Map<UMDimKey, Object> map, @Nullable LinkLogExtData linkLogExtData) {
        LinkLogEntity linkLogEntityCreateEntity = createEntity(str, str2, str3, uMRefContext, i, str4, str5, map, linkLogExtData);
        triggerLogEntity(linkLogEntityCreateEntity);
        return linkLogEntityCreateEntity.getRefContext();
    }

    public final LinkLogEntity createEntity(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable UMRefContext uMRefContext, int i, @Nullable String str4, @Nullable String str5, @Nullable Map<UMDimKey, Object> map, @Nullable LinkLogExtData linkLogExtData) {
        LinkLogEntity extData = new LinkLogEntity().setBizName(str, str2).setFeatureType(str3).setLogLevel(!UMStringUtils.isEmpty(str4) ? 1 : 0).setLogStage(i).setErrorCode(str4, str5).setDimMap(map).setExtData(linkLogExtData);
        if (uMRefContext == null) {
            uMRefContext = new UMRefContext(UMLaunchId.createLinkId(""));
        }
        return extData.setRefContext(uMRefContext).setLaunchId(UMLaunchId.getLaunchId()).setPageName(UMLinkLogUtils.getPageName()).setThreadId(UMLinkLogUtils.getThreadId());
    }

    public final void triggerLogEntity(final LinkLogEntity linkLogEntity) {
        if (linkLogEntity.getRefContext() == null) {
            return;
        }
        this.linkLogWorker.runNonBlocking(new LinkLogWorker.SafetyRunnable() { // from class: com.alibaba.android.umbrella.link.LinkLogManager.1
            @Override // com.alibaba.android.umbrella.link.LinkLogWorker.SafetyRunnable
            public void runSafety() {
                TLogger.logTLog(linkLogEntity);
                if (LinkLogManager.this.linkLogSwitcher.isSkipLog(linkLogEntity.getMainBizName(), linkLogEntity.getChildBizName(), linkLogEntity.getFeatureType(), linkLogEntity.getErrorCode())) {
                    return;
                }
                LinkLogManager.this.linkLogCache.add(linkLogEntity);
            }
        });
    }

    public void triggerCommitSuccess(final String str, final String str2, final String str3, final String str4, final String str5, final Map<String, String> map) {
        this.linkLogWorker.runNonBlocking(new LinkLogWorker.SafetyRunnable() { // from class: com.alibaba.android.umbrella.link.LinkLogManager.2
            @Override // com.alibaba.android.umbrella.link.LinkLogWorker.SafetyRunnable
            public void runSafety() {
                if (LinkLogManager.this.linkLogSwitcher.isSkipCommit(str4, str5, str, "")) {
                    return;
                }
                AppMonitorAlarm.commitSuccessStability(str, str2, LinkLogManager.this.replaceTagVersion(str4, str5, str, str3), str4, str5, map);
            }
        });
    }

    public void triggerCommitFailure(@NonNull final String str, @NonNull final String str2, @NonNull final String str3, @NonNull final String str4, @NonNull final String str5, @Nullable final Map<String, String> map, @NonNull final String str6, @NonNull final String str7) {
        this.linkLogWorker.runNonBlocking(new LinkLogWorker.SafetyRunnable() { // from class: com.alibaba.android.umbrella.link.LinkLogManager.3
            @Override // com.alibaba.android.umbrella.link.LinkLogWorker.SafetyRunnable
            public void runSafety() {
                if (!LinkLogManager.this.linkLogSwitcher.isSkipCommit(str4, str5, str, str6)) {
                    AppMonitorAlarm.commitFailureStability(str, str2, LinkLogManager.this.replaceTagVersion(str4, str5, str, str3), str4, str5, map, str6, str7);
                }
                LinkLogManager.this.linkLogCache.consumeAndEraseLocked(new LinkLogCache.LinkLogConsumer<LinkLogEntity>() { // from class: com.alibaba.android.umbrella.link.LinkLogManager.3.1
                    @Override // com.alibaba.android.umbrella.link.LinkLogCache.LinkLogConsumer
                    public void consume(LinkLogEntity linkLogEntity) {
                        AppMonitorLogger.logAppMonitor(linkLogEntity);
                    }
                });
                LinkLogManager.this.linkLogCache.resizeCacheIfNeed(LinkLogManager.this.linkLogSwitcher.getLinkCacheMaxSize());
            }
        });
    }

    public final String replaceTagVersion(String str, String str2, String str3, String str4) {
        return this.linkLogSwitcher.isNeedDoubleCheckCommit(str, str2, str3) ? "umbrella2" : str4;
    }
}
