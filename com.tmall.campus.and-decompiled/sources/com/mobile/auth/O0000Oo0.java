package com.mobile.auth;

import android.content.Context;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O0000Oo0 {
    private static final String O000000o = "O0000Oo0";
    private static final byte[] O00000Oo = {15, 31, 94, 10, 90, 15, 91, 24, 10, 30, 88, 7, 89, 10, 95, 30};

    public static /* synthetic */ String O000000o(Context context, Queue queue) {
        try {
            return O00000Oo(context, (Queue<String>) queue);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ Queue O000000o(Context context, List list, int i) {
        try {
            return O00000o0(context, list, i);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static /* synthetic */ void O000000o(Context context) {
        try {
            O00000o0(context);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private static void O000000o(Context context, int i) {
        try {
            try {
                O00oOooO.O000000o(context, "key_c_l_l_v", i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void O000000o(Context context, String str) {
        byte b;
        try {
            int iHashCode = str.hashCode();
            int i = -1;
            if (iHashCode != 64897) {
                if (iHashCode != 78159) {
                    b = (iHashCode == 66247144 && str.equals("ERROR")) ? (byte) 1 : (byte) -1;
                } else if (str.equals("OFF")) {
                    b = 2;
                }
            } else if (str.equals("ALL")) {
                b = 0;
            }
            if (b == 0) {
                i = 0;
            } else if (b != 1) {
                if (b == 2) {
                    i = -2;
                }
            }
            O000000o(context, i);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static void O000000o(Context context, List<String> list) {
        try {
            int iO00000Oo = O00000Oo(context);
            if (iO00000Oo == -2) {
                return;
            }
            O00000Oo(context, list, iO00000Oo);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static /* synthetic */ void O000000o(Context context, Queue queue, int i) {
        try {
            O00000Oo(context, (Queue<String>) queue, i);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private static int O00000Oo(Context context) {
        try {
            return O00oOooO.O00000Oo(context, "key_c_l_l_v", 0);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return 0;
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return -1;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return -1;
                }
            }
        }
    }

    private static String O00000Oo(Context context, String str) {
        try {
            return O00000o.O000000o(context, "https://api-e189.21cn.com/gw/client/accountMsg.do", str);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private static String O00000Oo(Context context, Queue<String> queue) {
        try {
            JSONArray jSONArray = new JSONArray();
            String string = jSONArray.toString();
            if (!queue.isEmpty()) {
                Iterator<String> it = queue.iterator();
                while (it.hasNext()) {
                    try {
                        jSONArray.put(new JSONObject(it.next()));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            if (jSONArray.length() <= 0) {
                return "";
            }
            String string2 = jSONArray.toString();
            if (!TextUtils.isEmpty(string2)) {
                try {
                    string = URLEncoder.encode(O0000o.O000000o(O000O0OO.O000000o(string2, O000o0.O000000o(O00000Oo)).getBytes()), "UTF-8");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return O00000Oo(context, string);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    private static void O00000Oo(final Context context, final List<String> list, final int i) {
        try {
            O000o00.O000000o().O000000o(new Runnable() { // from class: com.mobile.auth.O0000Oo0.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Queue queueO000000o = O0000Oo0.O000000o(context, list, i);
                        if (queueO000000o.isEmpty()) {
                            return;
                        }
                        String strO000000o = O0000Oo0.O000000o(context, queueO000000o);
                        JSONObject jSONObject = null;
                        int i2 = -1;
                        try {
                            if (!TextUtils.isEmpty(strO000000o)) {
                                JSONObject jSONObject2 = new JSONObject(strO000000o);
                                try {
                                    i2 = jSONObject2.getInt("code");
                                    jSONObject = jSONObject2;
                                } catch (Exception e) {
                                    e = e;
                                    jSONObject = jSONObject2;
                                    e.printStackTrace();
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                        if (jSONObject == null || i2 != 0) {
                            O0000Oo0.O000000o(context, queueO000000o, i);
                        } else {
                            O0000Oo0.O000000o(context);
                            queueO000000o.clear();
                        }
                    } catch (Throwable th) {
                        try {
                            th.printStackTrace();
                        } catch (Throwable th2) {
                            try {
                                ExceptionProcessor.processException(th2);
                            } catch (Throwable th3) {
                                ExceptionProcessor.processException(th3);
                            }
                        }
                    }
                }
            });
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private static void O00000Oo(Context context, Queue<String> queue, int i) {
        JSONObject jSONObject;
        try {
            String strO000000o = "";
            JSONArray jSONArray = new JSONArray();
            if (queue != null && !queue.isEmpty()) {
                Iterator<String> it = queue.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    try {
                        jSONObject = new JSONObject(it.next());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (i != -1 || jSONObject.getInt("rt") != 0) {
                        jSONArray.put(jSONObject);
                        i2++;
                        if (i2 > 10) {
                            break;
                        }
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    strO000000o = O000O0OO.O000000o(jSONArray.toString(), O000o0.O000000o(O00000Oo));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    strO000000o = null;
                }
            }
            if (TextUtils.isEmpty(strO000000o)) {
                return;
            }
            O0000OOo.O000000o(context, strO000000o);
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    private static synchronized Queue<String> O00000o0(Context context, List<String> list, int i) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        try {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            String strO000000o = O0000OOo.O000000o(context);
            if (!TextUtils.isEmpty(strO000000o)) {
                try {
                    JSONArray jSONArray = new JSONArray(O000O0OO.O000000o(strO000000o, O000o0.O000000o(O00000Oo)));
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length && i2 <= 10; i2++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i2);
                        if (jSONObject != null) {
                            concurrentLinkedQueue.add(jSONObject.toString());
                        }
                    }
                    O0000OOo.O000000o(context, "");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (i == -1) {
                for (String str : list) {
                    try {
                        if (new JSONObject(str).getInt("rt") != 0) {
                            concurrentLinkedQueue.add(str);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } else if (i == 0) {
                concurrentLinkedQueue.addAll(list);
            }
            while (concurrentLinkedQueue.size() > 10) {
                concurrentLinkedQueue.poll();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
        return concurrentLinkedQueue;
    }

    private static void O00000o0(Context context) {
        try {
            O0000OOo.O000000o(context, "");
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }
}
