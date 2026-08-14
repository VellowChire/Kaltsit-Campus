package mtopsdk.framework.filter;

import mtopsdk.framework.domain.MtopContext;

/* JADX INFO: loaded from: classes8.dex */
public interface IBeforeFilter extends IMtopFilter {
    String doBefore(MtopContext mtopContext);
}
