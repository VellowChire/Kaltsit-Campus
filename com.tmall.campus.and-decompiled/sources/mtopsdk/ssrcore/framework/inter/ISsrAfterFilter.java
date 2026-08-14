package mtopsdk.ssrcore.framework.inter;

import mtopsdk.framework.filter.IMtopFilter;
import mtopsdk.ssrcore.SsrContext;

/* JADX INFO: loaded from: classes8.dex */
public interface ISsrAfterFilter extends IMtopFilter {
    String doAfter(SsrContext ssrContext);
}
