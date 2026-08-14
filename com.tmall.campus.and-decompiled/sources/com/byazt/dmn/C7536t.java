package com.byazt.dmn;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.aze.C7131dt;
import com.byazt.aze.C7132fo;
import com.byazt.aze.C7143w;
import com.byazt.bhj.C7238vf;
import com.byazt.ohi.C9297vf;
import com.byazt.p258ah.C6978i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p581pe.C9454y;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p581pe.InterfaceC9453w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.dmn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 21, 15})
public class C7536t {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f31936vf = true;

    /* JADX INFO: renamed from: a */
    public FileObserverC7537vf f31937a;

    /* JADX INFO: renamed from: dt */
    public final Context f31938dt;

    /* JADX INFO: renamed from: i */
    public volatile long f31939i;

    /* JADX INFO: renamed from: mj */
    public final SharedPreferences f31940mj;

    /* JADX INFO: renamed from: t */
    public RunnableC7534dt f31941t;

    /* JADX INFO: renamed from: w */
    public volatile boolean f31942w = false;

    public C7536t(Context context) {
        if (context == null || !(context instanceof Application)) {
            throw new IllegalArgumentException("context must not be null or not application");
        }
        this.f31938dt = context;
        SharedPreferences sharedPreferencesM42942a = C9151a.m42942a(context, "anr_monitor_table", 0);
        this.f31940mj = sharedPreferencesM42942a;
        this.f31939i = sharedPreferencesM42942a.getLong("trace_anr_happen_time", 0L);
    }

