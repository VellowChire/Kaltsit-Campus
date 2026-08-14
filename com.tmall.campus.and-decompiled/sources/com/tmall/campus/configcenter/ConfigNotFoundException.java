package com.tmall.campus.configcenter;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigNotFoundException.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/configcenter/ConfigNotFoundException;", "Ljava/io/IOException;", "cause", "", "(Ljava/lang/Throwable;)V", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ConfigNotFoundException extends IOException {
    /* JADX WARN: Multi-variable type inference failed */
    public ConfigNotFoundException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ConfigNotFoundException(@Nullable Throwable th) {
        super(th);
    }

    public /* synthetic */ ConfigNotFoundException(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th);
    }
}
