package com.tmall.campus.user.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ElemeProtocolInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/user/bean/ElemeProtocolInfo;", "", "protocols", "", "", "link", "(Ljava/util/List;Ljava/util/List;)V", "getLink", "()Ljava/util/List;", "getProtocols", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ElemeProtocolInfo {

    @NotNull
    private final List<String> link;

    @NotNull
    private final List<String> protocols;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ElemeProtocolInfo copy$default(ElemeProtocolInfo elemeProtocolInfo, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = elemeProtocolInfo.protocols;
        }
        if ((i & 2) != 0) {
            list2 = elemeProtocolInfo.link;
        }
        return elemeProtocolInfo.copy(list, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.protocols;
    }

    @NotNull
    public final List<String> component2() {
        return this.link;
    }

    @NotNull
    public final ElemeProtocolInfo copy(@NotNull List<String> protocols, @NotNull List<String> link) {
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Intrinsics.checkNotNullParameter(link, "link");
        return new ElemeProtocolInfo(protocols, link);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ElemeProtocolInfo)) {
            return false;
        }
        ElemeProtocolInfo elemeProtocolInfo = (ElemeProtocolInfo) other;
        return Intrinsics.areEqual(this.protocols, elemeProtocolInfo.protocols) && Intrinsics.areEqual(this.link, elemeProtocolInfo.link);
    }

    public int hashCode() {
        return (this.protocols.hashCode() * 31) + this.link.hashCode();
    }

    @NotNull
    public String toString() {
        return "ElemeProtocolInfo(protocols=" + this.protocols + ", link=" + this.link + DinamicTokenizer.TokenRPR;
    }

    public ElemeProtocolInfo(@NotNull List<String> protocols, @NotNull List<String> link) {
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Intrinsics.checkNotNullParameter(link, "link");
        this.protocols = protocols;
        this.link = link;
    }

    @NotNull
    public final List<String> getLink() {
        return this.link;
    }

    @NotNull
    public final List<String> getProtocols() {
        return this.protocols;
    }
}
