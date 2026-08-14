package kotlin.p1590io;

import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\u0006"}, m86443d2 = {"constructMessage", "", FileSchemeHandler.SCHEME, "Ljava/io/File;", "other", "reason", "kotlin-stdlib"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ExceptionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String constructMessage(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(ResponseProtocolType.COMMENT + str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
