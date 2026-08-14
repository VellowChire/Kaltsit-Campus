package com.alibaba.ability;

import android.text.TextUtils;
import com.alibaba.ability.builder.IAbilityBuilder;
import com.alibaba.ability.builder.ReflexAbilityBuilder;
import com.alibaba.ability.hub.AbilityHubStorage;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.weex_framework.event.MUSEvent;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaNativeAbilityLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/alibaba/ability/MegaNativeAbilityLoader;", "", "", "name", "nameSpace", MUSEvent.ON_LOAD, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "getClsName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MegaNativeAbilityLoader {

    @NotNull
    public static final MegaNativeAbilityLoader INSTANCE = new MegaNativeAbilityLoader();

    public static /* synthetic */ Object load$default(MegaNativeAbilityLoader megaNativeAbilityLoader, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return megaNativeAbilityLoader.load(str, str2);
    }

    @Nullable
    public final Object load(@NotNull String name, @NotNull String nameSpace) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        String clsName = getClsName(name, nameSpace);
        if (TextUtils.isEmpty(clsName)) {
            return null;
        }
        try {
            return Class.forName(clsName).newInstance();
        } catch (Throwable th) {
            LoggingUtils.INSTANCE.logE("MegaNativeAbilityLoader", "加载能力实现类失败，错误原因：" + ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            return null;
        }
    }

    public static /* synthetic */ String getClsName$default(MegaNativeAbilityLoader megaNativeAbilityLoader, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return megaNativeAbilityLoader.getClsName(str, str2);
    }

    @NotNull
    public final String getClsName(@NotNull String name, @NotNull String nameSpace) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
        InitMgr.init();
        try {
            IAbilityBuilder iAbilityBuilder = AbilityHubStorage.getAbilityHub().get(name, nameSpace, "");
            return (iAbilityBuilder == null || !(iAbilityBuilder instanceof ReflexAbilityBuilder)) ? "" : ((ReflexAbilityBuilder) iAbilityBuilder).getImplClsName();
        } catch (Throwable th) {
            LoggingUtils.INSTANCE.logE("MegaNativeAbilityLoader", "获取能力实现类失败，错误原因：" + ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            return "";
        }
    }
}
