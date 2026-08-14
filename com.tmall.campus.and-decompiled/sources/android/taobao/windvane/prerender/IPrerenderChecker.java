package android.taobao.windvane.prerender;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IPrerenderChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m86443d2 = {"Landroid/taobao/windvane/prerender/IPrerenderChecker;", "", "hit", "", "preRenderUrl", "", "pageUrl", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public interface IPrerenderChecker {
    boolean hit(@NotNull String preRenderUrl, @NotNull String pageUrl);
}
