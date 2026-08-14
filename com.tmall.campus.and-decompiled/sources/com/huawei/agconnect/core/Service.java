package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
public class Service {

    /* JADX INFO: renamed from: a */
    private Class<?> f52785a;

    /* JADX INFO: renamed from: b */
    private Class<?> f52786b;

    /* JADX INFO: renamed from: c */
    private boolean f52787c;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        Class<?> f52788a;

        /* JADX INFO: renamed from: b */
        Class<?> f52789b;

        /* JADX INFO: renamed from: c */
        private boolean f52790c;

        private Builder(Class<?> cls, Class<?> cls2) {
            if (cls == null) {
                throw new IllegalArgumentException("the interface parameter cannot be NULL");
            }
            if (cls2 == null) {
                throw new IllegalArgumentException("the clazz parameter cannot be NULL");
            }
            if (cls2.isInterface() || !Modifier.isPublic(cls2.getModifiers())) {
                throw new IllegalArgumentException("the clazz parameter must be interface type and public");
            }
            this.f52788a = cls;
            this.f52789b = cls2;
            this.f52790c = cls2.isAnnotationPresent(Singleton.class);
        }

        public Service build() {
            Service service = new Service(this.f52788a, this.f52789b);
            service.f52787c = this.f52790c;
            return service;
        }

        public Builder isSingleton(boolean z) {
            this.f52790c = z;
            return this;
        }
    }

    private Service(Class<?> cls, Class<?> cls2) {
        this.f52785a = cls;
        this.f52786b = cls2;
    }

    public static Builder builder(Class<?> cls) {
        return new Builder(cls, cls);
    }

    public static Builder builder(Class<?> cls, Class<?> cls2) {
        return new Builder(cls, cls2);
    }

    public Class<?> getInterface() {
        return this.f52785a;
    }

    public Class<?> getType() {
        return this.f52786b;
    }

    public boolean isSingleton() {
        return this.f52787c;
    }
}
