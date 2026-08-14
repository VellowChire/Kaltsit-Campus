package com.octopus.p1218ad.p1232d.p1256b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.anythink.core.p215e.C5263b;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.C17301l;
import com.octopus.p1218ad.internal.C17304o;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.p1260c.C17233a;
import com.octopus.p1218ad.internal.p1260c.C17243k;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.utils.C17343a;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.ad.d.b.b */
/* JADX INFO: compiled from: AppCodeRunnable.java */
/* JADX INFO: loaded from: classes6.dex */
public class RunnableC17173b implements Runnable {

    /* JADX INFO: renamed from: a */
    private final Context f63072a;

    public RunnableC17173b(Context context) {
        this.f63072a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        m74438b();
    }

    /* JADX INFO: renamed from: a */
    public String m74439a() {
        String str = (String) C17247o.m75142b(this.f63072a, "responseBody", Octopus.isHttpsEnabled() ? "zyeyJkdXJhdGlvbiI6ODY0MDAsImluaXRTbyI6ZmFsc2UsImdldEJvb3RJZCI6dHJ1ZSwiZGF0YSI6W3sicGtnIjoiY29tLmJhaWR1LnNlYXJjaGJveCIsInNpZCI6IjMifSx7InBrZyI6ImNvbS5jdWJpYy5hdXRvaG9tZSIsInNpZCI6IjIifSx7InBrZyI6ImNvbS5qaW5nZG9uZy5hcHAubWFsbCIsInNpZCI6IjEifSx7InBrZyI6ImNvbS50YW9iYW8udGFvYmFvIiwic2lkIjoiNCJ9LHsicGtnIjoiY29tLmF1dG9uYXZpLm1pbmltYXAiLCJzaWQiOiI1In0seyJwa2ciOiJjb20uYWxpYmFiYS5hbmRyb2lkLnJpbWV0Iiwic2lkIjoiNiJ9LHsicGtnIjoiY29tLlVDTW9iaWxlIiwic2lkIjoiNyJ9LHsicGtnIjoiY29tLmVnLmFuZHJvaWQuQWxpcGF5R3Bob25lIiwic2lkIjoiOCJ9LHsicGtnIjoiY29tLnNhbmt1YWkubWVpdHVhbiIsInNpZCI6IjkifSx7InBrZyI6ImNvbS5zaW5hLndlaWJvIiwic2lkIjoiMTAifSx7InBrZyI6ImNvbS50YW9iYW8ubGl0ZXRhbyIsInNpZCI6IjExIn0seyJwa2ciOiJjb20udG1hbGwud2lyZWxlc3MiLCJzaWQiOiIxMiJ9LHsicGtnIjoiY29tLnRhb2Jhby5saXZlIiwic2lkIjoiMTMifSx7InBrZyI6ImNvbS56aGlodS5hbmRyb2lkIiwic2lkIjoiMTQifSx7InBrZyI6ImNvbS50ZW5jZW50LmthcmFva2UiLCJzaWQiOiIxNSJ9LHsicGtnIjoiY29tLnF1YXJrLmJyb3dzZXIiLCJzaWQiOiIxNiJ9LHsicGtnIjoiY29tLnNzLmFuZHJvaWQudWdjLmF3ZW1lIiwic2lkIjoiMTcifSx7InBrZyI6Im1lLmVsZSIsInNpZCI6IjE4In0seyJwa2ciOiJjb20uUXVuYXIiLCJzaWQiOiIxOSJ9LHsicGtnIjoiY29tLnh1bm1lbmcucGluZHVvZHVvIiwic2lkIjoiMjAifSx7InBrZyI6ImNvbS5zbWlsZS5naWZtYWtlciIsInNpZCI6IjIxIn0seyJwa2ciOiJjb20ua3VhaXNob3UubmVidWxhIiwic2lkIjoiMjIifSx7InBrZyI6ImNvbS5zZHUuZGlkaS5wc25nZXIiLCJzaWQiOiIyMyJ9LHsicGtnIjoiY29tLmRpZGFwaW5jaGUuYm9va2luZyIsInNpZCI6IjI0In0seyJwa2ciOiJhaXIudHYuZG91eXUuYW5kcm9pZCIsInNpZCI6IjI1In0seyJwa2ciOiJjb20ueGluZ2luLnhocyIsInNpZCI6IjI2In0seyJwa2ciOiJjb20uamQuanJhcHAiLCJzaWQiOiIyNyJ9LHsicGtnIjoiY29tLnlvdWt1LnBob25lIiwic2lkIjoiMjgifSx7InBrZyI6ImNvbS5vcHBvLnN0b3JlIiwic2lkIjoiMjkifSx7InBrZyI6ImNvbS5oZXl0YXAubWFya2V0Iiwic2lkIjoiMzAifSx7InBrZyI6ImNvbS5tZncucm9hZGJvb2siLCJzaWQiOiIzMSJ9LHsicGtnIjoiY29tLnNoaXpodWFuZy5kdWFwcCIsInNpZCI6IjMyIn0seyJwa2ciOiJjb20uYWNoaWV2by52aXBzaG9wIiwic2lkIjoiMzMifSx7InBrZyI6ImNvbS50YW91Lm1haW1haSIsInNpZCI6IjM0In0seyJwa2ciOiJjb20uc2Fua3VhaS5tZWl0dWFuLnRha2VvdXRuZXciLCJzaWQiOiIzNSJ9LHsicGtnIjoiY29tLnNzLmFuZHJvaWQudWdjLmF3ZW1lLmxpdGUiLCJzaWQiOiIzNiJ9LHsicGtnIjoiY29tLmFuanVrZS5hbmRyb2lkLmFwcCIsInNpZCI6IjM3In0seyJwa2ciOiJjb20uc3MuYW5kcm9pZC5hcnRpY2xlLm5ld3MiLCJzaWQiOiIzOCJ9LHsicGtnIjoiY29tLnRhb2Jhby5pZGxlZmlzaCIsInNpZCI6IjM5In0seyJwa2ciOiJjb20udWNtb2JpbGUubGl0ZSIsInNpZCI6IjQwIn0seyJwa2ciOiJjb20ueXVuY2VudGVjaG5vbG9neS5nb2Q0c29uZ3MiLCJzaWQiOiI0MSJ9LHsicGtnIjoiY29tLmZ6eWNpbmMuY2hhcmdpbmdlYXJudHJlYXN1cmUiLCJzaWQiOiI0MiJ9LHsicGtnIjoiY29tLnl1bmNlbnRlY2x0ZC5icm93c2luZ2hpZ2giLCJzaWQiOiI0MyJ9LHsicGtnIjoiY29tLm5uZGNpbmMuZ3Vlc3Npbmdzb25nbmFtZSIsInNpZCI6IjQ0In0seyJwa2ciOiJjb20uZ3JlZW5wb2ludC5hbmRyb2lkLm1jMTAwODYuYWN0aXZpdHkiLCJzaWQiOiI0NSJ9LHsicGtnIjoiY29tLnd1ZGFva291LmhpcHBvIiwic2lkIjoiNDYifSx7InBrZyI6ImNvbS5jYWluaWFvLndpcmVsZXNzIiwic2lkIjoiNDcifSx7InBrZyI6ImNvbS50YW9iYW8udHJscCIsInNpZCI6IjQ4In0seyJwa2ciOiJjb20ua2FvbGEiLCJzaWQiOiI0OSJ9LHsicGtnIjoiY29tLnRhb2Jhby5tb2JpbGUuZGlwZWwiLCJzaWQiOiI1MCJ9LHsicGtnIjoiY29tLnN1bmluZy5tb2JpbGUuZWJ1eSIsInNpZCI6IjUxIn0seyJwa2ciOiJjbi5hbWF6b24ubVNob3AuYW5kcm9pZCIsInNpZCI6IjUyIn0seyJwa2ciOiJjb20udGhlc3RvcmUubWFpbiIsInNpZCI6IjUzIn0seyJwa2ciOiJjb20uTW9iaWxlVGlja2V0Iiwic2lkIjoiNTQifSx7InBrZyI6ImNvbS5zaHVxaS5jb250cm9sbGVyIiwic2lkIjoiNTUifSx7InBrZyI6ImNvbS50YW9iYW8ubW9iaWxlLmRpcGVpIiwic2lkIjoiNTYifSx7InBrZyI6ImNvbS5xaXlpLnZpZGVvIiwic2lkIjoiNTcifSx7InBrZyI6ImN0cmlwLmFuZHJvaWQudmlldyIsInNpZCI6IjU4In0seyJwa2ciOiJjb20ubmV0ZWFzZS5jbG91ZG11c2ljIiwic2lkIjoiNTkifSx7InBrZyI6ImNvbS50aWFueWFuY2hhLnNreWV5ZSIsInNpZCI6IjYwIn0seyJwa2ciOiJjb20ua214cy5yZWFkZXIiLCJzaWQiOiI2MSJ9LHsicGtnIjoiY29tLnRhb2Jhby50cmlwIiwic2lkIjoiNjIifSx7InBrZyI6ImNvbS5hbGliYWJhLndpcmVsZXNzLmxzdHJldGFpbGVyIiwic2lkIjoiNjMifSx7InBrZyI6ImNvbS5tbWJhbmcubmVpZ2hib3Job29kIiwic2lkIjoiNjQifSx7InBrZyI6ImNvbS55YXlhLnpvbmUiLCJzaWQiOiI2NSJ9LHsicGtnIjoiY29tLmFsaWJhYmEud2lyZWxlc3MiLCJzaWQiOiI2NiJ9LHsicGtnIjoiY29tLmF1dG9uYXZpLm1pbmltYXAuY3VzdG9tIiwic2lkIjoiNjcifSx7InBrZyI6ImNvbS5rd2FpLnRoYW5vcyIsInNpZCI6IjY4In0seyJwa2ciOiJjb20ubGlhbmppYS5iZWlrZSIsInNpZCI6IjY5In0seyJwa2ciOiJjb20uYmFua2NvbW0uQmFua2NvbW0iLCJzaWQiOiI4MiJ9LHsicGtnIjoiY29tLnRhb2Jhby5ldGFvIiwic2lkIjoiODMifSx7InBrZyI6ImNvbS5kdW93YW4ubW9iaWxlIiwic2lkIjoiODQifSx7InBrZyI6ImNvbS5uZXRlYXNlLnlhbnh1YW4iLCJzaWQiOiI4NSJ9XSwiY2FuR2V0UGtnIjpmYWxzZSwiaXB2NiI6ZmFsc2UsImRvbWFpbiI6IntcInNka2xvZ1wiOlwiaHR0cHM6Ly9zZGtsb2cuemhhbmd5dXlpZG9uZy5jblwiLFwic2RrXCI6XCJodHRwczovL3Nkay56aGFuZ3l1eWlkb25nLmNuXCJ9IiwidmVyc2lvbiI6IjE3NDU1NjE0ODYzOTAiLCJzc2wiOnRydWUsImZpbHRlckxldmVsIjowfQ==" : "zyeyJkdXJhdGlvbiI6ODY0MDAsImluaXRTbyI6ZmFsc2UsImdldEJvb3RJZCI6dHJ1ZSwiZGF0YSI6W3sicGtnIjoiY29tLmJhaWR1LnNlYXJjaGJveCIsInNpZCI6IjMifSx7InBrZyI6ImNvbS5jdWJpYy5hdXRvaG9tZSIsInNpZCI6IjIifSx7InBrZyI6ImNvbS5qaW5nZG9uZy5hcHAubWFsbCIsInNpZCI6IjEifSx7InBrZyI6ImNvbS50YW9iYW8udGFvYmFvIiwic2lkIjoiNCJ9LHsicGtnIjoiY29tLmF1dG9uYXZpLm1pbmltYXAiLCJzaWQiOiI1In0seyJwa2ciOiJjb20uYWxpYmFiYS5hbmRyb2lkLnJpbWV0Iiwic2lkIjoiNiJ9LHsicGtnIjoiY29tLlVDTW9iaWxlIiwic2lkIjoiNyJ9LHsicGtnIjoiY29tLmVnLmFuZHJvaWQuQWxpcGF5R3Bob25lIiwic2lkIjoiOCJ9LHsicGtnIjoiY29tLnNhbmt1YWkubWVpdHVhbiIsInNpZCI6IjkifSx7InBrZyI6ImNvbS5zaW5hLndlaWJvIiwic2lkIjoiMTAifSx7InBrZyI6ImNvbS50YW9iYW8ubGl0ZXRhbyIsInNpZCI6IjExIn0seyJwa2ciOiJjb20udG1hbGwud2lyZWxlc3MiLCJzaWQiOiIxMiJ9LHsicGtnIjoiY29tLnRhb2Jhby5saXZlIiwic2lkIjoiMTMifSx7InBrZyI6ImNvbS56aGlodS5hbmRyb2lkIiwic2lkIjoiMTQifSx7InBrZyI6ImNvbS50ZW5jZW50LmthcmFva2UiLCJzaWQiOiIxNSJ9LHsicGtnIjoiY29tLnF1YXJrLmJyb3dzZXIiLCJzaWQiOiIxNiJ9LHsicGtnIjoiY29tLnNzLmFuZHJvaWQudWdjLmF3ZW1lIiwic2lkIjoiMTcifSx7InBrZyI6Im1lLmVsZSIsInNpZCI6IjE4In0seyJwa2ciOiJjb20uUXVuYXIiLCJzaWQiOiIxOSJ9LHsicGtnIjoiY29tLnh1bm1lbmcucGluZHVvZHVvIiwic2lkIjoiMjAifSx7InBrZyI6ImNvbS5zbWlsZS5naWZtYWtlciIsInNpZCI6IjIxIn0seyJwa2ciOiJjb20ua3VhaXNob3UubmVidWxhIiwic2lkIjoiMjIifSx7InBrZyI6ImNvbS5zZHUuZGlkaS5wc25nZXIiLCJzaWQiOiIyMyJ9LHsicGtnIjoiY29tLmRpZGFwaW5jaGUuYm9va2luZyIsInNpZCI6IjI0In0seyJwa2ciOiJhaXIudHYuZG91eXUuYW5kcm9pZCIsInNpZCI6IjI1In0seyJwa2ciOiJjb20ueGluZ2luLnhocyIsInNpZCI6IjI2In0seyJwa2ciOiJjb20uamQuanJhcHAiLCJzaWQiOiIyNyJ9LHsicGtnIjoiY29tLnlvdWt1LnBob25lIiwic2lkIjoiMjgifSx7InBrZyI6ImNvbS5vcHBvLnN0b3JlIiwic2lkIjoiMjkifSx7InBrZyI6ImNvbS5oZXl0YXAubWFya2V0Iiwic2lkIjoiMzAifSx7InBrZyI6ImNvbS5tZncucm9hZGJvb2siLCJzaWQiOiIzMSJ9LHsicGtnIjoiY29tLnNoaXpodWFuZy5kdWFwcCIsInNpZCI6IjMyIn0seyJwa2ciOiJjb20uYWNoaWV2by52aXBzaG9wIiwic2lkIjoiMzMifSx7InBrZyI6ImNvbS50YW91Lm1haW1haSIsInNpZCI6IjM0In0seyJwa2ciOiJjb20uc2Fua3VhaS5tZWl0dWFuLnRha2VvdXRuZXciLCJzaWQiOiIzNSJ9LHsicGtnIjoiY29tLnNzLmFuZHJvaWQudWdjLmF3ZW1lLmxpdGUiLCJzaWQiOiIzNiJ9LHsicGtnIjoiY29tLmFuanVrZS5hbmRyb2lkLmFwcCIsInNpZCI6IjM3In0seyJwa2ciOiJjb20uc3MuYW5kcm9pZC5hcnRpY2xlLm5ld3MiLCJzaWQiOiIzOCJ9LHsicGtnIjoiY29tLnRhb2Jhby5pZGxlZmlzaCIsInNpZCI6IjM5In0seyJwa2ciOiJjb20udWNtb2JpbGUubGl0ZSIsInNpZCI6IjQwIn0seyJwa2ciOiJjb20ueXVuY2VudGVjaG5vbG9neS5nb2Q0c29uZ3MiLCJzaWQiOiI0MSJ9LHsicGtnIjoiY29tLmZ6eWNpbmMuY2hhcmdpbmdlYXJudHJlYXN1cmUiLCJzaWQiOiI0MiJ9LHsicGtnIjoiY29tLnl1bmNlbnRlY2x0ZC5icm93c2luZ2hpZ2giLCJzaWQiOiI0MyJ9LHsicGtnIjoiY29tLm5uZGNpbmMuZ3Vlc3Npbmdzb25nbmFtZSIsInNpZCI6IjQ0In0seyJwa2ciOiJjb20uZ3JlZW5wb2ludC5hbmRyb2lkLm1jMTAwODYuYWN0aXZpdHkiLCJzaWQiOiI0NSJ9LHsicGtnIjoiY29tLnd1ZGFva291LmhpcHBvIiwic2lkIjoiNDYifSx7InBrZyI6ImNvbS5jYWluaWFvLndpcmVsZXNzIiwic2lkIjoiNDcifSx7InBrZyI6ImNvbS50YW9iYW8udHJscCIsInNpZCI6IjQ4In0seyJwa2ciOiJjb20ua2FvbGEiLCJzaWQiOiI0OSJ9LHsicGtnIjoiY29tLnRhb2Jhby5tb2JpbGUuZGlwZWwiLCJzaWQiOiI1MCJ9LHsicGtnIjoiY29tLnN1bmluZy5tb2JpbGUuZWJ1eSIsInNpZCI6IjUxIn0seyJwa2ciOiJjbi5hbWF6b24ubVNob3AuYW5kcm9pZCIsInNpZCI6IjUyIn0seyJwa2ciOiJjb20udGhlc3RvcmUubWFpbiIsInNpZCI6IjUzIn0seyJwa2ciOiJjb20uTW9iaWxlVGlja2V0Iiwic2lkIjoiNTQifSx7InBrZyI6ImNvbS5zaHVxaS5jb250cm9sbGVyIiwic2lkIjoiNTUifSx7InBrZyI6ImNvbS50YW9iYW8ubW9iaWxlLmRpcGVpIiwic2lkIjoiNTYifSx7InBrZyI6ImNvbS5xaXlpLnZpZGVvIiwic2lkIjoiNTcifSx7InBrZyI6ImN0cmlwLmFuZHJvaWQudmlldyIsInNpZCI6IjU4In0seyJwa2ciOiJjb20ubmV0ZWFzZS5jbG91ZG11c2ljIiwic2lkIjoiNTkifSx7InBrZyI6ImNvbS50aWFueWFuY2hhLnNreWV5ZSIsInNpZCI6IjYwIn0seyJwa2ciOiJjb20ua214cy5yZWFkZXIiLCJzaWQiOiI2MSJ9LHsicGtnIjoiY29tLnRhb2Jhby50cmlwIiwic2lkIjoiNjIifSx7InBrZyI6ImNvbS5hbGliYWJhLndpcmVsZXNzLmxzdHJldGFpbGVyIiwic2lkIjoiNjMifSx7InBrZyI6ImNvbS5tbWJhbmcubmVpZ2hib3Job29kIiwic2lkIjoiNjQifSx7InBrZyI6ImNvbS55YXlhLnpvbmUiLCJzaWQiOiI2NSJ9LHsicGtnIjoiY29tLmFsaWJhYmEud2lyZWxlc3MiLCJzaWQiOiI2NiJ9LHsicGtnIjoiY29tLmF1dG9uYXZpLm1pbmltYXAuY3VzdG9tIiwic2lkIjoiNjcifSx7InBrZyI6ImNvbS5rd2FpLnRoYW5vcyIsInNpZCI6IjY4In0seyJwa2ciOiJjb20ubGlhbmppYS5iZWlrZSIsInNpZCI6IjY5In0seyJwa2ciOiJjb20uYmFua2NvbW0uQmFua2NvbW0iLCJzaWQiOiI4MiJ9LHsicGtnIjoiY29tLnRhb2Jhby5ldGFvIiwic2lkIjoiODMifSx7InBrZyI6ImNvbS5kdW93YW4ubW9iaWxlIiwic2lkIjoiODQifSx7InBrZyI6ImNvbS5uZXRlYXNlLnlhbnh1YW4iLCJzaWQiOiI4NSJ9XSwiY2FuR2V0UGtnIjpmYWxzZSwiaXB2NiI6ZmFsc2UsImRvbWFpbiI6IntcInNka2xvZ1wiOlwiaHR0cDovL3Nka2xvZy56aGFuZ3l1eWlkb25nLmNuXCIsXCJzZGtcIjpcImh0dHA6Ly9zZGsuemhhbmd5dXlpZG9uZy5jblwifSIsInZlcnNpb24iOiIxNzQ1NTYxNDg2MzkwIiwic3NsIjpmYWxzZSwiZmlsdGVyTGV2ZWwiOjB9");
        if (str != null) {
            return new String(Base64.decode(str.substring(2), 0));
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    private void m74438b() {
        String str;
        try {
            String strM74439a = m74439a();
            if (TextUtils.isEmpty(strM74439a)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM74439a);
            boolean zM75131g = C17243k.m75131g(jSONObject, "canGetPkg");
            boolean zM75131g2 = C17243k.m75131g(jSONObject, "getLauncherPkg");
            boolean zM75131g3 = C17243k.m75131g(jSONObject, "isUseSoPkg");
            boolean zM75131g4 = C17243k.m75131g(jSONObject, "getBootId");
            C17306q.m75560a().f64251f = zM75131g4;
            C17247o.m75138a(this.f63072a, "getBootId", Boolean.valueOf(zM75131g4));
            boolean zM75131g5 = C17243k.m75131g(jSONObject, "getOperator");
            C17306q.m75560a().f64254i = zM75131g5;
            C17247o.m75138a(this.f63072a, "getOperator", Boolean.valueOf(zM75131g5));
            C17306q.m75560a().f64241a = C17243k.m75128d(jSONObject, "s2sDelay");
            C17247o.m75138a(this.f63072a, "s2sDelay", Integer.valueOf(C17306q.m75560a().f64241a));
            C17306q.m75560a().f64247b = C17243k.m75128d(jSONObject, "retryTime");
            C17306q.m75560a().f64250e = C17243k.m75128d(jSONObject, "filterLevel");
            C17306q.m75560a().f64248c = C17243k.m75128d(jSONObject, "bidTime");
            C17306q.m75560a().f64249d = C17243k.m75128d(jSONObject, "isSpeed");
            C17306q.m75560a().f64218B = C17243k.m75128d(jSONObject, "splitNum");
            C17306q.m75560a().f64219C = C17243k.m75128d(jSONObject, "minimumMemory");
            C17247o.m75138a(this.f63072a, "minimumMemory", Integer.valueOf(C17306q.m75560a().f64219C));
            C17247o.m75138a(this.f63072a, "duration", Long.valueOf(jSONObject.optLong("duration")));
            boolean zM75131g6 = C17243k.m75131g(jSONObject, "ipv6");
            C17306q.m75560a().f64253h = zM75131g6;
            C17247o.m75138a(this.f63072a, "ipv6", Boolean.valueOf(zM75131g6));
            boolean zM75131g7 = C17243k.m75131g(jSONObject, "ssl");
            C17306q.m75560a().f64252g = zM75131g7;
            C17247o.m75138a(this.f63072a, "ssl", Boolean.valueOf(zM75131g7));
            String strM75127c = C17243k.m75127c(jSONObject, C5263b.a.f18272H);
            if (!TextUtils.isEmpty(strM75127c)) {
                JSONObject jSONObject2 = new JSONObject(strM75127c);
                String strM75127c2 = C17243k.m75127c(jSONObject2, "sdk");
                if (!TextUtils.isEmpty(strM75127c2)) {
                    C17306q.m75560a().f64255j = strM75127c2;
                    C17247o.m75138a(this.f63072a, "sdk", strM75127c2);
                }
                JSONArray jSONArrayM75123a = C17243k.m75123a(jSONObject2, "sdkList");
                if (jSONArrayM75123a != null) {
                    ArrayList<String> arrayListM75120a = C17243k.m75120a(jSONArrayM75123a);
                    if (arrayListM75120a != null && arrayListM75120a.size() > 1) {
                        C17306q.m75560a().f64256k = arrayListM75120a;
                        C17247o.m75139a(this.f63072a, "sdkList", arrayListM75120a);
                    } else if (C17306q.m75560a().f64256k != null) {
                        C17306q.m75560a().f64256k = null;
                        C17247o.m75146d(this.f63072a, "sdkList");
                    }
                } else if (C17306q.m75560a().f64256k != null) {
                    C17306q.m75560a().f64256k = null;
                    C17247o.m75146d(this.f63072a, "sdkList");
                }
                String strM75127c3 = C17243k.m75127c(jSONObject2, "sdklog");
                if (!TextUtils.isEmpty(strM75127c3)) {
                    C17306q.m75560a().f64257l = strM75127c3;
                    C17247o.m75138a(this.f63072a, "sdklog", strM75127c3);
                }
            }
            String strM75695d = C17343a.m75695d();
            if ("armeabi-v7a".equalsIgnoreCase(strM75695d)) {
                str = "armeabi";
            } else {
                str = "arm64-v8a".equalsIgnoreCase(strM75695d) ? "arm64" : "";
            }
            if (!TextUtils.isEmpty(str)) {
                m74437a(C17243k.m75126b(jSONObject, str), strM75695d);
            }
            C17306q.m75560a().f64220D = C17243k.m75120a(jSONObject.optJSONArray("dpOrUlkTrackingList"));
            JSONArray jSONArray = new JSONArray(jSONObject.optString("data"));
            ArrayList arrayList = new ArrayList();
            if (jSONArray.length() > 0) {
                if (C17306q.m75560a().f64218B == 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject3.optString("sid");
                        String strOptString2 = jSONObject3.optString("pkg");
                        boolean zM74466a = C17180i.m74466a(strOptString2);
                        if (Octopus.getCustomController() == null || Octopus.getCustomController().isCanUseAppList()) {
                            if (!zM74466a && zM75131g2) {
                                zM74466a = C17180i.m74465a(this.f63072a, strOptString2, zM75131g3);
                            }
                            if (!zM74466a && zM75131g) {
                                zM74466a = C17180i.m74474c(this.f63072a, strOptString2);
                            }
                        }
                        if (zM74466a) {
                            arrayList.add(strOptString);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    String strReplace = arrayList.toString().replace("[", "").replace("]", "");
                    C17247o.m75138a(this.f63072a, "codeList", strReplace);
                    C17233a.m75046a().f63679F = strReplace;
                    return;
                }
                C17306q.m75560a().f64217A = jSONArray;
                C17306q.m75560a().m75591e();
            }
        } catch (Exception e) {
            C17304o.m75556a(new C17301l("CFG", C17306q.m75560a().m75597k(), 0));
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74437a(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            String strM75127c = C17243k.m75127c(jSONObject, "url");
            String strM75127c2 = C17243k.m75127c(jSONObject, "md5");
            boolean zM75131g = C17243k.m75131g(jSONObject, "force");
            if (TextUtils.isEmpty(strM75127c) || TextUtils.isEmpty(strM75127c2)) {
                return;
            }
            C17343a.m75659a(this.f63072a, new C17343a.b("liboctopus.so", str, strM75127c, strM75127c2, zM75131g), new C17343a.a() { // from class: com.octopus.ad.d.b.b.1
                @Override // com.octopus.p1218ad.utils.C17343a.a
                /* JADX INFO: renamed from: a */
                public void mo74440a(File file) {
                    C17177f.m74453d("OctopusAd", "onSuccess: " + file);
                }

                @Override // com.octopus.p1218ad.utils.C17343a.a
                /* JADX INFO: renamed from: a */
                public void mo74441a(Throwable th) {
                    C17177f.m74453d("OctopusAd", "onError: " + th.toString());
                }
            });
        }
    }
}
