package com.huawei.updatesdk.p860a.p869b.p872c.p873c;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12818d extends AbstractC12816b {
    public static final int ERROR = 1;
    public static final int NETWORK_ERROR = 3;

    /* JADX INFO: renamed from: OK */
    public static final int f54008OK = 0;
    public static final int PROGUARD_ERROR = 6;
    public static final int REQ_PARAM_ERROR = 5;
    public static final int RTN_CODE_OK = 0;
    public static final int TIMEOUT = 2;
    private String reason;
    private int responseCode = 1;
    private int rtnCode_ = 0;
    private a errCause = a.NORMAL;
    private int httpRespondeCode = 0;

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.c.d$a */
    public enum a {
        NORMAL,
        NO_NETWORK,
        JSON_ERROR,
        PARAM_ERROR,
        IO_EXCEPTION,
        CONNECT_EXCEPTION,
        UNKNOWN_EXCEPTION,
        NO_PROGUARD
    }

    /* JADX INFO: renamed from: a */
    public a m57758a() {
        return this.errCause;
    }

    /* JADX INFO: renamed from: a */
    public void m57759a(int i) {
        this.httpRespondeCode = i;
    }

    /* JADX INFO: renamed from: a */
    public void m57760a(a aVar) {
        this.errCause = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m57761a(String str) {
        this.reason = str;
    }

    /* JADX INFO: renamed from: b */
    public int m57762b() {
        return this.httpRespondeCode;
    }

    /* JADX INFO: renamed from: b */
    public void m57763b(int i) {
        this.responseCode = i;
    }

    /* JADX INFO: renamed from: c */
    public String m57764c() {
        return this.reason;
    }

    /* JADX INFO: renamed from: d */
    public int m57765d() {
        return this.responseCode;
    }

    /* JADX INFO: renamed from: e */
    public int m57766e() {
        return this.rtnCode_;
    }

    /* JADX INFO: renamed from: f */
    public boolean m57767f() {
        return m57765d() == 0 && m57766e() == 0;
    }

    public String toString() {
        return " { \n\tresponseCode: " + m57765d() + "\n\trtnCode_: " + m57766e() + "\n\terrCause: " + m57758a() + "\n}";
    }
}
