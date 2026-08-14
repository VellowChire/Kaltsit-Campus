package p007cj.mobile.p015wm.hiddenapibypass;

import dalvik.system.PathClassLoader;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Executable;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p015wm.hiddenapibypass.Helper;
import p007cj.mobile.p015wm.hiddenapibypass.support.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(28)
public final class CoreOjClassLoader extends PathClassLoader {
    public static final /* synthetic */ boolean $assertionsDisabled = false;

    public CoreOjClassLoader() {
        super(getCoreOjPath(), null);
    }

    public static String getCoreOjPath() {
        return System.getProperty("java.boot.class.path", "").split(SymbolExpUtil.SYMBOL_COLON, 2)[0];
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) throws ClassNotFoundException {
        if (Object.class.getName().equals(str)) {
            return Object.class;
        }
        try {
            return findClass(str);
        } catch (ClassNotFoundException unused) {
            return Executable.class.getName().equals(str) ? Helper.Executable.class : MethodHandle.class.getName().equals(str) ? Helper.MethodHandle.class : Class.class.getName().equals(str) ? Helper.Class.class : super.loadClass(str);
        }
    }
}
