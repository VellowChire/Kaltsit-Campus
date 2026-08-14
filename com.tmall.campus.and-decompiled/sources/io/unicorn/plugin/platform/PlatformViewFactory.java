package io.unicorn.plugin.platform;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PlatformViewFactory {
    public static void preloadClass() {
    }

    public PlatformView create(Context context, int i) {
        return null;
    }

    @Deprecated
    public abstract PlatformView create(Context context, int i, String str);

    public abstract PlatformView create(Context context, int i, String str, HashMap<String, String> map, HashMap<String, Object> map2, HashSet<String> hashSet);
}
