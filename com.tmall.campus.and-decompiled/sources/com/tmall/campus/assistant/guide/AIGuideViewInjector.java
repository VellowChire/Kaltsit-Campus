package com.tmall.campus.assistant.guide;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.base.utils.PageUtils;
import com.tmall.campus.assistant.settings.AISettingsProvider;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.user.UserCenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIGuideViewInjector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/assistant/guide/AIGuideViewInjector;", "", "", "pageName", "holder", "", "tryInject", "(Ljava/lang/String;Ljava/lang/Object;)V", "Landroid/app/Activity;", "activity", "injectToActivity", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", IAKPopRender.RenderType.FRAGMENT, "ensureGuideViewExits", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "<init>", "()V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIGuideViewInjector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIGuideViewInjector.kt\ncom/tmall/campus/assistant/guide/AIGuideViewInjector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class AIGuideViewInjector {

    @NotNull
    public static final AIGuideViewInjector INSTANCE = new AIGuideViewInjector();

    public final void tryInject(@Nullable String pageName, @Nullable Object holder) {
        if (pageName == null) {
            return;
        }
        if (holder instanceof Activity) {
            if (AISettingsProvider.INSTANCE.isShowGuideView(pageName) && UserCenter.INSTANCE.isLoginSync()) {
                injectToActivity((Activity) holder, pageName);
                return;
            }
            return;
        }
        Fragment fragment = holder instanceof Fragment ? (Fragment) holder : null;
        if (fragment == null) {
            return;
        }
        ensureGuideViewExits(fragment, pageName);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            AIQuickGuideView aIGuideView = PageUtils.INSTANCE.getAIGuideView(activity);
            if (!AISettingsProvider.INSTANCE.isShowGuideView(pageName) || !UserCenter.INSTANCE.isLoginSync()) {
                if (aIGuideView != null) {
                    ViewExtensionsKt.gone(aIGuideView);
                }
            } else {
                if (aIGuideView != null) {
                    aIGuideView.updateFromPage(pageName);
                }
                if (aIGuideView != null) {
                    ViewExtensionsKt.visible(aIGuideView);
                }
            }
        }
    }

    public final void injectToActivity(Activity activity, String pageName) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        if (PageUtils.INSTANCE.getAIGuideView(activity) != null) {
            Logger.d$default(Logger.INSTANCE, "AIMainViewInjector", "guide view exists", null, 4, null);
            return;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AIQuickGuideView aIQuickGuideView = new AIQuickGuideView(pageName, context, null, 0, 12, null);
        viewGroup.addView(aIQuickGuideView, new FrameLayout.LayoutParams(-1, -1));
        activity.getWindow().getDecorView().setTag(R$id.ai_guide_view, aIQuickGuideView);
    }

    public final void ensureGuideViewExits(Fragment fragment, String pageName) {
        FragmentActivity activity;
        FragmentActivity activity2 = fragment.getActivity();
        if ((activity2 != null ? PageUtils.INSTANCE.getAIGuideView(activity2) : null) != null || (activity = fragment.getActivity()) == null) {
            return;
        }
        INSTANCE.injectToActivity(activity, pageName);
    }
}
