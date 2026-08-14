package com.taobao.p1477uc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class UCSoSettings implements Serializable {
    private static UCSoSettings instance;
    public String UC_CORE_URL_32;
    public String UC_CORE_URL_64;
    public String UC_CORE_URL_DEBUG_32;
    public String UC_CORE_URL_DEBUG_64;
    public String UC_CORE_URL_DEBUG_X86;
    public String UC_PLAYER_URL;
    public String UC_CORE_TYPE = "thin";
    public String UC_CORE_THICK = "false";
    public String UC_DEBUGGABLE = "false";

    public static UCSoSettings getInstance() {
        if (instance == null) {
            synchronized (UCSoSettings.class) {
                try {
                    if (instance == null) {
                        instance = new UCSoSettings();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public UCSoSettings setUCPlayerUrl(String str) {
        this.UC_PLAYER_URL = str;
        return this;
    }

    public UCSoSettings setUCCoreDebug32(String str) {
        this.UC_CORE_URL_DEBUG_32 = str;
        return this;
    }

    public UCSoSettings setUCCoreDebug64(String str) {
        this.UC_CORE_URL_DEBUG_64 = str;
        return this;
    }

    public UCSoSettings setUCCoreRelease32(String str) {
        this.UC_CORE_URL_32 = str;
        return this;
    }

    public UCSoSettings setUCCoreRelease64(String str) {
        this.UC_CORE_URL_64 = str;
        return this;
    }
}
