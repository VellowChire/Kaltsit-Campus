package p007cj.mobile.p015wm;

import java.lang.reflect.Field;
import p007cj.mobile.p015wm.common.utils.DebugLog;

/* JADX INFO: compiled from: ActivityManagerSingletonApiOther.java */
/* JADX INFO: loaded from: classes.dex */
public class dexf extends dexg {
    @Override // p007cj.mobile.p015wm.dexg
    public Class<?> dexa() {
        try {
            return Class.forName(dexc.dexa("boespje/bqq/JBdujwjuzNbobhfs"));
        } catch (Throwable th) {
            DebugLog.hook_w(dexc.dexa("hfuJBdujwjuzNbobhfsDmbtt)puifs*!gbjm!") + th);
            return null;
        }
    }

    @Override // p007cj.mobile.p015wm.dexg
    public Field dexc() {
        try {
            Field declaredField = Class.forName(dexc.dexa("boespje/bqq/BdujwjuzNbobhfsObujwf")).getDeclaredField(dexc.dexa("hEfgbvmu"));
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable th) {
            DebugLog.hook_w(dexc.dexa("hfuJBdujwjuzUbtlNbobhfsGjfme)puifs*!gbjm!") + th);
            return null;
        }
    }
}
