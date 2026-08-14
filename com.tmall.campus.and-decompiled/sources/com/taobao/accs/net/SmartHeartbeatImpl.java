package com.taobao.accs.net;

import android.os.SystemClock;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.heartbeat.IHeartbeat;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.mass.MassClient;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class SmartHeartbeatImpl implements IHeartbeat, Runnable {
    public static final int BACKGROUND_INTERVAL = 270000;
    public static final int FOREGROUND_INTERVAL = 45000;
    private static final String TAG = "SmartHeartbeatImpl";
    private Future future;
    private InAppConnection inAppConnection;
    private long interval;
    private Session session;
    private volatile int state;
    private long lastRescheduleTimeMill = 0;
    private boolean isForeSendState = false;

    public SmartHeartbeatImpl(InAppConnection inAppConnection, int i) {
        this.inAppConnection = inAppConnection;
        this.state = i;
    }

    public void setState(int i) {
        if (this.state != i) {
            ALog.m78456e(TAG, "reset state, last state: " + this.state + " current state: " + i, new Object[0]);
            this.state = i;
            this.isForeSendState = false;
            if (this.state == 1) {
                setInterval();
                reSchedule();
            }
        }
    }

    private void setInterval() {
        if (this.state == 0) {
            this.interval = OrangeAdapter.getBackInterval(GlobalClientInfo.getContext());
        } else {
            this.interval = OrangeAdapter.getForeInterval(GlobalClientInfo.getContext());
        }
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        HeartbeatManager.getInstance(GlobalClientInfo.getContext()).set();
        this.session = session;
        setInterval();
        ALog.m78457i(TAG, "heartbeat start", session.mSeq, "session", session, "interval", Long.valueOf(this.interval));
        submit(this.interval);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        Future future;
        String str = TAG;
        Session session = this.session;
        ALog.m78457i(str, "heartbeat stop", session.mSeq, "session", session);
        if (this.session == null || (future = this.future) == null) {
            return;
        }
        future.cancel(true);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        ALog.m78456e(TAG, "reSchedule ", new Object[0]);
        if (OrangeAdapter.normalChangesEnabled() || this.interval == 0) {
            setInterval();
        }
        submit(this.interval);
        HeartbeatManager.getInstance(GlobalClientInfo.getContext()).set();
    }

    @Override // java.lang.Runnable
    public void run() {
        ALog.m78456e(TAG, "ping ", new Object[0]);
        if (this.lastRescheduleTimeMill > 0 && this.interval == 45000) {
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_HB_DELAY, "", (int) ((SystemClock.elapsedRealtime() - this.lastRescheduleTimeMill) / 1000));
        }
        try {
            Session session = AccsSessionCenter.get(SessionCenter.getInstance(this.inAppConnection.getAppkey()), this.inAppConnection.getHost(null), 0L);
            this.session = session;
            if (session != null) {
                session.ping(true);
                InAppConnection.lastPingTimeMill = SystemClock.elapsedRealtime();
            }
        } catch (Exception e) {
            ALog.m78455e(TAG, "get session null", e, new Object[0]);
        }
        String str = TAG;
        ALog.m78456e(str, "logBackState", "state", Integer.valueOf(this.state), "sendBackState", Boolean.valueOf(this.inAppConnection.getSendBackState()));
        if (this.state == 0 && !this.inAppConnection.getSendBackState()) {
            this.inAppConnection.setSendBackState(true);
            InAppConnection inAppConnection = this.inAppConnection;
            inAppConnection.sendMessage(Message.buildBackground(inAppConnection.getHost(null)), true);
            if (!MassClient.getInstance().getTopicsByService("powermsg").isEmpty()) {
                ALog.m78457i(str, "send mass background state frame", new Object[0]);
                InAppConnection inAppConnection2 = this.inAppConnection;
                inAppConnection2.sendMessage(Message.buildMassMessage(inAppConnection2.getAppkey(), C3793d.f5690u, "powermsg", this.inAppConnection.getHost(null), this.inAppConnection.mConfigTag, GlobalClientInfo.getContext()), true);
            }
            ALog.m78457i(str, "send background state frame", new Object[0]);
        }
        if (OrangeAdapter.isSendForeStateInHeartbeat() && this.state == 1 && !this.isForeSendState) {
            ALog.m78457i(str, "resend fore state", new Object[0]);
            InAppConnection inAppConnection3 = this.inAppConnection;
            inAppConnection3.sendMessage(Message.buildForeground(inAppConnection3.getHost(null)), true);
            this.isForeSendState = true;
        }
        if (this.state == 0 && this.inAppConnection.getSendBackState()) {
            this.interval = OrangeAdapter.getBackInterval(GlobalClientInfo.getContext());
        }
        reSchedule();
    }

    private synchronized void submit(long j) {
        try {
            try {
                ALog.m78456e(TAG, "submit ping current delay: " + (j / 1000) + "s", new Object[0]);
                Future future = this.future;
                if (future != null) {
                    future.cancel(false);
                    this.future = null;
                }
                this.future = ThreadPoolExecutorFactory.getSendScheduledExecutor().schedule(this, j + 50, TimeUnit.MILLISECONDS);
                this.lastRescheduleTimeMill = SystemClock.elapsedRealtime();
            } catch (Exception e) {
                ALog.m78456e(TAG, "Submit heartbeat task failed.", this.session.mSeq, e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
