package com.bykv.p828vk.component.ttvideo.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Error {
    public static final int AUDIO_HARDWARE_DECODER_WRITE_ERROR = -499978;
    public static final int BUFFERING_TIME_OUT_ERROR = -499982;
    public static final String DataLoaderPreload = "kTTVideoErrorDomainDataLoaderPreload";
    public static final int ERROR_TYPE_CDN = 1003;
    public static final int ERROR_TYPE_PLAYER = 1002;
    public static final int OPEN_TIME_OUT_ERROR = -1414092869;
    public static final int PlayerStateIllegal = -9992;
    public static final int PreloadInvalidParameter = -100001;
    public static final int PreloadMDLStateError = -100002;
    public static final int PreloadSameKeyError = -100003;
    public static final int PreloadTrackEmptyError = -100004;
    public static final int TCP_READ_NETWORK_TIMEOUT = -499793;
    public static final int VIDEO_HARDWARE_DECODER_WRITE_ERROR = -499977;
    public static final String VideoOSPlayer = "kTTVideoErrorDomainVideoOSPlayer";
    public static final String VideoOwnPlayer = "kTTVideoErrorDomainVideoOwnPlayer";

    /* JADX INFO: renamed from: a */
    public int f51884a;

    /* JADX INFO: renamed from: b */
    public int f51885b;

    /* JADX INFO: renamed from: c */
    public String f51886c;

    /* JADX INFO: renamed from: d */
    public String f51887d;

    /* JADX INFO: renamed from: e */
    public Map f51888e;

    public Error(String str, int i) {
        this(str, i, 0);
    }

    public Error(String str, int i, int i2) {
        this(str, i, i2, null);
    }

    public Error(String str, int i, int i2, String str2) {
        this.f51886c = str;
        this.f51884a = i;
        this.f51885b = i2;
        this.f51887d = str2;
        this.f51888e = new HashMap();
    }

    public Error(String str, int i, String str2) {
        this(str, i, 0, str2);
    }

    public int getCode() {
        return this.f51884a;
    }

    public String getDescription() {
        return this.f51887d;
    }

    public String getDomain() {
        return this.f51886c;
    }

    public int getInternalCode() {
        return this.f51885b;
    }

    public Map getParameters() {
        return this.f51888e;
    }

    public int getType() {
        return (this.f51886c.equals(VideoOwnPlayer) && needRestartPlayer()) ? 1002 : 1003;
    }

    public boolean needFallbackOS() {
        int i = this.f51884a;
        return i == -499978 || i == -499977;
    }

    public boolean needRestartPlayer() {
        int i = this.f51884a;
        return i == -499999 || i == -499997 || i == -499996 || i == -499992 || i == -499991 || i == -499990 || i == -499989 || i == -2139062143;
    }

    public boolean notNeedRetry() {
        int i = this.f51884a;
        return i == -499982 || i == -499793 || i == -1414092869;
    }

    public String toString() {
        Object[] objArr = new Object[4];
        objArr[0] = this.f51886c;
        objArr[1] = Integer.valueOf(this.f51884a);
        objArr[2] = Integer.valueOf(this.f51885b);
        String str = this.f51887d;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("domain:%s, code:%d, internalCode:%d, description:%s", objArr);
    }
}
