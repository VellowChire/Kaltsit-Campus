package com.tmall.campus.launcher.mtop;

import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.manager.impl.InnerFilterManagerImpl;

/* JADX INFO: loaded from: classes7.dex */
public class BizFilterManager extends InnerFilterManagerImpl {
    public final IAfterFilter finalFilter;
    public final SessionInvalidProcessor processor;

    public BizFilterManager(SessionInvalidProcessor sessionInvalidProcessor) {
        this.beforeFilters.add(0, new MtopApiConfigFilter());
        this.finalFilter = new MtopStatisticsFilter();
        this.processor = sessionInvalidProcessor;
    }

    @Override // mtopsdk.framework.manager.impl.AbstractFilterManager, mtopsdk.framework.manager.FilterManager
    public void callback(String str, MtopContext mtopContext) {
        super.callback(str, mtopContext);
        SessionInvalidProcessor sessionInvalidProcessor = this.processor;
        if (sessionInvalidProcessor != null) {
            sessionInvalidProcessor.processSessionInValid(mtopContext);
        }
        this.finalFilter.doAfter(mtopContext);
    }
}
