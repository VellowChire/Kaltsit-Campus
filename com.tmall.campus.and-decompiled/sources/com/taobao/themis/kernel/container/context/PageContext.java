package com.taobao.themis.kernel.container.context;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageContext.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface PageContext {
    @Nullable
    Activity getCurrentActivity();

    @Nullable
    Fragment getCurrentFragment();

    @Nullable
    IPageContainer getPageContainer();

    @Nullable
    ITitleBar getTitleBar();

    /* JADX INFO: compiled from: PageContext.kt */
    public static final class DefaultImpls {
        @Nullable
        public static ITitleBar getTitleBar(@NotNull PageContext pageContext) {
            Intrinsics.checkNotNullParameter(pageContext, "this");
            IPageContainer pageContainer = pageContext.getPageContainer();
            if (pageContainer == null) {
                return null;
            }
            pageContainer.getTitleBar();
            return null;
        }
    }
}
