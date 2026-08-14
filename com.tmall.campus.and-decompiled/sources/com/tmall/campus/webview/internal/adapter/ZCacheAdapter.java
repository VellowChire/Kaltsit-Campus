package com.tmall.campus.webview.internal.adapter;

import android.taobao.windvane.export.adapter.IZCacheAdapter;
import com.taobao.zcache.ZCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ZCacheAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/webview/internal/adapter/ZCacheAdapter;", "Landroid/taobao/windvane/export/adapter/IZCacheAdapter;", "()V", "clearResource", "", "url", "", "bizId", "reason", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ZCacheAdapter implements IZCacheAdapter {
    @Override // android.taobao.windvane.export.adapter.IZCacheAdapter
    public void clearResource(@NotNull String url, @NotNull String bizId, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ZCache.clearResource(url, bizId, reason);
    }
}
