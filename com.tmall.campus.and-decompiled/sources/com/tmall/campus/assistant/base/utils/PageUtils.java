package com.tmall.campus.assistant.base.utils;

import android.app.Activity;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.guide.AIQuickGuideView;
import com.tmall.campus.p1499ui.base.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/utils/PageUtils;", "", "()V", "getAIGuideView", "Lcom/tmall/campus/assistant/guide/AIQuickGuideView;", "activity", "Landroid/app/Activity;", "getPageName", "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PageUtils {

    @NotNull
    public static final PageUtils INSTANCE = new PageUtils();

    @Nullable
    public final String getPageName(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity == null) {
            return null;
        }
        String trackPageName = baseActivity.getTrackPageName();
        return trackPageName == null ? baseActivity.getUrl() : trackPageName;
    }

    @Nullable
    public final AIQuickGuideView getAIGuideView(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object tag = activity.getWindow().getDecorView().getTag(R$id.ai_guide_view);
        if (tag instanceof AIQuickGuideView) {
            return (AIQuickGuideView) tag;
        }
        return null;
    }
}
