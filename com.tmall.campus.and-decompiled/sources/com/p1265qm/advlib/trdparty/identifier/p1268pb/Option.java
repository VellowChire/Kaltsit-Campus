package com.p1265qm.advlib.trdparty.identifier.p1268pb;

/* JADX INFO: loaded from: classes6.dex */
public class Option {
    public static final int ReportPolicyBatch = 2;
    public static final int ReportPolicyInterval = 1;
    public static final int ReportPolicyNoReport = 3;
    private int report = 3;
    private int interval = 90;
    private boolean isUpTouch = true;
    private boolean isUpGyro = true;
    private boolean bReportJSData = false;
    private String turl = "";
    private String rurl = "";
    private boolean isAppList = true;
    private boolean fcUpload = true;
    private boolean httpsVerify = false;

    public static int getReportPolicyBatch() {
        return 2;
    }

    public static int getReportPolicyInterval() {
        return 1;
    }

    public static int getReportPolicyNoReport() {
        return 3;
    }

    public int getInterval() {
        return this.interval;
    }

    public int getReport() {
        return this.report;
    }

    public String getRurl() {
        return this.rurl;
    }

    public String getTurl() {
        return this.turl;
    }

    public boolean isAppList() {
        return this.isAppList;
    }

    public boolean isHttpsVerify() {
        return this.httpsVerify;
    }

    public boolean isUpGyro() {
        return this.isUpGyro;
    }

    public boolean isUpTouch() {
        return this.isUpTouch;
    }

    public boolean isbReportJSData() {
        return this.bReportJSData;
    }

    public boolean needFcUpload() {
        return this.fcUpload;
    }

    public void setAppList(boolean z) {
        this.isAppList = z;
    }

    public void setFcUpload(boolean z) {
        this.fcUpload = z;
    }

    public void setHttpsVerify(boolean z) {
        this.httpsVerify = z;
    }

    public void setInterval(int i) {
        this.interval = i;
    }

    public void setReport(int i) {
        this.report = i;
    }

    public void setRurl(String str) {
        this.rurl = str;
    }

    public void setTurl(String str) {
        this.turl = str;
    }

    public void setUpGyro(boolean z) {
        this.isUpGyro = z;
    }

    public void setUpTouch(boolean z) {
        this.isUpTouch = z;
    }

    public void setbReportJSData(boolean z) {
        this.bReportJSData = z;
    }
}
