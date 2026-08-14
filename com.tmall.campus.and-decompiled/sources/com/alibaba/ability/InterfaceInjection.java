package com.alibaba.ability;

import com.alibaba.ability.inject.IDAGTrace;
import com.alibaba.ability.inject.IDeviceInfo;
import com.alibaba.ability.inject.ILogging;
import com.alibaba.ability.inject.IMonitor;
import com.alibaba.ability.inject.ISwitcher;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InterfaceInjection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010&R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006'"}, m86443d2 = {"Lcom/alibaba/ability/InterfaceInjection;", "", "Lcom/alibaba/ability/inject/ISwitcher;", "switcher", "Lcom/alibaba/ability/inject/ISwitcher;", "getSwitcher", "()Lcom/alibaba/ability/inject/ISwitcher;", "setSwitcher", "(Lcom/alibaba/ability/inject/ISwitcher;)V", "Lcom/alibaba/ability/inject/ILogging;", "logging", "Lcom/alibaba/ability/inject/ILogging;", "getLogging", "()Lcom/alibaba/ability/inject/ILogging;", "setLogging", "(Lcom/alibaba/ability/inject/ILogging;)V", "Lcom/alibaba/ability/inject/IMonitor;", "monitor", "Lcom/alibaba/ability/inject/IMonitor;", "getMonitor", "()Lcom/alibaba/ability/inject/IMonitor;", "setMonitor", "(Lcom/alibaba/ability/inject/IMonitor;)V", "Lcom/alibaba/ability/inject/IDeviceInfo;", "deviceInfo", "Lcom/alibaba/ability/inject/IDeviceInfo;", "getDeviceInfo", "()Lcom/alibaba/ability/inject/IDeviceInfo;", "setDeviceInfo", "(Lcom/alibaba/ability/inject/IDeviceInfo;)V", "Lcom/alibaba/ability/inject/IDAGTrace;", "dagTrace", "Lcom/alibaba/ability/inject/IDAGTrace;", "getDagTrace", "()Lcom/alibaba/ability/inject/IDAGTrace;", "setDagTrace", "(Lcom/alibaba/ability/inject/IDAGTrace;)V", "<init>", "()V", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class InterfaceInjection {

    @NotNull
    public static final InterfaceInjection INSTANCE = new InterfaceInjection();

    @Nullable
    public static ILogging logging;

    @Nullable
    public static ISwitcher switcher;

    @Nullable
    public final IDAGTrace getDagTrace() {
        return null;
    }

    @Nullable
    public final IDeviceInfo getDeviceInfo() {
        return null;
    }

    @Nullable
    public final IMonitor getMonitor() {
        return null;
    }

    @Nullable
    public final ISwitcher getSwitcher() {
        return switcher;
    }

    public final void setSwitcher(@Nullable ISwitcher iSwitcher) {
        switcher = iSwitcher;
    }

    @Nullable
    public final ILogging getLogging() {
        return logging;
    }

    public final void setLogging(@Nullable ILogging iLogging) {
        logging = iLogging;
    }
}
