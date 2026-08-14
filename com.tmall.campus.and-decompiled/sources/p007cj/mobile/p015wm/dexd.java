package p007cj.mobile.p015wm;

import android.app.ActivityManager;
import java.lang.reflect.Field;
import p007cj.mobile.p015wm.common.utils.DebugLog;

/* JADX INFO: compiled from: ActivityManagerSingletonApi26.java */
/* JADX INFO: loaded from: classes.dex */
public class dexd extends dexg {
    @Override // p007cj.mobile.p015wm.dexg
    public Class<?> dexa() {
        try {
            return Class.forName(dexc.dexa("boespje/bqq/JBdujwjuzNbobhfs"));
        } catch (Throwable th) {
            DebugLog.hook_w(dexc.dexa("hfuJBdujwjuzNbobhfsDmbtt)37*!gbjm!") + th);
            return null;
        }
    }

    @Override // p007cj.mobile.p015wm.dexg
    public Field dexc() {
        try {
            Field declaredField = ActivityManager.class.getDeclaredField(dexc.dexa("JBdujwjuzNbobhfsTjohmfupo"));
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable th) {
            DebugLog.hook_w(dexc.dexa("hfuJBdujwjuzUbtlNbobhfsGjfme)37*!gbjm!") + th);
            return null;
        }
    }
}
