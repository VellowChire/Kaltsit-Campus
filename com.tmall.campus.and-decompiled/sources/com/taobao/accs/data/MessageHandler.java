package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import com.taobao.accs.antibrush.AntiBrush;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.InAppConnection;
import com.taobao.accs.p1451ut.monitor.DataReceiveMonitor;
import com.taobao.accs.p1451ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p1451ut.monitor.TrafficsMonitor;
import com.taobao.accs.p1451ut.statistics.BindAppStatistic;
import com.taobao.accs.p1451ut.statistics.BindUserStatistic;
import com.taobao.accs.p1451ut.statistics.ReceiveMsgStat;
import com.taobao.accs.p1451ut.statistics.SendAckStatistic;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.MessageStreamReader;
import com.taobao.accs.utl.NoTraceTriggerHelper;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.json.HTTP;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MessageHandler {
    private static final int MESSAGE_ID_CACHE_SIZE = 50;
    private String TAG;
    public AntiBrush mAntiBrush;
    public int mConnectType;
    private BaseConnection mConnection;
    private Context mContext;
    public FlowControl mFlowControl;
    private Message mLastSendMessage;
    private ReceiveMsgStat mReceiveMsgStat;
    protected TrafficsMonitor mTrafficMonitor;
    private ConcurrentMap<Message.C19361Id, Message> unHandleMessage = new ConcurrentHashMap();
    public ConcurrentMap<String, ScheduledFuture<?>> reqTasks = new ConcurrentHashMap();
    private boolean unRevPing = false;
    public String mAccsDeviceToken = "";
    public String mDeviceToken = "";
    private LinkedHashMap<String, String> handledMessageId = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.data.MessageHandler.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 50;
        }
    };
    private Map<String, AssembleMessage> assembleMessageMap = new HashMap();
    private Runnable mRestoreTrafficsRunnable = new Runnable() { // from class: com.taobao.accs.data.MessageHandler.3
        @Override // java.lang.Runnable
        public void run() {
            TrafficsMonitor trafficsMonitor = MessageHandler.this.mTrafficMonitor;
            if (trafficsMonitor != null) {
                trafficsMonitor.restoreTraffics();
            }
        }
    };

    private boolean isNetWorkError(int i) {
        return i == -1 || i == -9 || i == -18 || i == -10 || i == -11;
    }

    public MessageHandler(Context context, BaseConnection baseConnection) {
        String str;
        this.TAG = "MsgRecv_";
        this.mContext = context;
        this.mConnection = baseConnection;
        this.mTrafficMonitor = new TrafficsMonitor(context);
        this.mFlowControl = new FlowControl(this.mContext);
        this.mAntiBrush = new AntiBrush(this.mContext);
        if (baseConnection == null) {
            str = this.TAG;
        } else {
            str = this.TAG + baseConnection.mConfigTag;
        }
        this.TAG = str;
        restoreMessageId();
        restoreTraffics();
    }

    public void onMessage(byte[] bArr) throws IOException {
        onMessage(bArr, null);
    }

    public void onMessage(byte[] bArr, String str) throws IOException {
        onMessage(bArr, str, 0L);
    }

    public void onMessage(byte[] bArr, String str, long j) throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m78457i(this.TAG, "onMessage", "host", str);
        }
        MessageStreamReader messageStreamReader = new MessageStreamReader(bArr);
        try {
            int i6 = messageStreamReader.readByte();
            i = (i6 & 240) >> 4;
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.m78454d(this.TAG, "version:" + i, new Object[0]);
            }
            i2 = i6 & 15;
            if (ALog.isPrintLog(level)) {
                ALog.m78454d(this.TAG, "compress:" + i2, new Object[0]);
            }
            i3 = messageStreamReader.readByte();
            i4 = messageStreamReader.readShort();
            if (ALog.isPrintLog(level)) {
                ALog.m78454d(this.TAG, "totalLen:" + i4, new Object[0]);
            }
            i5 = 0;
        } finally {
            try {
            } finally {
            }
        }
        while (i5 < i4) {
            int i7 = messageStreamReader.readShort();
            int i8 = i5 + 2;
            if (i7 > 0) {
                byte[] bArr2 = new byte[i7];
                messageStreamReader.read(bArr2);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(this.TAG, "buf len:" + i7, new Object[0]);
                }
                handleMessage(i2, bArr2, str, i, i3, j);
                i5 = i8 + i7;
                i4 = i4;
            } else {
                throw new IOException("data format error");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05ca A[Catch: Exception -> 0x04d0, TryCatch #0 {Exception -> 0x04d0, blocks: (B:169:0x04cc, B:175:0x04e0, B:177:0x04fd, B:179:0x0505, B:183:0x0515, B:185:0x0524, B:187:0x0548, B:190:0x0551, B:194:0x056a, B:201:0x0597, B:202:0x05b2, B:204:0x05ca, B:205:0x05d0, B:207:0x05d4, B:209:0x05e0, B:211:0x0622, B:213:0x0638, B:217:0x069c, B:216:0x069b, B:197:0x0571, B:199:0x0579), top: B:250:0x04cc }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05d4 A[Catch: Exception -> 0x04d0, TryCatch #0 {Exception -> 0x04d0, blocks: (B:169:0x04cc, B:175:0x04e0, B:177:0x04fd, B:179:0x0505, B:183:0x0515, B:185:0x0524, B:187:0x0548, B:190:0x0551, B:194:0x056a, B:201:0x0597, B:202:0x05b2, B:204:0x05ca, B:205:0x05d0, B:207:0x05d4, B:209:0x05e0, B:211:0x0622, B:213:0x0638, B:217:0x069c, B:216:0x069b, B:197:0x0571, B:199:0x0579), top: B:250:0x04cc }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0622 A[Catch: Exception -> 0x04d0, TryCatch #0 {Exception -> 0x04d0, blocks: (B:169:0x04cc, B:175:0x04e0, B:177:0x04fd, B:179:0x0505, B:183:0x0515, B:185:0x0524, B:187:0x0548, B:190:0x0551, B:194:0x056a, B:201:0x0597, B:202:0x05b2, B:204:0x05ca, B:205:0x05d0, B:207:0x05d4, B:209:0x05e0, B:211:0x0622, B:213:0x0638, B:217:0x069c, B:216:0x069b, B:197:0x0571, B:199:0x0579), top: B:250:0x04cc }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x069b A[Catch: Exception -> 0x04d0, TryCatch #0 {Exception -> 0x04d0, blocks: (B:169:0x04cc, B:175:0x04e0, B:177:0x04fd, B:179:0x0505, B:183:0x0515, B:185:0x0524, B:187:0x0548, B:190:0x0551, B:194:0x056a, B:201:0x0597, B:202:0x05b2, B:204:0x05ca, B:205:0x05d0, B:207:0x05d4, B:209:0x05e0, B:211:0x0622, B:213:0x0638, B:217:0x069c, B:216:0x069b, B:197:0x0571, B:199:0x0579), top: B:250:0x04cc }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x028f  */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void handleMessage(int i, byte[] bArr, String str, int i2, int i3, long j) throws IOException {
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z;
        byte[] bArrPutBurstMessage;
        Map<Integer, String> map;
        boolean z2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z3;
        Map<Integer, String> map2;
        String str12;
        long j2;
        Map<Integer, String> map3;
        String str13;
        int i4;
        long j3;
        long j4;
        byte[] bArr2;
        Object obj;
        boolean z4;
        String str14;
        String str15;
        Map<Integer, String> map4;
        String str16;
        String str17;
        boolean z5;
        String str18;
        String str19;
        long j5;
        String str20;
        long j6;
        DataReceiveMonitor dataReceiveMonitor;
        int i5;
        boolean z6;
        String str21;
        int i6;
        long j7;
        Map<Integer, String> map5;
        String str22;
        Message message;
        Map<Integer, String> extHeader;
        boolean z7;
        Map<Integer, String> map6;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MessageStreamReader messageStreamReader = new MessageStreamReader(bArr);
        long j8 = messageStreamReader.readShort();
        ALog.Level level = ALog.Level.D;
        if (!ALog.isPrintLog(level)) {
            str2 = "accs";
            str3 = "";
            str4 = "1";
        } else {
            String str23 = this.TAG;
            str4 = "1";
            StringBuilder sb = new StringBuilder();
            str3 = "";
            sb.append("flag:");
            sb.append(Integer.toHexString((int) j8));
            str2 = "accs";
            ALog.m78454d(str23, sb.toString(), new Object[0]);
        }
        String string = messageStreamReader.readString(messageStreamReader.readByte());
        if (ALog.isPrintLog(level)) {
            ALog.m78454d(this.TAG, "target:" + string, new Object[0]);
        }
        String string2 = messageStreamReader.readString(messageStreamReader.readByte());
        if (ALog.isPrintLog(level)) {
            ALog.m78454d(this.TAG, "source:" + string2, new Object[0]);
        }
        if (OrangeAdapter.normalChangesEnabled() && "1|grace-bye|".equals(string2)) {
            if (i3 == 1) {
                String str24 = this.TAG;
                Object[] objArr = new Object[2];
                objArr[0] = "mConnection";
                objArr[1] = Boolean.valueOf(this.mConnection != null);
                ALog.m78456e(str24, "received reconnect command", objArr);
                BaseConnection baseConnection = this.mConnection;
                if (baseConnection != null) {
                    baseConnection.reConnect();
                    return;
                }
                return;
            }
        }
        try {
            String string3 = messageStreamReader.readString(messageStreamReader.readByte());
            ALog.m78456e(this.TAG, "parseMessage", "dataId", string3, "target", string, "source", string2, "accsFlag", Integer.valueOf(i3));
            if (string2.contains(Constants.TARGET_SERVICE_ST) || string2.contains(Constants.TARGET_FORE) || string2.contains(Constants.TARGET_BACK)) {
                ALog.m78456e(this.TAG, "ignore source 4|sal|sg/fg/bg message dataId:" + string3, new Object[0]);
                this.unHandleMessage.remove(new Message.C19361Id(0, string3));
                return;
            }
            String str25 = string2 + string3;
            if (messageStreamReader.available() > 0) {
                if (i2 == 2) {
                    extHeader = parseExtHeader(messageStreamReader);
                    if (extHeader != null && extHeader.containsKey(16) && extHeader.containsKey(17)) {
                        z7 = true;
                    }
                    if (i != 0 || z7) {
                        map6 = extHeader;
                        bArrPutBurstMessage = messageStreamReader.readAll();
                        str5 = string2;
                        z2 = z7;
                        z = false;
                    } else {
                        map6 = extHeader;
                        if (i == 1) {
                            bArrPutBurstMessage = gzipInputStream(messageStreamReader);
                            str5 = string2;
                            z2 = z7;
                            z = true;
                        } else {
                            str5 = string2;
                            z2 = z7;
                            z = false;
                            bArrPutBurstMessage = null;
                        }
                    }
                    map = map6;
                } else {
                    extHeader = null;
                }
                z7 = false;
                if (i != 0) {
                    map6 = extHeader;
                    bArrPutBurstMessage = messageStreamReader.readAll();
                    str5 = string2;
                    z2 = z7;
                    z = false;
                    map = map6;
                }
            } else {
                str5 = string2;
                z = false;
                bArrPutBurstMessage = null;
                map = null;
                z2 = false;
            }
            messageStreamReader.close();
            try {
                if (bArrPutBurstMessage == null) {
                    z3 = z;
                    str11 = str25;
                    map2 = map;
                    ALog.m78454d(this.TAG, "oriData is null", new Object[0]);
                } else {
                    str11 = str25;
                    z3 = z;
                    map2 = map;
                    if (ALog.isPrintLog(level)) {
                        ALog.m78454d(this.TAG, "oriData:" + String.valueOf(bArrPutBurstMessage), new Object[0]);
                    }
                }
                int iValueOf = Message.MsgType.valueOf((int) ((j8 >> 15) & 1));
                Message.ReqType reqTypeValueOf = Message.ReqType.valueOf((int) ((j8 >> 13) & 3));
                int i7 = (int) ((j8 >> 12) & 1);
                int iValueOf2 = Message.MsgResType.valueOf((int) ((j8 >> 11) & 1));
                boolean z8 = ((int) ((j8 >> 6) & 1)) == 1;
                try {
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        str12 = string;
                        j2 = j8;
                    } else {
                        str12 = string;
                        j2 = j8;
                        if (str12.contains(Constants.IMPAAS)) {
                        }
                        if (iValueOf == 1 || (reqTypeValueOf != Message.ReqType.ACK && reqTypeValueOf != Message.ReqType.RES)) {
                            map3 = map2;
                            str6 = "handleMessage";
                            str13 = str12;
                            i4 = iValueOf2;
                            j3 = jCurrentTimeMillis;
                            j4 = j2;
                            bArr2 = bArr;
                            obj = "target";
                            z4 = z8;
                            str14 = Constants.IMPAAS;
                        } else {
                            try {
                                Message messageRemove = this.unHandleMessage.remove(new Message.C19361Id(0, string3));
                                if (messageRemove == null) {
                                    map3 = map2;
                                    str13 = str12;
                                    str6 = "handleMessage";
                                    j3 = jCurrentTimeMillis;
                                    j4 = j2;
                                    i4 = iValueOf2;
                                    obj = "target";
                                    z4 = z8;
                                    str14 = Constants.IMPAAS;
                                    bArr2 = bArr;
                                    ALog.m78456e(this.TAG, "handleMessage data ack/res reqMessage is null", "dataId", string3);
                                } else {
                                    if (ALog.isPrintLog(level)) {
                                        try {
                                            str21 = str12;
                                            ALog.m78454d(this.TAG, "handleMessage reqMessage not null", new Object[0]);
                                        } catch (Exception e) {
                                            e = e;
                                            str7 = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                            str8 = str4;
                                            str9 = str3;
                                            str10 = str2;
                                            str6 = "handleMessage";
                                        }
                                    } else {
                                        str21 = str12;
                                    }
                                    if (i7 == 1) {
                                        try {
                                            i6 = new JSONObject(new String(bArrPutBurstMessage)).getInt("code");
                                        } catch (Exception unused) {
                                            i6 = -3;
                                        }
                                    } else {
                                        i6 = 200;
                                    }
                                    int i8 = i6;
                                    if (messageRemove.getNetPermanceMonitor() != null) {
                                        messageRemove.getNetPermanceMonitor().onRecUnParse(j);
                                        j7 = jCurrentTimeMillis;
                                        messageRemove.getNetPermanceMonitor().onStartParse(j7);
                                        messageRemove.getNetPermanceMonitor().onRecAck();
                                    } else {
                                        j7 = jCurrentTimeMillis;
                                    }
                                    if (reqTypeValueOf == Message.ReqType.RES) {
                                        str6 = "handleMessage";
                                        j4 = j2;
                                        i4 = iValueOf2;
                                        message = messageRemove;
                                        j3 = j7;
                                        obj = "target";
                                        z4 = z8;
                                        byte[] bArr3 = bArrPutBurstMessage;
                                        str14 = Constants.IMPAAS;
                                        str22 = str21;
                                        onResult(messageRemove, i8, reqTypeValueOf, bArr3, map2);
                                        map5 = map2;
                                    } else {
                                        j3 = j7;
                                        obj = "target";
                                        z4 = z8;
                                        str6 = "handleMessage";
                                        j4 = j2;
                                        map5 = map2;
                                        i4 = iValueOf2;
                                        str14 = Constants.IMPAAS;
                                        str22 = str21;
                                        message = messageRemove;
                                        onResult(message, i8, map5);
                                    }
                                    bArr2 = bArr;
                                    map3 = map5;
                                    str13 = str22;
                                    addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, GlobalAppRuntimeInfo.isAppBackground(), str, bArr2.length));
                                }
                            } catch (Exception e2) {
                                e = e2;
                                str6 = "handleMessage";
                                str7 = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                str8 = str4;
                                str9 = str3;
                                str10 = str2;
                            }
                        }
                        if (iValueOf == 0 || reqTypeValueOf != Message.ReqType.RES) {
                            str10 = str;
                        } else {
                            Message messageRemove2 = this.unHandleMessage.remove(new Message.C19361Id(0, string3));
                            if (messageRemove2 != null) {
                                handleControlMessage(messageRemove2, bArrPutBurstMessage, bArr2, str);
                                return;
                            }
                            str10 = str;
                            ALog.m78456e(this.TAG, "handleMessage contorl ACK reqMessage is null", "dataId", string3);
                            if (ALog.isPrintLog(ALog.Level.D)) {
                                ALog.m78454d(this.TAG, "handleMessage not handled", AgooConstants.MESSAGE_BODY, new String(bArrPutBurstMessage));
                            }
                        }
                        if (iValueOf == 1 || reqTypeValueOf != Message.ReqType.DATA) {
                            return;
                        }
                        if (str13 == null) {
                            ALog.m78456e(this.TAG, "handleMessage target is null", new Object[0]);
                            return;
                        }
                        String str26 = str13;
                        String[] strArrSplit = str26.split(SymbolExpUtil.SYMBOL_VERTICALBAR);
                        if (strArrSplit.length < 2) {
                            ALog.m78456e(this.TAG, "handleMessage target length is invalid", new Object[0]);
                            return;
                        }
                        ALog.Level level2 = ALog.Level.D;
                        if (ALog.isPrintLog(level2)) {
                            ALog.m78454d(this.TAG, "handleMessage onPush", "isBurstData", Boolean.valueOf(z2));
                        }
                        ReceiveMsgStat receiveMsgStat = this.mReceiveMsgStat;
                        if (receiveMsgStat != null) {
                            receiveMsgStat.commitUT();
                        }
                        ReceiveMsgStat receiveMsgStat2 = new ReceiveMsgStat();
                        this.mReceiveMsgStat = receiveMsgStat2;
                        receiveMsgStat2.receiveDate = String.valueOf(System.currentTimeMillis());
                        Context context = this.mContext;
                        str9 = 1;
                        str7 = strArrSplit[1];
                        boolean zPackageExist = UtilityImpl.packageExist(context, str7);
                        try {
                            if (zPackageExist) {
                                String str27 = strArrSplit.length >= 3 ? strArrSplit[2] : null;
                                this.mReceiveMsgStat.serviceId = str27;
                                String str28 = str11;
                                if (isDuplicateMessage(str28) && !GlobalClientInfo.AGOO_SERVICE_ID.equals(str27)) {
                                    ALog.m78456e(this.TAG, "handleMessage msg duplicate", "dataId", string3);
                                    this.mReceiveMsgStat.repeat = true;
                                    str18 = str26;
                                    str20 = str3;
                                    str15 = str2;
                                    str19 = str5;
                                    i5 = i4;
                                    str16 = str14;
                                    j6 = j4;
                                    dataReceiveMonitor = null;
                                } else if (this.mConnection instanceof InAppConnection) {
                                    try {
                                        if (!UtilityImpl.isChannelProcess(this.mContext) || UtilityImpl.isMainProcessAlive(this.mContext)) {
                                            str15 = str2;
                                        } else {
                                            ALog.m78456e(this.TAG, "handleBgMessage", Constants.KEY_SERVICE_ID, str27);
                                            str15 = str2;
                                            try {
                                                AppMonitorAdapter.commitCount(str15, BaseMonitor.BACKGROUND_RECV_MSG, str27, 0.0d);
                                            } catch (Exception e3) {
                                                e = e3;
                                                str10 = str15;
                                                str7 = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                                str8 = str4;
                                                str9 = str3;
                                                ALog.m78455e(this.TAG, str6, e, new Object[0]);
                                                AppMonitorAdapter.commitAlarmFail(str10, str7, str9, str8, this.mConnectType + e.toString());
                                            }
                                        }
                                        DataReceiveMonitor dataReceiveMonitor2 = new DataReceiveMonitor();
                                        dataReceiveMonitor2.oriGzip = z3;
                                        dataReceiveMonitor2.serviceId = str27;
                                        dataReceiveMonitor2.receiveTime = j;
                                        dataReceiveMonitor2.startParseTime = j3;
                                        dataReceiveMonitor2.startGzipTime = System.currentTimeMillis();
                                        if (z2) {
                                            Map<Integer, String> map7 = map3;
                                            bArrPutBurstMessage = putBurstMessage(str28, map7, bArrPutBurstMessage);
                                            if (bArrPutBurstMessage == null) {
                                                ALog.m78456e(this.TAG, "handleMessage completeOriData is null", new Object[0]);
                                                return;
                                            }
                                            if (i == 1) {
                                                InputStream messageStreamReader2 = new MessageStreamReader(bArrPutBurstMessage);
                                                bArrPutBurstMessage = gzipInputStream(messageStreamReader2);
                                                if (ALog.isPrintLog(level2)) {
                                                    map4 = map7;
                                                    ALog.m78454d(this.TAG, "handleMessage gzip completeOriData", "dataId", str28, "length", Integer.valueOf(bArrPutBurstMessage.length));
                                                } else {
                                                    map4 = map7;
                                                }
                                                messageStreamReader2.close();
                                            } else {
                                                map4 = map7;
                                            }
                                        } else {
                                            map4 = map3;
                                        }
                                        dataReceiveMonitor2.endGzipTime = System.currentTimeMillis();
                                        recordMessageId(str28);
                                        dataReceiveMonitor2.recordIdTime = System.currentTimeMillis();
                                        try {
                                            if (str15.equals(str27)) {
                                                str16 = str14;
                                            } else {
                                                str16 = str14;
                                                if (!str16.equals(str27)) {
                                                    if (ALog.isPrintLog(ALog.Level.I)) {
                                                        ALog.m78457i(this.TAG, "handleMessage try deliverMsg", "dataId", string3, obj, strArrSplit[1], Constants.KEY_SERVICE_ID, str27);
                                                    }
                                                    Intent intent = new Intent(Constants.ACTION_RECEIVE);
                                                    intent.setPackage(strArrSplit[1]);
                                                    intent.putExtra("command", 101);
                                                    if (strArrSplit.length >= 3) {
                                                        intent.putExtra(Constants.KEY_SERVICE_ID, strArrSplit[2]);
                                                    }
                                                    if (strArrSplit.length < 4) {
                                                        str17 = strArrSplit[3];
                                                        intent.putExtra(Constants.KEY_USER_ID, str17);
                                                    } else {
                                                        str17 = str3;
                                                    }
                                                    intent.putExtra("data", bArrPutBurstMessage);
                                                    intent.putExtra("dataId", string3);
                                                    intent.putExtra("packageName", this.mContext.getPackageName());
                                                    intent.putExtra("host", str10);
                                                    intent.putExtra(Constants.KEY_CONN_TYPE, this.mConnectType);
                                                    z5 = z4;
                                                    intent.putExtra(Constants.KEY_NEED_BUSINESS_ACK, z5);
                                                    intent.putExtra("appKey", this.mConnection.getAppkey());
                                                    intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConnection.mConfigTag);
                                                    Map<Integer, String> map8 = map4;
                                                    putExtHeaderToIntent(map8, intent);
                                                    if (z5) {
                                                        z4 = z5;
                                                        str18 = str26;
                                                        str19 = str5;
                                                        j5 = j4;
                                                    } else {
                                                        j5 = j4;
                                                        z4 = z5;
                                                        str18 = str26;
                                                        str19 = str5;
                                                        putBusinessAckInfoToIntent(intent, str19, str18, (short) j5);
                                                    }
                                                    long j9 = j5;
                                                    MsgDistribute.getInstance().distribute(this.mContext, intent);
                                                    UTMini.getInstance().commitEvent(66001, "MsgToBussPush", "commandId=101", "serviceId=" + str27 + " dataId=" + string3, 221);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append("1commandId=101serviceId=");
                                                    sb2.append(str27);
                                                    AppMonitorAdapter.commitCount(str15, BaseMonitor.COUNT_POINT_TO_BUSS, sb2.toString(), 0.0d);
                                                    ReceiveMsgStat receiveMsgStat3 = this.mReceiveMsgStat;
                                                    receiveMsgStat3.dataId = string3;
                                                    receiveMsgStat3.userId = str17;
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(bArrPutBurstMessage != null ? 0 : bArrPutBurstMessage.length);
                                                    str20 = str3;
                                                    sb3.append(str20);
                                                    receiveMsgStat3.dataLen = sb3.toString();
                                                    this.mReceiveMsgStat.deviceId = UtilityImpl.getDeviceId(this.mContext);
                                                    this.mReceiveMsgStat.toBzDate = String.valueOf(System.currentTimeMillis());
                                                    j6 = j9;
                                                    map3 = map8;
                                                    addTrafficsInfo(new TrafficsMonitor.TrafficInfo(str27, GlobalAppRuntimeInfo.isAppBackground(), str, bArr.length));
                                                    dataReceiveMonitor = dataReceiveMonitor2;
                                                    i5 = i4;
                                                }
                                            }
                                            sb3.append(str20);
                                            receiveMsgStat3.dataLen = sb3.toString();
                                            this.mReceiveMsgStat.deviceId = UtilityImpl.getDeviceId(this.mContext);
                                            this.mReceiveMsgStat.toBzDate = String.valueOf(System.currentTimeMillis());
                                            j6 = j9;
                                            map3 = map8;
                                            addTrafficsInfo(new TrafficsMonitor.TrafficInfo(str27, GlobalAppRuntimeInfo.isAppBackground(), str, bArr.length));
                                            dataReceiveMonitor = dataReceiveMonitor2;
                                            i5 = i4;
                                        } catch (Exception e4) {
                                            e = e4;
                                            str10 = str15;
                                            str9 = str20;
                                            str7 = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                            str8 = str4;
                                        }
                                        ALog.m78456e(this.TAG, "handleMessage try deliverMsg", "dataId", string3, obj, strArrSplit[1], Constants.KEY_SERVICE_ID, str27);
                                        Intent intent2 = new Intent(Constants.ACTION_RECEIVE);
                                        intent2.setPackage(strArrSplit[1]);
                                        intent2.putExtra("command", 101);
                                        if (strArrSplit.length >= 3) {
                                        }
                                        if (strArrSplit.length < 4) {
                                        }
                                        intent2.putExtra("data", bArrPutBurstMessage);
                                        intent2.putExtra("dataId", string3);
                                        intent2.putExtra("packageName", this.mContext.getPackageName());
                                        intent2.putExtra("host", str10);
                                        intent2.putExtra(Constants.KEY_CONN_TYPE, this.mConnectType);
                                        z5 = z4;
                                        intent2.putExtra(Constants.KEY_NEED_BUSINESS_ACK, z5);
                                        intent2.putExtra("appKey", this.mConnection.getAppkey());
                                        intent2.putExtra(Constants.KEY_CONFIG_TAG, this.mConnection.mConfigTag);
                                        Map<Integer, String> map82 = map4;
                                        putExtHeaderToIntent(map82, intent2);
                                        if (z5) {
                                        }
                                        long j92 = j5;
                                        MsgDistribute.getInstance().distribute(this.mContext, intent2);
                                        UTMini.getInstance().commitEvent(66001, "MsgToBussPush", "commandId=101", "serviceId=" + str27 + " dataId=" + string3, 221);
                                        StringBuilder sb22 = new StringBuilder();
                                        sb22.append("1commandId=101serviceId=");
                                        sb22.append(str27);
                                        AppMonitorAdapter.commitCount(str15, BaseMonitor.COUNT_POINT_TO_BUSS, sb22.toString(), 0.0d);
                                        ReceiveMsgStat receiveMsgStat32 = this.mReceiveMsgStat;
                                        receiveMsgStat32.dataId = string3;
                                        receiveMsgStat32.userId = str17;
                                        StringBuilder sb32 = new StringBuilder();
                                        sb32.append(bArrPutBurstMessage != null ? 0 : bArrPutBurstMessage.length);
                                        str20 = str3;
                                    } catch (Exception e5) {
                                        e = e5;
                                        str15 = str2;
                                    }
                                }
                                if (i5 == 1) {
                                    if (str15.equals(str27) || str16.equals(str27)) {
                                        z6 = false;
                                        ALog.m78456e(this.TAG, "handleMessage try sendAck dataId", "dataId", string3);
                                    } else {
                                        ALog.m78457i(this.TAG, "handleMessage try sendAck dataId", "dataId", string3);
                                        z6 = false;
                                    }
                                    String str29 = str19;
                                    boolean z9 = z4;
                                    String str30 = str18;
                                    String str31 = str15;
                                    String str32 = str20;
                                    String str33 = str27;
                                    Message messageBuildPushAck = Message.buildPushAck(this.mConnection.getHost(null), this.mConnection.getTag(), str30, str29, string3, false, (short) j6, str, map3);
                                    this.mConnection.send(messageBuildPushAck, true);
                                    if (dataReceiveMonitor != null) {
                                        dataReceiveMonitor.reportAckTime = System.currentTimeMillis();
                                        AppMonitor.getInstance().commitStat(dataReceiveMonitor);
                                    }
                                    utStatSendAck(messageBuildPushAck.dataId, str33);
                                    if (z9) {
                                        AppMonitorAdapter.commitCount(str31, BaseMonitor.COUNT_ACK, str32, 0.0d);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            ALog.m78456e(this.TAG, "handleMessage not exist, unbind it", "package", strArrSplit[1]);
                            BaseConnection baseConnection2 = this.mConnection;
                            baseConnection2.send(Message.buildUnbindApp(baseConnection2.getHost(null), strArrSplit[1]), true);
                            return;
                        } catch (Exception e6) {
                            e = e6;
                            str8 = zPackageExist;
                        }
                    }
                    if (iValueOf == 1) {
                        map3 = map2;
                        str6 = "handleMessage";
                        str13 = str12;
                        i4 = iValueOf2;
                        j3 = jCurrentTimeMillis;
                        j4 = j2;
                        bArr2 = bArr;
                        obj = "target";
                        z4 = z8;
                        str14 = Constants.IMPAAS;
                        if (iValueOf == 0) {
                            str10 = str;
                            if (iValueOf == 1) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                }
                ALog.m78456e(this.TAG, "handleMessage", "dataId", string3, "type", Message.MsgType.name(iValueOf), "reqType", reqTypeValueOf.name(), "resType", Message.MsgResType.name(iValueOf2), "target", str12);
            } catch (Exception e8) {
                e = e8;
                str6 = "handleMessage";
            }
            ALog.m78455e(this.TAG, str6, e, new Object[0]);
            AppMonitorAdapter.commitAlarmFail(str10, str7, str9, str8, this.mConnectType + e.toString());
        } catch (Exception e9) {
            ALog.m78456e(this.TAG, "dataId read error " + e9.toString(), new Object[0]);
            messageStreamReader.close();
            AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str3, str4, this.mConnectType + "data id read error" + e9.toString());
        }
    }

    private byte[] gzipInputStream(InputStream inputStream) throws IOException {
        byte[] bArr;
        if (inputStream == null) {
            return null;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                bArr = new byte[8192];
            } catch (Exception e) {
                ALog.m78456e(this.TAG, "uncompress data error " + e.toString(), new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.mConnectType + " uncompress data error " + e.toString());
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused2) {
            }
            throw th;
        }
        while (true) {
            int i = gZIPInputStream.read(bArr);
            if (i <= 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
            gZIPInputStream.close();
            byteArrayOutputStream.close();
            throw th;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            gZIPInputStream.close();
            byteArrayOutputStream.close();
        } catch (Exception unused3) {
        }
        return byteArray;
    }

    private void handleControlMessage(Message message, byte[] bArr, byte[] bArr2, String str) {
        JSONObject jSONObject;
        JSONArray jSONArray;
        JSONObject jSONObject2;
        boolean z;
        int i = -8;
        try {
            try {
                JSONObject jSONObject3 = new JSONObject(new String(bArr));
                int i2 = 2;
                boolean z2 = true;
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(this.TAG, "handleControlMessage parse", "json", jSONObject3.toString());
                }
                i = message.command.intValue() == 100 ? 200 : jSONObject3.getInt("code");
                if (i == 200) {
                    int iIntValue = message.command.intValue();
                    if (iIntValue == 1) {
                        UtilityImpl.saveUtdid(Constants.SP_FILE_NAME, this.mContext);
                        try {
                            this.mConnection.getClientManager().onAppBind(this.mContext.getPackageName());
                            JSONObject jSONObject4 = jSONObject3.getJSONObject("data");
                            this.mAccsDeviceToken = JsonUtility.getString(jSONObject4, Constants.KEY_ACCS_TOKEN, null);
                            this.mDeviceToken = JsonUtility.getString(jSONObject4, "deviceToken", null);
                            String string = JsonUtility.getString(jSONObject4, "regId", null);
                            if (!TextUtils.isEmpty(this.mDeviceToken)) {
                                Config.setDeviceToken(this.mContext, this.mDeviceToken);
                            }
                            if (!TextUtils.isEmpty(string) && !string.equals(OrangeAdapter.getRegId(this.mContext))) {
                                this.mConnection.getClientManager().clearClients();
                                OrangeAdapter.clearRegId(this.mContext);
                            }
                            if (jSONObject4 != null) {
                                JSONArray jSONArray2 = jSONObject4.getJSONArray(Constants.KEY_PACKAGE_NAMES);
                                if (jSONArray2 != null) {
                                    int i3 = 0;
                                    while (i3 < jSONArray2.length()) {
                                        String string2 = jSONArray2.getString(i3);
                                        if (UtilityImpl.packageExist(this.mContext, string2)) {
                                            this.mConnection.getClientManager().onAppBind(message.packageName);
                                            z = z2;
                                        } else {
                                            String str2 = this.TAG;
                                            Object[] objArr = new Object[i2];
                                            objArr[0] = "pkg";
                                            z = true;
                                            objArr[1] = string2;
                                            ALog.m78454d(str2, "unbind app", objArr);
                                            BaseConnection baseConnection = this.mConnection;
                                            baseConnection.send(Message.buildUnbindApp(baseConnection.getHost(null), string2), true);
                                        }
                                        i3++;
                                        z2 = z;
                                        i2 = 2;
                                    }
                                }
                                if (jSONObject4.has(Constants.KEY_EVENT_COLLECT_CONTROL) && (jSONObject2 = jSONObject4.getJSONObject(Constants.KEY_EVENT_COLLECT_CONTROL)) != null) {
                                    OrangeAdapter.saveConfigToSP(this.mContext, "switch", jSONObject2.getBoolean("switch"));
                                    OrangeAdapter.saveEventCollectStrategy(this.mContext, jSONObject2.toString());
                                }
                                if (jSONObject4.has("agooControl") && (jSONObject = jSONObject4.getJSONObject("agooControl")) != null) {
                                    boolean z3 = jSONObject.getBoolean(Constants.KEY_CONTROL);
                                    OrangeAdapter.saveConfigToSP(this.mContext, Constants.KEY_CONTROL, z3);
                                    if (z3 && (jSONArray = jSONObject.getJSONArray("strategy")) != null && jSONArray.length() != 0) {
                                        NoTraceTriggerHelper.trigger(jSONArray.toString(), this.mContext, null, 7, -1);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            ALog.m78457i(this.TAG, "no token/invalid app", th);
                        }
                    } else if (iIntValue == 2) {
                        this.mConnection.getClientManager().onAppUnbind(message.packageName);
                    } else if (iIntValue == 3) {
                        this.mConnection.getClientManager().onUserBind(message.packageName, message.userinfo);
                    } else if (iIntValue == 4) {
                        this.mConnection.getClientManager().onUserUnBind(message.packageName, message.userinfo);
                    } else if (iIntValue == 100 && (this.mConnection instanceof InAppConnection) && "4|sal|accs-iot".equals(message.target)) {
                        ((InAppConnection) this.mConnection).onReceiveAccsHeartbeatResp(jSONObject3);
                    }
                } else if (message.command.intValue() == 3 && i == 300) {
                    this.mConnection.getClientManager().onAppUnbind(message.packageName);
                }
            } catch (Throwable th2) {
                th = th2;
                ALog.m78455e(this.TAG, "handleControlMessage", th, new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "handleControlMessage", "", this.mConnectType + th.toString());
            }
        } catch (Throwable th3) {
            th = th3;
        }
        onResult(message, i, null, bArr, null);
        addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, GlobalAppRuntimeInfo.isAppBackground(), str, bArr2.length));
    }

    private Map<Integer, String> parseExtHeader(MessageStreamReader messageStreamReader) {
        HashMap map = null;
        if (messageStreamReader == null) {
            return null;
        }
        try {
            int i = messageStreamReader.readShort();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m78454d(this.TAG, "extHeaderLen:" + i, new Object[0]);
            }
            int i2 = 0;
            while (i2 < i) {
                int i3 = messageStreamReader.readShort();
                int i4 = (64512 & i3) >> 10;
                int i5 = i3 & 1023;
                String string = messageStreamReader.readString(i5);
                i2 = i2 + 2 + i5;
                if (map == null) {
                    map = new HashMap();
                }
                map.put(Integer.valueOf(i4), string);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m78454d(this.TAG, "", "extHeaderType", Integer.valueOf(i4), "value", string);
                }
            }
        } catch (Exception e) {
            ALog.m78455e(this.TAG, "parseExtHeader", e, new Object[0]);
        }
        return map;
    }

    public void onResult(Message message, int i) {
        onResult(message, i, null, null, null);
    }

    public void onResult(Message message, int i, Map<Integer, String> map) {
        onResult(message, i, null, null, map);
    }

    public void onResult(Message message, int i, Message.ReqType reqType, byte[] bArr, Map<Integer, String> map) {
        if (message.command == null || message.getType() < 0 || message.getType() == 2) {
            ALog.m78454d(this.TAG, "onError, skip ping/ack", new Object[0]);
            return;
        }
        String str = message.cunstomDataId;
        if (str != null) {
            this.reqTasks.remove(str);
        }
        Message.ReqType reqType2 = null;
        if (this.mAntiBrush.checkAntiBrush(message.host, map)) {
            i = 70022;
            reqType = null;
            bArr = null;
            map = null;
        }
        int iUpdateFlowCtrlInfo = this.mFlowControl.updateFlowCtrlInfo(map, message.serviceId);
        if (iUpdateFlowCtrlInfo != 0) {
            i = iUpdateFlowCtrlInfo == 2 ? 70021 : iUpdateFlowCtrlInfo == 3 ? 70023 : 70020;
            bArr = null;
            map = null;
        } else {
            reqType2 = reqType;
        }
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m78454d(this.TAG, "onResult", "command", message.command, "erorcode", Integer.valueOf(i));
        }
        if (message.command.intValue() == 102) {
            return;
        }
        if (!message.isCancel) {
            if (isNetWorkError(i) && message.command.intValue() != 100 && message.retryTimes <= Message.CONTROL_MAX_RETRY_TIMES) {
                message.startSendTime = System.currentTimeMillis();
                int i2 = message.retryTimes + 1;
                message.retryTimes = i2;
                ALog.m78454d(this.TAG, "onResult", "retryTimes", Integer.valueOf(i2));
                this.mConnection.send(message, true);
                monitorPerf(message, i, true);
            } else {
                monitorPerf(message, i, true);
                Intent intentBuildBaseReceiveIntent = buildBaseReceiveIntent(message);
                intentBuildBaseReceiveIntent.putExtra("errorCode", i);
                Message.ReqType reqTypeValueOf = Message.ReqType.valueOf((message.flags >> 13) & 3);
                if (reqType2 == Message.ReqType.RES || reqTypeValueOf == Message.ReqType.REQ) {
                    intentBuildBaseReceiveIntent.putExtra(Constants.KEY_SEND_TYPE, Constants.SEND_TYPE_RES);
                }
                if (i == 200) {
                    intentBuildBaseReceiveIntent.putExtra("data", bArr);
                }
                intentBuildBaseReceiveIntent.putExtra("appKey", this.mConnection.mAppkey);
                intentBuildBaseReceiveIntent.putExtra(Constants.KEY_CONFIG_TAG, this.mConnection.mConfigTag);
                putExtHeaderToIntent(map, intentBuildBaseReceiveIntent);
                MsgDistribute.getInstance().distribute(this.mContext, intentBuildBaseReceiveIntent);
                if (!TextUtils.isEmpty(message.serviceId)) {
                    UTMini.getInstance().commitEvent(66001, "MsgToBuss0", "commandId=" + message.command, "serviceId=" + message.serviceId + " errorCode=" + i + " dataId=" + message.dataId, 221);
                    StringBuilder sb = new StringBuilder();
                    sb.append("1commandId=");
                    sb.append(message.command);
                    sb.append("serviceId=");
                    sb.append(message.serviceId);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb.toString(), 0.0d);
                }
            }
        } else {
            ALog.m78456e(this.TAG, "onResult message is cancel", "command", message.command);
            monitorPerf(message, i, true);
        }
        utStat(message, i);
    }

    private void monitorPerf(Message message, int i, boolean z) {
        boolean z2;
        try {
            NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
            if (netPermanceMonitor == null) {
                return;
            }
            URL url = message.host;
            String string = url == null ? null : url.toString();
            if (i == 200) {
                if (message.retryTimes > 0) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ", 0.0d);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ_" + message.retryTimes, 0.0d);
                } else {
                    AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQUEST, string);
                }
                z2 = true;
            } else {
                if (message.retryTimes > 0) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail＿" + i, 0.0d);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail", 0.0d);
                } else if (i != -13) {
                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQUEST, string, UtilityImpl.int2String(i), this.mConnectType + message.serviceId + message.timeout);
                }
                netPermanceMonitor.setFailReason(i);
                z2 = false;
            }
            netPermanceMonitor.setRet(z2);
            if (z) {
                if (message.isCancel) {
                    netPermanceMonitor.setRet(false);
                    netPermanceMonitor.setFailReason("msg cancel");
                }
                AppMonitor.getInstance().commitStat(netPermanceMonitor);
            }
        } catch (Throwable th) {
            ALog.m78455e(this.TAG, "monitorPerf", th, new Object[0]);
        }
    }

    public void onSendPing() {
        ALog.m78454d(this.TAG, "onSendPing", new Object[0]);
        synchronized (MessageHandler.class) {
            this.unRevPing = true;
        }
    }

    public void onRcvPing() {
        ALog.m78454d(this.TAG, "onRcvPing", new Object[0]);
        synchronized (MessageHandler.class) {
            this.unRevPing = false;
        }
    }

    public boolean getUnrcvPing() {
        return this.unRevPing;
    }

    public void onSend(Message message) {
        String str;
        Message message2 = this.mLastSendMessage;
        if (message2 != null && (str = message.cunstomDataId) != null && message.serviceId != null && message2.cunstomDataId.equals(str) && this.mLastSendMessage.serviceId.equals(message.serviceId)) {
            UTMini.getInstance().commitEvent(66001, "SEND_REPEAT", message.serviceId, message.cunstomDataId, Long.valueOf(Thread.currentThread().getId()));
        }
        if (message.getType() == -1 || message.getType() == 2 || message.isAck) {
            return;
        }
        this.unHandleMessage.put(message.getMsgId(), message);
    }

    public void onNetworkFail(int i) {
        this.unRevPing = false;
        Message.C19361Id[] c19361IdArr = (Message.C19361Id[]) this.unHandleMessage.keySet().toArray(new Message.C19361Id[0]);
        if (c19361IdArr.length > 0) {
            ALog.m78454d(this.TAG, "onNetworkFail", new Object[0]);
            for (Message.C19361Id c19361Id : c19361IdArr) {
                Message messageRemove = this.unHandleMessage.remove(c19361Id);
                if (messageRemove != null) {
                    onResult(messageRemove, i);
                }
            }
        }
    }

    public void cancelControlMessage(Message message) {
        if (this.unHandleMessage.keySet().size() > 0) {
            Iterator<Message.C19361Id> it = this.unHandleMessage.keySet().iterator();
            while (it.hasNext()) {
                Message message2 = this.unHandleMessage.get(it.next());
                if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                    switch (message.command.intValue()) {
                        case 1:
                        case 2:
                            if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                                message2.isCancel = true;
                            }
                            break;
                        case 3:
                        case 4:
                            if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                                message2.isCancel = true;
                            }
                            break;
                        case 5:
                        case 6:
                            if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                                message2.isCancel = true;
                            }
                            break;
                    }
                }
                if (message2 != null && message2.isCancel) {
                    ALog.m78456e(this.TAG, "cancelControlMessage", "command", message2.command);
                }
            }
        }
    }

    public int getUnhandledCount() {
        return this.unHandleMessage.size();
    }

    public Collection<Message> getUnhandledMessages() {
        return this.unHandleMessage.values();
    }

    public Set<Message.C19361Id> getUnhandledMessageIds() {
        return this.unHandleMessage.keySet();
    }

    public Message getUnhandledMessage(String str) {
        return this.unHandleMessage.get(new Message.C19361Id(0, str));
    }

    public Message removeUnhandledMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.unHandleMessage.remove(new Message.C19361Id(0, str));
    }

    private boolean isDuplicateMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.handledMessageId.containsKey(str);
    }

    private byte[] putBurstMessage(String str, Map<Integer, String> map, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    int i = Integer.parseInt(map.get(17));
                    int i2 = Integer.parseInt(map.get(16));
                    if (i2 <= 1) {
                        throw new RuntimeException("burstNums <= 1");
                    }
                    if (i < 0 || i >= i2) {
                        throw new RuntimeException(String.format("burstNums:%s burstIndex:%s", Integer.valueOf(i2), Integer.valueOf(i)));
                    }
                    String str2 = map.get(18);
                    long j = 0;
                    try {
                        String str3 = map.get(15);
                        if (!TextUtils.isEmpty(str3)) {
                            j = Long.parseLong(str3);
                        }
                    } catch (Throwable th) {
                        ALog.m78459w(this.TAG, "putBurstMessage", th, new Object[0]);
                    }
                    AssembleMessage assembleMessage = this.assembleMessageMap.get(str);
                    if (assembleMessage == null) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.m78457i(this.TAG, "putBurstMessage", "dataId", str, "burstLength", Integer.valueOf(i2));
                        }
                        assembleMessage = new AssembleMessage(str, i2, str2);
                        assembleMessage.setTimeOut(j);
                        this.assembleMessageMap.put(str, assembleMessage);
                    }
                    return assembleMessage.putBurst(i, i2, bArr);
                }
            } catch (Throwable th2) {
                ALog.m78459w(this.TAG, "putBurstMessage", th2, new Object[0]);
                return null;
            }
        }
        throw new RuntimeException("burstLength == 0");
    }

    private void recordMessageId(String str) {
        if (TextUtils.isEmpty(str) || this.handledMessageId.containsKey(str)) {
            return;
        }
        this.handledMessageId.put(str, str);
        saveMessageId();
    }

    private void restoreMessageId() {
        try {
            File file = new File(this.mContext.getDir("accs", 0), "message" + this.mConnection.getAppkey());
            if (!file.exists()) {
                ALog.m78454d(this.TAG, "message file not exist", new Object[0]);
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    this.handledMessageId.put(line, line);
                } else {
                    bufferedReader.close();
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveMessageId() {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.mContext.getDir("accs", 0), "message" + this.mConnection.getAppkey()));
            fileWriter.write("");
            Iterator<String> it = this.handledMessageId.keySet().iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) HTTP.CRLF);
            }
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Intent buildBaseReceiveIntent(Message message) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(message.packageName);
        intent.putExtra("command", message.command);
        intent.putExtra(Constants.KEY_SERVICE_ID, message.serviceId);
        intent.putExtra(Constants.KEY_USER_ID, message.userinfo);
        Integer num = message.command;
        if (num != null && num.intValue() == 100) {
            intent.putExtra("dataId", message.cunstomDataId);
        }
        return intent;
    }

    private void putExtHeaderToIntent(Map<Integer, String> map, Intent intent) {
        if (map == null || intent == null) {
            return;
        }
        intent.putExtra(TaoBaseService.ExtraInfo.EXT_HEADER, (HashMap) map);
    }

    private void putBusinessAckInfoToIntent(Intent intent, String str, String str2, short s) {
        if (intent != null) {
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("source", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra("target", str2);
            }
            intent.putExtra("flags", s);
        }
    }

    public void setReceiveMsgStat(ReceiveMsgStat receiveMsgStat) {
        this.mReceiveMsgStat = receiveMsgStat;
    }

    public ReceiveMsgStat getReceiveMsgStat() {
        return this.mReceiveMsgStat;
    }

    private void utStat(Message message, int i) {
        if (message == null) {
            return;
        }
        String deviceId = UtilityImpl.getDeviceId(this.mContext);
        String str = System.currentTimeMillis() + "";
        boolean z = i == 200;
        int iIntValue = message.command.intValue();
        if (iIntValue == 1) {
            BindAppStatistic bindAppStatistic = new BindAppStatistic();
            bindAppStatistic.deviceId = deviceId;
            bindAppStatistic.time = str;
            bindAppStatistic.ret = z;
            bindAppStatistic.setFailReason(i);
            bindAppStatistic.commitUT();
            return;
        }
        if (iIntValue != 3) {
            return;
        }
        BindUserStatistic bindUserStatistic = new BindUserStatistic();
        bindUserStatistic.deviceId = deviceId;
        bindUserStatistic.time = str;
        bindUserStatistic.ret = z;
        bindUserStatistic.userId = message.userinfo;
        bindUserStatistic.setFailReason(i);
        bindUserStatistic.commitUT();
    }

    private void utStatSendAck(String str, String str2) {
        SendAckStatistic sendAckStatistic = new SendAckStatistic();
        sendAckStatistic.deviceId = UtilityImpl.getDeviceId(this.mContext);
        sendAckStatistic.dataId = str;
        sendAckStatistic.sendTime = "" + System.currentTimeMillis();
        sendAckStatistic.failReason = "";
        sendAckStatistic.serviceId = str2;
        sendAckStatistic.sessionId = "";
        sendAckStatistic.commitUT();
    }

    public void restoreTraffics() {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(this.mRestoreTrafficsRunnable);
        } catch (Throwable th) {
            ALog.m78455e(this.TAG, "restoreTraffics", th, new Object[0]);
        }
    }

    public void addTrafficsInfo(final TrafficsMonitor.TrafficInfo trafficInfo) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.data.MessageHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    TrafficsMonitor trafficsMonitor = MessageHandler.this.mTrafficMonitor;
                    if (trafficsMonitor != null) {
                        trafficsMonitor.addTrafficInfo(trafficInfo);
                    }
                }
            });
        } catch (Throwable th) {
            ALog.m78455e(this.TAG, "addTrafficsInfo", th, new Object[0]);
        }
    }
}
