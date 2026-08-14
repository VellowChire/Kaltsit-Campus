package com.alibaba.ability.builder;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ApiSpec.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/alibaba/ability/builder/ApiSpec;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "threadMode", "I", "getThreadMode", "<init>", "(I)V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final /* data */ class ApiSpec {
    public final int threadMode;

    @JvmOverloads
    public ApiSpec() {
        this(0, 1, null);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof ApiSpec) && this.threadMode == ((ApiSpec) other).threadMode;
        }
        return true;
    }

    public int hashCode() {
        return Integer.hashCode(this.threadMode);
    }

    @NotNull
    public String toString() {
        return "ApiSpec(threadMode=" + this.threadMode + ")";
    }

    @JvmOverloads
    public ApiSpec(int i) {
        this.threadMode = i;
    }

    public /* synthetic */ ApiSpec(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2 : i);
    }

    public final int getThreadMode() {
        return this.threadMode;
    }
}
