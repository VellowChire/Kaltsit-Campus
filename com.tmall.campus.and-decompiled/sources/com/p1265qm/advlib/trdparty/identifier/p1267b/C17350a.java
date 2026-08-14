package com.p1265qm.advlib.trdparty.identifier.p1267b;

import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.bean.FyDeviceInfo;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.utils.C17357c;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17350a {
    /* JADX INFO: renamed from: a */
    public static void m75795a(long j) {
        try {
            C17369o.m76045d(C17346c.m75777k(), "InnoEndTime", String.valueOf(j));
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75799b(long j) {
        try {
            long jM75813h = m75813h();
            C17369o.m76045d(C17346c.m75777k(), "myAppTime", String.valueOf(jM75813h + j));
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m75801c() {
        try {
            C17369o.m76045d(C17346c.m75777k(), "innoBattery", null);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m75806d(String str) {
        try {
            C17369o.m76045d(C17346c.m75777k(), "Inno_xjl", str);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m75808e(String str) {
        C17357c.m75960a(C17346c.m75777k()).m75963b(C17346c.m75777k());
        return C17369o.m76045d(C17346c.m75777k(), "innotechBlackApps", str);
    }

    /* JADX INFO: renamed from: f */
    public static void m75810f(String str) {
        C17369o.m76045d(C17346c.m75777k(), "innotechBlackUp", str);
    }

    /* JADX INFO: renamed from: g */
    public static long m75811g() {
        try {
            return Long.parseLong(C17369o.m76042b(C17346c.m75777k(), "InnoEndTime", "0"));
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: h */
    public static long m75813h() {
        try {
            return Long.parseLong(C17369o.m76042b(C17346c.m75777k(), "myAppTime", "0"));
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m75815i() {
        try {
            return C17369o.m76042b(C17346c.m75777k(), "innoBattery", "");
        } catch (Throwable th) {
            C17373a.m76069a(th);
            try {
                C17369o.m76045d(C17346c.m75777k(), "innoBattery", "");
                return "";
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m75818j(String str) {
        C17369o.m76045d(C17346c.m75777k(), "innotechBlackpidnVersion", str);
    }

    /* JADX INFO: renamed from: k */
    public static void m75820k(String str) {
        C17369o.m76045d(C17346c.m75777k(), "innotechSimuApps", str);
    }

    /* JADX INFO: renamed from: l */
    public static void m75822l(String str) {
        C17369o.m76045d(C17346c.m75777k(), "innotechSimuAppsVersion", str);
    }

    /* JADX INFO: renamed from: m */
    public static String m75823m() {
        return C17369o.m76042b(C17346c.m75777k(), "lastReceiveTime", "");
    }

    /* JADX INFO: renamed from: n */
    public static String m75824n() {
        try {
            return C17369o.m76042b(C17346c.m75777k(), "Inno_xjl", "");
        } catch (Throwable th) {
            C17373a.m76069a(th);
            try {
                C17369o.m76045d(C17346c.m75777k(), "Inno_xjl", "");
                return "";
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m75825o() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechBlackApps", "all.parttimeguidesystem,cn.com.longene.www.myapplication,cn.laibiji.bf,cn.mmsmpj.trqqm.kfmofc.gcqk,cn.qlkj.tcm,cn.shadowsocks.ow,cn.wq.myandroidtoolsxposed,cn.xiaoxue.xx4nianxxsx.xx4ssxsc,com.adsmobile.ytflg,com.android.beeplay,com.android.emu.coreservice,com.app.czjz,com.applisto.appcloner,com.bangju.xiaolongmoney,com.beikenet.diandian,com.bfire.da.nui,com.bly.dkplat,com.bocharov.xposed.fsbi,com.bpfdcdfpblckdgdgcocb.tpl,com.chuangdian.ipjl2,com.ckbbdkcmcdahjjjj.mianfeiyuedu,com.cmcm.happyearn,com.cyjh.adv.mobileanjian,com.cyjh.mobileanjian,com.datouma.xuanshangmao,com.dianjiqi,com.diao.qianyan,com.dingweizshou,com.dkfhckbebdccdmfn.wukong,com.dnfjcoebbncnbncn.yunde,com.dracrays.fakeloc,com.dracrays.fakelocc,com.ds.and.rrxs,com.earn.app,com.example.myxposed,com.excelliance.dualaid,com.fengwobang.app,com.fkzhang.qqxposed,com.gmail.heagoo.apkeditor.pro,com.godinsec.godinsec_private_space,com.gosing.article.news.jh,com.gtxx.slbproject,com.guanchenghuzhuya.hzy,com.guopao.luckymoney,com.haijun.weizhongrenbang,com.heikeji.xianbao,com.huihui.multopen,com.huluxia.gametools,com.jbelf.imei,com.jhjljjjojgjhjljpjnjgjm.chengguancoc,com.jhjljmjljpjhjnjgjgjgjn.jwautoread,com.jhjojhjjjnjgjjjojpjhjg.bajie,com.jhjojhjjjnjgjjjojpjhjg.mingbei,com.jhjojhjjjnjgjjjojpjhjg.xiaomifeng.xiaozhu.z,com.jhjojhjjjnjgjjjojpjhjg.xiaoniu,com.jhjojhjjjnjgjjjojpjhjg.xinke,com.jhjojhjjjnjgjjjojpjhjg.yundian,com.jhjojhjjjnjgjjjojpjhjg.zhanshen,com.jhjojpjkjojhjgjnjijljl.yyoo,com.jianzhiku.zhongrenbang,com.jike.noobmoney,com.jkjpjpjpjljljljojo.geishouxiaozhushou,com.jljjjgjojnjojnjljg.mxlpro,com.joyapp.quanminjianzhi,com.joyapp.universalearn,com.kjmonimpnjlpmhmemn.duotoutiaonowechat,com.kkmlnmmpmcmpnjmojgjjjpjl.jhydzs,com.kkmlnmmpmcmpnjmojgjjjpjl.jhydzszy,com.lbe.parallel,com.leaves.mulopen,com.ljmobile.yjb.root.uninstall,com.lqsw.duowanenvelope,com.mcjijljjjkjjjpjljojl.com.autoreader,com.mcmnmojnjhjgjmjojhjgjkji.superchicken,com.mcmpngmpmemnjijgjg.yd,com.mhjhjjjmjljmjpjojhjijnjn.note.er,com.mhjnjmjkjmjpjgjm.lianheyuedu,com.mjninknkmf.ziyuexiaojinglin,com.mmnlmnnjjijgjhji.toutiaoyuedu,com.mnmfmkmemm.zidongyuedu,com.mobileuncle.toolhero,com.moneyhelp,com.monlmfnpnlnjmomlme.meizutiantianzhuan,com.mugunghwa.blossom,com.mzhapp.mzz,com.namanknomcmlmf.byzs,com.namomhmemnmomhmpmimhmf.sq.vsex.treebear,com.nhjnjljgjhjnjgjijh.llllllll,com.nhnhjnjhjkjmjpjpjijojg.xiaoxicoc,com.ninton.adbu.lazycat,com.nkmlmhninjnimfmhmk.com.qw.rdrelease,com.nompmhmfmemampmhmemn.lhyd,com.nonlmlmlninimfmemnmlni.qttzdgjjb,com.phoneinfo.changerpro,com.planet.light2345,com.qf.mybf,com.qijiol.cn,com.qingsongyue,com.qts.tasktribe,com.quanminzan.app,com.qubangzuanwwa.app,com.quxian.qxz,com.quxianzhuan.wap,com.qy.quyou,com.rise.automatic.autoclicker.clicker,com.robot.heyue,com.sanyou.wanzhuan,com.saurik.substrate,com.scriptelf,com.shichuo.zrb,com.shikexiaobing2,com.shuame.mobile,com.shuame.sprite,com.shunshoubang.bang,com.sigma_rt.totalcontrol,com.smart.bon.superman,com.smartzone.checkpass,com.soft.apk008Tool,com.soft.apk008v,com.sollyu.xposed.hook.model,com.sollyu.xposed.hook.model.dev,com.stardust.scriptdroid,com.tandy.android.mockwxlocation,com.tencent.tmgp.pubgmhdbb,com.tongyi.bishang,com.topjohnwu.magisk,com.touchsprite.android,com.txy.anywhere,com.txy.anywhere.clone,com.uy0.wuyoulin,com.virtualdroid.gps,com.virtualdroid.kit,com.virtualdroid.loc,com.virtualdroid.txl,com.virtualdroid.wxg,com.virtualdroid.wzs,com.wangbaiwan.youshang,com.weizhuan.dbx,com.weizhuan.dqx,com.weizhuan.mtf,com.wifi99.android.locationcheater,com.wxfx.z,com.xiaoyuzhuanqian,com.xiqu.box,com.xm.lyj.quyouzhuan,com.xuniu.zqya,com.xunzhi.cloudtask,com.xxAssistant,com.xzzq.xiaozhuo,com.youchen.mh,com.yunbu.rp.bountyoftimes,com.yuzhuan.task,com.zanqzan.app,com.zdanjian.zdanjian,com.zhangy.huluz,com.zhangy.ttqw,com.zhima.bianjibao,com.zidongdianji,com.zwang.huirenzuan,com.zwang.toutouzhuan,de.robv.android.xposed.installer,in.zhaoj.shadowsocksr,io.hnkj.H54C7DF88,me.gaoshou.money,me.haima.androidassist,net.anylocation,net.anylocation.ultra,net.pinrenwu.pinrenwu,org.autojs.autojs,pro.burgerz.wsm.manager,ren.gaibang.app,sjingbang.com,top.a1024bytes.mockloc.ca.pro,xiake.xserver,xpt.com.hsz,xpt.com.ttz,xpt.com.wwz,yk.juejin,zpp.wjy.xxsq,com.AutfyYun");
    }

    /* JADX INFO: renamed from: p */
    public static Map<String, Boolean> m75826p() {
        HashMap map = new HashMap(16);
        for (String str : C17369o.m76042b(C17346c.m75777k(), "innotechBlackUp", "").split(SymbolExpUtil.SYMBOL_COMMA)) {
            map.put(str, Boolean.TRUE);
        }
        return map;
    }

    /* JADX INFO: renamed from: q */
    public static String m75827q() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechBlackUp", "");
    }

    /* JADX INFO: renamed from: r */
    public static String m75828r() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechBlackUpVersion", BiddingConst.ADN_ID.OTHER);
    }

    /* JADX INFO: renamed from: s */
    public static String m75829s() {
        Exception e;
        String str = "56";
        String strM76042b = C17369o.m76042b(C17346c.m75777k(), "innotechBlackVersion", "0");
        try {
            if (Float.parseFloat(strM76042b) < Float.parseFloat("56")) {
                if (m75808e("all.parttimeguidesystem,cn.com.longene.www.myapplication,cn.laibiji.bf,cn.mmsmpj.trqqm.kfmofc.gcqk,cn.qlkj.tcm,cn.shadowsocks.ow,cn.wq.myandroidtoolsxposed,cn.xiaoxue.xx4nianxxsx.xx4ssxsc,com.adsmobile.ytflg,com.android.beeplay,com.android.emu.coreservice,com.app.czjz,com.applisto.appcloner,com.bangju.xiaolongmoney,com.beikenet.diandian,com.bfire.da.nui,com.bly.dkplat,com.bocharov.xposed.fsbi,com.bpfdcdfpblckdgdgcocb.tpl,com.chuangdian.ipjl2,com.ckbbdkcmcdahjjjj.mianfeiyuedu,com.cmcm.happyearn,com.cyjh.adv.mobileanjian,com.cyjh.mobileanjian,com.datouma.xuanshangmao,com.dianjiqi,com.diao.qianyan,com.dingweizshou,com.dkfhckbebdccdmfn.wukong,com.dnfjcoebbncnbncn.yunde,com.dracrays.fakeloc,com.dracrays.fakelocc,com.ds.and.rrxs,com.earn.app,com.example.myxposed,com.excelliance.dualaid,com.fengwobang.app,com.fkzhang.qqxposed,com.gmail.heagoo.apkeditor.pro,com.godinsec.godinsec_private_space,com.gosing.article.news.jh,com.gtxx.slbproject,com.guanchenghuzhuya.hzy,com.guopao.luckymoney,com.haijun.weizhongrenbang,com.heikeji.xianbao,com.huihui.multopen,com.huluxia.gametools,com.jbelf.imei,com.jhjljjjojgjhjljpjnjgjm.chengguancoc,com.jhjljmjljpjhjnjgjgjgjn.jwautoread,com.jhjojhjjjnjgjjjojpjhjg.bajie,com.jhjojhjjjnjgjjjojpjhjg.mingbei,com.jhjojhjjjnjgjjjojpjhjg.xiaomifeng.xiaozhu.z,com.jhjojhjjjnjgjjjojpjhjg.xiaoniu,com.jhjojhjjjnjgjjjojpjhjg.xinke,com.jhjojhjjjnjgjjjojpjhjg.yundian,com.jhjojhjjjnjgjjjojpjhjg.zhanshen,com.jhjojpjkjojhjgjnjijljl.yyoo,com.jianzhiku.zhongrenbang,com.jike.noobmoney,com.jkjpjpjpjljljljojo.geishouxiaozhushou,com.jljjjgjojnjojnjljg.mxlpro,com.joyapp.quanminjianzhi,com.joyapp.universalearn,com.kjmonimpnjlpmhmemn.duotoutiaonowechat,com.kkmlnmmpmcmpnjmojgjjjpjl.jhydzs,com.kkmlnmmpmcmpnjmojgjjjpjl.jhydzszy,com.lbe.parallel,com.leaves.mulopen,com.ljmobile.yjb.root.uninstall,com.lqsw.duowanenvelope,com.mcjijljjjkjjjpjljojl.com.autoreader,com.mcmnmojnjhjgjmjojhjgjkji.superchicken,com.mcmpngmpmemnjijgjg.yd,com.mhjhjjjmjljmjpjojhjijnjn.note.er,com.mhjnjmjkjmjpjgjm.lianheyuedu,com.mjninknkmf.ziyuexiaojinglin,com.mmnlmnnjjijgjhji.toutiaoyuedu,com.mnmfmkmemm.zidongyuedu,com.mobileuncle.toolhero,com.moneyhelp,com.monlmfnpnlnjmomlme.meizutiantianzhuan,com.mugunghwa.blossom,com.mzhapp.mzz,com.namanknomcmlmf.byzs,com.namomhmemnmomhmpmimhmf.sq.vsex.treebear,com.nhjnjljgjhjnjgjijh.llllllll,com.nhnhjnjhjkjmjpjpjijojg.xiaoxicoc,com.ninton.adbu.lazycat,com.nkmlmhninjnimfmhmk.com.qw.rdrelease,com.nompmhmfmemampmhmemn.lhyd,com.nonlmlmlninimfmemnmlni.qttzdgjjb,com.phoneinfo.changerpro,com.planet.light2345,com.qf.mybf,com.qijiol.cn,com.qingsongyue,com.qts.tasktribe,com.quanminzan.app,com.qubangzuanwwa.app,com.quxian.qxz,com.quxianzhuan.wap,com.qy.quyou,com.rise.automatic.autoclicker.clicker,com.robot.heyue,com.sanyou.wanzhuan,com.saurik.substrate,com.scriptelf,com.shichuo.zrb,com.shikexiaobing2,com.shuame.mobile,com.shuame.sprite,com.shunshoubang.bang,com.sigma_rt.totalcontrol,com.smart.bon.superman,com.smartzone.checkpass,com.soft.apk008Tool,com.soft.apk008v,com.sollyu.xposed.hook.model,com.sollyu.xposed.hook.model.dev,com.stardust.scriptdroid,com.tandy.android.mockwxlocation,com.tencent.tmgp.pubgmhdbb,com.tongyi.bishang,com.topjohnwu.magisk,com.touchsprite.android,com.txy.anywhere,com.txy.anywhere.clone,com.uy0.wuyoulin,com.virtualdroid.gps,com.virtualdroid.kit,com.virtualdroid.loc,com.virtualdroid.txl,com.virtualdroid.wxg,com.virtualdroid.wzs,com.wangbaiwan.youshang,com.weizhuan.dbx,com.weizhuan.dqx,com.weizhuan.mtf,com.wifi99.android.locationcheater,com.wxfx.z,com.xiaoyuzhuanqian,com.xiqu.box,com.xm.lyj.quyouzhuan,com.xuniu.zqya,com.xunzhi.cloudtask,com.xxAssistant,com.xzzq.xiaozhuo,com.youchen.mh,com.yunbu.rp.bountyoftimes,com.yuzhuan.task,com.zanqzan.app,com.zdanjian.zdanjian,com.zhangy.huluz,com.zhangy.ttqw,com.zhima.bianjibao,com.zidongdianji,com.zwang.huirenzuan,com.zwang.toutouzhuan,de.robv.android.xposed.installer,in.zhaoj.shadowsocksr,io.hnkj.H54C7DF88,me.gaoshou.money,me.haima.androidassist,net.anylocation,net.anylocation.ultra,net.pinrenwu.pinrenwu,org.autojs.autojs,pro.burgerz.wsm.manager,ren.gaibang.app,sjingbang.com,top.a1024bytes.mockloc.ca.pro,xiake.xserver,xpt.com.hsz,xpt.com.ttz,xpt.com.wwz,yk.juejin,zpp.wjy.xxsq,com.AutfyYun")) {
                    try {
                        m75814h("56");
                        return "56";
                    } catch (Exception e2) {
                        e = e2;
                        C17373a.m76069a((Throwable) e);
                        return str;
                    }
                }
            }
            return strM76042b;
        } catch (Exception e3) {
            e = e3;
            str = strM76042b;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m75830t() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechBlackpidn", "");
    }

    /* JADX INFO: renamed from: u */
    public static String m75831u() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechBlackpidnVersion", BiddingConst.ADN_ID.OTHER);
    }

    /* JADX INFO: renamed from: v */
    public static String m75832v() {
        return C17369o.m76042b(C17346c.m75777k(), "scriptKeys", "BestResolution,ChangeFileList,Description,FileVersion");
    }

    /* JADX INFO: renamed from: w */
    public static String m75833w() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechSimuApps", "com.mumu.launcher,com.ami.duosupdater.ui,com.ami.launchmetro,com.ami.syncduosservices,com.bluestacks.home,com.bluestacks.windowsfilemanager,com.bluestacks.settings,com.bluestacks.bluestackslocationprovider,com.bluestacks.appsettings,com.bluestacks.bstfolder,com.bluestacks.BstCommandProcessor,com.bluestacks.s2p,com.bluestacks.setup,com.bluestacks.appmart,com.kaopu001.tiantianserver,com.kpzs.helpercenter,com.kaopu001.tiantianime,com.android.development_settings,com.android.development,com.android.customlocale2,com.genymotion.superuser,com.genymotion.clipboardproxy,com.uc.xxzs.keyboard,com.uc.xxzs,com.blue.huang17.agent,com.blue.huang17.launcher,com.blue.huang17.ime,com.microvirt.guide,com.microvirt.market,com.microvirt.memuime,cn.itools.vm.launcher,cn.itools.vm.proxy,cn.itools.vm.softkeyboard,cn.itools.avdmarket,com.syd.IME,com.bignox.app.store.hd,com.bignox.launcher,com.bignox.app.phone,com.bignox.app.noxservice,com.android.noxpush,com.haimawan.push,me.haima.helpcenter,com.windroy.launcher,com.windroy.superuser,com.windroy.launcher,com.windroy.ime,com.android.flysilkworm,com.android.emu.inputservice,com.tiantian.ime,com.microvirt.launcher,me.le8.androidassist,com.vphone.helper,com.vphone.launcher,com.duoyi.giftcenter.giftcenter,com.google.android.launcher.layouts.genymotion");
    }

    /* JADX INFO: renamed from: x */
    public static String m75834x() {
        return C17369o.m76042b(C17346c.m75777k(), "innotechSimuAppsVersion", BiddingConst.ADN_ID.OTHER);
    }

    /* JADX INFO: renamed from: f */
    public static void m75809f() {
        try {
            C17369o.m76045d(C17346c.m75777k(), "Inno_xjl", null);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m75817j() {
        return C17369o.m76042b(C17346c.m75777k(), "hostErrName", "");
    }

    /* JADX INFO: renamed from: k */
    public static String m75819k() {
        return C17369o.m76042b(C17346c.m75777k(), "hostErrNetStat", "");
    }

    /* JADX INFO: renamed from: l */
    public static String m75821l() {
        return C17369o.m76042b(C17346c.m75777k(), "lastPostTime", "");
    }

    /* JADX INFO: renamed from: e */
    public static void m75807e() {
        C17369o.m76045d(C17346c.m75777k(), "hostErrNetStat", null);
    }

    /* JADX INFO: renamed from: a */
    public static void m75794a() {
        try {
            C17369o.m76045d(C17346c.m75777k(), "InnoEndTime", null);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m75803c(String str) {
        if (!TextUtils.isEmpty(str) && str.length() <= 1024) {
            C17369o.m76045d(C17346c.m75777k(), "hostErrNetStat", str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m75804d() {
        C17369o.m76045d(C17346c.m75777k(), "hostErrName", null);
    }

    /* JADX INFO: renamed from: g */
    public static void m75812g(String str) {
        C17369o.m76045d(C17346c.m75777k(), "innotechBlackUpVersion", str);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m75814h(String str) {
        return C17369o.m76045d(C17346c.m75777k(), "innotechBlackVersion", str);
    }

    /* JADX INFO: renamed from: b */
    public static void m75798b() {
        try {
            C17369o.m76045d(C17346c.m75777k(), "myAppTime", null);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m75805d(long j) {
        C17369o.m76045d(C17346c.m75777k(), "lastReceiveTime", String.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public static void m75797a(String str, String str2, String str3, FyDeviceInfo fyDeviceInfo) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            if (m75814h(str3)) {
                fyDeviceInfo.f64449bv = str3;
                return;
            }
            return;
        }
        ArrayList<String> arrayList = new ArrayList(Arrays.asList(m75825o().split(SymbolExpUtil.SYMBOL_COMMA)));
        if (!TextUtils.isEmpty(str2)) {
            for (String str4 : str2.split(SymbolExpUtil.SYMBOL_COMMA)) {
                arrayList.remove(str4);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            for (String str5 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
                if (!arrayList.contains(str5)) {
                    arrayList.add(str5);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String str6 : arrayList) {
            if (sb.length() > 0) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append(str6);
        }
        C17373a.m76066a((Object) ("bv:" + str3));
        C17373a.m76066a((Object) ("baa:" + str));
        C17373a.m76066a((Object) ("sb:" + sb.toString()));
        if (m75808e(sb.toString()) && m75814h(str3)) {
            fyDeviceInfo.f64449bv = str3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75800b(String str) {
        if (!TextUtils.isEmpty(str) && str.length() <= 1024) {
            C17369o.m76045d(C17346c.m75777k(), "hostErrName", str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m75816i(String str) {
        C17369o.m76045d(C17346c.m75777k(), "innotechBlackpidn", str);
    }

    /* JADX INFO: renamed from: c */
    public static void m75802c(long j) {
        C17369o.m76045d(C17346c.m75777k(), "lastPostTime", String.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public static void m75796a(String str, String str2) {
        C17369o.m76045d(C17346c.m75777k(), "innojs_" + str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static String m75793a(String str) {
        return C17369o.m76042b(C17346c.m75777k(), "innojs_" + str, "");
    }
}
