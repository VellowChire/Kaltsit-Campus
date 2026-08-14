package com.taobao.themis.kernel.page;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ITMSPageManager.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSPageManager {

    /* JADX INFO: compiled from: ITMSPageManager.kt */
    public interface PageStackStatusCallback {
        void onPageStackEmpty();
    }

    void destroy();

    void exitAllPage();

    int getAlivePageCount();

    @Nullable
    ITMSPage getPageByIndex(int i);

    int getPageIndex(@NotNull ITMSPage iTMSPage);

    @Nullable
    ITMSPage getTopPage();

    boolean popPage(boolean z);

    boolean popTo(int i);

    boolean pushPage(@NotNull ITMSPage iTMSPage);

    boolean replace(@NotNull ITMSPage iTMSPage);

    boolean resetTo(@NotNull ITMSPage iTMSPage);

    /* JADX INFO: compiled from: ITMSPageManager.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean popPage$default(ITMSPageManager iTMSPageManager, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popPage");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            return iTMSPageManager.popPage(z);
        }
    }
}
