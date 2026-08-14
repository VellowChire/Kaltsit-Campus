package anet.channel.heartbeat;

import anet.channel.Session;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class SelfKillHeartbeatImpl implements IHeartbeat, Runnable {
    public Session session = null;
    public volatile boolean isCancelled = false;
    public volatile long expectSelfKillTime = System.currentTimeMillis();

    @Override // anet.channel.heartbeat.IHeartbeat
    public void start(Session session) {
        if (session == null) {
            throw new NullPointerException("session is null");
        }
        this.session = session;
        this.expectSelfKillTime = System.currentTimeMillis() + 45000;
        ThreadPoolExecutorFactory.submitScheduledTask(this, 45000L, TimeUnit.MILLISECONDS);
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void stop() {
        this.isCancelled = true;
    }

    @Override // anet.channel.heartbeat.IHeartbeat
    public void reSchedule() {
        this.expectSelfKillTime = System.currentTimeMillis() + 45000;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.isCancelled) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.expectSelfKillTime - 1000) {
            ThreadPoolExecutorFactory.submitScheduledTask(this, this.expectSelfKillTime - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
            return;
        }
        Session session = this.session;
        ALog.m356e("awcn.IdleSessionChecker", "close idle session.", session.mSeq, "isDeprecated", Boolean.valueOf(session.isDeprecated));
        this.session.close(false, "idle close");
    }
}
