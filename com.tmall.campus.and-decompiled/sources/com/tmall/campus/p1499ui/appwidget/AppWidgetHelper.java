package com.tmall.campus.p1499ui.appwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.WidgetType;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.OSUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppWidgetHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ui/appwidget/AppWidgetHelper;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "widgetClassName", "", "isAppWidgetExist", "(Landroid/content/Context;Ljava/lang/String;)Z", "", "addAppWidget", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/tmall/campus/ui/bean/WidgetType;", "widgetType", "showManualWidgetGuide", "(Landroidx/fragment/app/FragmentManager;Lcom/tmall/campus/ui/bean/WidgetType;)V", "showManualGuide", "(Ljava/lang/String;Landroid/content/Context;)V", "", "ADD_REQUEST_CODE", "I", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAppWidgetHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWidgetHelper.kt\ncom/tmall/campus/ui/appwidget/AppWidgetHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public final class AppWidgetHelper {
    public static final int ADD_REQUEST_CODE;

    @NotNull
    public static final AppWidgetHelper INSTANCE;

    static {
        AppWidgetHelper appWidgetHelper = new AppWidgetHelper();
        INSTANCE = appWidgetHelper;
        ADD_REQUEST_CODE = appWidgetHelper.hashCode();
    }

    public final void showManualWidgetGuide(FragmentManager fragmentManager, WidgetType widgetType) {
        WidgetManualGuideDialog.INSTANCE.newInstance(widgetType).show(fragmentManager, "widget_manual_guide");
    }

    public final boolean isAppWidgetExist(@NotNull Context context, @NotNull String widgetClassName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, widgetClassName));
        Intrinsics.checkNotNull(appWidgetIds);
        return !(appWidgetIds.length == 0);
    }

    public final void addAppWidget(@NotNull Context context, @NotNull String widgetClassName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        OSUtils oSUtils = OSUtils.INSTANCE;
        if (oSUtils.isVivo() || oSUtils.isMiui() || oSUtils.isOppo()) {
            showManualGuide(widgetClassName, context);
        } else if (appWidgetManager.isRequestPinAppWidgetSupported()) {
            appWidgetManager.requestPinAppWidget(new ComponentName(context, widgetClassName), null, PendingIntent.getBroadcast(context, ADD_REQUEST_CODE, new Intent("com.tmall.campus.ui.appwidget.ACTION_PIN_WIDGET").setPackage(AppInfo.getAppContext().getPackageName()), 201326592));
        } else {
            showManualGuide(widgetClassName, context);
        }
    }

    public final void showManualGuide(String widgetClassName, Context context) {
        WidgetType widgetType;
        if (StringsKt__StringsKt.contains$default((CharSequence) widgetClassName, (CharSequence) "AIAssistantWidgetProvider2x2", false, 2, (Object) null)) {
            widgetType = WidgetType.AI_ASSISTANT_SMALL;
        } else if (StringsKt__StringsKt.contains$default((CharSequence) widgetClassName, (CharSequence) "AIAssistantWidgetProvider4x2", false, 2, (Object) null)) {
            widgetType = WidgetType.AI_ASSISTANT_MEDIUM;
        } else {
            widgetType = StringsKt__StringsKt.contains$default((CharSequence) widgetClassName, (CharSequence) "AIFortuneWidgetProvider", false, 2, (Object) null) ? WidgetType.AI_FORTUNE_TELLING : null;
        }
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null || widgetType == null) {
            return;
        }
        AppWidgetHelper appWidgetHelper = INSTANCE;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        appWidgetHelper.showManualWidgetGuide(supportFragmentManager, widgetType);
    }
}
