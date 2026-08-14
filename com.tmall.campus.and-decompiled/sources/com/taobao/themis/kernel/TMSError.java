package com.taobao.themis.kernel;

/* JADX INFO: loaded from: classes7.dex */
public class TMSError {
    public String errorCode;
    public String errorDesc;
    public String errorMsg;
    public String errorTitle;
    public String subTitle;
    public static TMSError TMS_ERR_ENGINE_INVALID = new TMSError("TMS_ERR_ENGINE_INVALID", "当前手淘版本不支持这种类型的engine", "升级到客户端最新版本才能打开这个页面");
    public static TMSError TMS_ERR_GET_PREFETCH_APPINFO = new TMSError("TMS_ERR_GET_PREFETCH_APPINFO", "TMS_ERR_GET_PREFETCH_APPINFO", "别紧张，休息一会再来试试吧...");
    public static TMSError TMS_ERR_CANVAS_LOAD_FAIL = new TMSError("TMS_ERR_CANVAS_LOAD_FAIL", "themis_graphics remoteSo 加载失败", "对不起，加载失败，请尝试重新打开当前页面");
    public static TMSError TMS_ERR_CAN_NOT_CREATE_PAGE = new TMSError("TMS_ERR_CAN_NOT_CREATE_PAGE", "Page创建失败", "对不起，加载失败，请尝试重新打开当前页面");
    public static TMSError TMS_TIMEOUT_ERROR = new TMSError("TMS_ERR_TIMEOUT", "时间超时了", "对不起，加载失败，请尝试重新打开当前页面");
    public static TMSError TMS_ERR_WIDGET_DOWNGRADE = new TMSError("TMS_PAGE_ERROR", "页面错误，需要降级", "页面错误，需要降级");
    public static TMSError TMS_ERR_DEPRECATED_DOWNGRADE = new TMSError("TMS_DEPRECATED_DOWNGRADE", "页面错误，需要降级", "页面错误，需要降级");
    public static TMSError TMS_ERR_HIT_SNAPSHOT = new TMSError("TMS_ERR_HITSNAPSHOT", "页面错误，需要降级", "页面错误，需要降级");
    public static TMSError TMS_ERR_PHA_DOWNGRADE = new TMSError("TMS_ERROR_PHA_DOWNGRADE", "PHA轻应用已下线", "PHA轻应用已下线", "应用已下线", "您访问的应用已下线，可以逛逛其它的");

    public static final class Manifest {
        public static final TMSError URL_NOT_MATCH = new TMSError("TMS_ERR_MT_URL_NOT_MATCH", "Manifest内页url与投放链接url不匹配", "对不起，加载失败，请尝试重新打开当前页面");
        public static final TMSError APP_ID_DIS_MATCH = new TMSError("TMS_ERR_MT_APPID_DISMATCH", "当前UniApp打开页面的appID与manifest不匹配", "");
        public static final TMSError URL_EMPTY = new TMSError("TMS_ERR_MT_URL_EMPTY", "Manifest请求URL为空", "对不起，加载失败，请尝试重新打开当前页面");
    }

    public TMSError(String str, String str2, String str3) {
        this.errorCode = str;
        this.errorMsg = str2;
        this.errorDesc = str3;
    }

    public TMSError(String str, String str2, String str3, String str4, String str5) {
        this.errorCode = str;
        this.errorMsg = str2;
        this.errorDesc = str3;
        this.errorTitle = str4;
        this.subTitle = str5;
    }
}
