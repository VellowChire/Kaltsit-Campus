package com.google.common.collect;

/* JADX INFO: loaded from: classes4.dex */
class EmptyImmutableListMultimap extends ImmutableListMultimap<Object, Object> {
    static final EmptyImmutableListMultimap INSTANCE = new EmptyImmutableListMultimap();
    private static final long serialVersionUID = 0;

    private EmptyImmutableListMultimap() {
        super(ImmutableMap.m55804of(), 0);
    }

    private Object readResolve() {
        return INSTANCE;
    }
}
