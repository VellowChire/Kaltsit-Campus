package anet.channel.heartbeat;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DefaultHeartbeatImpl implements IHeartbeat, Runnable {
    public Session session;
    public volatile long executeTime = 0;
    public volatile boolean isCancelled = false;
    public long interval = 0;

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        this.session = session;
        long heartbeat = session.getConnStrategy().getHeartbeat();
        this.interval = heartbeat;
        if (heartbeat <= 0) {
            this.interval = 45000L;
        }
        submit(this.interval);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        if (this.session == null) {
            return;
        }
        this.isCancelled = true;
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        this.executeTime = System.currentTimeMillis() + this.interval;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.isCancelled) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.executeTime - 1000) {
            submit(this.executeTime - jCurrentTimeMillis);
            return;
        }
        if (!GlobalAppRuntimeInfo.isAppBackground()) {
            this.session.ping(true);
            submit(this.interval);
        } else {
            Session session = this.session;
            ALog.m356e("awcn.DefaultHeartbeatImpl", "close session in background", session.mSeq, "session", session);
            this.session.close(false, "background close");
        }
    }

    public final void submit(long j) {
        try {
            this.executeTime = System.currentTimeMillis() + j;
            ThreadPoolExecutorFactory.submitScheduledTask(this, j + 50, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            ALog.m355e("awcn.DefaultHeartbeatImpl", "Submit heartbeat task failed.", this.session.mSeq, e, new Object[0]);
        }
    }
}
