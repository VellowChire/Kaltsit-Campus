package com.tmall.campus.community.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.BitmapUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.bean.WidgetType;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIAssistantWidgetProvider4x2.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J \u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/widget/AIAssistantWidgetProvider4x2;", "Landroid/appwidget/AppWidgetProvider;", "()V", "remoteViews", "Landroid/widget/RemoteViews;", "createViews", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "onDisabled", "onEnabled", "onReceive", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onUpdate", "appWidgetManager", "Landroid/appwidget/AppWidgetManager;", "appWidgetIds", "", "submitRender", "updateClickEvent", "updateDefaultUI", "updateQuestionsUI", "updateWidgetUI", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIAssistantWidgetProvider4x2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIAssistantWidgetProvider4x2.kt\ncom/tmall/campus/community/widget/AIAssistantWidgetProvider4x2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,165:1\n13330#2,2:166\n*S KotlinDebug\n*F\n+ 1 AIAssistantWidgetProvider4x2.kt\ncom/tmall/campus/community/widget/AIAssistantWidgetProvider4x2\n*L\n139#1:166,2\n*E\n"})
public final class AIAssistantWidgetProvider4x2 extends AppWidgetProvider {
    public static final float dp17 = Resource.getDimens(R$dimen.dp_17);

    @Nullable
    public RemoteViews remoteViews;

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(@Nullable Context context) {
        super.onEnabled(context);
        Logger.viewClick$default(Logger.INSTANCE, "page_widget_dispatch", BlockEnum.ASSISTANT_WIDGET_4X2_ADD.getBlock(), null, 4, null);
        WidgetLogger.INSTANCE.report("AIAssistantWidgetProvider4x2", "onEnabled");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(@NotNull Context context, @NotNull AppWidgetManager appWidgetManager, @NotNull int[] appWidgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        WidgetLogger.INSTANCE.report("AIAssistantWidgetProvider4x2", "onUpdate");
        if (appWidgetIds.length == 0) {
            return;
        }
        createViews(context);
        AIAssistantRefreshWorker.INSTANCE.refresh(context, WidgetType.AI_ASSISTANT_MEDIUM);
        updateWidgetUI(context, appWidgetManager, appWidgetIds);
    }

    public final void createViews(Context context) {
        if (this.remoteViews == null) {
            this.remoteViews = new RemoteViews(context.getPackageName(), R$layout.widget_ai_assistant_4x2);
        }
    }

    public final void updateWidgetUI(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        updateDefaultUI(context, appWidgetManager, appWidgetIds);
        updateQuestionsUI(context, appWidgetManager, appWidgetIds);
    }

    public final void updateDefaultUI(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        createViews(context);
        RemoteViews remoteViews = this.remoteViews;
        if (remoteViews != null) {
            boolean zIsSystemDarkMode = AIWidgetManager.INSTANCE.isSystemDarkMode();
            int i = R$id.iv_bg_widget;
            BitmapUtils bitmapUtils = BitmapUtils.INSTANCE;
            int i2 = zIsSystemDarkMode ? R$drawable.bg_ai_assistant_long_dark : R$drawable.bg_ai_assistant_long_light;
            float f = dp17;
            remoteViews.setImageViewBitmap(i, bitmapUtils.getRoundCornerBitmap(context, i2, f));
            remoteViews.setImageViewBitmap(R$id.iv_bg_ai_questions, bitmapUtils.getBottomRoundCornerBitmap(context, zIsSystemDarkMode ? R$drawable.bg_ai_question_long_dark : R$drawable.bg_ai_question_long_light, f));
            remoteViews.setImageViewResource(R$id.iv_widget_logo, zIsSystemDarkMode ? R$drawable.ic_assistant_rectangle_logo_dark : R$drawable.ic_assistant_rectangle_logo_light);
            remoteViews.setImageViewResource(R$id.iv_cross, zIsSystemDarkMode ? R$drawable.ic_widget_cross_dark : R$drawable.ic_widget_cross_light);
            remoteViews.setImageViewResource(R$id.iv_box_line, zIsSystemDarkMode ? R$color.cb_ai_search_line_dark : R$color.color_E1E1E1);
            remoteViews.setImageViewResource(R$id.center_gap_1, zIsSystemDarkMode ? R$color.cb_ai_left_line_dark : R$color.cb_ai_question_gap);
            remoteViews.setImageViewResource(R$id.center_gap_2, zIsSystemDarkMode ? R$color.translate_white_90 : com.tmall.campus.community.R$color.white);
            int i3 = R$id.tv_tmall_campus;
            Resource resource = Resource.INSTANCE;
            remoteViews.setTextColor(i3, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_search_box_dark : R$color.color_BFBFBF));
            remoteViews.setTextColor(R$id.tv_deep_seek, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_search_box_dark : R$color.color_BFBFBF));
            remoteViews.setImageViewResource(R$id.iv_left_star, zIsSystemDarkMode ? R$drawable.ic_question_star_dark : R$drawable.ic_question_star_light);
            remoteViews.setImageViewResource(R$id.iv_right_star, zIsSystemDarkMode ? R$drawable.ic_question_star_dark : R$drawable.ic_question_star_light);
            remoteViews.setTextColor(R$id.tv_left_question, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_question_dark : R$color.ct_ai_question_light));
            remoteViews.setTextColor(R$id.tv_right_question, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_question_dark : R$color.ct_ai_question_light));
            remoteViews.setInt(R$id.rl_search_box, "setBackgroundResource", zIsSystemDarkMode ? R$drawable.bg_ai_search_box_dark : R$drawable.bg_ai_search_box_light);
        }
        submitRender(appWidgetManager, appWidgetIds, this.remoteViews);
    }

    public final void updateQuestionsUI(@NotNull Context context, @NotNull AppWidgetManager appWidgetManager, @NotNull int[] appWidgetIds) {
        Pair<String, String> pairPickTwoQuestionsRandomly;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        if (appWidgetIds.length == 0) {
            return;
        }
        createViews(AppInfo.getAppContext());
        RemoteViews remoteViews = this.remoteViews;
        if (remoteViews != null && (pairPickTwoQuestionsRandomly = AIWidgetManager.INSTANCE.pickTwoQuestionsRandomly()) != null) {
            WidgetLogger.INSTANCE.report("AIAssistantWidgetProvider4x2", pairPickTwoQuestionsRandomly.getFirst(), pairPickTwoQuestionsRandomly.getSecond());
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            kVPreferences.put("first_ai_question", pairPickTwoQuestionsRandomly.getFirst());
            kVPreferences.put("second_ai_question", pairPickTwoQuestionsRandomly.getSecond());
            remoteViews.setTextViewText(R$id.tv_left_question, pairPickTwoQuestionsRandomly.getFirst());
            remoteViews.setTextViewText(R$id.tv_right_question, pairPickTwoQuestionsRandomly.getSecond());
        }
        updateClickEvent(context, appWidgetManager, appWidgetIds);
    }

    public final void updateClickEvent(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        Intent intent = new Intent(context, (Class<?>) WidgetDispatchActivity.class);
        intent.putExtra("route_path", "/web/ai/assistant");
        intent.putExtra("widget_type", "AI_ASSISTANT_MEDIUM");
        PendingIntent activity = PendingIntent.getActivity(context, 40, intent, 201326592);
        RemoteViews remoteViews = this.remoteViews;
        if (remoteViews != null) {
            remoteViews.setOnClickPendingIntent(R$id.rootView, activity);
        }
        Intent intentPutExtra = new Intent(context, (Class<?>) WidgetDispatchActivity.class).putExtra("route_path", "/web/ai/assistant").putExtra("widget_type", "AI_ASSISTANT_MEDIUM");
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        PendingIntent activity2 = PendingIntent.getActivity(context, 41, intentPutExtra, 201326592);
        RemoteViews remoteViews2 = this.remoteViews;
        if (remoteViews2 != null) {
            remoteViews2.setOnClickPendingIntent(R$id.rl_search_box, activity2);
        }
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        Intent intentPutExtra2 = new Intent(context, (Class<?>) WidgetDispatchActivity.class).putExtra("route_path", "/web/ai/assistant").putExtra("question", (String) kVPreferences.get("first_ai_question", "")).putExtra("widget_type", "AI_ASSISTANT_MEDIUM");
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
        PendingIntent activity3 = PendingIntent.getActivity(context, 42, intentPutExtra2, 201326592);
        RemoteViews remoteViews3 = this.remoteViews;
        if (remoteViews3 != null) {
            remoteViews3.setOnClickPendingIntent(R$id.tv_left_question, activity3);
        }
        Intent intentPutExtra3 = new Intent(context, (Class<?>) WidgetDispatchActivity.class).putExtra("route_path", "/web/ai/assistant").putExtra("question", (String) kVPreferences.get("second_ai_question", "")).putExtra("widget_type", "AI_ASSISTANT_MEDIUM");
        Intrinsics.checkNotNullExpressionValue(intentPutExtra3, "putExtra(...)");
        PendingIntent activity4 = PendingIntent.getActivity(context, 43, intentPutExtra3, 201326592);
        RemoteViews remoteViews4 = this.remoteViews;
        if (remoteViews4 != null) {
            remoteViews4.setOnClickPendingIntent(R$id.tv_right_question, activity4);
        }
        appWidgetManager.partiallyUpdateAppWidget(appWidgetIds, this.remoteViews);
    }

    public final void submitRender(AppWidgetManager appWidgetManager, int[] appWidgetIds, RemoteViews remoteViews) {
        WidgetLogger.INSTANCE.report("AIAssistantWidgetProvider4x2", "submitRender");
        if (appWidgetIds.length == 0 || remoteViews == null) {
            return;
        }
        for (int i : appWidgetIds) {
            appWidgetManager.updateAppWidget(i, remoteViews);
        }
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        super.onReceive(context, intent);
        if (context == null) {
            return;
        }
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AIAssistantWidgetProvider4x2.class));
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == 535695098) {
                if (action.equals("com.tmall.campus.community.widget.ACTION_BACKGROUND_UPDATE")) {
                    Intrinsics.checkNotNull(appWidgetManager);
                    Intrinsics.checkNotNull(appWidgetIds);
                    onUpdate(context, appWidgetManager, appWidgetIds);
                    return;
                }
                return;
            }
            if (iHashCode == 979565217 && action.equals("com.tmall.campus.community.widget.ACTION_UI_MODE_CHANGE")) {
                Intrinsics.checkNotNull(appWidgetManager);
                Intrinsics.checkNotNull(appWidgetIds);
                updateDefaultUI(context, appWidgetManager, appWidgetIds);
            }
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(@Nullable Context context) {
        super.onDisabled(context);
        WidgetLogger.INSTANCE.report("AIAssistantWidgetProvider4x2", "onDisabled");
        Logger.viewClick$default(Logger.INSTANCE, "page_widget_dispatch", BlockEnum.ASSISTANT_WIDGET_4X2_REMOVE.getBlock(), null, 4, null);
    }
}
