package kotlin.jvm.internal;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import mtopsdk.xstate.util.XStateConstants;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrimitiveCompanionObjects.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0002¨\u0006\u000b"}, m86443d2 = {"Lkotlin/jvm/internal/LongCompanionObject;", "", "()V", AtomString.ATOM_EXT_MAX_VALUE, "", AtomString.ATOM_EXT_MIN_VALUE, "SIZE_BITS", "", "getSIZE_BITS$annotations", "SIZE_BYTES", "getSIZE_BYTES$annotations", "kotlin-stdlib"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LongCompanionObject {

    @NotNull
    public static final LongCompanionObject INSTANCE = new LongCompanionObject();
    public static final long MAX_VALUE = Long.MAX_VALUE;
    public static final long MIN_VALUE = Long.MIN_VALUE;
    public static final int SIZE_BITS = 64;
    public static final int SIZE_BYTES = 8;

    @SinceKotlin(version = XStateConstants.VALUE_OPEN_PV)
    public static /* synthetic */ void getSIZE_BITS$annotations() {
    }

    @SinceKotlin(version = XStateConstants.VALUE_OPEN_PV)
    public static /* synthetic */ void getSIZE_BYTES$annotations() {
    }

    private LongCompanionObject() {
    }
}
