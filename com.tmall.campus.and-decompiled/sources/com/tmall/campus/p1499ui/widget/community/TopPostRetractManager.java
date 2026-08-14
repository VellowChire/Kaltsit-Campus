package com.tmall.campus.p1499ui.widget.community;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TopPostRetractManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/TopPostRetractManager;", "", "", "postId", "", "addRetractPost", "(Ljava/lang/String;)V", "", "isRetracted", "(Ljava/lang/String;)Z", "removeRetractPost", "resolvePost", "()V", "Lkotlin/collections/ArrayDeque;", "postArrayDeque", "Lkotlin/collections/ArrayDeque;", "<init>", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TopPostRetractManager {

    @NotNull
    public static final TopPostRetractManager INSTANCE = new TopPostRetractManager();

    @NotNull
    public static final ArrayDeque<String> postArrayDeque = new ArrayDeque<>();

    public final void addRetractPost(@NotNull String postId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        resolvePost();
        ArrayDeque<String> arrayDeque = postArrayDeque;
        if (arrayDeque.contains(postId)) {
            return;
        }
        if (arrayDeque.size() == 100) {
            arrayDeque.removeFirst();
        }
        arrayDeque.addLast(postId);
        KVPreferences.INSTANCE.put("topping_posts", JSON.toJSONString(arrayDeque));
    }

    public final boolean isRetracted(@NotNull String postId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        resolvePost();
        return postArrayDeque.contains(postId);
    }

    public final void resolvePost() {
        try {
            List array = JSON.parseArray((String) KVPreferences.INSTANCE.get("topping_posts", ""), String.class);
            ArrayDeque<String> arrayDeque = postArrayDeque;
            arrayDeque.clear();
            Intrinsics.checkNotNull(array);
            arrayDeque.addAll(array);
        } catch (Exception unused) {
        }
    }

    public final void removeRetractPost(@NotNull String postId) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        resolvePost();
        ArrayDeque<String> arrayDeque = postArrayDeque;
        if (arrayDeque.contains(postId)) {
            arrayDeque.remove(postId);
            KVPreferences.INSTANCE.put("topping_posts", JSON.toJSONString(arrayDeque));
        }
    }
}
