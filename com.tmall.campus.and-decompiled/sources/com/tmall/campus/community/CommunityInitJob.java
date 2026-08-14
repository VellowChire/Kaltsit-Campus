package com.tmall.campus.community;

import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.community.portrait.AIPhotoPushProcessor;
import com.tmall.campus.community.post.PostDetailCacheHelper;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.p1502kv.CommentKVPreferences;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CommunityInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "community", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/CommunityInitJob;", "Ljava/lang/Runnable;", "()V", "run", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        CommunityRepository communityRepository = CommunityRepository.INSTANCE;
        communityRepository.checkCommunityTabVisible();
        communityRepository.checkAIPostVisible();
        communityRepository.refreshPostTemplate();
        if (!UserCenter.INSTANCE.isLoginSync()) {
            communityRepository.updateInspiration();
        }
        PostDetailCacheHelper postDetailCacheHelper = PostDetailCacheHelper.INSTANCE;
        if (postDetailCacheHelper.isDiskCacheOpen()) {
            postDetailCacheHelper.init();
            PostDetailHandler.INSTANCE.initialize();
        }
        try {
            CommentKVPreferences.INSTANCE.clearAll();
        } catch (Exception unused) {
        }
        AppLifecycle.INSTANCE.registerAppLifecycleCallback(new CommunityLifeCycleCallback());
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.community.CommunityInitJob.run.1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public void invoke(@NotNull LoginAction action, boolean isAutoLogin) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action == LoginAction.NOTIFY_LOGIN_SUCCESS) {
                    CommunityRepository communityRepository2 = CommunityRepository.INSTANCE;
                    communityRepository2.updateActiveStatus();
                    communityRepository2.checkInspirationUpdated();
                }
            }
        });
        AIPhotoPushProcessor.INSTANCE.init();
    }
}
