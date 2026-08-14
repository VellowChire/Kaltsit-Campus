package com.taobao.update.framework;

import com.taobao.update.framework.TaskContext;

/* JADX INFO: loaded from: classes7.dex */
public interface Processor<T extends TaskContext> {
    void execute(T t);
}
