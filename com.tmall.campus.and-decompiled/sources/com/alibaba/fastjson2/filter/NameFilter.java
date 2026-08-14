package com.alibaba.fastjson2.filter;

/* JADX INFO: loaded from: classes2.dex */
public interface NameFilter extends Filter {
    String process(Object obj, String str, Object obj2);

    static NameFilter compose(final NameFilter nameFilter, final NameFilter nameFilter2) {
        return new NameFilter() { // from class: com.alibaba.fastjson2.filter.NameFilter$$ExternalSyntheticLambda0
            @Override // com.alibaba.fastjson2.filter.NameFilter
            public final String process(Object obj, String str, Object obj2) {
                return NameFilter.lambda$compose$1(this.f$0, nameFilter, obj, str, obj2);
            }
        };
    }

    static /* synthetic */ String lambda$compose$1(NameFilter nameFilter, NameFilter nameFilter2, Object obj, String str, Object obj2) {
        return nameFilter.process(obj, nameFilter2.process(obj, str, obj2), obj2);
    }
}
