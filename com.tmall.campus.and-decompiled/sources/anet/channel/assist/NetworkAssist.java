package anet.channel.assist;

import android.content.Context;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class NetworkAssist {
    public static boolean isAssistValid = true;
    public static volatile IAssistManager sAssistManager;
    public static final IAssistManager DEFAULT_MANAGER = new IAssistManager() { // from class: anet.channel.assist.NetworkAssist.1
        @Override // anet.channel.assist.IAssistManager
        public void initialize(Context context) {
        }

        @Override // anet.channel.assist.IAssistManager
        public ICapability getCapability(int i) {
            return NetworkAssist.DEFAULT_ABILITY;
        }
    };
    public static final ICapability DEFAULT_ABILITY = new ICapability() { // from class: anet.channel.assist.NetworkAssist.2
        @Override // anet.channel.assist.ICapability
        public boolean isEnable() {
            return false;
        }
    };

    public static IAssistManager getAssistManager() {
        if (!isAssistValid) {
            return DEFAULT_MANAGER;
        }
        if (sAssistManager != null) {
            return sAssistManager;
        }
        synchronized (NetworkAssist.class) {
            if (sAssistManager != null) {
                return sAssistManager;
            }
            try {
                Constructor<?> declaredConstructor = Class.forName("anet.channel.assist.AssistManager").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                sAssistManager = (IAssistManager) declaredConstructor.newInstance(new Object[0]);
                return sAssistManager;
            } catch (Throwable unused) {
                isAssistValid = false;
                return DEFAULT_MANAGER;
            }
        }
    }
}
