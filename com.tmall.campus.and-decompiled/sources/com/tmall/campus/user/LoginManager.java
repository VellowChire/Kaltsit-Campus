package com.tmall.campus.user;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.constants.LoginConstants;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoginManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bj\u0002`\f¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0013\u001a\u00020\u00062\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010j\u0002`\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R&\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR4\u0010\u001e\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0010j\u0004\u0018\u0001`\u00120\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/user/LoginManager;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "conte", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/taobao/login4android/broadcast/LoginAction;", "action", "Lkotlin/Function0;", "Lcom/tmall/campus/user/LoginActionHandler;", "handler", "registerHandler", "(Lcom/taobao/login4android/broadcast/LoginAction;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "", "Lcom/tmall/campus/user/LoginGlobalHandler;", "registerGlobalHandler", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/os/Bundle;", "bundle", "", "getExtras", "(Landroid/os/Bundle;)Ljava/lang/String;", "Ljava/util/WeakHashMap;", "callbacks", "Ljava/util/WeakHashMap;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "globalCallbacks", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLoginManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginManager.kt\ncom/tmall/campus/user/LoginManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n1855#2,2:77\n*S KotlinDebug\n*F\n+ 1 LoginManager.kt\ncom/tmall/campus/user/LoginManager\n*L\n43#1:77,2\n*E\n"})
public final class LoginManager extends BroadcastReceiver {

    @NotNull
    public static final LoginManager INSTANCE = new LoginManager();

    @NotNull
    public static final WeakHashMap<LoginAction, Function0<Unit>> callbacks = new WeakHashMap<>();

    @NotNull
    public static final CopyOnWriteArrayList<Function2<LoginAction, Boolean, Unit>> globalCallbacks = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: LoginManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginAction.values().length];
            try {
                iArr[LoginAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginAction.NOTIFY_LOGIN_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginAction.NOTIFY_LOGIN_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private LoginManager() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context conte, @Nullable Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        UserLogger.INSTANCE.m78665d(action);
        LoginAction loginActionValueOf = LoginAction.valueOf(action);
        int i = WhenMappings.$EnumSwitchMapping$0[loginActionValueOf.ordinal()];
        if (i == 1) {
            UserTracker.INSTANCE.reportLogin(1002, new String[0]);
        } else if (i == 2) {
            UserTracker.INSTANCE.reportLogin(1003, String.valueOf(getExtras(intent.getExtras())));
        } else if (i == 3) {
            UserTracker.INSTANCE.reportLogin(1004, new String[0]);
        }
        String stringExtra = intent.getStringExtra(LoginConstants.LOGIN_TYPE);
        Iterator<T> it = globalCallbacks.iterator();
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            if (function2 != null) {
                function2.mo86887invoke(loginActionValueOf, Boolean.valueOf(Intrinsics.areEqual(stringExtra, "autoLogin")));
            }
        }
        LiveEventBus.send$default(LiveEventBus.INSTANCE, loginActionValueOf, false, false, 4, null);
        WeakHashMap<LoginAction, Function0<Unit>> weakHashMap = callbacks;
        Function0<Unit> function0 = weakHashMap.get(loginActionValueOf);
        if (function0 != null) {
            function0.invoke();
            weakHashMap.clear();
        }
    }

    public final String getExtras(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException unused) {
            }
        }
        return jSONObject.toString();
    }

    public final synchronized void registerHandler(@NotNull LoginAction action, @Nullable Function0<Unit> handler) {
        Intrinsics.checkNotNullParameter(action, "action");
        WeakHashMap<LoginAction, Function0<Unit>> weakHashMap = callbacks;
        Pair pairM86450to = TuplesKt.m86450to(action, handler);
        weakHashMap.put((LoginAction) pairM86450to.getFirst(), (Function0<Unit>) pairM86450to.getSecond());
    }

    public final void registerGlobalHandler(@Nullable Function2<? super LoginAction, ? super Boolean, Unit> handler) {
        globalCallbacks.add(handler);
    }
}
