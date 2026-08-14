package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostTypeChangeEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PostTypeChangeEvent;", "", AtomString.ATOM_function, "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getFunction", "()Lkotlin/jvm/functions/Function0;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostTypeChangeEvent {

    @Nullable
    private final Function0<Unit> function;

    public PostTypeChangeEvent(@Nullable Function0<Unit> function0) {
        this.function = function0;
    }

    @Nullable
    public final Function0<Unit> getFunction() {
        return this.function;
    }
}
