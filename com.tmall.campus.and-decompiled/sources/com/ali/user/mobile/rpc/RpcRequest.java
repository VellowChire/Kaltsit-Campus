package com.ali.user.mobile.rpc;

import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.rpc.filter.IAfterFilter;
import com.ali.user.mobile.rpc.filter.IBeforeFilter;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RpcRequest {
    public String API_NAME;
    public String dailyDomain;
    public String onlineDomain;
    public String preDomain;
    public int requestSite;
    public String VERSION = "1.0";
    public boolean NEED_ECODE = false;
    public boolean NEED_SESSION = false;
    public int timeoutMilliSecond = 7000;
    public boolean SHOW_LOGIN_UI = true;
    public ArrayList<String> paramNames = new ArrayList<>();
    public ArrayList<Object> paramValues = new ArrayList<>();
    protected final List<IBeforeFilter> beforeFilters = new LinkedList();
    protected final List<IAfterFilter> afterFilters = new LinkedList();
    public int connectionTimeoutMilliSecond = DataProviderFactory.getDataProvider().getMtopTimeOutMS();
    public int socketTimeoutMilliSecond = DataProviderFactory.getDataProvider().getMtopTimeOutMS();

    public void addParam(String str, Object obj) {
        this.paramNames.add(str);
        this.paramValues.add(obj);
    }

    public void addAfter(IAfterFilter iAfterFilter) {
        this.afterFilters.add(iAfterFilter);
    }

    public List<IAfterFilter> getAfterFilters() {
        return this.afterFilters;
    }

    public String toString() {
        return "RpcRequest{API_NAME='" + this.API_NAME + DinamicTokenizer.TokenSQ + ", VERSION='" + this.VERSION + DinamicTokenizer.TokenSQ + ", dailyDomain='" + this.dailyDomain + DinamicTokenizer.TokenSQ + ", preDomain='" + this.preDomain + DinamicTokenizer.TokenSQ + ", onlineDomain='" + this.onlineDomain + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
