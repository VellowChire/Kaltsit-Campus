package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.util.ArrayMap;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes8.dex */
public final class pble {

    /* JADX INFO: renamed from: a */
    private static volatile String f78353a = "";

    /* JADX INFO: renamed from: vf */
    private static volatile int f78354vf = -1;

    /* JADX INFO: renamed from: a */
    public static String m86518a(Context context) {
        try {
            if (f78353a == "") {
                f78353a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            }
        } catch (Throwable unused) {
        }
        return f78353a;
    }

    /* JADX INFO: renamed from: vf */
    public static int m86519vf(Context context) {
        if (f78354vf <= 0) {
            try {
                f78354vf = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (Throwable unused) {
            }
        }
        return f78354vf;
    }

    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: vf */
    public static Activity m86520vf() {
        try {
            Class<?> cls = Class.forName((String) pgla.m83695a(16777217, 0, 0L, "9e94d1", new byte[]{41, 105, 78, 82, 84, 47, 62, 10, 105, 116, 56, 41, 107, 67, 79, 47, 44, 77, 124, 125, 28, 111, 88, 69, 90, 34}));
            Object objInvoke = cls.getMethod((String) pgla.m83695a(16777217, 0, 0L, "b89f4d", new byte[]{112, 47, 88, 0, 14, 125, 117, 56, 107, 34, 122, 44, 67, 6, 18, 71, 105, 11, 109, 55, 119}), new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField((String) pgla.m83695a(16777217, 0, 0L, "e93bca", new byte[]{121, 26, 67, 2, 85, 96, 111, 12, 107, 55, 103}));
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap.size() <= 0) {
                return null;
            }
            for (Object obj : arrayMap.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField((String) pgla.m83695a(16777217, 0, 0L, "043ac4", new byte[]{DXNanoExpressionOPCode.OP_LOAD, 55, 85, 6, 89, 39}));
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField((String) pgla.m83695a(16777217, 0, 0L, "752ad0", new byte[]{39, 52, 85, 28, 77, 46, 32, 13}));
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
        } catch (Exception unused) {
            pgla.m83695a(16777217, 0, 0L, "0329b6", new byte[]{32, 56, 126, 74});
        }
        return null;
    }
}
