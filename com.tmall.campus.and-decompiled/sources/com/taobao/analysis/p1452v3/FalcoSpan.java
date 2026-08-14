package com.taobao.analysis.p1452v3;

import androidx.annotation.NonNull;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.tag.StringTag;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoSpan extends Span {
    public static final StringTag ERROR_CODE = new StringTag("errorCode");

    void cancelDelayFinish();

    FalcoStage customStage(@NonNull String str);

    void finish(String str);

    void releaseLog(String str);

    void setDelayFinishTime(long j);
}
