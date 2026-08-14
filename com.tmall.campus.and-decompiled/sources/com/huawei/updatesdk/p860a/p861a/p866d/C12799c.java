package com.huawei.updatesdk.p860a.p861a.p866d;

import androidx.exifinterface.media.ExifInterface;
import com.ali.user.mobile.app.constant.UTConstant;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.p215e.C5271j;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p428i.C8209z;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kuaishou.weapon.p887p0.C13009t;
import com.ubixnow.ooooo.o0OO000;
import com.unionpay.UPPayAssistEx;
import com.varbto.utils.api.UtilConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12799c {

    /* JADX INFO: renamed from: a */
    private static final Map<String, String> f53979a;

    static {
        HashMap map = new HashMap();
        f53979a = map;
        map.put("android.hardware.audio.output", "1");
        map.put("android.hardware.bluetooth", "2");
        map.put("android.hardware.bluetooth_le", "3");
        map.put("android.hardware.camera", "4");
        map.put("android.hardware.camera.any", "5");
        map.put("android.hardware.camera.autofocus", "6");
        map.put("android.hardware.camera.capability.manual_post_processing", "7");
        map.put("android.hardware.camera.flash", "8");
        map.put("android.hardware.camera.front", "9");
        map.put("android.hardware.consumerir", "A");
        map.put("android.hardware.faketouch", UtilConst.CRASH_CAT_B);
        map.put("android.hardware.fingerprint", UtilConst.CRASH_CAT_C);
        map.put("android.hardware.location", "D");
        map.put("android.hardware.location.gps", ExifInterface.LONGITUDE_EAST);
        map.put("android.hardware.location.network", UTConstant.Args.UT_SUCCESS_F);
        map.put("android.hardware.microphone", "G");
        map.put("android.hardware.nfc", "H");
        map.put("android.hardware.nfc.any", "I");
        map.put("android.hardware.nfc.hce", "J");
        map.put("android.hardware.nfc.hcef", "K");
        map.put("android.hardware.opengles.aep", "L");
        map.put("android.hardware.ram.normal", "M");
        map.put("android.hardware.screen.landscape", "N");
        map.put("android.hardware.screen.portrait", "O");
        map.put("android.hardware.sensor.accelerometer", "P");
        map.put("android.hardware.sensor.barometer", "Q");
        map.put("android.hardware.sensor.compass", "R");
        map.put("android.hardware.sensor.gyroscope", "S");
        map.put("android.hardware.sensor.light", "T");
        map.put("android.hardware.sensor.proximity", "U");
        map.put("android.hardware.sensor.stepcounter", "V");
        map.put("android.hardware.sensor.stepdetector", ExifInterface.LONGITUDE_WEST);
        map.put("android.hardware.telephony", "X");
        map.put("android.hardware.telephony.gsm", "Y");
        map.put("android.hardware.telephony.ims", "Z");
        map.put("android.hardware.touchscreen", "a");
        map.put("android.hardware.touchscreen.multitouch", "b");
        map.put("android.hardware.touchscreen.multitouch.distinct", "c");
        map.put("android.hardware.touchscreen.multitouch.jazzhand", "d");
        map.put("android.hardware.usb.accessory", C4541e.f11120a);
        map.put("android.hardware.usb.host", "f");
        map.put("android.hardware.vulkan.compute", C5084g.f16817a);
        map.put("android.hardware.vulkan.level", IAdInterListener.AdReqParam.HEIGHT);
        map.put("android.hardware.vulkan.version", "i");
        map.put("android.hardware.wifi", C5271j.f18472a);
        map.put("android.hardware.wifi.direct", C13009t.f54740a);
        map.put("android.hardware.wifi.passpoint", "l");
        map.put("android.software.activities_on_secondary_displays", C13009t.f54752m);
        map.put("android.software.app_widgets", "n");
        map.put("android.software.autofill", "o");
        map.put("android.software.backup", "p");
        map.put("android.software.cant_save_state", "q");
        map.put("android.software.companion_device_setup", C13009t.f54750k);
        map.put("android.software.connectionservice", "s");
        map.put("android.software.cts", "t");
        map.put("android.software.device_admin", C13009t.f54748i);
        map.put("android.software.file_based_encryption", "v");
        map.put("android.software.freeform_window_management", "w");
        map.put("android.software.home_screen", "x");
        map.put("android.software.input_methods", "y");
        map.put("android.software.ipsec_tunnels", C8209z.f35854vf);
        map.put("android.software.live_wallpaper", "00");
        map.put("android.software.managed_users", HiAnalyticsConstant.KeyAndValue.NUMBER_01);
        map.put("android.software.midi", UPPayAssistEx.SDK_TYPE);
        map.put("android.software.picture_in_picture", o0OO000.OooO0OO.OooO0oo);
        map.put("android.software.print", o0OO000.OooO0OO.OooO);
        map.put("android.software.secure_lock_screen", "05");
        map.put("android.software.securely_removes_users", "06");
        map.put("android.software.verified_boot", "07");
        map.put("android.software.voice_recognizers", "08");
        map.put("android.software.webview", "09");
        map.put("android.sofware.nfc.beam", "0A");
        map.put("com.huawei.software.features.china", "0B");
        map.put("com.huawei.software.features.full", "0C");
        map.put("com.huawei.system.feature", "0D");
        map.put("com.nxp.mifare", "0E");
        map.put("huawei.android.hardware.stylus", "0F");
        map.put("android.hardware.audio.low_latency", "0G");
        map.put("android.hardware.camera.capability.raw", "0H");
        map.put("android.hardware.camera.external", "0I");
        map.put("android.hardware.telephony.cdma", "0J");
        map.put("android.software.file_based_encryption", "0K");
        map.put("android.software.sip", "0L");
        map.put("android.software.sip.voip", "0M");
        map.put("android.software.vr.mode", "0N");
        map.put("cn.google.services", "0O");
        map.put("com.google.android.feature.services_updater", "0P");
        map.put("com.google.android.feature.ZERO_TOUCH", "0Q");
        map.put("com.huawei.software.features.oversea", "0R");
    }

    /* JADX INFO: renamed from: a */
    public static String m57650a(String str) {
        Map<String, String> map = f53979a;
        return map.containsKey(str) ? map.get(str) : str;
    }
}
