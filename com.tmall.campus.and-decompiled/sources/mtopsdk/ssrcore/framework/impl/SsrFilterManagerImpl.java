package mtopsdk.ssrcore.framework.impl;

import mtopsdk.ssrcore.network.impl.SsrNetworkConverter;

/* JADX INFO: loaded from: classes8.dex */
public class SsrFilterManagerImpl extends AbstractSsrFilterManager {
    public SsrFilterManagerImpl() {
        SsrCheckSessionDuplexFilter ssrCheckSessionDuplexFilter = new SsrCheckSessionDuplexFilter();
        addBefore(new SsrAppConfigBeforeFilter());
        addBefore(ssrCheckSessionDuplexFilter);
        addBefore(new SsrProtocolParamBuilderBeforeFilter(new SsrProtocolParamBuilderImpl()));
        addBefore(new SsrNetworkConvertBeforeFilter(new SsrNetworkConverter()));
        addBefore(new SsrExecuteCallBeforeFilter());
        addAfter(ssrCheckSessionDuplexFilter);
        addAfter(new SsrErrorMappingAfterFilter());
        addAfter(new SsrExecuteCallbackAfterFilter());
    }
}
