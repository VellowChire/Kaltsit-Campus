package com.taobao.themis.utils.version;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Version.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB'\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0014\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0016\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\n¨\u0006\u001b"}, m86443d2 = {"Lcom/taobao/themis/utils/version/Version;", "", "other", "", "compareTo", "(Lcom/taobao/themis/utils/version/Version;)I", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "major", "I", "getMajor", "minor", "getMinor", "patch", "getPatch", "build", "getBuild", "<init>", "(IIII)V", "Companion", "themis_utils_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final /* data */ class Version implements Comparable<Version> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final int build;
    public final int major;
    public final int minor;
    public final int patch;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Version)) {
            return false;
        }
        Version version = (Version) other;
        return this.major == version.major && this.minor == version.minor && this.patch == version.patch && this.build == version.build;
    }

    public int hashCode() {
        return (((((this.major * 31) + this.minor) * 31) + this.patch) * 31) + this.build;
    }

    @NotNull
    public String toString() {
        return "Version(major=" + this.major + ", minor=" + this.minor + ", patch=" + this.patch + ", build=" + this.build + DinamicTokenizer.TokenRPR;
    }

    public Version(int i, int i2, int i3, int i4) {
        this.major = i;
        this.minor = i2;
        this.patch = i3;
        this.build = i4;
    }

    /* JADX INFO: compiled from: Version.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/themis/utils/version/Version$Companion;", "", "()V", "fromString", "Lcom/taobao/themis/utils/version/Version;", "versionString", "", "themis_utils_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final Version fromString(@NotNull String versionString) {
            Intrinsics.checkNotNullParameter(versionString, "versionString");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) versionString, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                }
                arrayList.add(Integer.valueOf(iIntValue));
            }
            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
            int iIntValue = num == null ? 0 : num.intValue();
            Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
            int iIntValue2 = num2 == null ? 0 : num2.intValue();
            Integer num3 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
            int iIntValue3 = num3 == null ? 0 : num3.intValue();
            Integer num4 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
            return new Version(iIntValue, iIntValue2, iIntValue3, num4 != null ? num4.intValue() : 0);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Version other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i = this.major;
        int i2 = other.major;
        return (i == i2 && (i = this.minor) == (i2 = other.minor) && (i = this.patch) == (i2 = other.patch)) ? this.build - other.build : i - i2;
    }
}
