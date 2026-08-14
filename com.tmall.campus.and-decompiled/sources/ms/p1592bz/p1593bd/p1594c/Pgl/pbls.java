package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.byazt.p505ln.C8826qa;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: loaded from: classes8.dex */
public final class pbls {

    /* JADX INFO: renamed from: vf */
    private static final String f78376vf = (String) pgla.m83695a(16777217, 0, 0, "9b2cc3", new byte[]{4, 83, 113, 24, 79, 33, 62});

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m86548vf(Context context) {
        Bundle bundle;
        PackageManager packageManager = context.getPackageManager();
        IBinder iBinder = null;
        if (packageManager != null) {
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent((String) pgla.m83695a(16777217, 0, 0L, "73b964", new byte[]{39, InterfaceC5106c.f17082c, 21, 95, 6, 42, 48, 92, 58, 103, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 52, 31, 89, 71, 34, 55, 6, 58, 102, 40, ByteCompanionObject.MAX_VALUE, 60, 108, 32, 13}), (Uri) null), 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.applicationInfo.metaData) != null && bundle.get((String) pgla.m83695a(16777217, 0, 0L, "429766", new byte[]{Base64.padSymbol, 32, 69, 80, 12, 37, 58, 26, 102, 113, 32, 34, 89, 74, 6, 47})) != null) {
                    break;
                }
            }
            String packageName = context.getPackageName();
            String str = (String) pgla.m83695a(16777217, 0, 0L, "3afefb", new byte[]{35, 96, 1, 24, 79, 124, 36, 89});
            Method declaredMethod = Class.forName((String) pgla.m83695a(16777217, 0, 0L, "519f96", new byte[]{37, Base64.padSymbol, 78, 0, 9, 40, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 94, 103, 37, 106, 0, 79, 0, 16, 40, 53, 21, 69, 55, 42, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 77, 23, 20})).getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "637ecd", new byte[]{32, 52, 80, 34, 89, 97, 35, 27, 101, 48}), String.class);
            declaredMethod.setAccessible(true);
            iBinder = (IBinder) declaredMethod.invoke(null, str);
            if (iBinder != null) {
            }
            return false;
        }
        String packageName2 = context.getPackageName();
        String str2 = (String) pgla.m83695a(16777217, 0, 0L, "3afefb", new byte[]{35, 96, 1, 24, 79, 124, 36, 89});
        try {
            Method declaredMethod2 = Class.forName((String) pgla.m83695a(16777217, 0, 0L, "519f96", new byte[]{37, Base64.padSymbol, 78, 0, 9, 40, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 94, 103, 37, 106, 0, 79, 0, 16, 40, 53, 21, 69, 55, 42, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, 77, 23, 20})).getDeclaredMethod((String) pgla.m83695a(16777217, 0, 0L, "637ecd", new byte[]{32, 52, 80, 34, 89, 97, 35, 27, 101, 48}), String.class);
            declaredMethod2.setAccessible(true);
            iBinder = (IBinder) declaredMethod2.invoke(null, str2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (iBinder != null) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(f78376vf);
                parcelObtain.writeInt(2);
                parcelObtain.writeString(packageName2);
                parcelObtain.writeStrongBinder(new Binder());
                if (iBinder.transact(1598837584, parcelObtain, parcelObtain2, 0)) {
                    parcelObtain2.readException();
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return false;
        return true;
    }
}
