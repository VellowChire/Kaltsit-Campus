package com.taobao.monitor.procedure;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.taobao.monitor.common.BundleMap;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureProxy implements IProcedureGroup, IValueCallback {
    public final ProcedureImpl base;
    public final Handler handler;
    public final Handler procedureHandler;

    public ProcedureProxy(ProcedureImpl procedureImpl) {
        if (procedureImpl == null) {
            throw new IllegalArgumentException();
        }
        this.base = procedureImpl;
        Global globalInstance = Global.instance();
        this.procedureHandler = new ProcedureHandler(globalInstance.handler().getLooper());
        this.handler = globalInstance.handler();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public String topicSession() {
        return this.base.topicSession();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure begin() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = this.base;
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure event(String str, Map<String, Object> map) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putSerializable("events", new BundleMap(map));
        messageObtain.setData(bundle);
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure stage(String str, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putLong("timestamp", j);
        messageObtain.setData(bundle);
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure stageIfAbsent(String str, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putLong("timestamp", j);
        messageObtain.setData(bundle);
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBiz(String str, Map<String, Object> map) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putString("bizID", str);
        bundle.putSerializable("properties", new BundleMap(map));
        messageObtain.setData(bundle);
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addProperty(final String str, final Object obj) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.1
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.addProperty(str, obj);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addStatistic(final String str, final Object obj) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.3
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.addStatistic(str, obj);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskBegin(final String str, final long j) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.5
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.onSubTaskBegin(str, j);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskSuccess(final String str, final long j, final Map<String, Object> map) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.6
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.onSubTaskSuccess(str, j, map);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public boolean isAlive() {
        return this.base.isAlive();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure end() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 10;
        messageObtain.obj = this.base;
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure end(boolean z) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", z);
        messageObtain.setData(bundle);
        this.procedureHandler.sendMessage(messageObtain);
        return this;
    }

    public IProcedure base() {
        return this.base;
    }

    @Override // com.taobao.monitor.procedure.IProcedureGroup
    public void removeSubProcedure(IProcedure iProcedure) {
        this.base.removeSubProcedure(iProcedure);
    }

    @Override // com.taobao.monitor.procedure.IProcedureGroup
    public void addSubProcedure(IProcedure iProcedure) {
        this.base.addSubProcedure(iProcedure);
    }

    public final void async(Runnable runnable) {
        this.handler.post(runnable);
    }

    @Override // com.taobao.monitor.procedure.IValueCallback
    public void callback(Value value) {
        this.base.callback(value);
    }

    public static class ProcedureHandler extends Handler {
        public ProcedureHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 0) {
                    ((ProcedureImpl) message.obj).begin();
                } else if (i == 1) {
                    ProcedureImpl procedureImpl = (ProcedureImpl) message.obj;
                    Bundle data = message.getData();
                    procedureImpl.event(data.getString("name"), ((BundleMap) data.getSerializable("events")).getData());
                } else if (i == 2) {
                    ProcedureImpl procedureImpl2 = (ProcedureImpl) message.obj;
                    Bundle data2 = message.getData();
                    procedureImpl2.stage(data2.getString("name"), data2.getLong("timestamp"));
                } else if (i == 4) {
                    ProcedureImpl procedureImpl3 = (ProcedureImpl) message.obj;
                    Bundle data3 = message.getData();
                    procedureImpl3.addBiz(data3.getString("bizID"), ((BundleMap) data3.getSerializable("properties")).getData());
                } else if (i == 5) {
                    ProcedureImpl procedureImpl4 = (ProcedureImpl) message.obj;
                    Bundle data4 = message.getData();
                    procedureImpl4.addBizAbTest(data4.getString("bizID"), ((BundleMap) data4.getSerializable("abTest")).getData());
                } else if (i == 6) {
                    ProcedureImpl procedureImpl5 = (ProcedureImpl) message.obj;
                    Bundle data5 = message.getData();
                    procedureImpl5.addBizStage(data5.getString("bizID"), ((BundleMap) data5.getSerializable(TLogEventConst.PARAM_UPLOAD_STAGE)).getData());
                } else {
                    switch (i) {
                        case 10:
                            ((ProcedureImpl) message.obj).end();
                            break;
                        case 11:
                            ((ProcedureImpl) message.obj).end(message.getData().getBoolean("force"));
                            break;
                        case 12:
                            ProcedureImpl procedureImpl6 = (ProcedureImpl) message.obj;
                            Bundle data6 = message.getData();
                            procedureImpl6.stageIfAbsent(data6.getString("name"), data6.getLong("timestamp"));
                            break;
                    }
                }
            } catch (Exception e) {
                DataLoggerUtils.log("ProcedureProxy", e);
            }
        }
    }
}
