package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\" \u0010\u0001\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\" \u0010\u0007\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0002\u0012\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00008\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\n\u0010\u0002\u0012\u0004\b\u000b\u0010\u0006\"\u001a\u0010\f\u001a\u00020\u00008\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\f\u0010\u0002\u0012\u0004\b\r\u0010\u0006\"\u001a\u0010\u000f\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, m86443d2 = {"", "NOT_SELECTED", "Ljava/lang/Object;", "getNOT_SELECTED", "()Ljava/lang/Object;", "getNOT_SELECTED$annotations", "()V", "ALREADY_SELECTED", "getALREADY_SELECTED", "getALREADY_SELECTED$annotations", "UNDECIDED", "getUNDECIDED$annotations", "RESUMED", "getRESUMED$annotations", "Lkotlinx/coroutines/selects/SeqNumber;", "selectOpSequenceNumber", "Lkotlinx/coroutines/selects/SeqNumber;", "getSelectOpSequenceNumber$annotations", "kotlinx-coroutines-core"}, m86444k = 2, m86445mv = {1, 6, 0})
public final class SelectKt {

    @NotNull
    public static final Object NOT_SELECTED = new Symbol("NOT_SELECTED");

    @NotNull
    public static final Object ALREADY_SELECTED = new Symbol("ALREADY_SELECTED");

    @NotNull
    public static final Object UNDECIDED = new Symbol("UNDECIDED");

    @NotNull
    public static final Object RESUMED = new Symbol("RESUMED");

    @NotNull
    public static final SeqNumber selectOpSequenceNumber = new SeqNumber();

    @NotNull
    public static final Object getNOT_SELECTED() {
        return NOT_SELECTED;
    }

    @NotNull
    public static final Object getALREADY_SELECTED() {
        return ALREADY_SELECTED;
    }
}
