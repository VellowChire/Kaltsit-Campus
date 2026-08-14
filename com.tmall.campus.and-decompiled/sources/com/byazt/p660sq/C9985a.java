package com.byazt.p660sq;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.baidu.mobads.sdk.internal.C5688a;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7892fo;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7899lg;
import com.byazt.p399gv.C8072t;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8832w;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p660sq.AbstractC9988vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.vev.C10323a;
import com.byazt.vev.C10324dt;
import com.byazt.vev.InterfaceC10326vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.byazt.zjh.C11072a;
import com.byazt.zjh.C11073vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sq.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, 63})
public class C9985a extends AbstractC9988vf {

    /* JADX INFO: renamed from: y */
    public static final ConcurrentLinkedDeque<String> f44908y = new ConcurrentLinkedDeque<>();

    /* JADX INFO: renamed from: fo */
    public final String f44909fo;

    /* JADX INFO: renamed from: g */
    public long f44910g;

    /* JADX INFO: renamed from: z */
    public String f44911z;

    /* JADX INFO: renamed from: dt */
    public boolean m48177dt() {
        return false;
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48183vf(String str) {
    }

    public C9985a(InterfaceC10326vf interfaceC10326vf, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        super(interfaceC10326vf, str, str2, jSONObject, str3, str4);
        this.f44909fo = "index_censorship.json";
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48184vf(final String str, final String str2) {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.sq.a.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(InnoMain.INNO_KEY_CID, str);
                    jSONObject.put("req_id", str2);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
                return C10935a.m53374a().m53397vf("web_upload_start").m53378a(jSONObject.toString());
            }
        }, "web_upload_start");
    }

    /* JADX INFO: renamed from: vf */
    public void m48185vf(final String str, final String str2, final long j, final String str3, final long j2, final long j3) {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.sq.a.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(InnoMain.INNO_KEY_CID, str);
                    jSONObject.put("req_id", str2);
                    jSONObject.put("duration", System.currentTimeMillis() - j);
                    jSONObject.put("weburl", str3);
                    jSONObject.put("size", j2);
                    jSONObject.put("avail_mem", j3);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
                return C10935a.m53374a().m53397vf("web_upload_finish").m53378a(jSONObject.toString());
            }
        }, "web_upload_finish");
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public boolean mo48187vf(WebView webView) {
        if (webView == null || f44908y.contains(this.f44929a)) {
            return true;
        }
        AtomicBoolean atomicBoolean = this.f44931i;
        return (atomicBoolean != null && atomicBoolean.get()) || this.f44934vf.mo50442a().get() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo48181vf(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map) {
        int i;
        if (C10324dt.m50432t()) {
            String string = c10323a.m50430vf().toString();
            String strM34905a = c7892fo.m34905a();
            if (TextUtils.equals(strM34905a.toLowerCase(), "javascript")) {
                strM34905a = "js";
            }
            String str2 = C8832w.m41168a(string) + "." + strM34905a;
            if (TextUtils.isEmpty(strM34905a)) {
                return;
            }
            HashMap<String, byte[]> map2 = this.f44934vf.mo50446vf().get(strM34905a);
            if (map2 == null) {
                map2 = new HashMap<>();
                this.f44934vf.mo50446vf().put(strM34905a, map2);
            }
            ArrayList arrayList = new ArrayList();
            byte[] bArr = new byte[1024];
            InputStream data = webResourceResponse.getData();
            while (true) {
                try {
                    try {
                        i = 0;
                        if (data.read(bArr) == -1) {
                            break;
                        }
                        while (i < 1024) {
                            arrayList.add(Byte.valueOf(bArr[i]));
                            i++;
                        }
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                        if (data != null) {
                            try {
                                data.close();
                                return;
                            } catch (IOException e2) {
                                C8826qa.m41139vf(e2);
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable th) {
                    if (data != null) {
                    }
                    throw th;
                }
                if (data != null) {
                    try {
                        data.close();
                    } catch (IOException e3) {
                        C8826qa.m41139vf(e3);
                    }
                }
                throw th;
            }
            byte[] bArr2 = new byte[arrayList.size()];
            while (i < arrayList.size()) {
                bArr2[i] = ((Byte) arrayList.get(i)).byteValue();
                i++;
            }
            if (arrayList.size() <= ((long) C9390c.m44357a().m52419x()) * 1048576) {
                map2.put(str2, bArr2);
                mo48186vf(this.f44935w, str, c7892fo, str2, string, c10323a.m50429t(), map);
            }
            try {
                data.close();
            } catch (IOException e4) {
                C8826qa.m41139vf(e4);
            }
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48186vf(JSONObject jSONObject, String str, C7892fo c7892fo, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("name", str2);
            jSONObject2.putOpt("url", str3);
            if (map != null) {
                jSONObject2.putOpt("request_headers", new JSONObject((Map<?, ?>) map));
            }
            if (c7892fo != null) {
                String lowerCase = c7892fo.toString().toLowerCase();
                if (lowerCase.contains("image")) {
                    m48174vf(jSONObject2, jSONObject, "sub_pic");
                    return;
                }
                if (!lowerCase.contains("js") && !lowerCase.contains("javascript")) {
                    if (lowerCase.contains("css")) {
                        m48174vf(jSONObject2, jSONObject, "css");
                        return;
                    } else {
                        if (lowerCase.contains(C5688a.f20924f)) {
                            m48174vf(jSONObject2, jSONObject, C5688a.f20924f);
                            return;
                        }
                        return;
                    }
                }
                m48174vf(jSONObject2, jSONObject, "js");
                return;
            }
            m48174vf(jSONObject2, jSONObject, "other");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48174vf(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                this.f44935w.putOpt(str, jSONArray);
            } else {
                jSONArrayOptJSONArray.put(jSONObject);
                this.f44935w.putOpt(str, jSONArrayOptJSONArray);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48180vf() {
        try {
            this.f44935w.putOpt(C5688a.f20924f, new JSONArray());
            this.f44935w.putOpt("js", new JSONArray());
            this.f44935w.putOpt("css", new JSONArray());
            this.f44935w.putOpt("sub_pic", new JSONArray());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public boolean mo48188vf(C7892fo c7892fo) {
        try {
            Set<String> setM52242dg = C9390c.m44357a().m52242dg();
            String str = c7892fo.m34907vf().trim().toLowerCase() + "/" + c7892fo.m34905a().trim().toLowerCase();
            Objects.toString(setM52242dg);
            return setM52242dg.contains(str);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: vf */
    public void mo48182vf(C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, AbstractC9988vf.vf vfVar) {
        vfVar.mo48192vf(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m48173vf(File file, String str, Context context, long j, long j2) {
        try {
            C11073vf.m54020a(str);
            if (file != null && file.exists()) {
                file.delete();
            }
            AtomicInteger atomicInteger = C10324dt.f46913vf;
            int i = atomicInteger.get();
            if (i > 0) {
                atomicInteger.decrementAndGet();
            }
            if (i == 0) {
                C11073vf.m54020a(C10324dt.m50431a(context));
            }
            m48185vf(this.f44929a, this.f44933t, this.f44910g, this.f44932mj, j, j2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m48175vf(byte[] bArr, int i) {
        return C8072t.m36184vf(bArr, i);
    }

    /* JADX INFO: renamed from: vf */
    private String m48171vf(Context context) {
        String str = this.f44911z;
        if (str != null) {
            return str;
        }
        try {
            String str2 = C10324dt.m50431a(context) + File.separator + this.f44929a;
            this.f44911z = str2;
            return str2;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            StringBuilder sb = new StringBuilder();
            String str3 = File.separator;
            sb.append(str3);
            sb.append(".lp_cache");
            sb.append(str3);
            sb.append(this.f44929a);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m48169a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            C11072a.m54018vf(str, str2);
            return true;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: a */
    public void mo48176a(Context context, String str, C10323a c10323a, WebResourceResponse webResourceResponse, C7892fo c7892fo, Map<String, Object> map) {
        try {
            if (C10324dt.m50432t()) {
                String strM48171vf = m48171vf(context);
                String string = c10323a.m50430vf().toString();
                String strM34905a = c7892fo.m34905a();
                if (TextUtils.equals(strM34905a.toLowerCase(), "javascript")) {
                    strM34905a = "js";
                }
                File file = new File(strM48171vf);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String str2 = C8832w.m41168a(string) + "." + strM34905a;
                File file2 = new File(strM48171vf, str2);
                if (file2.exists()) {
                    file2.delete();
                    file2.createNewFile();
                }
                file2.getAbsolutePath();
                C9390c.m44357a().m52419x();
                if (C11073vf.m54023vf(webResourceResponse.getData(), strM48171vf, str2, C9390c.m44357a().m52419x())) {
                    mo48186vf(this.f44935w, str, c7892fo, str2, string, c10323a.m50429t(), map);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            e.getMessage();
        }
    }

    @Override // com.byazt.p660sq.AbstractC9988vf
    /* JADX INFO: renamed from: t */
    public void mo48179t() {
        if (f44908y.contains(this.f44929a)) {
            this.f44934vf.mo50449vf(new Runnable() { // from class: com.byazt.sq.a.3
                @Override // java.lang.Runnable
                public void run() {
                    C9985a.this.m48173vf(null, C10324dt.m50431a(C9390c.getContext()), C9390c.getContext(), -1L, -1L);
                }
            });
        } else if (this.f44930dt.compareAndSet(false, true)) {
            this.f44934vf.mo50449vf(new Runnable() { // from class: com.byazt.sq.a.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C9985a.this.f44931i.set(true);
                        C9985a.this.m48178i();
                        C9985a.this.f44930dt.set(false);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01a0 A[Catch: Exception -> 0x01b9, LOOP:0: B:85:0x01a0->B:87:0x01a8, LOOP_START, TryCatch #3 {Exception -> 0x01b9, blocks: (B:83:0x019c, B:85:0x01a0, B:87:0x01a8, B:88:0x01ac, B:90:0x01b4), top: B:94:0x019c }] */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m48178i() {
        long j;
        ConcurrentLinkedDeque<String> concurrentLinkedDeque;
        this.f44910g = System.currentTimeMillis();
        Context context = C9390c.getContext();
        String strM48171vf = m48171vf(context);
        if (m48177dt()) {
            return;
        }
        if (C9390c.m44357a().m52341or() == 1 && !C8816jq.m41017dt(context)) {
            m48173vf(null, C10324dt.m50431a(context), context, -1L, -1L);
            return;
        }
        if (!C10324dt.m50432t()) {
            return;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() + (runtime.maxMemory() - runtime.totalMemory());
        File file = null;
        try {
            byte[] bytes = this.f44935w.toString().getBytes(StandardCharsets.UTF_8);
            if (C9390c.m44357a().m52312kn() != 1 && !C11073vf.m54023vf(new ByteArrayInputStream(bytes), strM48171vf, "index_censorship.json", -2147483648L)) {
                throw new C9986dt(false);
            }
            String strM50431a = C10324dt.m50431a(context);
            File file2 = new File(strM50431a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            String str = strM50431a + File.separator + this.f44929a + "-compress.zip";
            C9390c.m44357a().m52312kn();
            File file3 = new File(str);
            try {
                if (file3.exists()) {
                    file3.delete();
                }
                file3.createNewFile();
                String absolutePath = file3.getAbsolutePath();
                if (C9390c.m44357a().m52312kn() == 1) {
                    HashMap<String, byte[]> map = new HashMap<>();
                    map.put("index_censorship.json", bytes);
                    this.f44934vf.mo50446vf().put("index_censorship.json", map);
                    if (TextUtils.isEmpty(strM48171vf) || !C11072a.m54019vf(this.f44934vf.mo50446vf(), absolutePath)) {
                        throw new C9986dt(false);
                    }
                } else if (!m48169a(strM48171vf, absolutePath)) {
                    throw new C9986dt(false);
                }
                byte[] bArrM54025vf = C11073vf.m54025vf(absolutePath);
                long length = (int) new File(absolutePath).length();
                try {
                    long jM52429yf = ((long) C9390c.m44357a().m52429yf()) * 1048576;
                    C9390c.m44357a().m52429yf();
                    if (length > jM52429yf) {
                        throw new C9986dt(false);
                    }
                    if (length > jFreeMemory - 1048576) {
                        throw new C9986dt(false);
                    }
                    byte[] bArrM48175vf = m48175vf(bArrM54025vf, (int) length);
                    if (bArrM48175vf != null && bArrM48175vf.length <= jM52429yf) {
                        if (m48170vf(bArrM48175vf, C9390c.m44357a().m52237d(), file3) == 200) {
                            throw new C9986dt(true, bArrM48175vf.length);
                        }
                        throw new C9986dt(false, bArrM48175vf.length);
                    }
                    throw new C9986dt(false, true, bArrM48175vf == null ? 0L : bArrM48175vf.length);
                } catch (C9986dt e) {
                    e = e;
                    j = length;
                    file = file3;
                    C8826qa.m41139vf(e);
                    try {
                        if (e.f44926vf) {
                            while (true) {
                                concurrentLinkedDeque = f44908y;
                                if (concurrentLinkedDeque.size() <= 0) {
                                    break;
                                } else {
                                    concurrentLinkedDeque.pollLast();
                                }
                            }
                            if (!TextUtils.isEmpty(this.f44929a)) {
                                concurrentLinkedDeque.push(this.f44929a);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    m48173vf(file, strM48171vf, context, j, jFreeMemory);
                } catch (IOException e2) {
                    e = e2;
                    j = length;
                    file = file3;
                    C8826qa.m41139vf(e);
                    m48173vf(file, strM48171vf, context, j, jFreeMemory);
                }
            } catch (C9986dt e3) {
                e = e3;
                file = file3;
                j = 0;
                C8826qa.m41139vf(e);
                if (e.f44926vf) {
                }
                m48173vf(file, strM48171vf, context, j, jFreeMemory);
            } catch (IOException e4) {
                e = e4;
                file = file3;
                j = 0;
                C8826qa.m41139vf(e);
                m48173vf(file, strM48171vf, context, j, jFreeMemory);
            }
        } catch (C9986dt e5) {
            e = e5;
        } catch (IOException e6) {
            e = e6;
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m48170vf(byte[] bArr, int i, File file) {
        try {
            C7898l c7898lM53998w = C9530i.m45672vf().m45673a().m53998w();
            C7899lg c7899lgM34947vf = C7899lg.m34947vf(C7892fo.m34904vf("multipart/form-data"), bArr, FileSchemeHandler.SCHEME, file.getName());
            String strM52243dh = C9390c.m44357a().m52243dh();
            String str = "?aid=" + C9420y.m44864qa().m44925ot() + "&device_platform=android&device_type=android&source_type=union";
            AbstractC7901qa abstractC7901qaMo34890a = c7898lM53998w.mo34934vf(new AbstractC7894h.vf().m34927vf(strM52243dh + str).m34922vf(c7899lgM34947vf).m34920a()).mo34890a();
            if (abstractC7901qaMo34890a.mo34993t() == 200) {
                JSONObject jSONObject = new JSONObject(abstractC7901qaMo34890a.mo34997w().mo34895a());
                int iOptInt = jSONObject.optInt("code");
                String strOptString = jSONObject.optString("msg");
                if (iOptInt == 0 && TextUtils.equals("success", strOptString)) {
                    return 200;
                }
                return m48168a(bArr, i, file);
            }
            return m48168a(bArr, i, file);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            th.getMessage();
            return m48168a(bArr, i, file);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m48168a(byte[] bArr, int i, File file) {
        if (i <= 0) {
            return -1;
        }
        return m48170vf(bArr, i - 1, file);
    }
}
