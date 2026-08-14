package com.taobao.themis.kernel.extension.page;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.preload.UniAppDocumentLoadInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMainDocumentExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IMainDocumentExtension extends IPageExtension {

    /* JADX INFO: compiled from: IMainDocumentExtension.kt */
    public interface MainDocumentHeaderListener {
        void onHeaderResponse(int i, @Nullable Map<String, List<String>> map);
    }

    /* JADX INFO: compiled from: IMainDocumentExtension.kt */
    public interface MainDocumentListener {
        void onDocumentLoadInfo(@NotNull UniAppDocumentLoadInfo uniAppDocumentLoadInfo);
    }

    /* JADX INFO: compiled from: IMainDocumentExtension.kt */
    public interface RequestCallback {
        void onError(int i, @Nullable String str);

        void onFinish(@NotNull UniAppDocumentLoadInfo uniAppDocumentLoadInfo);

        void onNetWorkResponse(int i, @Nullable Map<String, List<String>> map);
    }

    void getDocumentLoadInfoAsync(@NotNull MainDocumentListener mainDocumentListener);

    boolean hasRequested();

    void invalid();

    void request(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool, @Nullable RequestCallback requestCallback, @Nullable Boolean bool2);

    /* JADX INFO: compiled from: IMainDocumentExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IMainDocumentExtension iMainDocumentExtension) {
            Intrinsics.checkNotNullParameter(iMainDocumentExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iMainDocumentExtension);
        }

        public static /* synthetic */ void request$default(IMainDocumentExtension iMainDocumentExtension, String str, String str2, String str3, Boolean bool, RequestCallback requestCallback, Boolean bool2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                bool = null;
            }
            if ((i & 16) != 0) {
                requestCallback = null;
            }
            if ((i & 32) != 0) {
                bool2 = null;
            }
            iMainDocumentExtension.request(str, str2, str3, bool, requestCallback, bool2);
        }
    }
}
