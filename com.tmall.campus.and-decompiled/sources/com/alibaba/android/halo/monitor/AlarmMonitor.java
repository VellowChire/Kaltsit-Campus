package com.alibaba.android.halo.monitor;

import com.alibaba.android.halo.monitor.bean.AlarmArg;
import com.alibaba.android.halo.monitor.bean.NetworkInfo;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes2.dex */
public class AlarmMonitor extends BaseMonitor {
    public ComponentRenderCalculater calculater;
    public NetworkInfo networkInfo;

    public void commitNetworkRequestStart(String str, String str2) {
        AlarmArg alarmArgBuild = AlarmArg.build("network-request", str2, "commit");
        progressStart(str, str2);
        commitRenderStart(str);
        alarmArgBuild.setNetworkInfo(this.networkInfo);
        commit(alarmArgBuild);
    }

    public void progressStart(String str, String str2) {
        this.networkInfo = new NetworkInfo(str, "mock", initSessionId());
    }

    public void commitNetworkRequestSuccess(String str, String str2, String str3) {
        AlarmArg alarmArgBuild = AlarmArg.build("network-request", str2, "success");
        alarmArgBuild.setNetworkInfo(this.networkInfo, str3);
        commit(alarmArgBuild);
    }

    public void commitNetworkRequestFailed(String str, String str2, String str3, String str4, String str5) {
        AlarmArg alarmArgBuild = AlarmArg.build("network-request", str2, AKBaseAbility.CALLBACK_FAILURE, str4 + '|' + str5);
        alarmArgBuild.setNetworkInfo(this.networkInfo, str3);
        commit(alarmArgBuild);
    }

    public void commitPageAppear() {
        commit("others", AlarmArg.build("page-action", "page-appear", "commit"));
    }

    public void commitPageDisAppear() {
        commit("others", AlarmArg.build("page-action", "page-disappear", "commit"));
    }

    public void commitRenderStart(String str) {
        String str2;
        this.calculater = new ComponentRenderCalculater();
        str.hashCode();
        if (str.equals("render")) {
            str2 = "page-render";
        } else {
            str2 = !str.equals(AtomString.ATOM_async) ? "" : "async-interaction";
        }
        commit("performance", AlarmArg.build(str2, "", "commit"));
    }
}
