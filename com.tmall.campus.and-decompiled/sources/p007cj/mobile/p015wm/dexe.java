package p007cj.mobile.p015wm;

import java.lang.reflect.Field;
import p007cj.mobile.p015wm.common.utils.DebugLog;

/* JADX INFO: compiled from: ActivityManagerSingletonApi29.java */
/* JADX INFO: loaded from: classes.dex */
public class dexe extends dexg {
    @Override // p007cj.mobile.p015wm.dexg
    public Class<?> dexa() {
        try {
            return Class.forName(dexc.dexa("boespje/bqq/JBdujwjuzUbtlNbobhfs"));
        } catch (Throwable th) {
            DebugLog.hook_w(dexc.dexa("hfuJBdujwjuzNbobhfsDmbtt)3:*!gbjm!") + th);
            return null;
        }
    }

    @Override // p007cj.mobile.p015wm.dexg
    public Field dexc() {
        Field declaredField = null;
        try {
            declaredField = Class.forName(dexc.dexa("boespje/bqq/BdujwjuzUbtlNbobhfs")).getDeclaredField(dexc.dexa("JBdujwjuzUbtlNbobhfsTjohmfupo"));
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable th) {
            DebugLog.hook_w(dexc.dexa("hfuJBdujwjuzUbtlNbobhfsGjfme)3:*!gbjm!") + th);
            return declaredField;
        }
    }
}
