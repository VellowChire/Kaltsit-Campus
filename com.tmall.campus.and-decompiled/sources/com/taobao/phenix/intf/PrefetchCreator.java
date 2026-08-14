package com.taobao.phenix.intf;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.event.PrefetchEvent;
import com.taobao.phenix.strategy.ModuleStrategy;
import com.taobao.tcommon.core.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PrefetchCreator {
    public final PrefetchEvent mPrefetchEvent;
    public final ModuleStrategy mStrategy;
    public List<String> mUrls;

    public PrefetchCreator(ModuleStrategy moduleStrategy, List<String> list) {
        Preconditions.checkNotNull(moduleStrategy, "module strategy for prefetch cannot be null");
        Preconditions.checkArgument(list != null && list.size() > 0, "Urls of prefetch cannot be empty");
        this.mStrategy = moduleStrategy;
        this.mUrls = list;
        PrefetchEvent prefetchEvent = new PrefetchEvent(new ArrayList(), new ArrayList());
        this.mPrefetchEvent = prefetchEvent;
        int size = this.mUrls.size();
        if (size > 100) {
            prefetchEvent.listOfFailed.addAll(this.mUrls.subList(100, size));
            this.mUrls = this.mUrls.subList(0, 100);
            UnitedLog.m78579w("Prefetch", "fetch count exceed MAX_PREFETCH_COUNT_ONCE(%d), slice the part exceeding to list of failed", 100);
        }
        prefetchEvent.totalCount = this.mUrls.size();
    }
}
