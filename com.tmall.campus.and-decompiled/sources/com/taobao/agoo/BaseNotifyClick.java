package com.taobao.agoo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.agoo.BaseNotifyClickActivity;
import java.util.Iterator;
import java.util.Set;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.MsgDO;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseNotifyClick {
    public AgooFactory agooFactory;
    public Context context;
    public String msgSource;
    public NotifManager notifyManager;

    public abstract void onMessage(Intent intent);

    public void onCreate(Context context, Intent intent) {
        ALog.m78457i("accs.BaseNotifyClick", "onCreate", new Object[0]);
        this.context = context;
        buildMessage(intent);
    }

    public void onNewIntent(Intent intent) {
        ALog.m78457i("accs.BaseNotifyClick", "onNewIntent", new Object[0]);
        buildMessage(intent);
    }

    public final void buildMessage(final Intent intent) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.agoo.BaseNotifyClick.1
            @Override // java.lang.Runnable
            public void run() {
                Intent intent2 = null;
                try {
                    Intent intent3 = intent;
                    if (intent3 != null) {
                        String msgByThirdPush = BaseNotifyClick.this.parseMsgByThirdPush(intent3);
                        if (!TextUtils.isEmpty(msgByThirdPush) && !TextUtils.isEmpty(BaseNotifyClick.this.msgSource)) {
                            if (BaseNotifyClick.this.notifyManager == null) {
                                BaseNotifyClick.this.notifyManager = new NotifManager();
                            }
                            if (BaseNotifyClick.this.agooFactory == null) {
                                BaseNotifyClick.this.agooFactory = new AgooFactory();
                                BaseNotifyClick.this.agooFactory.init(BaseNotifyClick.this.context, BaseNotifyClick.this.notifyManager, null);
                            }
                            Bundle bundleMsgReceiverPreHandler = BaseNotifyClick.this.agooFactory.msgReceiverPreHandler(msgByThirdPush.getBytes("UTF-8"), BaseNotifyClick.this.msgSource, null, false);
                            String string = bundleMsgReceiverPreHandler.getString(AgooConstants.MESSAGE_BODY);
                            ALog.m78457i("accs.BaseNotifyClick", "begin parse EncryptedMsg", new Object[0]);
                            String encryptedMsg = AgooFactory.parseEncryptedMsg(string);
                            if (!TextUtils.isEmpty(encryptedMsg)) {
                                bundleMsgReceiverPreHandler.putString(AgooConstants.MESSAGE_BODY, encryptedMsg);
                            } else {
                                ALog.m78456e("accs.BaseNotifyClick", "parse EncryptedMsg fail, empty", new Object[0]);
                            }
                            Intent intent4 = new Intent();
                            try {
                                intent4.putExtras(bundleMsgReceiverPreHandler);
                                BaseNotifyClick.this.agooFactory.saveMsg(msgByThirdPush.getBytes("UTF-8"), "2");
                                BaseNotifyClick.this.reportClickNotifyMsg(intent4);
                                intent2 = intent4;
                            } catch (Throwable th) {
                                intent2 = intent4;
                                th = th;
                                try {
                                    ALog.m78455e("accs.BaseNotifyClick", "buildMessage", th, new Object[0]);
                                    try {
                                        BaseNotifyClick.this.onMessage(intent2);
                                        return;
                                    } catch (Throwable th2) {
                                        ALog.m78455e("accs.BaseNotifyClick", "onMessage", th2, new Object[0]);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        BaseNotifyClick.this.onMessage(intent2);
                                    } catch (Throwable th4) {
                                        ALog.m78455e("accs.BaseNotifyClick", "onMessage", th4, new Object[0]);
                                    }
                                    throw th3;
                                }
                            }
                        } else {
                            ALog.m78456e("accs.BaseNotifyClick", "parseMsgFromNotifyListener null!!", "source", BaseNotifyClick.this.msgSource);
                        }
                    }
                    try {
                        BaseNotifyClick.this.onMessage(intent2);
                    } catch (Throwable th5) {
                        ALog.m78455e("accs.BaseNotifyClick", "onMessage", th5, new Object[0]);
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        });
    }

    public final String parseMsgByThirdPush(Intent intent) {
        String msgFromIntent;
        Set<BaseNotifyClickActivity.INotifyListener> set = BaseNotifyClickActivity.notifyListeners;
        if (set != null && set.size() > 0) {
            Iterator<BaseNotifyClickActivity.INotifyListener> it = BaseNotifyClickActivity.notifyListeners.iterator();
            msgFromIntent = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BaseNotifyClickActivity.INotifyListener next = it.next();
                String msgFromIntent2 = next.parseMsgFromIntent(intent);
                if (!TextUtils.isEmpty(msgFromIntent2)) {
                    this.msgSource = next.getMsgSource();
                    msgFromIntent = msgFromIntent2;
                    break;
                }
                msgFromIntent = msgFromIntent2;
            }
        } else {
            ALog.m78456e("accs.BaseNotifyClick", "no impl, try use default impl to parse intent!", new Object[0]);
            BaseNotifyClickActivity.INotifyListener defaultHuaweiMsgParseImpl = new DefaultHuaweiMsgParseImpl();
            msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultXiaomiMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultHonorMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultOppoMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultVivoMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                defaultHuaweiMsgParseImpl = new DefaultMeizuMsgParseImpl();
                msgFromIntent = defaultHuaweiMsgParseImpl.parseMsgFromIntent(intent);
            }
            if (TextUtils.isEmpty(msgFromIntent)) {
                AppMonitorAdapter.commitCount("accs", "error", "parse 3push error", 0.0d);
            } else {
                this.msgSource = defaultHuaweiMsgParseImpl.getMsgSource();
                AppMonitorAdapter.commitCount("accs", "error", "parse 3push default " + this.msgSource, 0.0d);
            }
        }
        ALog.m78457i("accs.BaseNotifyClick", "parseMsgByThirdPush", "result", msgFromIntent, "msgSource", this.msgSource);
        return msgFromIntent;
    }

    public final void reportClickNotifyMsg(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("id");
            String stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            String stringExtra3 = intent.getStringExtra("report");
            String stringExtra4 = intent.getStringExtra(AgooConstants.MESSAGE_EXT);
            MsgDO msgDO = new MsgDO();
            msgDO.msgIds = stringExtra;
            msgDO.extData = stringExtra4;
            msgDO.messageSource = stringExtra2;
            msgDO.reportStr = stringExtra3;
            msgDO.msgStatus = "8";
            ALog.m78457i("accs.BaseNotifyClick", "reportClickNotifyMsg messageId:" + stringExtra + " source:" + stringExtra2 + " reportStr:" + stringExtra3 + " status:" + msgDO.msgStatus, new Object[0]);
            this.notifyManager.report(msgDO, null);
        } catch (Exception e) {
            ALog.m78456e("accs.BaseNotifyClick", "reportClickNotifyMsg exception: " + e, new Object[0]);
        }
    }
}
