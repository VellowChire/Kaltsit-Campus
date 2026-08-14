package com.beizi.fusion.events;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.beizi.fusion.AbstractC6297j2;
import com.beizi.fusion.AbstractC6327k4;
import com.beizi.fusion.AbstractC6396mh;
import com.beizi.fusion.AbstractC6460o9;
import com.beizi.fusion.AbstractC6501pm;
import com.beizi.fusion.AbstractC6558ro;
import com.beizi.fusion.AbstractC6606tg;
import com.beizi.fusion.AbstractC6654v8;
import com.beizi.fusion.C6677w3;
import com.beizi.fusion.model.Messenger;
import com.beizi.fusion.model.RequestInfo;
import com.beizi.fusion.model.ResponseInfo;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class EventCar {

    /* JADX INFO: renamed from: e */
    private static EventCar f23932e;

    /* JADX INFO: renamed from: a */
    private Context f23933a;

    /* JADX INFO: renamed from: b */
    private List f23934b;

    /* JADX INFO: renamed from: c */
    private long f23935c = 128;

    /* JADX INFO: renamed from: d */
    private long f23936d = C5735bn.f21294e;

    /* JADX INFO: renamed from: com.beizi.fusion.events.EventCar$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6182a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ EventBean f23937a;

        public RunnableC6182a(EventBean eventBean) {
            this.f23937a = eventBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            EventCar.this.m21120a(this.f23937a);
        }
    }

    private EventCar(Context context) {
        this.f23933a = context;
        RequestInfo requestInfoInit = RequestInfo.getInstance(context).init();
        if (requestInfoInit.isInit()) {
            return;
        }
        requestInfoInit.init();
    }

    public static EventCar getInstance(Context context) {
        if (f23932e == null) {
            synchronized (EventCar.class) {
                try {
                    if (f23932e == null) {
                        f23932e = new EventCar(context);
                    }
                } finally {
                }
            }
        }
        return f23932e;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doUpLoadLogs() {
        int i;
        int i2;
        try {
            AbstractC6396mh.m23008a("BeiZis", "===================doUpLoadLogs===================:" + Thread.currentThread().getName());
            long jCurrentTimeMillis = System.currentTimeMillis();
            File fileM22525b = AbstractC6327k4.m22525b(this.f23933a);
            AbstractC6396mh.m23008a("BeiZis", "doUpLoadLogs storagePath == " + fileM22525b);
            if (fileM22525b != null) {
                String str = fileM22525b.getPath() + "/BeiZi/offline/";
                File[] fileArrListFiles = new File(str).listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                int length = fileArrListFiles.length;
                int i3 = 0;
                int i4 = 0;
                while (i4 < length) {
                    File file = fileArrListFiles[i4];
                    if (file.isDirectory()) {
                        String strM21118a = "";
                        File file2 = new File(str, file.getName() + "/10000.txt");
                        if (file2.exists()) {
                            strM21118a = m21118a(file2);
                        } else {
                            AbstractC6501pm.m23800a(file);
                        }
                        if (TextUtils.isEmpty(strM21118a)) {
                            i = i4;
                        } else {
                            File[] fileArrListFiles2 = file.listFiles();
                            int length2 = fileArrListFiles2.length;
                            int i5 = i3;
                            while (i5 < length2) {
                                File file3 = fileArrListFiles2[i5];
                                if (file3.getName().equals("10000.txt")) {
                                    i2 = i4;
                                } else {
                                    i2 = i4;
                                    if (jCurrentTimeMillis - Long.valueOf(file3.getName().substring(i3, file3.getName().indexOf("."))).longValue() < this.f23936d) {
                                        String strM23492a = AbstractC6460o9.m23492a(strM21118a, file3);
                                        if (!TextUtils.isEmpty(strM23492a)) {
                                            try {
                                                if (new JSONObject(strM23492a).optInt("code") == 200) {
                                                    file3.delete();
                                                }
                                            } catch (JSONException unused) {
                                            }
                                        }
                                    } else {
                                        file3.delete();
                                    }
                                }
                                i5++;
                                i4 = i2;
                                i3 = 0;
                            }
                            i = i4;
                            if (file.listFiles().length <= 1) {
                                AbstractC6501pm.m23800a(file);
                            }
                        }
                    }
                    i4 = i + 1;
                    i3 = 0;
                }
            }
        } catch (Exception unused2) {
        }
    }

    public void goRoad(EventBean eventBean) {
        C6677w3.m25192b().m25197f().execute(new RunnableC6182a(eventBean));
    }

    public void goRoadWithoutThread(EventBean eventBean) {
        m21120a(eventBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21120a(EventBean eventBean) {
        try {
            ResponseInfo responseInfo = ResponseInfo.getInstance(this.f23933a);
            String strM21119a = m21119a(eventBean.getEventCode());
            if (responseInfo.getMessenger() != null) {
                this.f23934b = responseInfo.getMessenger().getEvents();
                this.f23935c = Long.valueOf(responseInfo.getMessenger().getFileMaxSize()).longValue();
                this.f23936d = responseInfo.getMessenger().getExpireTime();
                List list = this.f23934b;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (int i = 0; i < this.f23934b.size(); i++) {
                    Messenger.EventsBean eventsBean = (Messenger.EventsBean) this.f23934b.get(i);
                    List<String> codes = eventsBean.getCodes();
                    if (codes != null && codes.size() > 0) {
                        for (int i2 = 0; i2 < codes.size(); i2++) {
                            if (!TextUtils.isEmpty(eventBean.getEventCode()) && !TextUtils.isEmpty(codes.get(i2)) && (eventBean.getEventCode().equals(codes.get(i2)) || strM21119a.equals(codes.get(i2)))) {
                                if (eventsBean.getIsOnline().equals("1")) {
                                    eventBean.setUrl(eventsBean.getUploadUrl());
                                    m21122a(eventsBean, eventBean);
                                } else {
                                    m21123a(eventsBean, eventBean, true);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private String m21119a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.substring(0, str.indexOf(".") + 1) + AtomString.ATOM__star_;
    }

    /* JADX INFO: renamed from: a */
    private void m21122a(Messenger.EventsBean eventsBean, EventBean eventBean) {
        String strM24327a;
        if (eventBean != null) {
            try {
                if (TextUtils.isEmpty(eventBean.getUrl())) {
                    return;
                }
                String url = eventBean.getUrl();
                if ("590.200".equalsIgnoreCase(eventBean.getEventCode())) {
                    url = eventBean.getTaskReqUrl();
                }
                int iIndexOf = url.indexOf("?");
                String strSubstring = url.substring(0, iIndexOf);
                String strSubstring2 = url.substring(iIndexOf + 1);
                if ("590.200".equalsIgnoreCase(eventBean.getEventCode())) {
                    strM24327a = AbstractC6558ro.m24328a(this.f23933a, strSubstring2, eventBean, eventBean.getAppLinks());
                } else {
                    strM24327a = AbstractC6558ro.m24327a(this.f23933a, strSubstring2, eventBean);
                }
                String strM22200b = AbstractC6297j2.m22200b(AbstractC6606tg.m24640b(), AbstractC6654v8.m24969a(strM24327a));
                if (strM22200b != null) {
                    String strM23494a = AbstractC6460o9.m23494a(strSubstring, strM22200b.getBytes());
                    if (!TextUtils.isEmpty(strM23494a)) {
                        if (new JSONObject(strM23494a).optInt("code") != 200) {
                            m21123a(eventsBean, eventBean, true);
                            return;
                        }
                        return;
                    }
                    m21123a(eventsBean, eventBean, true);
                }
            } catch (JSONException | Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m21118a(File file) {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        try {
            fileInputStream = new FileInputStream(file);
            bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
        } catch (Exception unused) {
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
            return sb.toString();
        }
        fileInputStream.close();
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m21123a(Messenger.EventsBean eventsBean, EventBean eventBean, boolean z) throws IOException {
        String uploadUrl;
        Log.d("BeiZis", "===================doOffline===================:" + eventBean.getEventCode());
        try {
            File fileM22525b = AbstractC6327k4.m22525b(this.f23933a);
            AbstractC6396mh.m23008a("BeiZis", "doOffline storagePath == " + fileM22525b);
            if (fileM22525b != null) {
                if (z) {
                    uploadUrl = eventsBean.getOfflineUrl();
                } else {
                    uploadUrl = eventsBean.getUploadUrl();
                }
                String strSubstring = uploadUrl.substring(0, uploadUrl.indexOf("?"));
                String strM22200b = AbstractC6297j2.m22200b(AbstractC6606tg.m24640b(), AbstractC6558ro.m24327a(this.f23933a, uploadUrl.substring(uploadUrl.indexOf("?") + 1), eventBean));
                String str = fileM22525b.getPath() + "/BeiZi/offline/" + AbstractC6558ro.m24329a(eventsBean.toString()) + "/";
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, "10000.txt");
                synchronized (EventCar.class) {
                    try {
                        if (!file2.exists()) {
                            file2.createNewFile();
                            FileWriter fileWriter = new FileWriter(file2, true);
                            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                            bufferedWriter.write(strSubstring);
                            bufferedWriter.newLine();
                            bufferedWriter.close();
                            fileWriter.close();
                        }
                    } finally {
                    }
                }
                long jLongValue = 0;
                for (File file3 : file.listFiles()) {
                    String strSubstring2 = file3.getName().substring(0, file3.getName().indexOf("."));
                    if (Long.valueOf(strSubstring2).longValue() > jLongValue) {
                        jLongValue = Long.valueOf(strSubstring2).longValue();
                    }
                }
                if (jLongValue != 0 && jLongValue != 10000) {
                    File file4 = new File(str + jLongValue + ".txt");
                    if (file4.exists() && file4.length() < this.f23935c * 1000) {
                        FileWriter fileWriter2 = new FileWriter(file4, true);
                        BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter2);
                        bufferedWriter2.write(strM22200b);
                        bufferedWriter2.newLine();
                        bufferedWriter2.close();
                        fileWriter2.close();
                        file4.renameTo(new File(file, System.currentTimeMillis() + ".txt"));
                        return;
                    }
                }
                File file5 = new File(file, System.currentTimeMillis() + ".txt");
                file5.createNewFile();
                FileWriter fileWriter3 = new FileWriter(file5, true);
                BufferedWriter bufferedWriter3 = new BufferedWriter(fileWriter3);
                bufferedWriter3.write(strM22200b);
                bufferedWriter3.newLine();
                bufferedWriter3.close();
                fileWriter3.close();
            }
        } catch (Throwable unused) {
        }
    }
}
