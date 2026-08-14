package kotlinx.coroutines;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lkotlinx/coroutines/Active;", "Lkotlinx/coroutines/NotCompleted;", "()V", AtomString.ATOM_toString, "", "kotlinx-coroutines-core"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class Active implements NotCompleted {

    @NotNull
    public static final Active INSTANCE = new Active();

    @NotNull
    public String toString() {
        return "Active";
    }
}
