package com.taobao.themis.kernel.page;

import android.content.Intent;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.taobao.themis.kernel.Node;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.entity.TMSPageParams;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ITMSPage.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSPage extends Node {

    /* JADX INFO: compiled from: ITMSPage.kt */
    public interface LifeCycleListener {

        /* JADX INFO: compiled from: ITMSPage.kt */
        public static final class DefaultImpls {
            public static void onPause(@NotNull LifeCycleListener lifeCycleListener, @NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(lifeCycleListener, "this");
                Intrinsics.checkNotNullParameter(page, "page");
            }

            public static void onResume(@NotNull LifeCycleListener lifeCycleListener, @NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(lifeCycleListener, "this");
                Intrinsics.checkNotNullParameter(page, "page");
            }

            public static void onStart(@NotNull LifeCycleListener lifeCycleListener, @NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(lifeCycleListener, "this");
                Intrinsics.checkNotNullParameter(page, "page");
            }

            public static void onStop(@NotNull LifeCycleListener lifeCycleListener, @NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(lifeCycleListener, "this");
                Intrinsics.checkNotNullParameter(page, "page");
            }

            public static void onViewAppear(@NotNull LifeCycleListener lifeCycleListener, @NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(lifeCycleListener, "this");
                Intrinsics.checkNotNullParameter(page, "page");
            }

            public static void onViewDisappear(@NotNull LifeCycleListener lifeCycleListener, @NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(lifeCycleListener, "this");
                Intrinsics.checkNotNullParameter(page, "page");
            }
        }

        void onPause(@NotNull ITMSPage iTMSPage);

        void onResume(@NotNull ITMSPage iTMSPage);

        void onStart(@NotNull ITMSPage iTMSPage);

        void onStop(@NotNull ITMSPage iTMSPage);

        void onViewAppear(@NotNull ITMSPage iTMSPage);

        void onViewDisappear(@NotNull ITMSPage iTMSPage);
    }

    /* JADX INFO: compiled from: ITMSPage.kt */
    public enum PageStatusEnum {
        INIT,
        ON_START,
        ON_RESUME,
        ON_VIEW_APPEAR,
        ON_VIEW_DISAPPEAR,
        ON_PAUSE,
        ON_STOP,
        DESTROYED
    }

    /* JADX INFO: compiled from: ITMSPage.kt */
    public interface RenderListener {
        void onRenderReady(@NotNull ITMSPage iTMSPage);

        void onRenderSuccess(@NotNull ITMSPage iTMSPage);
    }

    void addLifeCycleListener(@NotNull LifeCycleListener lifeCycleListener);

    void addRenderListener(@NotNull RenderListener renderListener);

    void bindContext(@NotNull PageContext pageContext);

    void destroy();

    @Nullable
    <T> T getExtension(@NotNull Class<T> cls);

    @NotNull
    TMSInstance getInstance();

    @Nullable
    PageContext getPageContext();

    @NotNull
    TMSPageParams getPageParams();

    @NotNull
    String getPageUrl();

    @NotNull
    String getRenderType();

    @Nullable
    View getView();

    void onActivityResult(int i, int i2, @Nullable Intent intent);

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void onViewAppear();

    void onViewDisappear();

    void registerExtension(@NotNull IPageExtension iPageExtension);

    void reload(@Nullable TMSRenderOptions tMSRenderOptions);

    void removeLifeCycleListener(@NotNull LifeCycleListener lifeCycleListener);

    void render();

    @Deprecated(message = "use sendEventToRender")
    void sendEventToRenderOld(@NotNull String str, @Nullable JSON json);

    void unregisterExtension(@NotNull IPageExtension iPageExtension);
}
