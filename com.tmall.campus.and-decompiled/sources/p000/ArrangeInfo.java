package p000;

import com.ali.user.mobile.app.constant.UTConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.store.StoreOperationItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ArrangeInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m86443d2 = {"LArrangeInfo;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/tmall/campus/home/store/StoreOperationItemType;", "type", "Lcom/tmall/campus/home/store/StoreOperationItemType;", "getType", "()Lcom/tmall/campus/home/store/StoreOperationItemType;", "number", "I", "getNumber", "setNumber", "(I)V", "", "ratio", UTConstant.Args.UT_SUCCESS_F, "getRatio", "()F", "setRatio", "(F)V", "<init>", "(Lcom/tmall/campus/home/store/StoreOperationItemType;IF)V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class ArrangeInfo {
    public int number;
    public float ratio;

    @NotNull
    public final StoreOperationItemType type;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrangeInfo)) {
            return false;
        }
        ArrangeInfo arrangeInfo = (ArrangeInfo) other;
        return this.type == arrangeInfo.type && this.number == arrangeInfo.number && Float.compare(this.ratio, arrangeInfo.ratio) == 0;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + Integer.hashCode(this.number)) * 31) + Float.hashCode(this.ratio);
    }

    @NotNull
    public String toString() {
        return "ArrangeInfo(type=" + this.type + ", number=" + this.number + ", ratio=" + this.ratio + DinamicTokenizer.TokenRPR;
    }

    public ArrangeInfo(@NotNull StoreOperationItemType type, int i, float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.number = i;
        this.ratio = f;
    }

    @NotNull
    public final StoreOperationItemType getType() {
        return this.type;
    }

    public final int getNumber() {
        return this.number;
    }
}
