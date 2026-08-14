package com.byakv.p248s;

import com.byazt.p674tf.InterfaceC10113vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10113vf
public enum YogaLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    VERBOSE(4),
    FATAL(5);


    /* JADX INFO: renamed from: mj */
    public final int f28098mj;

    YogaLogLevel(int i) {
        this.f28098mj = i;
    }

    @InterfaceC10113vf
    public static YogaLogLevel fromInt(int i) {
        if (i == 0) {
            return ERROR;
        }
        if (i == 1) {
            return WARN;
        }
        if (i == 2) {
            return INFO;
        }
        if (i == 3) {
            return DEBUG;
        }
        if (i == 4) {
            return VERBOSE;
        }
        if (i == 5) {
            return FATAL;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }
}
