package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.embed.WVEmbedInitializer;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;

/* JADX INFO: loaded from: classes.dex */
public class WVAPI {
    public static boolean isInit = false;

    public static void setup() {
        if (isInit) {
            return;
        }
        isInit = true;
        WVJsBridge.getInstance().init();
        WVPluginManager.registerPlugin("Base", WVBase.class);
        WVPluginManager.registerPlugin("WVLocation", WVLocation.class);
        WVPluginManager.registerPlugin("WVMotion", WVMotion.class);
        WVPluginManager.registerPlugin("WVCookie", WVCookie.class);
        WVPluginManager.registerPlugin("WVCamera", WVCamera.class);
        WVPluginManager.registerPlugin("WVUI", WVUI.class);
        WVPluginManager.registerPlugin("WVNotification", WVNotification.class);
        WVPluginManager.registerPlugin("WVNetwork", WVNetwork.class);
        WVPluginManager.registerPlugin("WVUIToast", WVUIToast.class);
        WVPluginManager.registerPlugin("WVUIDialog", WVUIDialog.class);
        WVPluginManager.registerPlugin("WVUIActionSheet", WVUIActionSheet.class);
        WVPluginManager.registerPlugin("WVContacts", WVContacts.class);
        WVPluginManager.registerPlugin("WVStandardEventCenter", WVStandardEventCenter.class);
        WVPluginManager.registerPlugin("WVFile", WVFile.class);
        WVPluginManager.registerPlugin("WVScreen", WVScreen.class);
        WVPluginManager.registerPlugin("WVNativeDetector", WVNativeDetector.class, true);
        WVPluginManager.registerPlugin("WVBluetooth", WVBluetooth.class, true);
        WVPluginManager.registerPlugin("WVBluetoothSilence", WVBluetoothSilence.class, true);
        WVPluginManager.registerPlugin("WVBroadcast", WVBroadcastChannel.class, true);
        WVPluginManager.registerPlugin("Prefetch", WVPrefetch.class);
        WVPluginManager.registerPlugin("WVImage", WVImage.class);
        WVPluginManager.registerPlugin("WVNativeLog", WVNativeLog.class);
        WVEmbedInitializer.init();
    }
}
