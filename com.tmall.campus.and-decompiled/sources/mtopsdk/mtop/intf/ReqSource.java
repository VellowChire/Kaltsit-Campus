package mtopsdk.mtop.intf;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
public interface ReqSource {

    /* JADX INFO: renamed from: H5 */
    public static final int f78463H5 = 1;
    public static final int NATIVE = 0;
    public static final int WEEX = 2;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }
}
