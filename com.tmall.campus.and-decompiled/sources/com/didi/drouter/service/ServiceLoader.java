package com.didi.drouter.service;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceLoader<T> {
    public final ServiceAgent<T> serviceAgent;

    public ServiceLoader(Class<T> function) {
        this.serviceAgent = new ServiceAgent<>(function);
    }

    @NonNull
    public static <T> ServiceLoader<T> build(Class<T> function) {
        if (function == null) {
            throw new RuntimeException("DRouter function class can't be null");
        }
        return new ServiceLoader<>(function);
    }

    public T getService(Object... parameter) {
        return this.serviceAgent.getService(parameter);
    }

    @NonNull
    public List<T> getAllService(Object... parameter) {
        return this.serviceAgent.getAllService(parameter);
    }
}
