package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
enum Functions$ToStringFunction implements Function<Object, String> {
    INSTANCE;

    @Override // com.google.common.base.Function
    public String apply(Object obj) {
        Preconditions.checkNotNull(obj);
        return obj.toString();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Functions.toStringFunction()";
    }
}
