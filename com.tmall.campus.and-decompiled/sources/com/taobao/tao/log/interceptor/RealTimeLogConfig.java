package com.taobao.tao.log.interceptor;

import androidx.annotation.Keep;
import com.anythink.core.common.p117d.C4559i;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.tao.log.LogLevel;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class RealTimeLogConfig {
    public String token = String.valueOf(System.currentTimeMillis());
    public boolean enable = true;
    public long expireTime = System.currentTimeMillis() + C4559i.l.f11439a;
    public long version = 0;
    public int level = LogLevel.E.ordinal();
    public List<String> moduleList = null;
    public List<String> tagList = null;
    public boolean needWifi = false;
    public int updateInterval = 10;
    public int bufferSize = 2097152;
    public int compressSize = 409600;
    public int sendBufferSize = 204800;

    public String toString() {
        return "RealTimeLogConfig{token='" + this.token + DinamicTokenizer.TokenSQ + ", enable=" + this.enable + ", expireTime=" + this.expireTime + ", version=" + this.version + ", level=" + this.level + ", moduleList=" + this.moduleList + ", tagList=" + this.tagList + ", needWifi=" + this.needWifi + ", updateInterval=" + this.updateInterval + ", bufferSize=" + this.bufferSize + ", compressSize=" + this.compressSize + ", sendBufferSize=" + this.sendBufferSize + DinamicTokenizer.TokenRBR;
    }
}
