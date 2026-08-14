package com.taobao.analysis.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import com.taobao.android.weex_framework.common.MUSConstants;

/* JADX INFO: loaded from: classes6.dex */
@Monitor(module = "networkPrefer", monitorPoint = "MultiPathFlowMonitor")
public class MultiPathFlowStatistic extends StatObject {

    @Dimension(name = MUSConstants.DATE)
    public String date;

    @Measure(name = "dayFlow")
    public double dayFlowSize;

    @Dimension
    public int flowType;

    @Dimension
    public String ipList;
}
