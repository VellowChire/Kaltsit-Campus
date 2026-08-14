package com.tmall.campus.community.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.BitmapUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.widget.bean.AIFortuneInfo;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIFortuneWidgetProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/widget/AIFortuneWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "()V", "remoteViews", "Landroid/widget/RemoteViews;", "createViews", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "onDisabled", "onEnabled", "onReceive", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onUpdate", "appWidgetManager", "Landroid/appwidget/AppWidgetManager;", "appWidgetIds", "", "submitRender", "updateClickEvent", "updateDefaultUI", "updateFortuneUI", "updateWidgetUI", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIFortuneWidgetProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIFortuneWidgetProvider.kt\ncom/tmall/campus/community/widget/AIFortuneWidgetProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,146:1\n1855#2,2:147\n1855#2,2:149\n13330#3,2:151\n*S KotlinDebug\n*F\n+ 1 AIFortuneWidgetProvider.kt\ncom/tmall/campus/community/widget/AIFortuneWidgetProvider\n*L\n92#1:147,2\n97#1:149,2\n120#1:151,2\n*E\n"})
public final class AIFortuneWidgetProvider extends AppWidgetProvider {

    @Nullable
    public RemoteViews remoteViews;

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(@Nullable Context context) {
        WidgetLogger.INSTANCE.report("AIFortuneWidgetProvider", "onEnabled");
        Logger.viewClick$default(Logger.INSTANCE, "page_widget_dispatch", BlockEnum.FORTUNE_TELLING_WIDGET_ADD.getBlock(), null, 4, null);
        super.onEnabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(@NotNull Context context, @NotNull AppWidgetManager appWidgetManager, @NotNull int[] appWidgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        WidgetLogger.INSTANCE.report("AIFortuneWidgetProvider", "onUpdate");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        if (appWidgetIds.length == 0) {
            return;
        }
        createViews(context);
        AIFortuneRefreshHelper.INSTANCE.refresh(context);
        updateWidgetUI(context, appWidgetManager, appWidgetIds);
    }

    public final void createViews(Context context) {
        if (context != null && this.remoteViews == null) {
            this.remoteViews = new RemoteViews(context.getPackageName(), R$layout.widget_ai_fortune_telling);
        }
    }

    public final void updateWidgetUI(@NotNull Context context, @NotNull AppWidgetManager appWidgetManager, @NotNull int[] appWidgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        updateDefaultUI(context, appWidgetManager, appWidgetIds);
        updateClickEvent(context, appWidgetManager, appWidgetIds);
        updateFortuneUI(context, appWidgetManager, appWidgetIds);
    }

    public final void updateDefaultUI(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        createViews(context);
        AIWidgetManager aIWidgetManager = AIWidgetManager.INSTANCE;
        boolean zIsSystemDarkMode = aIWidgetManager.isSystemDarkMode();
        RemoteViews remoteViews = this.remoteViews;
        if (remoteViews != null) {
            remoteViews.setImageViewBitmap(R$id.iv_bg_widget, BitmapUtils.INSTANCE.getRoundCornerBitmap(context, zIsSystemDarkMode ? R$drawable.bg_ai_fortune_dark : R$drawable.bg_ai_fortune_light, aIWidgetManager.getDp17()));
            int i = R$id.tv_lunar_date;
            Resource resource = Resource.INSTANCE;
            remoteViews.setTextColor(i, resource.getColor(zIsSystemDarkMode ? R$color.cb_ai_fortune_unlock_dark : com.tmall.campus.community.R$color.white));
            remoteViews.setTextColor(R$id.tv_default_title, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_fortune_title_dark : R$color.ct_ai_fortune_title_light));
            remoteViews.setTextColor(R$id.tv_fetch_fortune, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_fortune_unlock_dark : R$color.ct_ai_fortune_unlock_light));
            remoteViews.setTextColor(R$id.tv_suit, resource.getColor(zIsSystemDarkMode ? R$color.ct_ai_fortune_title_dark : R$color.ct_fortune_suit_light));
            remoteViews.setTextColor(R$id.tv_taboo, resource.getColor(zIsSystemDarkMode ? R$color.ct_fortune_taboo_dark : R$color.ct_fortune_taboo_light));
            remoteViews.setTextColor(R$id.tv_suit_content, resource.getColor(zIsSystemDarkMode ? R$color.ct_suit_content_dark : R$color.ct_suit_content_light));
            remoteViews.setTextColor(R$id.tv_taboo_content, resource.getColor(zIsSystemDarkMode ? R$color.ct_taboo_content_dark : R$color.ct_taboo_content_light));
            remoteViews.setInt(R$id.tv_fetch_fortune, "setBackgroundResource", zIsSystemDarkMode ? R$drawable.bg_unlock_fortune_dark : R$drawable.bg_unlock_fortune_light);
            remoteViews.setInt(R$id.ll_fortune_data, "setBackgroundResource", zIsSystemDarkMode ? R$drawable.bg_dark_fortune_data : R$drawable.bg_light_fortune_data);
            remoteViews.setImageViewResource(R$id.iv_gap, zIsSystemDarkMode ? R$color.translate_white_80 : R$color.translate_white_50);
            remoteViews.setTextViewText(R$id.tv_lunar_date, LunarUtils.INSTANCE.getTodayLunarYMD());
        }
        submitRender(appWidgetManager, appWidgetIds, this.remoteViews);
    }

    public final void updateFortuneUI(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        List<String> inauspiciousActivities;
        List<String> auspiciousActivities;
        createViews(context);
        RemoteViews remoteViews = this.remoteViews;
        if (remoteViews != null) {
            AIFortuneInfo aIFortuneDataFromStorage = AIWidgetManager.INSTANCE.getAIFortuneDataFromStorage();
            if (aIFortuneDataFromStorage != null) {
                remoteViews.setViewVisibility(R$id.tv_fetch_fortune, 8);
                remoteViews.setViewVisibility(R$id.tv_default_title, 8);
                remoteViews.setViewVisibility(R$id.ll_fortune_data, 0);
                StringBuilder sb = new StringBuilder();
                AIFortuneInfo.AIFortuneData data = aIFortuneDataFromStorage.getData();
                if (data != null && (auspiciousActivities = data.getAuspiciousActivities()) != null) {
                    Iterator<T> it = auspiciousActivities.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(TextNode.PADDING_TEXT);
                    }
                }
                remoteViews.setTextViewText(R$id.tv_suit_content, sb);
                StringBuilder sb2 = new StringBuilder();
                AIFortuneInfo.AIFortuneData data2 = aIFortuneDataFromStorage.getData();
                if (data2 != null && (inauspiciousActivities = data2.getInauspiciousActivities()) != null) {
                    Iterator<T> it2 = inauspiciousActivities.iterator();
                    while (it2.hasNext()) {
                        sb2.append((String) it2.next());
                        sb2.append(TextNode.PADDING_TEXT);
                    }
                }
                remoteViews.setTextViewText(R$id.tv_taboo_content, sb2);
            } else {
                remoteViews.setViewVisibility(R$id.tv_fetch_fortune, 0);
                remoteViews.setViewVisibility(R$id.tv_default_title, 0);
                remoteViews.setViewVisibility(R$id.ll_fortune_data, 8);
            }
        }
        appWidgetManager.partiallyUpdateAppWidget(appWidgetIds, this.remoteViews);
    }

    public final void updateClickEvent(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        Intent intentPutExtra = new Intent(context, (Class<?>) WidgetDispatchActivity.class).putExtra("route_path", "/web/ai/fortune").putExtra("widget_type", "AI_FORTUNE_TELLING");
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        PendingIntent activity = PendingIntent.getActivity(context, 50, intentPutExtra, 201326592);
        RemoteViews remoteViews = this.remoteViews;
        if (remoteViews != null) {
            remoteViews.setOnClickPendingIntent(R$id.rootView, activity);
        }
        appWidgetManager.partiallyUpdateAppWidget(appWidgetIds, this.remoteViews);
    }

    public final void submitRender(AppWidgetManager appWidgetManager, int[] appWidgetIds, RemoteViews remoteViews) {
        WidgetLogger.INSTANCE.report("AIFortuneWidgetProvider", "submitRender");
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
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AIFortuneWidgetProvider.class));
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
        Logger.viewClick$default(Logger.INSTANCE, "page_widget_dispatch", BlockEnum.FORTUNE_TELLING_WIDGET_REMOVE.getBlock(), null, 4, null);
        WidgetLogger.INSTANCE.report("AIFortuneWidgetProvider", "onDisabled");
    }
}
