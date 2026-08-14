package com.alibaba.android.bindingx.core;

import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.internal.ExpressionPair;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IEventInterceptor {
    void setInterceptors(@Nullable Map<String, ExpressionPair> map);
}
