package com.p1450ta.utdid2.device;

import android.content.Context;
import com.p1450ta.audid.Variables;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class UTDevice {
    @Deprecated
    public static String getUtdid(Context context) {
        if (context == null) {
            return "ffffffffffffffffffffffff";
        }
        Variables.getInstance().initContext(context);
        Variables.getInstance().init();
        return AppUtdid.getInstance().getUtdid(context);
    }

    @Deprecated
    public static String getUtdidForUpdate(Context context) {
        return getUtdid(context);
    }

    public static int getType() {
        return UTUtdid.getType();
    }
}
