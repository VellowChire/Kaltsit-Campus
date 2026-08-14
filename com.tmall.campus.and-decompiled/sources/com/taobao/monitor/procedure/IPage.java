package com.taobao.monitor.procedure;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IPage {
    public static final IPage DEFAULT_PAGE = new DefaultPage();

    public interface IFspBackCalculator {
        BackCalculateResult doBackCalculate(IPage iPage);
    }

    public interface PageBeginStandard {
        void onPageClickTime(long j);
    }

    public interface PageDataSetter {
        void addBiz(String str, Map<String, Object> map);

        void addProperty(String str, Object obj);

        void addStatisticListElement(String str, Object obj);

        void onStage(String str, long j);
    }

    public interface PageLifecycleCallback {
        void onPageAppear();

        void onPageCreate(String str, String str2, Map<String, Object> map);

        void onPageDestroy();

        void onPageDisappear();
    }

    public interface PageRenderStandard {
    }

    @NonNull
    PageBeginStandard getPageBeginStandard();

    @NonNull
    PageDataSetter getPageDataSetter();

    @NonNull
    PageLifecycleCallback getPageLifecycleCallback();

    @Nullable
    String getPageName();

    @NonNull
    String getPageSession();

    void setFspBackCalculator(@NonNull View view, @NonNull IFspBackCalculator iFspBackCalculator);
}
