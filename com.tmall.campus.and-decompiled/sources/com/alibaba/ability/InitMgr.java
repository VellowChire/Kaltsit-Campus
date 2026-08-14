package com.alibaba.ability;

import android.app.Application;
import com.alibaba.ability.utils.LoggingUtils;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitMgr.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0007JF\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000e2*\u0010\u000f\u001a&\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0010j\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`\u0012H\u0007R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0018\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002¨\u0006\u0013"}, m86443d2 = {"Lcom/alibaba/ability/InitMgr;", "", "()V", "gInitExecutor", "Lcom/alibaba/ability/IInitExecutor;", "getGInitExecutor$annotations", "gInitiated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getGInitiated$annotations", "init", "", "setupExecutor", "initExecutor", "application", "Landroid/app/Application;", "params", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class InitMgr {
    public static IInitExecutor gInitExecutor;

    @NotNull
    public static final InitMgr INSTANCE = new InitMgr();
    public static AtomicBoolean gInitiated = new AtomicBoolean(false);

    @JvmStatic
    public static final void setupExecutor(@NotNull IInitExecutor initExecutor, @Nullable Application application, @Nullable HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(initExecutor, "initExecutor");
        gInitExecutor = initExecutor;
    }

    @JvmStatic
    public static final void init() {
        IInitExecutor iInitExecutor = gInitExecutor;
        if (iInitExecutor == null || !gInitiated.compareAndSet(false, true)) {
            return;
        }
        iInitExecutor.init(null, null);
        gInitExecutor = null;
        LoggingUtils.INSTANCE.logI("InitMgr", "Mega 初始化完毕");
    }
}
