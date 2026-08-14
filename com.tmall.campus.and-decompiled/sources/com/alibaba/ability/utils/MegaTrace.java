package com.alibaba.ability.utils;

import com.alibaba.ability.InterfaceInjection;
import com.mobile.auth.gatewayauth.Constant;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaTrace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\tJ-\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u000bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, m86443d2 = {"Lcom/alibaba/ability/utils/MegaTrace;", "", "", "methodName", "", "beginSection", "(Ljava/lang/String;)V", "name", "api", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "obj", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "end", "()V", "", "localEnabled", "()Z", "isEnable$delegate", "Lkotlin/Lazy;", Constant.API_PARAMS_KEY_ENABLE, "<init>", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MegaTrace {

    @NotNull
    public static final MegaTrace INSTANCE = new MegaTrace();

    /* JADX INFO: renamed from: isEnable$delegate, reason: from kotlin metadata */
    public static final Lazy isEnable = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.alibaba.ability.utils.MegaTrace.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return MegaTrace.INSTANCE.localEnabled();
        }
    });

    public final boolean isEnable() {
        return ((Boolean) isEnable.getValue()).booleanValue();
    }

    public final void beginSection(@NotNull String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (isEnable()) {
            InterfaceInjection.INSTANCE.getDagTrace();
        }
    }

    public final void beginSection(@NotNull String methodName, @NotNull String name, @NotNull String api) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(api, "api");
        if (isEnable()) {
            StringBuilder sb = new StringBuilder();
            sb.append(methodName);
            sb.append(' ');
            sb.append(name);
            sb.append('.');
            sb.append(api);
            InterfaceInjection.INSTANCE.getDagTrace();
        }
    }

    public final void beginSection(@NotNull String methodName, @NotNull String name, @NotNull String api, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (isEnable()) {
            StringBuilder sb = new StringBuilder();
            sb.append(methodName);
            sb.append(' ');
            sb.append(name);
            sb.append('.');
            sb.append(api);
            sb.append(" objName=");
            sb.append(obj);
            InterfaceInjection.INSTANCE.getDagTrace();
        }
    }

    public final void end() {
        if (isEnable()) {
            InterfaceInjection.INSTANCE.getDagTrace();
        }
    }

    public final boolean localEnabled() {
        try {
            return new File("/data/local/tmp/", ".trace_mega").exists();
        } catch (Exception unused) {
            return false;
        }
    }
}
