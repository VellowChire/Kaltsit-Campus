package com.byazt.p611qp;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qp.ju */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9639ju {
    String getCacheParentDir();

    String getCid();

    String getCodeId();

    int getConnectTimeOutMills();

    long getCurrent();

    InterfaceC9638i getCurrentVideoInfo();

    Object getExtra(String str);

    String getFileNameKey();

    int getHeight();

    String getLogExtra();

    JSONObject getPassThroughJson();

    int getPitayaCacheSize();

    int getPitayaCode();

    String getPitayaErrorMsg();

    float getPlaySpeedRatio();

    List<String> getPlayTrackUrls();

    int getPlayerType();

    int getPreloadSize();

    int getReadTimeOutMills();

    int getScene();

    int getSourceType();

    String getUrl();

    int getVideoEncodeType();

    InterfaceC9638i getVideoH264();

    InterfaceC9638i getVideoH265();

    long getVideoSize();

    int getVideoSkipResult();

    int getWidth();

    int getWriteTimeOutMills();

    boolean isAudio();

    boolean isH265();

    boolean isPreloadAll();

    boolean isQuiet();

    void putExtra(String str, Object obj);

    Object removeExtra(String str);

    void setAudio(boolean z);

    void setCacheParentDir(String str);

    void setCid(String str);

    void setCodeId(String str);

    void setConnectTimeOutMills(int i);

    void setCurrent(long j);

    void setHeight(int i);

    void setLogExtra(String str);

    void setPlayTrackUrls(List<String> list);

    void setPlayerType(int i);

    void setQuiet(boolean z);

    void setReadTimeOutMills(int i);

    void setScene(int i);

    void setSourceType(int i);

    void setVideoEncodeType(int i);

    void setVideoH264(InterfaceC9638i interfaceC9638i);

    void setVideoH265(InterfaceC9638i interfaceC9638i);

    void setVideoSkipResult(int i);

    void setWidth(int i);

    void setWriteTimeOutMills(int i);
}
