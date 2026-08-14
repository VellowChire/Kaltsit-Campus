package com.kwad.components.core.pfmonitor.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.utils.C15548ac;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class DiskReportInfo extends AbstractC14472a implements Serializable {
    public static final int STATUS_ERROR = 1;
    public static final int STATUS_NORMAL = 2;
    private static final long serialVersionUID = 7321357294899828707L;
    public String pathList;
    public int status;

    public static DiskReportInfo createErrorInfo(List<C13906f> list) {
        DiskReportInfo diskReportInfo = new DiskReportInfo();
        diskReportInfo.status = 1;
        diskReportInfo.pathList = C15548ac.m70812Y(list).toString();
        return diskReportInfo;
    }

    public static DiskReportInfo createCommonPathListInfo(List<C13906f> list) {
        DiskReportInfo diskReportInfo = new DiskReportInfo();
        diskReportInfo.status = 2;
        diskReportInfo.pathList = C15548ac.m70812Y(list).toString();
        return diskReportInfo;
    }
}
