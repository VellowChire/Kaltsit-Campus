package mtopsdk.mtop.global;

import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class MtopSDK {
    @Deprecated
    public static void checkMtopSDKInit() {
        Mtop.instance(null).checkMtopSDKInit();
    }

    @Deprecated
    public static void setLogSwitch(boolean z) {
        Mtop.instance(null).logSwitch(z);
    }
}
