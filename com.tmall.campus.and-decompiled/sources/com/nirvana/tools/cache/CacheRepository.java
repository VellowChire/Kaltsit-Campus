package com.nirvana.tools.cache;

import com.nirvana.tools.cache.RepositoryTemplate;

/* JADX INFO: loaded from: classes6.dex */
public abstract class CacheRepository<T extends RepositoryTemplate> {
    private T mTemplate;

    public CacheRepository(T t) {
        this.mTemplate = t;
    }

    public abstract void clear();

    public T getTemplate() {
        return this.mTemplate;
    }

    public abstract String read();

    public abstract void write(String str);
}
