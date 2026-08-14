package com.meishu.sdk.core.utils;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.p1175ad.AdType;
import com.ubixnow.ooooo.o0O0o;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.h */
/* JADX INFO: compiled from: ClickUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16084h {

    /* JADX INFO: renamed from: a */
    public static final Map<Integer, Integer> f60197a;

    /* JADX INFO: renamed from: b */
    public static Sensor f60198b;

    /* JADX INFO: renamed from: c */
    public static Sensor f60199c;

    /* JADX INFO: renamed from: d */
    public static Sensor f60200d;

    /* JADX INFO: renamed from: e */
    public static SensorManager f60201e;

    static {
        HashMap map = new HashMap();
        f60197a = map;
        map.put(4, 1);
        map.put(8, 2);
        map.put(64, 4);
        map.put(256, 6);
        map.put(12, 3);
        map.put(72, 5);
        map.put(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME), 7);
        map.put(320, 8);
    }

    /* JADX INFO: renamed from: a */
    public static void m71895a() {
        try {
            int iM71957a = C16114r.m71956a().m71957a("shake_act_type", 0);
            try {
                if (AdSdk.adConfig() != null) {
                    if (AdSdk.adConfig().getDisableSensorTypes() != null && !AdSdk.adConfig().getDisableSensorTypes().isEmpty()) {
                        List<Integer> disableSensorTypes = AdSdk.adConfig().getDisableSensorTypes();
                        if (disableSensorTypes.contains(1) || disableSensorTypes.contains(9)) {
                            f60200d = null;
                            f60199c = null;
                            iM71957a &= -69;
                        } else if ((iM71957a & 4) != 4 || (iM71957a & 64) != 64) {
                            if (f60201e == null) {
                                f60201e = (SensorManager) AdSdk.getContext().getSystemService(o0O0o.o00OoO0o);
                            }
                            if (f60199c == null) {
                                f60199c = f60201e.getDefaultSensor(9);
                            }
                            if (f60200d == null) {
                                f60200d = f60201e.getDefaultSensor(1);
                            }
                        }
                        if (disableSensorTypes.contains(4)) {
                            f60198b = null;
                            iM71957a &= -329;
                        } else if ((iM71957a & 8) != 8 || (iM71957a & 256) != 256) {
                            if (f60201e == null) {
                                f60201e = (SensorManager) AdSdk.getContext().getSystemService(o0O0o.o00OoO0o);
                            }
                            if (f60198b == null) {
                                f60198b = f60201e.getDefaultSensor(4);
                            }
                        }
                        try {
                            C16090j.f60212c = iM71957a | 163;
                            C16114r.m71956a().m71962b("shake_act_type", iM71957a);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } else {
                        if ((iM71957a & 8) == 8 && (iM71957a & 4) == 4 && (iM71957a & 64) == 64 && (iM71957a & 256) == 256) {
                            return;
                        }
                        if (f60201e == null) {
                            f60201e = (SensorManager) AdSdk.getContext().getSystemService(o0O0o.o00OoO0o);
                        }
                        if (f60199c == null) {
                            f60199c = f60201e.getDefaultSensor(9);
                        }
                        if (f60200d == null) {
                            f60200d = f60201e.getDefaultSensor(1);
                        }
                        if (f60198b == null) {
                            f60198b = f60201e.getDefaultSensor(4);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (f60198b != null && f60199c != null && f60200d != null && (iM71957a & 64) != 64) {
                iM71957a |= 64;
                try {
                    C16090j.m71917a(iM71957a);
                    C16114r.m71956a().m71962b("shake_act_type", iM71957a);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            if (f60198b != null && ((iM71957a & 8) != 8 || (iM71957a & 256) != 256)) {
                iM71957a |= MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME;
                try {
                    C16090j.m71917a(iM71957a);
                    C16114r.m71956a().m71962b("shake_act_type", iM71957a);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            }
            if (f60199c == null || f60200d == null || (iM71957a & 4) == 4) {
                return;
            }
            int i = iM71957a | 4;
            try {
                C16090j.m71917a(i);
                C16114r.m71956a().m71962b("shake_act_type", i);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m71896b(int i) {
        int i2 = i & MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_REOPEN;
        try {
            int iIntValue = ((Integer) ((HashMap) f60197a).get(Integer.valueOf(i2))).intValue();
            if (iIntValue == 0) {
                return 4;
            }
            return iIntValue;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m71897c(int i) {
        return m71898d(i) | m71899e(i);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m71898d(int i) {
        return ((i & 68) & C16090j.f60212c) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m71899e(int i) {
        return ((i & MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME) & C16090j.f60212c) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m71893a(int i) {
        if (AdSdk.adConfig() == null || AdSdk.adConfig().getDisableSensorTypes() == null || AdSdk.adConfig().getDisableSensorTypes().isEmpty()) {
            return i;
        }
        List<Integer> disableSensorTypes = AdSdk.adConfig().getDisableSensorTypes();
        return (disableSensorTypes.contains(1) || disableSensorTypes.contains(9)) ? i & (-69) : disableSensorTypes.contains(4) ? i & (-329) : i;
    }

    /* JADX INFO: renamed from: a */
    public static int m71894a(int i, int i2) {
        int i3 = C16090j.f60212c;
        if ((i3 & 8) != 8 && (i3 & 256) != 256) {
            i &= -265;
            if (i <= 0) {
                i = 2;
            }
        } else if ((i & 256) == 256 && (i & 8) == 8) {
            i &= -9;
        }
        if ((i3 & 4) != 4 && (i = i & (-69)) <= 0) {
            i = 2;
        }
        if (((AdType.FEED_MIX.value() == i2 ? 1007 : 495) & C16090j.f60212c & i) != 0) {
            return i;
        }
        return 2;
    }
}
