package android.taobao.windvane.extra.jsbridge;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WVMegaBridgeContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, m86443d2 = {"Landroid/taobao/windvane/extra/jsbridge/WVMegaBridgeContext;", "", "enableLoggingAPIInvocation", "", "callToken", "", "parentId", "(ZLjava/lang/String;Ljava/lang/String;)V", "getCallToken", "()Ljava/lang/String;", "getEnableLoggingAPIInvocation", "()Z", "getParentId", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class WVMegaBridgeContext {

    @Nullable
    public final String callToken;
    public final boolean enableLoggingAPIInvocation;

    @Nullable
    public final String parentId;

    public WVMegaBridgeContext(boolean z, @Nullable String str, @Nullable String str2) {
        this.enableLoggingAPIInvocation = z;
        this.callToken = str;
        this.parentId = str2;
    }

    public final boolean getEnableLoggingAPIInvocation() {
        return this.enableLoggingAPIInvocation;
    }

    @Nullable
    public final String getCallToken() {
        return this.callToken;
    }

    @Nullable
    public final String getParentId() {
        return this.parentId;
    }
}
