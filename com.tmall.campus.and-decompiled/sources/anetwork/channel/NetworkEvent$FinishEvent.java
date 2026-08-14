package anetwork.channel;

import anetwork.channel.statist.StatisticData;

/* JADX INFO: loaded from: classes.dex */
public interface NetworkEvent$FinishEvent {
    String getDesc();

    int getHttpCode();

    StatisticData getStatisticData();
}
