package mtopsdk.ssrcore.login;

import android.content.Context;
import androidx.annotation.NonNull;
import com.taobao.tao.remotebusiness.login.AbsRemoteLogin;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: classes8.dex */
public final class SsrLoginImpl extends AbsRemoteLogin {
    private static final String TAG = "ssr.SsrLoginImpl";
    public static volatile SsrLoginImpl instance;
    static Context mContext;

    public static SsrLoginImpl getSsrLoginImpl(@NonNull Context context, String str) {
        if (instance == null) {
            synchronized (SsrLoginImpl.class) {
                if (instance == null) {
                    try {
                        instance = new SsrLoginImpl(context, str);
                    } catch (Exception e) {
                        TBSdkLog.m86613e(TAG, "[getDefaultLoginImpl]get DefaultLoginImpl instance error", e);
                    }
                }
            }
        }
        return instance;
    }

    private SsrLoginImpl(Context context, String str) throws NoSuchMethodException, ClassNotFoundException {
        super(context, Mtop.getInstance(str));
    }
}
