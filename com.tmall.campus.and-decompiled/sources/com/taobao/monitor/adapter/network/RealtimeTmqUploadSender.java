package com.taobao.monitor.adapter.network;

import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.fastjson.JSONObject;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.common.ThreadUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.INetworkSender;
import com.taobao.monitor.procedure.Header;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class RealtimeTmqUploadSender implements INetworkSender {
    public static final String[] PREPARE_HOST = {"http://pre-tmq2.alibaba-inc.com/api/tmqsdk/apm/uploadRealTime"};
    public static final String[] ONLINE_HOST = {"http://tmq-service.taobao.org/api/tmqsdk/apm/uploadRealTime"};

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(String str, String str2, boolean z) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId)) {
                return;
            }
            sendRealtimeData(str, str2);
        } catch (Throwable th) {
            DataLoggerUtils.log("RealtimeTmqUploadSender", th);
        }
    }

    public final void sendRealtimeData(String str, String str2) {
        String[] strArr = TBAPMConstants.envIndex == 1 ? PREPARE_HOST : ONLINE_HOST;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("simpleTopic", (Object) toSimpleTopic(str));
        jSONObject.put("utdid", (Object) Header.utdid);
        jSONObject.put(ParamsConstants.Key.PARAM_TRACE_ID, (Object) TBAPMConstants.sRealtimeTraceId);
        jSONObject.put("traceIdSource", (Object) TBAPMConstants.sRealtimeTraceIdSource);
        jSONObject.put("apmData", (Object) str2);
        for (String str3 : strArr) {
            DataLoggerUtils.log("RealtimeTmqUploadSender", "requestUrl", str3, "simpleTopic", toSimpleTopic(str));
            doPostRequest(str3, jSONObject.toJSONString());
        }
    }

    public final String toSimpleTopic(String str) {
        return str.split("/")[r2.length - 1];
    }

    public static void doPostRequest(final String str, final String str2) {
        ThreadUtils.start(new Runnable() { // from class: com.taobao.monitor.adapter.network.RealtimeTmqUploadSender.1
            /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(11:92|3|99|4|90|5|88|6|7|97|8)|(4:9|(1:11)(1:101)|25|73)|20|86|21|25|73|(1:(0))) */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
            
                r0.printStackTrace();
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws Throwable {
                BufferedReader bufferedReader;
                Throwable th;
                HttpURLConnection httpURLConnection;
                BufferedReader bufferedReader2;
                IOException e;
                ProtocolException e2;
                MalformedURLException e3;
                OutputStream outputStream;
                StringBuilder sb;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setConnectTimeout(5000);
                        httpURLConnection.setReadTimeout(5000);
                        httpURLConnection.setRequestProperty("Content-Type", "application/json; utf-8");
                        try {
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                byte[] bytes = str2.getBytes(SymbolExpUtil.CHARSET_UTF8);
                                outputStream.write(bytes, 0, bytes.length);
                                outputStream.close();
                                bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                try {
                                    sb = new StringBuilder();
                                } catch (MalformedURLException e4) {
                                    e3 = e4;
                                    e3.printStackTrace();
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException e5) {
                                            e5.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection == null) {
                                        return;
                                    }
                                } catch (ProtocolException e6) {
                                    e2 = e6;
                                    e2.printStackTrace();
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException e7) {
                                            e7.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection == null) {
                                        return;
                                    }
                                } catch (IOException e8) {
                                    e = e8;
                                    e.printStackTrace();
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException e9) {
                                            e9.printStackTrace();
                                        }
                                    }
                                    if (httpURLConnection == null) {
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            outputStream = null;
                        }
                    } catch (MalformedURLException e10) {
                        bufferedReader2 = null;
                        e3 = e10;
                    } catch (ProtocolException e11) {
                        bufferedReader2 = null;
                        e2 = e11;
                    } catch (IOException e12) {
                        bufferedReader2 = null;
                        e = e12;
                    } catch (Throwable th5) {
                        bufferedReader = null;
                        th = th5;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (MalformedURLException e14) {
                    bufferedReader2 = null;
                    e3 = e14;
                    httpURLConnection = null;
                } catch (ProtocolException e15) {
                    bufferedReader2 = null;
                    e2 = e15;
                    httpURLConnection = null;
                } catch (IOException e16) {
                    bufferedReader2 = null;
                    e = e16;
                    httpURLConnection = null;
                } catch (Throwable th6) {
                    bufferedReader = null;
                    th = th6;
                    httpURLConnection = null;
                }
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                    httpURLConnection.disconnect();
                }
                DataLoggerUtils.log("RealtimeTmqUploadSender", sb.toString());
                bufferedReader2.close();
                httpURLConnection.disconnect();
            }
        });
    }
}
