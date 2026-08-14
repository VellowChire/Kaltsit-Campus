package com.byakv.p249y;

import android.util.Log;
import androidx.annotation.Keep;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.byazt.p335du.C7565w;
import com.byazt.p399gv.C8071mj;
import com.byazt.pza.InterfaceC9543t;
import com.bytedance.pangle.GlobalParam;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class FlippedV2Impl implements InterfaceC9543t {
    public static final String TAG = "FlippedV2Impl";

    private native Method getDeclaredMethod(Object obj, String str, Class<?>[] clsArr);

    static {
        C8071mj.m36180vf("pangleflipped");
    }

    @Override // com.byazt.pza.InterfaceC9543t
    public void invokeHiddenApiRestrictions() {
        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_flipped", AbstractC3792c.f5672d);
        try {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            Method declaredMethod = getDeclaredMethod(cls, "getRuntime", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Method declaredMethod2 = getDeclaredMethod(cls, "setHiddenApiExemptions", new Class[]{String[].class});
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(objInvoke, new String[]{"L"});
        } catch (Exception e) {
            GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_flipped", "V2 invokeHiddenApiRestrictions fail: " + Log.getStackTraceString(e));
            C7565w.m32355i(TAG, "V2 invokeHiddenApiRestrictions fail: " + Log.getStackTraceString(e));
        }
    }
}
