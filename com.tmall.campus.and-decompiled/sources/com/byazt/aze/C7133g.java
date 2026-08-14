package com.byazt.aze;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.byazt.ohi.C9293a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: renamed from: com.byazt.aze.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C7133g {
    /* JADX INFO: renamed from: vf */
    public static String m29149vf(Context context) {
        return m29150vf(m29148t(context));
    }

    /* JADX INFO: renamed from: vf */
    public static String m29150vf(C9293a.a aVar) {
        try {
            int i = AnonymousClass1.f29794vf[aVar.ordinal()];
            if (i == 1) {
                return UtilityImpl.NET_TYPE_WIFI;
            }
            if (i == 2) {
                return UtilityImpl.NET_TYPE_2G;
            }
            if (i == 3) {
                return UtilityImpl.NET_TYPE_3G;
            }
            if (i == 4) {
                return UtilityImpl.NET_TYPE_4G;
            }
            if (i != 5) {
                return "";
            }
            return "mobile";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.byazt.aze.g$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 431, 131})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f29794vf;

        static {
            int[] iArr = new int[C9293a.a.values().length];
            f29794vf = iArr;
            try {
                iArr[C9293a.a.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29794vf[C9293a.a.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29794vf[C9293a.a.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29794vf[C9293a.a.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29794vf[C9293a.a.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static C9293a.a m29148t(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return C9293a.a.NONE;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return C9293a.a.WIFI;
                }
                if (type == 0) {
                    switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return C9293a.a.MOBILE_3G;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            return C9293a.a.MOBILE;
                        case 13:
                            return C9293a.a.MOBILE_4G;
                    }
                }
                return C9293a.a.MOBILE;
            }
            return C9293a.a.NONE;
        } catch (Throwable unused) {
            return C9293a.a.MOBILE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29147a(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                if (activeNetworkInfo.isAvailable()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
