package com.alibaba.ability.builder;

import android.text.TextUtils;
import com.alibaba.ability.IAbility;
import com.alibaba.ability.utils.LoggingUtils;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ReflexAbilityBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/alibaba/ability/builder/ReflexAbilityBuilder;", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "implClsName", "", "lifeCycle", "", "apiSpecs", "", "Lcom/alibaba/ability/builder/ApiSpec;", "wrapperClsName", "(Ljava/lang/String;ILjava/util/Map;Ljava/lang/String;)V", "TAG", "getApiSpecs", "()Ljava/util/Map;", "getImplClsName", "()Ljava/lang/String;", "getLifeCycle", "()I", "mImplCls", "Ljava/lang/Class;", "mWrapperConstructor", "Ljava/lang/reflect/Constructor;", "build", "Lcom/alibaba/ability/IAbility;", "canIUse", "", "api", "getApiThreadMode", "init", "", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class ReflexAbilityBuilder implements IAbilityBuilder {
    public final String TAG;

    @NotNull
    public final Map<String, ApiSpec> apiSpecs;

    @NotNull
    public final String implClsName;
    public final int lifeCycle;
    public Class<?> mImplCls;
    public Constructor<?> mWrapperConstructor;
    public final String wrapperClsName;

    @JvmOverloads
    public ReflexAbilityBuilder(@NotNull String implClsName, int i, @NotNull Map<String, ApiSpec> apiSpecs, @Nullable String str) {
        Intrinsics.checkNotNullParameter(implClsName, "implClsName");
        Intrinsics.checkNotNullParameter(apiSpecs, "apiSpecs");
        this.implClsName = implClsName;
        this.lifeCycle = i;
        this.apiSpecs = apiSpecs;
        this.wrapperClsName = str;
        this.TAG = "ReflexAbilityBuilder";
    }

    @NotNull
    public final String getImplClsName() {
        return this.implClsName;
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    public int getLifeCycle() {
        return this.lifeCycle;
    }

    @NotNull
    public Map<String, ApiSpec> getApiSpecs() {
        return this.apiSpecs;
    }

    public /* synthetic */ ReflexAbilityBuilder(String str, int i, Map map, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 4 : i, map, (i2 & 8) != 0 ? null : str2);
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    public boolean canIUse(@NotNull String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        if (getApiSpecs().isEmpty()) {
            return true;
        }
        return getApiSpecs().keySet().contains(api);
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    @Nullable
    public IAbility build() {
        IAbility iAbility;
        init();
        try {
            Class<?> cls = this.mImplCls;
            if (cls != null) {
                Object objNewInstance = cls.newInstance();
                if (!TextUtils.isEmpty(this.wrapperClsName)) {
                    Constructor<?> constructor = this.mWrapperConstructor;
                    if (constructor != null) {
                        Object objNewInstance2 = constructor.newInstance(objNewInstance);
                        if (objNewInstance2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.ability.IAbility");
                        }
                        iAbility = (IAbility) objNewInstance2;
                    }
                } else {
                    if (objNewInstance == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.ability.IAbility");
                    }
                    iAbility = (IAbility) objNewInstance;
                }
                return iAbility;
            }
            return null;
        } catch (Throwable th) {
            LoggingUtils.INSTANCE.logE(this.TAG, "反射创建能力实现类失败，错误原因：" + ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            return null;
        }
    }

    @Override // com.alibaba.ability.builder.IAbilityBuilder
    public int getApiThreadMode(@NotNull String api) {
        Intrinsics.checkNotNullParameter(api, "api");
        ApiSpec apiSpec = getApiSpecs().get(api);
        if (apiSpec != null) {
            return apiSpec.getThreadMode();
        }
        return 2;
    }

    public final void init() {
        String str;
        try {
            if (this.mImplCls == null && !TextUtils.isEmpty(this.implClsName)) {
                this.mImplCls = Class.forName(this.implClsName);
            }
            if (this.mWrapperConstructor != null || (str = this.wrapperClsName) == null || TextUtils.isEmpty(str)) {
                return;
            }
            Class<?> cls = Class.forName(this.wrapperClsName);
            Class<?>[] clsArr = new Class[1];
            Class<?> cls2 = this.mImplCls;
            clsArr[0] = cls2 != null ? cls2.getSuperclass() : null;
            this.mWrapperConstructor = cls.getConstructor(clsArr);
        } catch (Throwable th) {
            LoggingUtils.INSTANCE.logE(this.TAG, "反射查找能力实现类失败，错误原因：" + ExceptionsKt__ExceptionsKt.stackTraceToString(th));
        }
    }
}
