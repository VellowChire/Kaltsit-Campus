package com.byazt.p427hz;

import android.text.TextUtils;
import com.byazt.aju.C6995a;
import com.byazt.p611qp.InterfaceC9638i;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hz.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_TIMEOUT, 80})
public class C8196w implements InterfaceC9639ju, Serializable {

    /* JADX INFO: renamed from: a */
    public int f35793a;

    /* JADX INFO: renamed from: c */
    public int f35794c;

    /* JADX INFO: renamed from: cz */
    public boolean f35796cz;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9638i f35797dt;

    /* JADX INFO: renamed from: h */
    public List<String> f35801h;

    /* JADX INFO: renamed from: i */
    public InterfaceC9638i f35802i;

    /* JADX INFO: renamed from: jq */
    public boolean f35803jq;

    /* JADX INFO: renamed from: ju */
    public int f35804ju;

    /* JADX INFO: renamed from: l */
    public int f35805l;

    /* JADX INFO: renamed from: lg */
    public String f35806lg;

    /* JADX INFO: renamed from: mj */
    public int f35807mj;

    /* JADX INFO: renamed from: ot */
    public int f35808ot;

    /* JADX INFO: renamed from: qa */
    public long f35811qa;

    /* JADX INFO: renamed from: vf */
    public String f35814vf;

    /* JADX INFO: renamed from: w */
    public String f35815w;

    /* JADX INFO: renamed from: z */
    public String f35818z;

    /* JADX INFO: renamed from: y */
    public int f35817y = 204800;

    /* JADX INFO: renamed from: g */
    public int f35800g = 0;

    /* JADX INFO: renamed from: fo */
    public int f35799fo = 0;

    /* JADX INFO: renamed from: tn */
    public long f35813tn = -1;

    /* JADX INFO: renamed from: t */
    public final HashMap<String, Object> f35812t = new HashMap<>();

    /* JADX INFO: renamed from: cp */
    public int f35795cp = 10000;

    /* JADX INFO: renamed from: p */
    public int f35809p = 10000;

    /* JADX INFO: renamed from: e */
    public int f35798e = 10000;

    /* JADX INFO: renamed from: pw */
    public int f35810pw = 0;

    /* JADX INFO: renamed from: ww */
    public JSONObject f35816ww = new JSONObject();

    public C8196w(String str, InterfaceC9638i interfaceC9638i, InterfaceC9638i interfaceC9638i2, int i, int i2) {
        this.f35794c = 0;
        this.f35808ot = 0;
        this.f35815w = str;
        this.f35797dt = interfaceC9638i;
        this.f35802i = interfaceC9638i2;
        this.f35794c = i;
        this.f35808ot = i2;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public JSONObject getPassThroughJson() {
        return this.f35816ww;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPitayaCacheSize() {
        return this.f35816ww.optInt("pitaya_cache_size", 0);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPitayaCode() {
        return this.f35816ww.optInt("pitaya_code", 0);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getPitayaErrorMsg() {
        return this.f35816ww.optString("pitaya_msg");
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getCacheParentDir() {
        return this.f35815w;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCacheParentDir(String str) {
        this.f35815w = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getVideoSkipResult() {
        return this.f35807mj;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoSkipResult(int i) {
        this.f35807mj = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPreloadSize() {
        if (isH265()) {
            return this.f35802i.getVideoPreloadSize();
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i.getVideoPreloadSize();
        }
        return 0;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isAudio() {
        return this.f35803jq;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setAudio(boolean z) {
        this.f35803jq = z;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getCid() {
        return this.f35818z;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCid(String str) {
        this.f35818z = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getWidth() {
        return this.f35805l;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setWidth(int i) {
        this.f35805l = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getHeight() {
        return this.f35804ju;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setHeight(int i) {
        this.f35804ju = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public List<String> getPlayTrackUrls() {
        return this.f35801h;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setPlayTrackUrls(List<String> list) {
        this.f35801h = list;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getLogExtra() {
        return this.f35806lg;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setLogExtra(String str) {
        this.f35806lg = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public long getCurrent() {
        return this.f35811qa;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCurrent(long j) {
        this.f35811qa = j;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isQuiet() {
        return this.f35796cz;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setQuiet(boolean z) {
        this.f35796cz = z;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public long getVideoSize() {
        if (isH265()) {
            return this.f35802i.getSize();
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i.getSize();
        }
        return 0L;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isPreloadAll() {
        if (isH265()) {
            return this.f35802i.isCacheAllVideo();
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i.isCacheAllVideo();
        }
        return true;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getCodeId() {
        return this.f35814vf;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setCodeId(String str) {
        this.f35814vf = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getScene() {
        return this.f35793a;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setScene(int i) {
        this.f35793a = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public boolean isH265() {
        InterfaceC9638i interfaceC9638i;
        return this.f35808ot == 1 && (interfaceC9638i = this.f35802i) != null && !TextUtils.isEmpty(interfaceC9638i.getVideo_url()) && (C6995a.m26877i() == 2 || this.f35794c == 1);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public float getPlaySpeedRatio() {
        if (isH265()) {
            return this.f35802i.getPlay_speed_ratio();
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i.getPlay_speed_ratio();
        }
        return -1.0f;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getUrl() {
        if (isH265()) {
            return this.f35802i.getVideo_url();
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i.getVideo_url();
        }
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public String getFileNameKey() {
        if (isH265()) {
            return this.f35802i.getFileHash();
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i.getFileHash();
        }
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getPlayerType() {
        return this.f35794c;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setPlayerType(int i) {
        this.f35794c = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public synchronized void putExtra(String str, Object obj) {
        this.f35812t.put(str, obj);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public synchronized Object getExtra(String str) {
        return this.f35812t.get(str);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public Object removeExtra(String str) {
        return this.f35812t.remove(str);
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getConnectTimeOutMills() {
        return this.f35795cp;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setConnectTimeOutMills(int i) {
        this.f35795cp = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getReadTimeOutMills() {
        return this.f35809p;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setReadTimeOutMills(int i) {
        this.f35809p = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getWriteTimeOutMills() {
        return this.f35798e;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setWriteTimeOutMills(int i) {
        this.f35798e = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getSourceType() {
        return this.f35810pw;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setSourceType(int i) {
        this.f35810pw = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public int getVideoEncodeType() {
        return this.f35808ot;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoEncodeType(int i) {
        this.f35808ot = i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public InterfaceC9638i getVideoH264() {
        return this.f35797dt;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoH264(InterfaceC9638i interfaceC9638i) {
        this.f35797dt = interfaceC9638i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public InterfaceC9638i getVideoH265() {
        return this.f35802i;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public InterfaceC9638i getCurrentVideoInfo() {
        if (isH265()) {
            return this.f35802i;
        }
        InterfaceC9638i interfaceC9638i = this.f35797dt;
        if (interfaceC9638i != null) {
            return interfaceC9638i;
        }
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9639ju
    public void setVideoH265(InterfaceC9638i interfaceC9638i) {
        this.f35802i = interfaceC9638i;
    }
}
