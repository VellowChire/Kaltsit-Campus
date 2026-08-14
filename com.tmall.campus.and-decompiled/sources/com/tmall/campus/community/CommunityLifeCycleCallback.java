package com.tmall.campus.community;

import android.content.Intent;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.widget.AIAssistantWidgetProvider2x2;
import com.tmall.campus.community.widget.AIAssistantWidgetProvider4x2;
import com.tmall.campus.community.widget.AIFortuneWidgetProvider;
import com.tmall.campus.p1499ui.appwidget.AppWidgetHelper;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CommunityLifeCycleCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/community/CommunityLifeCycleCallback;", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "()V", "onBackground", "", "onForeground", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommunityLifeCycleCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityLifeCycleCallback.kt\ncom/tmall/campus/community/CommunityLifeCycleCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class CommunityLifeCycleCallback extends AppLifecycle.LifecycleCallback {
    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onForeground() {
        CommunityRepository communityRepository = CommunityRepository.INSTANCE;
        communityRepository.checkCommunityTabVisible();
        communityRepository.checkAIPostVisible();
        communityRepository.updateActiveStatus();
    }

    @Override // com.tmall.campus.utils.AppLifecycle.LifecycleCallback
    public void onBackground() {
        String qualifiedName = Reflection.getOrCreateKotlinClass(AIAssistantWidgetProvider2x2.class).getQualifiedName();
        if (qualifiedName != null && AppWidgetHelper.INSTANCE.isAppWidgetExist(AppInfo.getAppContext(), qualifiedName)) {
            Intent intent = new Intent(AppInfo.getAppContext(), (Class<?>) AIAssistantWidgetProvider2x2.class);
            intent.setAction("com.tmall.campus.community.widget.ACTION_BACKGROUND_UPDATE");
            AppInfo.getAppContext().sendBroadcast(intent);
        }
        String qualifiedName2 = Reflection.getOrCreateKotlinClass(AIAssistantWidgetProvider4x2.class).getQualifiedName();
        if (qualifiedName2 != null && AppWidgetHelper.INSTANCE.isAppWidgetExist(AppInfo.getAppContext(), qualifiedName2)) {
            Intent intent2 = new Intent(AppInfo.getAppContext(), (Class<?>) AIAssistantWidgetProvider4x2.class);
            intent2.setAction("com.tmall.campus.community.widget.ACTION_BACKGROUND_UPDATE");
            AppInfo.getAppContext().sendBroadcast(intent2);
        }
        String qualifiedName3 = Reflection.getOrCreateKotlinClass(AIFortuneWidgetProvider.class).getQualifiedName();
        if (qualifiedName3 == null || !AppWidgetHelper.INSTANCE.isAppWidgetExist(AppInfo.getAppContext(), qualifiedName3)) {
            return;
        }
        Intent intent3 = new Intent(AppInfo.getAppContext(), (Class<?>) AIFortuneWidgetProvider.class);
        intent3.setAction("com.tmall.campus.community.widget.ACTION_BACKGROUND_UPDATE");
        AppInfo.getAppContext().sendBroadcast(intent3);
    }
}
