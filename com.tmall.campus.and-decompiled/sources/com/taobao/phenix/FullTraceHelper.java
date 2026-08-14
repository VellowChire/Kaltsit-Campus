package com.taobao.phenix;

import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.phenix.request.ImageUriInfo;

/* JADX INFO: loaded from: classes6.dex */
public class FullTraceHelper {
    public static String BIZ_REQ_PROCESS_START = "bizReqProcessStart";
    public static String BIZ_REQ_START = "bizReqStart";
    public static String BIZ_RSP_CB_DISPATCH = "bizRspCbDispatch";
    public static String BIZ_RSP_CB_END = "bizRspCbEnd";
    public static String BIZ_RSP_CB_START = "bizRspCbStart";
    public static String BIZ_RSP_PROCESS_START = "bizRspProcessStart";

    public static void recordReqStart(ImageStatistics imageStatistics) {
        imageStatistics.setRequestStartTime(System.currentTimeMillis());
        log(imageStatistics, BIZ_REQ_START, "url=" + getPath(imageStatistics));
    }

    public static void recordReqProcessStart(ImageStatistics imageStatistics) {
        imageStatistics.mReqProcessStart = System.currentTimeMillis();
        log(imageStatistics, BIZ_REQ_PROCESS_START);
    }

    public static void recordRspProcessStart(ImageStatistics imageStatistics) {
        imageStatistics.mRspProcessStart = System.currentTimeMillis();
        log(imageStatistics, BIZ_RSP_PROCESS_START);
    }

    public static void recordRspCbStart(ImageStatistics imageStatistics) {
        imageStatistics.mRspCbStart = System.currentTimeMillis();
        log(imageStatistics, BIZ_RSP_CB_START);
    }

    public static void recordRspCbDispatch(ImageStatistics imageStatistics) {
        imageStatistics.mRspCbDispatch = System.currentTimeMillis();
        log(imageStatistics, BIZ_RSP_CB_DISPATCH);
    }

    public static void recordRspCbEnd(ImageStatistics imageStatistics) {
        imageStatistics.mRspCbEnd = System.currentTimeMillis();
        log(imageStatistics, BIZ_RSP_CB_END);
    }

    public static void log(ImageStatistics imageStatistics, String str) {
        log(imageStatistics, str, "");
    }

    public static void log(ImageStatistics imageStatistics, String str, String str2) {
        Phenix.instance().getImageFlowMonitor();
    }

    public static String getPath(ImageStatistics imageStatistics) {
        ImageUriInfo uriInfo;
        if (imageStatistics != null && (uriInfo = imageStatistics.getUriInfo()) != null) {
            return uriInfo.getPath();
        }
        return "";
    }
}
