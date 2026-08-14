package com.tmall.campus.community.post.adapter;

import com.tmall.campus.community.post.adapter.PostFileAdapter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostFileAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.adapter.PostFileAdapter$ViewHolder", m86453f = "PostFileAdapter.kt", m86454i = {0, 0, 1}, m86455l = {102, 110}, m86456m = "showFile", m86457n = {"this", "str", "this"}, m86458s = {"L$0", "L$1", "L$0"})
public final class PostFileAdapter$ViewHolder$showFile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PostFileAdapter.ViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostFileAdapter$ViewHolder$showFile$1(PostFileAdapter.ViewHolder viewHolder, Continuation<? super PostFileAdapter$ViewHolder$showFile$1> continuation) {
        super(continuation);
        this.this$0 = viewHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.showFile(null, this);
    }
}
