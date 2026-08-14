package io.unicorn.plugin.platformview;

import android.content.Context;
import io.unicorn.plugin.platform.PlatformView;
import io.unicorn.plugin.platform.PlatformViewFactory;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public final class PlatformViewInputFactory extends PlatformViewFactory {
    public static final String INPUT = "input";

    public static void preloadClass() {
    }

    @Override // io.unicorn.plugin.platform.PlatformViewFactory
    public /* bridge */ /* synthetic */ PlatformView create(Context context, int i, String str, HashMap map, HashMap map2, HashSet hashSet) {
        return create(context, i, str, (HashMap<String, String>) map, (HashMap<String, Object>) map2, (HashSet<String>) hashSet);
    }

    @Override // io.unicorn.plugin.platform.PlatformViewFactory
    public PlatformViewInput create(Context context, int i, String str) {
        return new PlatformViewInput(context, i);
    }

    @Override // io.unicorn.plugin.platform.PlatformViewFactory
    public PlatformViewInput create(Context context, int i, String str, HashMap<String, String> map, HashMap<String, Object> map2, HashSet<String> hashSet) {
        return new PlatformViewInput(context, i);
    }

    @Override // io.unicorn.plugin.platform.PlatformViewFactory
    public PlatformViewInput create(Context context, int i) {
        return new PlatformViewInput(context, i);
    }
}
