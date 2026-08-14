package android.taobao.windvane.config;

import android.net.Uri;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVUrlMatchUtils {
    public volatile TireNode domainRoot;
    public boolean isLoadAppMonitor;
    public static final int[] DEFAULT_PORT = {-1, 80, 443};
    public static final String[] DEFAULT_SCHEME = {"http", "https", "taobao"};
    public static volatile WVUrlMatchUtils urlMatcher = null;
    public static boolean reTryUrlPattern = false;
    public static int WVURLContentTypeForbidden = -1;
    public static int WVURLContentTypeInsecurity = 1;
    public static int WVURLContentTypeLowSecurity = 2;
    public static int WVURLContentTypeMediumSecurity = 4;
    public static int WVURLContentTypeHighSecurity = 8;
    public final Map<String, Map<String, String>> urlRulesMap = new HashMap();
    public final Map<String, JSONArray> apiGroupMap = new HashMap();
    public boolean customSetted = false;
    public boolean mAllowAllUrl = false;

    public WVUrlMatchUtils() {
        try {
            this.isLoadAppMonitor = true;
        } catch (Exception e) {
            this.isLoadAppMonitor = false;
            TaoLog.m19e("URLMATCHER", "");
            e.printStackTrace();
        }
    }

    public static WVUrlMatchUtils getInstance() {
        if (urlMatcher == null) {
            synchronized (WVUrlMatchUtils.class) {
                try {
                    if (urlMatcher == null) {
                        WVUrlMatchUtils wVUrlMatchUtils = new WVUrlMatchUtils();
                        wVUrlMatchUtils.urlMatcherConfig("{\"//beian.miit.gov.cn/*\": \"2\",\"//*.www.aliwork.com/*\":\"2\",\"//*.taobao.com/*\":\"1\",\"//*.tmall.com/*\":\"1\",\"//*.juhuasuan.com/*\":\"1\",\"//*.xiami.com/*\":\"1\",\"//*.amap.com/*\":\"1\",\"//*.taobaocdn.com/*\":\"1\",\"//*.alipay.com/*\":\"1\",\"//*.etao.com/*\":\"1\",\"//*.alibaba.com/*\":\"1\",\"//*.aliyun.com/*\":\"1\",\"//*.alimama.com/*\":\"1\",\"//*.weibo.com/*\":\"1\",\"//*.tanx.com/*\":\"1\",\"//*.laiwang.com/*\":\"1\",\"//*.alicdn.com/*\":\"1\",\"//*.mmstat.com/*\":\"1\",\"//*.yunos.com/*\":\"1\",\"//*.alibaba-inc.com/*\":\"1\",\"//*.alitrip.com/*\":\"1\",\"//*.aliloan.com/*\":\"1\",\"//*.kanbox.com/*\":\"1\",\"//*.wirlesshare.com/*\":\"1\",\"//*.dingtalk.com/*\":\"1\",\"//*.alimei.com/*\":\"1\",\"//*.cnzz.com/*\":\"1\",\"//*.kuaidadi.com/*\":\"1\",\"//*.autonavi.com/*\":\"1\",\"//*.m.yintai.com/*\":\"1\",\"//*.polyinno.com/*\":\"1\",\"//*.spdyidea.com/*\":\"1\",\"//*.h5util.com/*\":\"1\",\"//*.h5tool.com/*\":\"1\",\"//*.5945i.com/*\":\"1\",\"//*.miaostreet.com/*\":\"1\",\"//*.1688.com/*\":\"1\",\"//*.cainiao-inc.com/*\":\"1\",\"//*.cainiao.com/*\":\"1\",\"//*.taohua.com/*\":\"1\",\"//*.m.jiaoyimao.com/*\":\"1\",\"//*.m.dfkhgj.com/*\":\"1\",\"//*.m.edcdfg.com/*\":\"1\",\"//*.liangxinyao.com/*\":\"1\",\"//*.taopiaopiao.com/*\":\"1\",\"//*.fliggy.com/*\":\"1\",\"//*.feizhu.com/*\":\"1\",\"//*.mashangfangxin.com/*\":\"1\",\"//*.youku.com/*\":\"1\",\"//*.im.alisoft.com/*\":\"1\",\"//*.100x100w.com/*\":\"1\",\"//*.koubei.com/*\":\"1\",\"//*.alibabausercontent.com/*\":\"1\",\"//*.hemaos.com/*\":\"1\",\"//*.alihive.com/*\":\"1\",\"//*.jishi.rantu.com/*\":\"1\",\"//*.cdn.rantu.com/*\":\"1\",\"//*.ishuqi.com/*\":\"1\",\"//*.jishi.aligames.com/*\":\"1\",\"//*.aligames.com/*\":\"1\",\"//*.h5.shyhhema.com/*\":\"1\",\"//*.mp.dfkhgj.com/*\":\"1\",\"//*.mp.iuynfg.com/*\":\"1\",\"//*.mp.edcdfg.com/*\":\"1\",\"//*.mp.asczwa.com/*\":\"1\",\"//*.duanqu.com/*\":\"1\",\"//*.y.xevddy.com/*\":\"1\",\"//*.l.xevddy.com/*\":\"1\",\"//*.portalpro.hemaos.com/*\":\"1\",\"//*.h5.shyhhema.com/*\":\"1\",\"//*.shejijia.com/*\":\"1\",\"//*.preview-lyj.aliyuncs.com/*\":\"1\",\"//*.kaola.com/*\":\"1\",\"//*.alimebot.com/*\":\"1\",\"//*.freshhema.com/*\":\"1\",\"//*.h5.tangping.com/*\":\"1\",\"//*.page.cainiao.com/*\":\"1\",\"//*.xunxi.com/*\":\"1\",\"//*.pages.goofish.com/*\":\"1\",\"//*.h5-global.alimebot.com/*\":\"1\",\"//*.tb.cn/*\":\"1\",\"//*.tbcdn.cn/*\":\"1\",\"//*.weibo.cn/*\":\"1\",\"//*.mashort.cn/*\":\"1\",\"//*.mybank.cn/*\":\"1\",\"//*.uc.cn/*\":\"1\",\"//*.feizhu.cn/*\":\"1\",\"//*.alihealth.cn/*\":\"1\",\"//*.alios.cn/*\":\"1\",\"//*.xixi.fullspeed.cn/*\":\"1\",\"//*.image.9game.cn/*\":\"1\",\"//*.pass.alios.cn/*\":\"1\",\"//*.m.damai.cn/*\":\"1\",\"//*.p.damai.cn/*\":\"1\",\"//*.damai.cn/*\":\"1\",\"//*.taopiaopiao.cn/*\":\"1\",\"//*.m.piao.cn/*\":\"1\",\"//*.s.piao.cn/*\":\"1\",\"//*.market.wapa.piao.cn/*\":\"1\",\"//*.hemashare.cn/*\":\"1\",\"//*.fastidea.me/*\":\"1\",\"//*.fastidea.cc/*\":\"1\",\"//*.juzone.me/*\":\"1\",\"//*.juzone.cc/*\":\"1\",\"//*.r.daily.elenet.me/*\":\"1\",\"//*.ppe-r.elenet.me/*\":\"1\",\"//*.ppe-r.ele.me/*\":\"1\",\"//*.r.elenet.me/*\":\"1\",\"//*.r.ele.me/*\":\"1\",\"//*.lwurl.to/*\":\"1\",\"//*.taobao.net/*\":\"1\",\"//*.alipay.net/*\":\"1\",\"//*.cnzz.net/*\":\"1\",\"//*.fliggy.net/*\":\"1\",\"//*.feizhu.net/*\":\"1\",\"//*.tmall.net/*\":\"1\",\"//*.tdd.la/*\":\"1\",\"//*.yao.95095.com/*\":\"1\",\"//*.tmall.hk/*\":\"1\",\"//*.alipay.hk/*\":\"1\",\"//*.fliggy.hk/*\":\"1\",\"//*.ahd.so/*\":\"1\",\"//*.atb.so/*\":\"1\",\"//*.mshare.cc/*\":\"1\",\"//*.juhs.me/*\":\"1\",\"//*.xianyu.mobi/*\":\"1\",\"//*.ynuf.aliapp.org/*\":\"1\",\"//*.doctoryou.ai/*\":\"1\",\"//*.h5.ele.me/*\":\"1\",\"//*.tb.ele.me/*\":\"1\",\"//*.lemon.ele.me/*\":\"1\",\"//*.lemon.faas.ele.me/*\":\"1\",\"//*.marketing-feast.faas.ele.me/*\":\"1\",\"//*.gw.alipayobjects.com/as/g/memberAsset/zfb-tbcard/*\":\"1\",\"//*.t-series-act.faas.ele.me/*\":\"1\",\"//*.2018-bill.faas.ele.me/*\":\"1\",\"//*.wegame-web-daily.uc.test/*\":\"1\",\"//*.tb.pub/*\":\"1\",\"//*.jsplayground.taobao.org/*\":\"1\",\"//*.www.yuque.com/tbzb/help/*\":\"1\",\"//*.zmcreditprod.zmxy.com.cn/contractb2c/index.htm/*\":\"1\",\"//*.ppe-h5.ele.me/*\":\"1\",\"//*.survey.taobao.tw/*\":\"1\",\"//*.fc.ele.me/*\":\"1\",\"//*.lazada.com.my/*\":\"1\",\"//*.ppt-tb.ele.me/*\":\"1\",\"//*.pre-tb.ele.me/*\":\"1\",\"//*.taobao.tw/*\":\"1\",\"//*.taobao.hk/*\":\"1\",\"//*.taobao.global/*\":\"1\",\"//*.orderrefund-next.ele.me/*\":\"1\",\"//*.ppe-orderrefund-next.ele.me/*\":\"1\",\"//*.s.click.ele.me/*\":\"1\",\"//*.web.ele.me/*\":\"1\",\"//*.pre-web.ele.me/*\":\"1\",\"//*.ppe-fc.ele.me/*\":\"1\",\"//*.5317wan.com/*\":\"2\",\"//*.guahao.com/*\":\"2\",\"//*.wap.wandafilm.com/*\":\"2\",\"//*.wrating.com/*\":\"2\",\"//*.alipayobjects.com/*\":\"2\",\"//*.hft.evergrande.com/*\":\"2\",\"//*.app.evergrande.com/*\":\"2\",\"//*.jmt.wxcsgd.com/*\":\"2\",\"//*.mpay.cx580.com/*\":\"2\",\"//*.mt.locojoy.com/*\":\"2\",\"//*.cpa1.locojoy.com/*\":\"2\",\"//*.miiee.com/*\":\"2\",\"//*.imaijia.com/*\":\"2\",\"//*.h5.edaijia.cn/*\":\"2\",\"//*.beta.library.sh.cn/*\":\"2\",\"//*.web.chelaile.net.cn/*\":\"2\",\"//*.app3.shmzj.gov.cn/*\":\"2\",\"//*.bsfw.qingdao.gov.cn/*\":\"2\",\"//*.www.hzpolice.gov.cn/*\":\"2\",\"//*.www.sxgajj.gov.cn/*\":\"2\",\"//*.service.zjzwfw.gov.cn/*\":\"2\",\"//*.people.com.cn/*\":\"2\",\"//*.hbjg.premier-tech.cn/*\":\"2\",\"//*.aliplay.net/*\":\"2\",\"//*.ali.hk515.net/*\":\"2\",\"//*.tmall.pp.cc/*\":\"2\",\"//*.portal-h5.hemayx.cn/*\":\"1\"}", "{\"1\":{\"api\":\"Group_All\",\"open\":\"allow\"},\"2\":{\"api\":\"Group_None\",\"open\":\"allow\"},\"3\":{\"api\":\"Group_None\",\"open\":\"forbidden\"},\"4\":{\"api\":\"Group_All\",\"open\":\"allowAll\"}}", "{\"Group_All\":[\"*\"],\"Group_None\":[]}", false);
                        urlMatcher = wVUrlMatchUtils;
                    }
                } finally {
                }
            }
        }
        return urlMatcher;
    }

    public void urlMatcherConfig(String str, String str2, String str3, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            TaoLog.m19e("URLMATCHER", "urlMatcherConfig: 输入参数为空!");
            return;
        }
        if (z) {
            this.customSetted = true;
        } else if (this.customSetted) {
            return;
        }
        setUrlPatterns(str);
        setUrlRulesMap(str2);
        setApiGroup(str3);
    }

    public void setUrlPatterns(String str) {
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("URLMATCHER", "setUrlPatterns: 输入配置为空");
            return;
        }
        if ("AllowAllUrl".equals(str)) {
            this.mAllowAllUrl = true;
            TaoLog.m19e("URLMATCHER", "AllowAllUrl");
            return;
        }
        this.mAllowAllUrl = false;
        try {
            TireNode tireNode = new TireNode("", new HashMap());
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            TaoLog.m19e("URLMATCHER", "urlPatterns:" + str);
            if (jSONObject.length() <= 0) {
                TaoLog.m19e("URLMATCHER", "配置错误4:json错误");
                if (this.isLoadAppMonitor) {
                    AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", jSONObject.toString(), "配置错误4:UrlPattern json错误", str);
                }
            }
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next, "");
                if (TextUtils.isEmpty(strOptString)) {
                    TaoLog.m19e("URLMATCHER", "setUrlPatterns: 未能正确获取URL:" + next + "的权限组，请检查配置");
                } else if (!insertToTrieTree(tireNode, parseUrl(next), strOptString)) {
                    TaoLog.m19e("URLMATCHER", "setUrlPatterns: URL insert error! url is:" + next);
                }
            }
            this.domainRoot = tireNode;
        } catch (Exception e) {
            TaoLog.m19e("URLMATCHER", "setUrlPatterns: catch a exception! " + CommonUtils.getStackTrace(e));
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", CommonUtils.getStackTrace(e), "配置错误1:UrlPattern错误", e.toString());
            }
            if (reTryUrlPattern) {
                return;
            }
            reTryUrlPattern = true;
            setUrlPatterns("{\"//beian.miit.gov.cn/*\": \"2\",\"//*.www.aliwork.com/*\":\"2\",\"//*.taobao.com/*\":\"1\",\"//*.tmall.com/*\":\"1\",\"//*.juhuasuan.com/*\":\"1\",\"//*.xiami.com/*\":\"1\",\"//*.amap.com/*\":\"1\",\"//*.taobaocdn.com/*\":\"1\",\"//*.alipay.com/*\":\"1\",\"//*.etao.com/*\":\"1\",\"//*.alibaba.com/*\":\"1\",\"//*.aliyun.com/*\":\"1\",\"//*.alimama.com/*\":\"1\",\"//*.weibo.com/*\":\"1\",\"//*.tanx.com/*\":\"1\",\"//*.laiwang.com/*\":\"1\",\"//*.alicdn.com/*\":\"1\",\"//*.mmstat.com/*\":\"1\",\"//*.yunos.com/*\":\"1\",\"//*.alibaba-inc.com/*\":\"1\",\"//*.alitrip.com/*\":\"1\",\"//*.aliloan.com/*\":\"1\",\"//*.kanbox.com/*\":\"1\",\"//*.wirlesshare.com/*\":\"1\",\"//*.dingtalk.com/*\":\"1\",\"//*.alimei.com/*\":\"1\",\"//*.cnzz.com/*\":\"1\",\"//*.kuaidadi.com/*\":\"1\",\"//*.autonavi.com/*\":\"1\",\"//*.m.yintai.com/*\":\"1\",\"//*.polyinno.com/*\":\"1\",\"//*.spdyidea.com/*\":\"1\",\"//*.h5util.com/*\":\"1\",\"//*.h5tool.com/*\":\"1\",\"//*.5945i.com/*\":\"1\",\"//*.miaostreet.com/*\":\"1\",\"//*.1688.com/*\":\"1\",\"//*.cainiao-inc.com/*\":\"1\",\"//*.cainiao.com/*\":\"1\",\"//*.taohua.com/*\":\"1\",\"//*.m.jiaoyimao.com/*\":\"1\",\"//*.m.dfkhgj.com/*\":\"1\",\"//*.m.edcdfg.com/*\":\"1\",\"//*.liangxinyao.com/*\":\"1\",\"//*.taopiaopiao.com/*\":\"1\",\"//*.fliggy.com/*\":\"1\",\"//*.feizhu.com/*\":\"1\",\"//*.mashangfangxin.com/*\":\"1\",\"//*.youku.com/*\":\"1\",\"//*.im.alisoft.com/*\":\"1\",\"//*.100x100w.com/*\":\"1\",\"//*.koubei.com/*\":\"1\",\"//*.alibabausercontent.com/*\":\"1\",\"//*.hemaos.com/*\":\"1\",\"//*.alihive.com/*\":\"1\",\"//*.jishi.rantu.com/*\":\"1\",\"//*.cdn.rantu.com/*\":\"1\",\"//*.ishuqi.com/*\":\"1\",\"//*.jishi.aligames.com/*\":\"1\",\"//*.aligames.com/*\":\"1\",\"//*.h5.shyhhema.com/*\":\"1\",\"//*.mp.dfkhgj.com/*\":\"1\",\"//*.mp.iuynfg.com/*\":\"1\",\"//*.mp.edcdfg.com/*\":\"1\",\"//*.mp.asczwa.com/*\":\"1\",\"//*.duanqu.com/*\":\"1\",\"//*.y.xevddy.com/*\":\"1\",\"//*.l.xevddy.com/*\":\"1\",\"//*.portalpro.hemaos.com/*\":\"1\",\"//*.h5.shyhhema.com/*\":\"1\",\"//*.shejijia.com/*\":\"1\",\"//*.preview-lyj.aliyuncs.com/*\":\"1\",\"//*.kaola.com/*\":\"1\",\"//*.alimebot.com/*\":\"1\",\"//*.freshhema.com/*\":\"1\",\"//*.h5.tangping.com/*\":\"1\",\"//*.page.cainiao.com/*\":\"1\",\"//*.xunxi.com/*\":\"1\",\"//*.pages.goofish.com/*\":\"1\",\"//*.h5-global.alimebot.com/*\":\"1\",\"//*.tb.cn/*\":\"1\",\"//*.tbcdn.cn/*\":\"1\",\"//*.weibo.cn/*\":\"1\",\"//*.mashort.cn/*\":\"1\",\"//*.mybank.cn/*\":\"1\",\"//*.uc.cn/*\":\"1\",\"//*.feizhu.cn/*\":\"1\",\"//*.alihealth.cn/*\":\"1\",\"//*.alios.cn/*\":\"1\",\"//*.xixi.fullspeed.cn/*\":\"1\",\"//*.image.9game.cn/*\":\"1\",\"//*.pass.alios.cn/*\":\"1\",\"//*.m.damai.cn/*\":\"1\",\"//*.p.damai.cn/*\":\"1\",\"//*.damai.cn/*\":\"1\",\"//*.taopiaopiao.cn/*\":\"1\",\"//*.m.piao.cn/*\":\"1\",\"//*.s.piao.cn/*\":\"1\",\"//*.market.wapa.piao.cn/*\":\"1\",\"//*.hemashare.cn/*\":\"1\",\"//*.fastidea.me/*\":\"1\",\"//*.fastidea.cc/*\":\"1\",\"//*.juzone.me/*\":\"1\",\"//*.juzone.cc/*\":\"1\",\"//*.r.daily.elenet.me/*\":\"1\",\"//*.ppe-r.elenet.me/*\":\"1\",\"//*.ppe-r.ele.me/*\":\"1\",\"//*.r.elenet.me/*\":\"1\",\"//*.r.ele.me/*\":\"1\",\"//*.lwurl.to/*\":\"1\",\"//*.taobao.net/*\":\"1\",\"//*.alipay.net/*\":\"1\",\"//*.cnzz.net/*\":\"1\",\"//*.fliggy.net/*\":\"1\",\"//*.feizhu.net/*\":\"1\",\"//*.tmall.net/*\":\"1\",\"//*.tdd.la/*\":\"1\",\"//*.yao.95095.com/*\":\"1\",\"//*.tmall.hk/*\":\"1\",\"//*.alipay.hk/*\":\"1\",\"//*.fliggy.hk/*\":\"1\",\"//*.ahd.so/*\":\"1\",\"//*.atb.so/*\":\"1\",\"//*.mshare.cc/*\":\"1\",\"//*.juhs.me/*\":\"1\",\"//*.xianyu.mobi/*\":\"1\",\"//*.ynuf.aliapp.org/*\":\"1\",\"//*.doctoryou.ai/*\":\"1\",\"//*.h5.ele.me/*\":\"1\",\"//*.tb.ele.me/*\":\"1\",\"//*.lemon.ele.me/*\":\"1\",\"//*.lemon.faas.ele.me/*\":\"1\",\"//*.marketing-feast.faas.ele.me/*\":\"1\",\"//*.gw.alipayobjects.com/as/g/memberAsset/zfb-tbcard/*\":\"1\",\"//*.t-series-act.faas.ele.me/*\":\"1\",\"//*.2018-bill.faas.ele.me/*\":\"1\",\"//*.wegame-web-daily.uc.test/*\":\"1\",\"//*.tb.pub/*\":\"1\",\"//*.jsplayground.taobao.org/*\":\"1\",\"//*.www.yuque.com/tbzb/help/*\":\"1\",\"//*.zmcreditprod.zmxy.com.cn/contractb2c/index.htm/*\":\"1\",\"//*.ppe-h5.ele.me/*\":\"1\",\"//*.survey.taobao.tw/*\":\"1\",\"//*.fc.ele.me/*\":\"1\",\"//*.lazada.com.my/*\":\"1\",\"//*.ppt-tb.ele.me/*\":\"1\",\"//*.pre-tb.ele.me/*\":\"1\",\"//*.taobao.tw/*\":\"1\",\"//*.taobao.hk/*\":\"1\",\"//*.taobao.global/*\":\"1\",\"//*.orderrefund-next.ele.me/*\":\"1\",\"//*.ppe-orderrefund-next.ele.me/*\":\"1\",\"//*.s.click.ele.me/*\":\"1\",\"//*.web.ele.me/*\":\"1\",\"//*.pre-web.ele.me/*\":\"1\",\"//*.ppe-fc.ele.me/*\":\"1\",\"//*.5317wan.com/*\":\"2\",\"//*.guahao.com/*\":\"2\",\"//*.wap.wandafilm.com/*\":\"2\",\"//*.wrating.com/*\":\"2\",\"//*.alipayobjects.com/*\":\"2\",\"//*.hft.evergrande.com/*\":\"2\",\"//*.app.evergrande.com/*\":\"2\",\"//*.jmt.wxcsgd.com/*\":\"2\",\"//*.mpay.cx580.com/*\":\"2\",\"//*.mt.locojoy.com/*\":\"2\",\"//*.cpa1.locojoy.com/*\":\"2\",\"//*.miiee.com/*\":\"2\",\"//*.imaijia.com/*\":\"2\",\"//*.h5.edaijia.cn/*\":\"2\",\"//*.beta.library.sh.cn/*\":\"2\",\"//*.web.chelaile.net.cn/*\":\"2\",\"//*.app3.shmzj.gov.cn/*\":\"2\",\"//*.bsfw.qingdao.gov.cn/*\":\"2\",\"//*.www.hzpolice.gov.cn/*\":\"2\",\"//*.www.sxgajj.gov.cn/*\":\"2\",\"//*.service.zjzwfw.gov.cn/*\":\"2\",\"//*.people.com.cn/*\":\"2\",\"//*.hbjg.premier-tech.cn/*\":\"2\",\"//*.aliplay.net/*\":\"2\",\"//*.ali.hk515.net/*\":\"2\",\"//*.tmall.pp.cc/*\":\"2\",\"//*.portal-h5.hemayx.cn/*\":\"1\"}");
        }
    }

    public void setUrlRulesMap(String str) {
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("URLMATCHER", "setUrlRulesMap: 输入参数为空!");
            return;
        }
        try {
            synchronized (this.urlRulesMap) {
                try {
                    this.urlRulesMap.clear();
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject.optString(next, "");
                        if (TextUtils.isEmpty(strOptString)) {
                            TaoLog.m19e("URLMATCHER", "setUrlRulesMap: 未能正确获取权限组:" + next + "的权限,请检查配置");
                        } else {
                            JSONObject jSONObject2 = new JSONObject(strOptString);
                            HashMap map = new HashMap();
                            Iterator<String> itKeys2 = jSONObject2.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String strOptString2 = jSONObject2.optString(next2);
                                if (TextUtils.isEmpty(strOptString2)) {
                                    TaoLog.m19e("URLMATCHER", "setUrlRulesMap: 未能正确获取权限:" + next2 + "的值,请检查配置");
                                } else {
                                    map.put(next2, strOptString2);
                                }
                            }
                            this.urlRulesMap.put(next, map);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            TaoLog.m19e("URLMATCHER", "setUrlRulesMap: 配置发生异常!" + e);
            e.printStackTrace();
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", CommonUtils.getStackTrace(e), "配置错误2:UrlRules错误", e.toString());
            }
        }
    }

    public void setApiGroup(String str) {
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("URLMATCHER", "setApiGroup: 输入参数为空");
            return;
        }
        try {
            synchronized (this.apiGroupMap) {
                try {
                    this.apiGroupMap.clear();
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        if (jSONArrayOptJSONArray == null) {
                            TaoLog.m19e("URLMATCHER", "setApiGroup: 未能正确获取api组:" + next + ",请检查配置");
                        } else if (jSONArrayOptJSONArray.length() == 0) {
                            TaoLog.m22i("URLMATCHER", "apiGroup 权限组无权限内容:" + next);
                        } else {
                            this.apiGroupMap.put(next, jSONArrayOptJSONArray);
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            TaoLog.m19e("URLMATCHER", "setApiGroupMap: 发生异常! " + e);
            e.printStackTrace();
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", CommonUtils.getStackTrace(e), "配置错误3:ApiGroup异常", e.toString());
            }
        }
    }

    public boolean isTrustedUrl(String str) {
        if ("allow".equalsIgnoreCase(getUrlPermissionInfo(str, "open"))) {
            String urlPermissionInfo = getUrlPermissionInfo(str, "api");
            if (TextUtils.equals(urlPermissionInfo, "Group_All")) {
                if (this.isLoadAppMonitor) {
                    AppMonitor.Alarm.commitFail("WindVane", "NewSecurityAllow", str, AgooConstants.REPORT_MESSAGE_NULL, "ali域名允许打开");
                }
                return true;
            }
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, AgooConstants.REPORT_ENCRYPT_FAIL, "非三方阿里名单拦截");
            }
            return checkApiWithOldMatcher(str, urlPermissionInfo);
        }
        if (this.isLoadAppMonitor) {
            AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, AgooConstants.REPORT_DUPLICATE_FAIL, "非三方阿里名单拦截");
        }
        return checkApiWithOldMatcher(str, "Group_None");
    }

    public boolean isThirdPartyUrl(String str) {
        String urlPermissionInfo = getUrlPermissionInfo(str, "open");
        if ("allow".equalsIgnoreCase(urlPermissionInfo)) {
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "NewSecurityAllow", str, AgooConstants.REPORT_NOT_ENCRYPT, "三方或阿里名单允许：" + urlPermissionInfo);
            }
            return true;
        }
        if (this.isLoadAppMonitor) {
            AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, "25", "非三方名单拦截");
        }
        return checkOpenWithOldChecker(str, true);
    }

    public boolean isBrowserOpen(String str) {
        String urlPermissionInfo = getUrlPermissionInfo(str, "open");
        if ("allow".equalsIgnoreCase(urlPermissionInfo) || "allowAll".equalsIgnoreCase(urlPermissionInfo) || "forbidden".equalsIgnoreCase(urlPermissionInfo)) {
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "NewSecurityAllow", str, "2", "三方或阿里名单允许：" + urlPermissionInfo);
            }
            return false;
        }
        if (this.isLoadAppMonitor) {
            AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, "2", "非三方名单拦截");
        }
        return !checkOpenWithOldChecker(str, true);
    }

    public final boolean checkOpenWithOldChecker(String str, boolean z) {
        WVCommonConfig.getInstance();
        if (!WVCommonConfig.commonConfig.enableOpenCheck) {
            return false;
        }
        if (WVServerConfig.isThirdPartyUrlByOldMatcher(str)) {
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", str, AgooConstants.ACK_BODY_NULL, "错误地拒绝了");
            }
            TaoLog.m19e("URLMATCHER", "错误地拒绝了" + str);
            return true;
        }
        if (!z || !WVServerConfig.isTrustedUrlByOldMatcher(str)) {
            return false;
        }
        if (this.isLoadAppMonitor) {
            AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", str, AgooConstants.ACK_FLAG_NULL, "ali错误地拒绝了");
        }
        TaoLog.m19e("URLMATCHER", "ali错误地拒绝了" + str);
        return true;
    }

    public boolean isForbiddenOpen(String str) {
        if (!"forbidden".equalsIgnoreCase(getUrlPermissionInfo(str, "open"))) {
            return false;
        }
        if (!this.isLoadAppMonitor) {
            return true;
        }
        AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, "3", "黑名单拦截");
        return true;
    }

    public boolean isAllowAllOpen(String str) {
        if (!"allowAll".equalsIgnoreCase(getUrlPermissionInfo(str, "open"))) {
            return false;
        }
        if (!this.isLoadAppMonitor) {
            return true;
        }
        AppMonitor.Alarm.commitFail("WindVane", "NewSecurityAllow", str, "4", "allowAll名单允许");
        return true;
    }

    public String getUrlPermissionInfo(String str, String str2) {
        if (this.mAllowAllUrl) {
            if ("open".equals(str2)) {
                return "allow";
            }
            if ("api".equals(str2)) {
                return "Group_All";
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            TaoLog.m19e("URLMATCHER", "getUrlPermissionInfo: 输入参数为空!");
            return null;
        }
        if (this.domainRoot == null || this.domainRoot.nodeMap.isEmpty()) {
            TaoLog.m19e("URLMATCHER", "getUrlPermissionInfo: URL配置不应为空!");
            return null;
        }
        synchronized (this.urlRulesMap) {
            Map<String, Map<String, String>> map = this.urlRulesMap;
            if (map != null && !map.isEmpty()) {
                if (TextUtils.equals(str2, "open") && (str.startsWith("javascript:") || str.startsWith("about:") || str.startsWith("tel:") || str.startsWith(WVUCWebViewClient.SCHEME_SMS) || str.startsWith("mailto:"))) {
                    return "allow";
                }
                try {
                    String strSearchUrlForGroup = searchUrlForGroup(str);
                    if (TextUtils.isEmpty(strSearchUrlForGroup)) {
                        TaoLog.m19e("URLMATCHER", "getUrlPermissionInfo: 该url未在配置内，禁止访问! " + str);
                        return null;
                    }
                    synchronized (this.urlRulesMap) {
                        Map<String, String> map2 = this.urlRulesMap.get(strSearchUrlForGroup);
                        if (map2 != null && !map2.isEmpty()) {
                            String str3 = map2.get(str2);
                            if (!TextUtils.isEmpty(str3)) {
                                return str3;
                            }
                            TaoLog.m19e("URLMATCHER", "getUrlPermissionInfo: 未在权限组:" + strSearchUrlForGroup + " 中找到权限:" + str2 + "的配置");
                            return null;
                        }
                        TaoLog.m19e("URLMATCHER", "getUrlPermissionInfo: 未能找到权限组:" + strSearchUrlForGroup + " 的配置,请检查配置!");
                        return null;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    if (TextUtils.equals(str2, "open")) {
                        TaoLog.m19e("URLMATCHER", "获取open权限时，出现匹配错误，已允许该URL打开，url:" + str);
                        if (this.isLoadAppMonitor) {
                            AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", CommonUtils.getStackTrace(th) + " |||| " + str, "4", "获取open权限时，出现匹配错误，已允许该URL打开");
                            return "allow";
                        }
                        return "allow";
                    }
                    TaoLog.m19e("URLMATCHER", "获取" + str2 + "权限时出现错误，url:" + str);
                    if (this.isLoadAppMonitor) {
                        AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", CommonUtils.getStackTrace(th) + " |||| " + str, "5", " 获取" + str2 + "权限时，出现匹配错误");
                    }
                    return null;
                }
            }
            TaoLog.m19e("URLMATCHER", "getUrlPermissionInfo: urlRules配置不应为空!");
            return null;
        }
    }

    public boolean checkJsApiPermission(String str, String str2, String str3) {
        JSONArray jSONArray;
        String string;
        if (WVCommonConfig.commonConfig.enableMegaApiAuthorization && "WVMega".equals(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            TaoLog.m19e("URLMATCHER", "checkApiPermission: 输入参数为空!");
            return false;
        }
        synchronized (this.apiGroupMap) {
            Map<String, JSONArray> map = this.apiGroupMap;
            if (map != null && !map.isEmpty()) {
                String urlPermissionInfo = getUrlPermissionInfo(str, "api");
                if (TextUtils.isEmpty(urlPermissionInfo)) {
                    TaoLog.m19e("URLMATCHER", "checkApiPermission: 未能正确获取api权限组:" + str);
                    return false;
                }
                if (checkApiWithOldMatcher(str, urlPermissionInfo)) {
                    return true;
                }
                synchronized (this.apiGroupMap) {
                    jSONArray = this.apiGroupMap.get(urlPermissionInfo);
                }
                if (jSONArray != null && jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            string = jSONArray.getString(i);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        if (AtomString.ATOM__star_.equals(string)) {
                            return true;
                        }
                        int iIndexOf = string.indexOf(46);
                        if (iIndexOf > 0 && string.substring(0, iIndexOf).equals(str2)) {
                            int i2 = iIndexOf + 1;
                            if (AtomString.ATOM__star_.equals(string.substring(i2)) || str3.equals(string.substring(i2))) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
            TaoLog.m19e("URLMATCHER", "checkApiPermission: apiGroup配置不应为空!");
            return false;
        }
    }

    public final boolean checkApiWithOldMatcher(String str, String str2) {
        WVCommonConfig.getInstance();
        if (!WVCommonConfig.commonConfig.enableApiCheck) {
            return false;
        }
        if (TextUtils.equals(str2, "Group_None")) {
            if (WVServerConfig.isTrustedUrlByOldMatcher(str)) {
                if (this.isLoadAppMonitor) {
                    AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", str, AgooConstants.ACK_PACK_NULL, "api错误地拒绝了");
                }
                TaoLog.m19e("URLMATCHER", "api错误地拒绝了" + str);
                return true;
            }
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, "4", "非阿里名单拦截");
            }
            TaoLog.m19e("URLMATCHER", "非阿里名单拦截 " + str);
        } else if (TextUtils.equals(str2, "Group_All")) {
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "NewSecurityAllow", str, "3", "允许访问jsbridge");
            }
        } else if (this.isLoadAppMonitor) {
            AppMonitor.Alarm.commitFail("WindVane", "NewSecurityBlock", str, "5", "非阿里名单拦截 apiGroup=" + str2);
        }
        return false;
    }

    public final boolean insertToTrieTree(TireNode tireNode, UrlParseRes urlParseRes, String str) {
        String[] strArr;
        if (urlParseRes == null || (strArr = urlParseRes.subHosts) == null || strArr.length == 0) {
            TaoLog.m19e("URLMATCHER", "insertToTrieTree: 插入节点有误，请检查配置！");
            return false;
        }
        for (String str2 : strArr) {
            String lowerCase = str2.toLowerCase();
            if (tireNode.nodeMap.containsKey(lowerCase)) {
                tireNode = tireNode.nodeMap.get(lowerCase);
            } else {
                TireNode tireNode2 = new TireNode(lowerCase, new HashMap());
                tireNode.nodeMap.put(lowerCase, tireNode2);
                tireNode = tireNode2;
            }
        }
        for (String str3 : urlParseRes.subPaths) {
            String lowerCase2 = str3.toLowerCase();
            if (tireNode.nodeMap.containsKey(lowerCase2)) {
                tireNode = tireNode.nodeMap.get(lowerCase2);
            } else {
                TireNode tireNode3 = new TireNode(lowerCase2, new HashMap());
                tireNode.nodeMap.put(lowerCase2, tireNode3);
                tireNode = tireNode3;
            }
        }
        tireNode.setGroup(str);
        tireNode.setScheme(urlParseRes.scheme);
        tireNode.addPort(urlParseRes.port);
        return true;
    }

    public String searchUrlForGroup(String str) {
        String value = null;
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("URLMATCHER", "searchUrlForGroup: 输入的URL不应为空！");
            return null;
        }
        if (this.domainRoot == null || this.domainRoot.nodeMap == null || this.domainRoot.nodeMap.isEmpty()) {
            TaoLog.m19e("URLMATCHER", "searchUrlForGroup: URL配置不应为空！");
            return null;
        }
        UrlParseRes url = parseUrl(str);
        if (url == null) {
            TaoLog.m19e("URLMATCHER", "searchUrlForGroup: URL解析失败，URL配置错误，请检查是否输入为js！");
            return null;
        }
        TireNode tireNode = this.domainRoot;
        ArrayList<String> arrayList = new ArrayList<>();
        HashMap map = new HashMap();
        travelTree(url, false, tireNode, arrayList, 0, map);
        int i = -1;
        for (Map.Entry<ArrayList<String>, String> entry : map.entrySet()) {
            int iComputeGravitySum = computeGravitySum(entry.getKey());
            if (iComputeGravitySum > i) {
                value = entry.getValue();
                i = iComputeGravitySum;
            }
        }
        return value;
    }

    public final int computeGravitySum(ArrayList<String> arrayList) {
        int i = 0;
        boolean z = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2).equals(AtomString.ATOM__star_) || arrayList.get(i2).equals("+")) {
                i--;
            } else {
                if (arrayList.get(i2).equals("/")) {
                    z = true;
                }
                i = z ? i + 10 : i + 1000;
            }
        }
        return i;
    }

    public final void travelTree(UrlParseRes urlParseRes, boolean z, TireNode tireNode, ArrayList<String> arrayList, int i, Map<ArrayList<String>, String> map) {
        boolean z2;
        boolean z3;
        int length;
        boolean z4;
        int length2;
        int i2;
        int length3 = i;
        if (urlParseRes == null || tireNode == null) {
            return;
        }
        if (tireNode.subField != null && z) {
            if (length3 == urlParseRes.subPaths.length) {
                if (tireNode.group != null && checkSchemeAndPort(urlParseRes, tireNode)) {
                    map.put(new ArrayList<>(arrayList), tireNode.group);
                }
                Map<String, TireNode> map2 = tireNode.nodeMap;
                if (map2 == null || !map2.containsKey(AtomString.ATOM__star_) || tireNode.nodeMap.get(AtomString.ATOM__star_).group == null || !checkSchemeAndPort(urlParseRes, tireNode.nodeMap.get(AtomString.ATOM__star_))) {
                    return;
                }
                arrayList.add(AtomString.ATOM__star_);
                map.put(new ArrayList<>(arrayList), tireNode.nodeMap.get(AtomString.ATOM__star_).group);
                arrayList.remove(AtomString.ATOM__star_);
                return;
            }
            if (TextUtils.equals(tireNode.subField, "/") && tireNode.group != null && checkSchemeAndPort(urlParseRes, tireNode)) {
                map.put(new ArrayList<>(arrayList), tireNode.group);
            }
        }
        String lowerCase = (z ? urlParseRes.subPaths[length3] : urlParseRes.subHosts[length3]).toLowerCase();
        if (tireNode.nodeMap.containsKey(lowerCase)) {
            int i3 = length3 + 1;
            arrayList.add(lowerCase);
            if (z || i3 != urlParseRes.subHosts.length) {
                z2 = z;
                i2 = i3;
            } else {
                z2 = true;
                i2 = 0;
            }
            travelTree(urlParseRes, z2, tireNode.nodeMap.get(lowerCase), arrayList, i2, map);
            int i4 = i2 - 1;
            if (i4 < 0) {
                length3 = urlParseRes.subHosts.length - 1;
                z2 = false;
            } else {
                length3 = i4;
            }
            arrayList.remove(lowerCase);
        } else {
            z2 = z;
        }
        int i5 = length3;
        if (tireNode.nodeMap.containsKey("+")) {
            if (z2) {
                z4 = z2;
                length2 = urlParseRes.subPaths.length;
            } else {
                z4 = true;
                length2 = 0;
            }
            arrayList.add("+");
            travelTree(urlParseRes, z4, tireNode.nodeMap.get("+"), arrayList, length2, map);
            arrayList.remove("+");
            if (length2 == 0) {
                z4 = false;
            }
            z3 = z4;
        } else {
            z3 = z2;
        }
        if (tireNode.nodeMap.containsKey(AtomString.ATOM__star_)) {
            if (z3 && i5 == 0 && TextUtils.equals(lowerCase, "/")) {
                arrayList.add(AtomString.ATOM__star_);
                travelTree(urlParseRes, z3, tireNode.nodeMap.get(AtomString.ATOM__star_), arrayList, i5, map);
                arrayList.remove(AtomString.ATOM__star_);
                return;
            }
            if (z3) {
                length = urlParseRes.subPaths.length;
            } else {
                z3 = true;
                length = 0;
            }
            arrayList.add(AtomString.ATOM__star_);
            travelTree(urlParseRes, z3, tireNode.nodeMap.get(AtomString.ATOM__star_), arrayList, length, map);
            arrayList.remove(AtomString.ATOM__star_);
        }
    }

    public boolean checkSchemeAndPort(UrlParseRes urlParseRes, TireNode tireNode) {
        if (urlParseRes == null || tireNode == null) {
            return false;
        }
        String scheme = tireNode.getScheme();
        String[] strArr = DEFAULT_SCHEME;
        if (TextUtils.equals(scheme, strArr[0])) {
            for (String str : strArr) {
                if (!TextUtils.equals(str, urlParseRes.scheme)) {
                }
            }
            return false;
        }
        if (!TextUtils.equals(urlParseRes.scheme, tireNode.getScheme())) {
            return false;
        }
        if (tireNode.getPorts().size() == 0) {
            for (int i : DEFAULT_PORT) {
                if (i == urlParseRes.port) {
                    return true;
                }
            }
            return false;
        }
        if (urlParseRes.port >= 0) {
            return tireNode.getPorts().contains(Integer.valueOf(urlParseRes.port));
        }
        if ("http".equals(urlParseRes.scheme)) {
            return tireNode.getPorts().contains(80);
        }
        if ("https".equals(urlParseRes.scheme)) {
            return tireNode.getPorts().contains(443);
        }
        return true;
    }

    public final UrlParseRes parseUrl(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("URLMATCHER", "dropUrl: 输入的URL为空!!");
            return null;
        }
        UrlParseRes urlParseRes = new UrlParseRes();
        if (str.length() > 2 && str.substring(0, 2).equals("//")) {
            str = new StringBuffer(DEFAULT_SCHEME[0] + SymbolExpUtil.SYMBOL_COLON + str).toString();
        }
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            TaoLog.m19e("URLMATCHER", "parseUrl: 解析URL出现错误" + th);
            th.printStackTrace();
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", CommonUtils.getStackTrace(th) + " |||| " + str, "6", "解析URL出现错误");
            }
            uri = null;
        }
        urlParseRes.scheme = uri.getScheme();
        if (TextUtils.isEmpty(uri.getHost()) || uri.getPath() == null) {
            TaoLog.m19e("URLMATCHER", "parseUrl: 输入的URL不符合规范");
            if (this.isLoadAppMonitor) {
                AppMonitor.Alarm.commitFail("WindVane", "urlMatchFailed", str, "7", "解析URL出现错误");
            }
            return null;
        }
        urlParseRes.subHosts = reverseStrArray(uri.getHost().split("\\."));
        String[] strArrSplit = uri.getPath().split("/");
        urlParseRes.subPaths = strArrSplit;
        if (strArrSplit.length > 0 && TextUtils.equals("", strArrSplit[0])) {
            urlParseRes.subPaths[0] = "/";
        }
        if (urlParseRes.subPaths.length == 0) {
            urlParseRes.subPaths = new String[]{"/"};
        }
        urlParseRes.port = uri.getPort();
        return urlParseRes;
    }

    public class TireNode {
        public Map<String, TireNode> nodeMap;
        public String subField;
        public List<Integer> ports = new ArrayList();
        public String group = null;
        public String scheme = null;

        public TireNode(String str, Map<String, TireNode> map) {
            this.subField = str;
            this.nodeMap = map;
        }

        public void setGroup(String str) {
            this.group = str;
        }

        public void setScheme(String str) {
            this.scheme = str;
        }

        public String getScheme() {
            return this.scheme;
        }

        public void addPort(int i) {
            if (i >= 0) {
                this.ports.add(Integer.valueOf(i));
            }
        }

        @NonNull
        public List<Integer> getPorts() {
            return this.ports;
        }

        public void finalize() throws Throwable {
            super.finalize();
            this.nodeMap.clear();
        }
    }

    public class UrlParseRes {
        public String scheme = null;
        public String[] subHosts = null;
        public String[] subPaths = null;
        public int port = -1;

        public UrlParseRes() {
        }
    }

    public static String[] reverseStrArray(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            TaoLog.m19e("URLMATCHER", "reverseStrArray:输入参数为空");
            return null;
        }
        int i = 0;
        for (int length = strArr.length - 1; i < length; length--) {
            String str = strArr[i];
            strArr[i] = strArr[length];
            strArr[length] = str;
            i++;
        }
        return strArr;
    }

    public static int getUrlContentType(String str) {
        int i = WVURLContentTypeInsecurity;
        if (getInstance().isForbiddenOpen(str)) {
            return WVURLContentTypeForbidden;
        }
        if (getInstance().isTrustedUrl(str)) {
            return WVURLContentTypeHighSecurity;
        }
        return getInstance().isThirdPartyUrl(str) ? WVURLContentTypeLowSecurity : i;
    }
}