    /* JADX INFO: renamed from: vf */
    public void m32214vf() {
        if (this.f31942w) {
            return;
        }
        this.f31941t = new RunnableC7534dt(this);
        this.f31942w = true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m32215vf(int i, String str, int i2) {
        JSONObject jSONObjectM32209vf;
        JSONObject jSONObjectM32213vf;
        try {
            jSONObjectM32209vf = C7535i.m32209vf(f31936vf);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            jSONObjectM32209vf = null;
        }
        String strM32208vf = C7535i.m32208vf(this.f31938dt, i2);
        if (TextUtils.isEmpty(strM32208vf)) {
            return false;
        }
        try {
            InterfaceC9453w interfaceC9453wM45101dt = C9454y.m45118a().m45101dt();
            if (interfaceC9453wM45101dt != null) {
                if (interfaceC9453wM45101dt.mo41349vf()) {
                    if (i == 200 && (jSONObjectM32213vf = m32213vf(str, Process.myPid(), this.f31938dt.getPackageName())) != null && jSONObjectM32213vf.length() > 0) {
                        jSONObjectM32209vf = jSONObjectM32213vf;
                    }
                    if (jSONObjectM32209vf != null && jSONObjectM32209vf.length() > 0) {
                        try {
                            jSONObjectM32209vf.put("pid", Process.myPid());
                            jSONObjectM32209vf.put("package", this.f31938dt.getPackageName());
                            jSONObjectM32209vf.put("is_remote_process", 0);
                            C7238vf c7238vf = new C7238vf(new JSONObject());
                            c7238vf.m29906vf("data", jSONObjectM32209vf.toString());
                            c7238vf.m29906vf("is_anr", (Object) 1);
                            c7238vf.m29906vf("timestamp", Long.valueOf(System.currentTimeMillis()));
                            c7238vf.m29906vf(C4576a.a.f11990b, LogType.ANR_TYPE);
                            c7238vf.m29906vf("anr_time", Long.valueOf(System.currentTimeMillis()));
                            c7238vf.m29906vf("crash_time", Long.valueOf(System.currentTimeMillis()));
                            c7238vf.m29906vf("anr_info", strM32208vf);
                            C6978i c6978iM26731vf = C6978i.m26731vf();
                            EnumC9451t enumC9451t = EnumC9451t.ANR;
                            C7238vf c7238vfM26734vf = c6978iM26731vf.m26734vf(enumC9451t, c7238vf);
                            C7131dt.m29139vf(this.f31938dt, enumC9451t.m45116vf(), (String) null);
                            C9297vf.m43929vf().m43930a(c7238vfM26734vf.m29905vf());
                            m32211vf(strM32208vf);
                        } catch (Throwable th2) {
                            C7132fo.m29143a(th2);
                        }
                    }
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static void m32211vf(String str) {
        Iterator<Object> it = C9454y.m45118a().m45102t().iterator();
        while (it.hasNext()) {
            it.next();
            EnumC9451t enumC9451t = EnumC9451t.LAUNCH;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0198, code lost:
    
        com.byazt.aze.C7143w.m29216vf(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x019b, code lost:
    
        return null;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m32213vf(String str, int i, String str2) throws Throwable {
        BufferedReader bufferedReader;
        int i2;
        BufferedReader bufferedReader2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    Pattern patternCompile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern patternCompile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern patternCompile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern patternCompile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    Object[] objArrM32212vf = m32212vf(bufferedReader, patternCompile);
                    if (objArrM32212vf == null) {
                        C7143w.m29216vf(bufferedReader);
                        return null;
                    }
                    long j = Long.parseLong(objArrM32212vf[1].toString().split("\\s")[2]);
                    long time = simpleDateFormat.parse(objArrM32212vf[1].toString().split("\\s")[4] + TextNode.PADDING_TEXT + objArrM32212vf[1].toString().split("\\s")[5]).getTime();
                    Object[] objArrM32212vf2 = m32212vf(bufferedReader, patternCompile3);
                    if (objArrM32212vf2 == null) {
                        C7143w.m29216vf(bufferedReader);
                        return null;
                    }
                    String str3 = objArrM32212vf2[1].toString().split("\\s")[2];
                    if (j == i && str3.equalsIgnoreCase(str2)) {
                        if (this.f31939i != 0 && Math.abs(this.f31939i - time) < 20000) {
                            C7143w.m29216vf(bufferedReader);
                            return null;
                        }
                        this.f31939i = time;
                        SharedPreferences sharedPreferences = this.f31940mj;
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().putLong("trace_anr_happen_time", this.f31939i).apply();
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("anrTime", time);
                        while (true) {
                            Object[] objArrM32212vf3 = m32212vf(bufferedReader, patternCompile2, patternCompile4);
                            if (objArrM32212vf3 == null || objArrM32212vf3[0] != patternCompile4) {
                                break;
                            }
                            Matcher matcher = Pattern.compile("\".+\"").matcher(objArrM32212vf3[1].toString());
                            String strSubstring = matcher.find() ? matcher.group().substring(1, matcher.group().length() - 1) : "";
                            Matcher matcher2 = Pattern.compile("tid=\\d+").matcher(objArrM32212vf3[1].toString());
                            if (matcher2.find()) {
                                String strGroup = matcher2.group();
                                i2 = Integer.parseInt(strGroup.substring(strGroup.indexOf("=") + 1));
                            } else {
                                i2 = -1;
                            }
                            String strM32210vf = m32210vf(bufferedReader);
                            if (i2 != -1 && !TextUtils.isEmpty(strSubstring) && !TextUtils.isEmpty(strM32210vf) && strSubstring.equalsIgnoreCase("main")) {
                                jSONObject.put("mainStackFromTrace", strM32210vf);
                                jSONObject.put("thread_number", 1);
                                C7143w.m29216vf(bufferedReader);
                                return jSONObject;
                            }
                        }
                    }
                    C7143w.m29216vf(bufferedReader);
                    return null;
                } catch (Exception e) {
                    e = e;
                    C8826qa.m41139vf(e);
                    C7143w.m29216vf(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
            }
            th = th;
            bufferedReader2 = bufferedReader;
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        C7143w.m29216vf(bufferedReader2);
        throw th;
    }

    /* JADX INFO: renamed from: vf */
    private Object[] m32212vf(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader != null && patternArr != null && patternArr.length > 0) {
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    for (Pattern pattern : patternArr) {
                        if (pattern.matcher(line).matches()) {
                            return new Object[]{pattern, line};
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private String m32210vf(BufferedReader bufferedReader) throws IOException {
        if (bufferedReader == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.trim().length() <= 0) {
                break;
            }
            sb.append(line);
            sb.append("\n");
        }
        return sb.toString();
    }
}
