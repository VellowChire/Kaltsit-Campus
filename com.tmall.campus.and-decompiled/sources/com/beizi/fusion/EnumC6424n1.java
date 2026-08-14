package com.beizi.fusion;

import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.kwad.library.solder.lib.ext.PluginError;

/* JADX INFO: renamed from: com.beizi.fusion.n1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6424n1 {
    ERROR_NO_FILL(2001, "no bid model fill"),
    ERROR_RESPONSE_PARSE_FAILED(2002, "ad response parse failed"),
    ERROR_SDK_NOT_INIT(2003, "sdk not init"),
    ERROR_REQUEST_TOO_OFTEN(2004, "request too often"),
    ERROR_AD_BEING_COMPLAINED(2005, "ad type being complained"),
    ERROR_REQUEST_TIME_OUT(2006, "request timeout"),
    ERROR_REQUEST_FAILED(2007, "request error"),
    ERROR_INVALID_CONFIG(2008, "invalid config"),
    ERROR_AD_REQUESTING(PluginError.ERROR_UPD_FILE_NOT_FOUND, "ad is requesting"),
    ERROR_UNITE_CONTROL(2010, "unite control"),
    ERROR_RENDER_FAILED(GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE, "render failed"),
    ERROR_ACTIVITY_ISSUE(GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP, "local activity error"),
    ERROR_INVALID_SPACE_ID(GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE, "invalid space id"),
    ERROR_AD_NOT_READY_TO_SHOW(2014, "ad not ready to show"),
    ERROR_S2S_VERIFICATION_FAILED(2015, "s2s verification failed"),
    ERROR_S2S_EXPRESS_TYPE_ERROR(2016, "s2s express type error"),
    ERROR_UNEXPECTED(2099, "error unexpected");


    /* JADX INFO: renamed from: a */
    private final int f25347a;

    /* JADX INFO: renamed from: b */
    private final String f25348b;

    EnumC6424n1(int i, String str) {
        this.f25347a = i;
        this.f25348b = str;
    }

    /* JADX INFO: renamed from: b */
    public int m23155b() {
        return this.f25347a;
    }

    /* JADX INFO: renamed from: c */
    public String m23156c() {
        return this.f25348b;
    }
}
