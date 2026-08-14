package com.alibaba.analytics.core.sip;

import android.text.TextUtils;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.IStrategyFilter;
import anet.channel.strategy.StrategyCenter;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alibaba.analytics.core.sync.TnetHostPort;
import com.alibaba.analytics.core.sync.TnetHostPortMgr;
import com.alibaba.analytics.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SipStrategyList {
    public Comparator<SipConnStrategy> defaultComparator;
    public IStrategyFilter sipFilter;
    public String currentSip = "";
    public int amdcSipFailCountAll = 0;
    public boolean bFailover = false;
    public List<SipConnStrategy> sipConnStrategyList = new ArrayList();
    public Set<String> sipConnStrategySet = new HashSet();

    public SipStrategyList() {
        this.defaultComparator = null;
        this.sipFilter = null;
        this.defaultComparator = new Comparator<SipConnStrategy>() { // from class: com.alibaba.analytics.core.sip.SipStrategyList.1
            @Override // java.util.Comparator
            public int compare(SipConnStrategy sipConnStrategy, SipConnStrategy sipConnStrategy2) {
                return sipConnStrategy.getFailCount() - sipConnStrategy2.getFailCount();
            }
        };
        this.sipFilter = new IStrategyFilter() { // from class: com.alibaba.analytics.core.sip.SipStrategyList.2
            @Override // anet.channel.strategy.IStrategyFilter
            public boolean accept(IConnStrategy iConnStrategy) {
                return iConnStrategy.getIpType() == 0 && iConnStrategy.getIpSource() == 0 && iConnStrategy.getPort() == 443;
            }
        };
    }

    public TnetHostPort getTnetHostPort() {
        if (this.amdcSipFailCountAll >= SampleSipListener.getInstance().getAmdcSipFailCountAll()) {
            this.bFailover = true;
            this.currentSip = "";
            return null;
        }
        try {
            checkList();
        } catch (Throwable th) {
            Logger.m1867e("SipStrategyList", th, new Object[0]);
        }
        List<SipConnStrategy> list = this.sipConnStrategyList;
        if (list == null || list.isEmpty()) {
            this.currentSip = "";
            return null;
        }
        SipConnStrategy sipConnStrategy = this.sipConnStrategyList.get(0);
        if (sipConnStrategy == null) {
            this.currentSip = "";
            return null;
        }
        if (sipConnStrategy.getFailCount() >= SampleSipListener.getInstance().getAmdcSipFailCount()) {
            this.currentSip = "";
            return null;
        }
        TnetHostPort tnetHostPort = new TnetHostPort();
        tnetHostPort.setHost(sipConnStrategy.getIp());
        tnetHostPort.setType(2);
        tnetHostPort.setSource(2);
        this.currentSip = sipConnStrategy.getIp();
        return tnetHostPort;
    }

    public void response(boolean z) {
        List<SipConnStrategy> list;
        SipConnStrategy sipConnStrategy;
        if (TextUtils.isEmpty(this.currentSip) || (list = this.sipConnStrategyList) == null || list.isEmpty() || (sipConnStrategy = this.sipConnStrategyList.get(0)) == null || !this.currentSip.equalsIgnoreCase(sipConnStrategy.getIp())) {
            return;
        }
        if (z) {
            sipConnStrategy.setFailCount(0);
            this.amdcSipFailCountAll = 0;
        } else {
            sipConnStrategy.countFail();
            this.amdcSipFailCountAll++;
            Collections.sort(this.sipConnStrategyList, this.defaultComparator);
        }
        printSipConnStrategyList();
    }

    public int getAmdcSipNumber() {
        if (this.bFailover) {
            return 0;
        }
        List<IConnStrategy> connStrategy = getConnStrategy();
        printConnStrategyList(connStrategy);
        if (connStrategy != null) {
            return connStrategy.size();
        }
        return 0;
    }

    public final List<IConnStrategy> getConnStrategy() {
        return StrategyCenter.getInstance().getConnStrategyListByHost(TnetHostPortMgr.getInstance().getTnetHostPort().getHost(), this.sipFilter);
    }

    public final void checkList() {
        List<IConnStrategy> connStrategy = getConnStrategy();
        printConnStrategyList(connStrategy);
        if (connStrategy == null || connStrategy.size() == 0) {
            this.sipConnStrategyList.clear();
            this.sipConnStrategySet.clear();
            TnetSipManager.getInstance().setSipCount(0);
            return;
        }
        boolean zShouldRefreshList = shouldRefreshList(connStrategy);
        Logger.m1865d("SipStrategyList", "shouldRefreshList", Boolean.valueOf(zShouldRefreshList));
        if (zShouldRefreshList) {
            this.sipConnStrategyList.clear();
            this.sipConnStrategySet.clear();
            TnetSipManager.getInstance().setSipCount(connStrategy.size());
            for (IConnStrategy iConnStrategy : connStrategy) {
                String ip = iConnStrategy.getIp();
                this.sipConnStrategyList.add(new SipConnStrategy(ip, iConnStrategy.getPort()));
                this.sipConnStrategySet.add(ip);
            }
        }
    }

    public final boolean shouldRefreshList(List<IConnStrategy> list) {
        if (this.sipConnStrategyList.size() != list.size()) {
            return true;
        }
        Iterator<IConnStrategy> it = list.iterator();
        while (it.hasNext()) {
            if (!this.sipConnStrategySet.contains(it.next().getIp())) {
                return true;
            }
        }
        return false;
    }

    public final void printConnStrategyList(List<IConnStrategy> list) {
        if (Logger.isDebug()) {
            if (list == null || list.size() == 0) {
                Logger.m1865d("SipStrategyList", "connStrategyList is Empty");
                return;
            }
            for (IConnStrategy iConnStrategy : list) {
                Logger.m1865d("SipStrategyList", TbAuthConstants.f4322IP, iConnStrategy.getIp(), "port", Integer.valueOf(iConnStrategy.getPort()), "IpType", Integer.valueOf(iConnStrategy.getIpType()), "IpSource", Integer.valueOf(iConnStrategy.getIpSource()));
            }
        }
    }

    public final void printSipConnStrategyList() {
        if (Logger.isDebug()) {
            List<SipConnStrategy> list = this.sipConnStrategyList;
            if (list == null || list.size() == 0) {
                Logger.m1865d("", "sipConnStrategyList is Empty");
                return;
            }
            for (SipConnStrategy sipConnStrategy : this.sipConnStrategyList) {
                Logger.m1865d("SipStrategyList", TbAuthConstants.f4322IP, sipConnStrategy.getIp(), "failCount", Integer.valueOf(sipConnStrategy.getFailCount()));
            }
            Logger.m1865d("SipStrategyList", "amdcSipFailCountAll", Integer.valueOf(this.amdcSipFailCountAll), "AmdcSipFailCountAll config", Integer.valueOf(SampleSipListener.getInstance().getAmdcSipFailCountAll()));
        }
    }
}
