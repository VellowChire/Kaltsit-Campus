package com.octopus.p1218ad.p1219a;

/* JADX INFO: renamed from: com.octopus.ad.a.g */
/* JADX INFO: compiled from: EnumType.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17091g {

    /* JADX INFO: renamed from: com.octopus.ad.a.g$i */
    /* JADX INFO: compiled from: EnumType.java */
    public enum i {
        SRC_UNKNOWN(0),
        SRC_APP(1),
        SRC_WAP(2),
        SRC_PC(3),
        SRC_TEST(4);


        /* JADX INFO: renamed from: f */
        private final int f62763f;

        i(int i) {
            this.f62763f = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$g */
    /* JADX INFO: compiled from: EnumType.java */
    public enum g {
        REQ_UNKNOWN(0),
        REQ_AD(1),
        REQ_WIFI_PRELOAD(2);


        /* JADX INFO: renamed from: d */
        private final int f62751d;

        g(int i) {
            this.f62751d = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$e */
    /* JADX INFO: compiled from: EnumType.java */
    public enum e {
        PLATFORM_UNKNOWN(0),
        PLATFORM_IOS(1),
        PLATFORM_ANDROID(2),
        PLATFORM_OTHER(3);


        /* JADX INFO: renamed from: e */
        private final int f62738e;

        e(int i) {
            this.f62738e = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$b */
    /* JADX INFO: compiled from: EnumType.java */
    public enum b {
        DEVICE_UNKNOWN(0),
        DEVICE_PHONE(1),
        DEVICE_FLAT(2),
        DEVICE_WEAR(3),
        DEVICE_PC(4),
        DEVICE_OTHER(5);


        /* JADX INFO: renamed from: g */
        private final int f62716g;

        b(int i) {
            this.f62716g = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$d */
    /* JADX INFO: compiled from: EnumType.java */
    public enum d {
        NET_UNKNOWN(0),
        NET_3G(1),
        NET_4G(2),
        NET_5G(3),
        NET_WIFI(4),
        NET_OTHER(5),
        NET_2G(6);


        /* JADX INFO: renamed from: h */
        private final int f62732h;

        /* JADX INFO: renamed from: a */
        public final int m74071a() {
            return this.f62732h;
        }

        /* JADX INFO: renamed from: a */
        public static d m74070a(int i) {
            switch (i) {
                case 0:
                    return NET_UNKNOWN;
                case 1:
                    return NET_3G;
                case 2:
                    return NET_4G;
                case 3:
                    return NET_5G;
                case 4:
                    return NET_WIFI;
                case 5:
                    return NET_OTHER;
                case 6:
                    return NET_2G;
                default:
                    return null;
            }
        }

        d(int i) {
            this.f62732h = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$c */
    /* JADX INFO: compiled from: EnumType.java */
    public enum c {
        ISP_UNKNOWN(0),
        ISP_CN_MOBILE(1),
        ISP_CN_UNICOM(2),
        ISP_CN_TEL(3),
        ISP_OTHER(4);


        /* JADX INFO: renamed from: f */
        private final int f62723f;

        /* JADX INFO: renamed from: a */
        public final int m74069a() {
            return this.f62723f;
        }

        /* JADX INFO: renamed from: a */
        public static c m74068a(int i) {
            if (i == 0) {
                return ISP_UNKNOWN;
            }
            if (i == 1) {
                return ISP_CN_MOBILE;
            }
            if (i == 2) {
                return ISP_CN_UNICOM;
            }
            if (i == 3) {
                return ISP_CN_TEL;
            }
            if (i != 4) {
                return null;
            }
            return ISP_OTHER;
        }

        c(int i) {
            this.f62723f = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$h */
    /* JADX INFO: compiled from: EnumType.java */
    public enum h {
        SCREEN_DIRECTION_UNKOWN(0),
        PORTRAIT(1),
        LANDSCAPE(2);


        /* JADX INFO: renamed from: d */
        private final int f62756d;

        /* JADX INFO: renamed from: a */
        public static h m74073a(int i) {
            if (i == 0) {
                return SCREEN_DIRECTION_UNKOWN;
            }
            if (i == 1) {
                return PORTRAIT;
            }
            if (i != 2) {
                return null;
            }
            return LANDSCAPE;
        }

        h(int i) {
            this.f62756d = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$a */
    /* JADX INFO: compiled from: EnumType.java */
    public enum a {
        ADP_UNKNOWN(0),
        ADP_REWARD(1),
        ADP_SPLASH(2),
        ADP_INTERSTITIAL(3),
        ADP_BANNER(4),
        ADP_FULL_SCREEN(5),
        ADP_NATIVE(6),
        ADP_DRAW(7);


        /* JADX INFO: renamed from: i */
        private final int f62708i;

        /* JADX INFO: renamed from: a */
        public static a m74067a(int i) {
            switch (i) {
                case 0:
                    return ADP_UNKNOWN;
                case 1:
                    return ADP_REWARD;
                case 2:
                    return ADP_SPLASH;
                case 3:
                    return ADP_INTERSTITIAL;
                case 4:
                    return ADP_BANNER;
                case 5:
                    return ADP_FULL_SCREEN;
                case 6:
                    return ADP_NATIVE;
                case 7:
                    return ADP_DRAW;
                default:
                    return null;
            }
        }

        a(int i) {
            this.f62708i = i;
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.a.g$f */
    /* JADX INFO: compiled from: EnumType.java */
    public enum f {
        RENDER_UNKNOWN(0),
        RENDER_VIDEO(1),
        RENDER_PIC(2),
        RENDER_H5(3),
        RENDER_JSON(4),
        RENDER_VAST_VIDEO(5);


        /* JADX INFO: renamed from: g */
        private final int f62746g;

        /* JADX INFO: renamed from: a */
        public static f m74072a(int i) {
            if (i == 0) {
                return RENDER_UNKNOWN;
            }
            if (i == 1) {
                return RENDER_VIDEO;
            }
            if (i == 2) {
                return RENDER_PIC;
            }
            if (i == 3) {
                return RENDER_H5;
            }
            if (i == 4) {
                return RENDER_JSON;
            }
            if (i != 5) {
                return null;
            }
            return RENDER_VAST_VIDEO;
        }

        f(int i) {
            this.f62746g = i;
        }
    }
}
