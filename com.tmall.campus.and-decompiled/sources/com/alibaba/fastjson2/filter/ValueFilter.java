package com.alibaba.fastjson2.filter;

/* JADX INFO: loaded from: classes2.dex */
public interface ValueFilter extends Filter {
    Object apply(Object obj, String str, Object obj2);

    static ValueFilter compose(final ValueFilter valueFilter, final ValueFilter valueFilter2) {
        return new ValueFilter() { // from class: com.alibaba.fastjson2.filter.ValueFilter$$ExternalSyntheticLambda0
            @Override // com.alibaba.fastjson2.filter.ValueFilter
            public final Object apply(Object obj, String str, Object obj2) {
                return ValueFilter.lambda$compose$0(this.f$0, valueFilter, obj, str, obj2);
            }
        };
    }

    static /* synthetic */ Object lambda$compose$0(ValueFilter valueFilter, ValueFilter valueFilter2, Object obj, String str, Object obj2) {
        return valueFilter.apply(obj, str, valueFilter2.apply(obj, str, obj2));
    }
}
