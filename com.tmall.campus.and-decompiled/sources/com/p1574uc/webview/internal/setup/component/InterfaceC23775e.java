package com.p1574uc.webview.internal.setup.component;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.amap.api.services.core.AMapException;
import com.baidu.mobads.sdk.internal.C5750cb;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.cyclone.ZipError;
import com.p1574uc.webview.internal.C23765d;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.qrcode.result.Result;
import java.util.HashSet;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
interface InterfaceC23775e {

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.e$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final boolean f74429a;

        /* JADX INFO: renamed from: b */
        public static int m81904b(int i) {
            if (i == 0 || i == -1) {
                return 4;
            }
            if (i == -5) {
                return 6;
            }
            if (i == -7 || i == -8) {
                return 4;
            }
            if (i == -455) {
                return 99;
            }
            if (i == -454) {
                return 4;
            }
            if (i == -451) {
                return 6;
            }
            if (i == -450) {
                return 99;
            }
            if (i == -251 || i == -250 || i == -201 || i == -200) {
                return 6;
            }
            if (i == -162) {
                return 4;
            }
            if (i == -161) {
                return 99;
            }
            switch (i) {
                case -9999:
                case -148:
                case -147:
                case BSError.BSDIFF_PATCH_FILE_DEC_FAILED /* -145 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM /* -143 */:
                case BSError.BSDIFF_PATCH_FILE_NOT_EXISTS /* -142 */:
                case BSError.BSDIFF_PATCH_OPEN_DIR_FAILED /* -141 */:
                case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC /* -140 */:
                case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB /* -139 */:
                case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA /* -138 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_DIFF_SIZE /* -137 */:
                case BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED /* -136 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_FMT /* -134 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_VER /* -133 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID_MAGIC /* -132 */:
                case BSError.BSDIFF_PATCH_FILE_LOAD_FAILED /* -131 */:
                case BSError.BSDIFF_PATCH_FILE_INVALID /* -130 */:
                case BSError.BSDIFF_PATCH_FAILED /* -129 */:
                case C3734a.f5361g /* -128 */:
                case -127:
                case -126:
                case BSError.BSDIFF_NEW_FILE_SIZE_MISMATC /* -125 */:
                case BSError.BSDIFF_NEW_FILE_INVALID_SIZE /* -124 */:
                case BSError.BSDIFF_NEW_FILE_CLOSE_FAILED /* -122 */:
                case BSError.BSDIFF_NEW_FILE_WRITE_FAILED /* -121 */:
                case -119:
                case BSError.BSDIFF_OOM /* -109 */:
                case -108:
                case -107:
                case -106:
                case Result.ERROR_CANCEL /* -105 */:
                case -103:
                case -101:
                case -9:
                case 0:
                    return 4;
                case -408:
                case -407:
                case -406:
                case -405:
                case -404:
                case -403:
                case -402:
                case -401:
                case -153:
                case -152:
                case -151:
                case -150:
                case -149:
                case BSError.BSDIFF_PATCH_UNZIP_FAILED /* -146 */:
                case BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED /* -144 */:
                case BSError.BSDIFF_OLD_FILE_DEC_FAILED /* -116 */:
                case BSError.BSDIFF_OLD_FILE_MD5_MISMATCH /* -115 */:
                case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDA /* -111 */:
                case BSError.BSDIFF_OLD_FILE_INVALID /* -110 */:
                case -28:
                case -27:
                case -26:
                case -23:
                case -22:
                case -21:
                case -16:
                case -15:
                case -14:
                case -13:
                case -12:
                case -11:
                case -10:
                    return 6;
                default:
                    switch (i) {
                        case -303:
                        case -302:
                        case -301:
                        case -300:
                            return 4;
                        default:
                            switch (i) {
                                case -280:
                                case -279:
                                case -278:
                                case -277:
                                    return 4;
                                default:
                                    switch (i) {
                                        case -272:
                                        case -271:
                                            return 6;
                                        case -270:
                                            return 4;
                                        case -269:
                                            return 99;
                                        default:
                                            switch (i) {
                                                case -265:
                                                case -264:
                                                case -263:
                                                case -262:
                                                case -261:
                                                case -260:
                                                    return 6;
                                                default:
                                                    return 2;
                                            }
                                    }
                            }
                    }
            }
        }

        /* JADX INFO: renamed from: c */
        public static boolean m81905c(int i) {
            if (i == -251 || i == -250 || i == -201 || i == -200) {
                return true;
            }
            switch (i) {
                case -406:
                case -405:
                case -404:
                    return true;
                default:
                    switch (i) {
                        case -401:
                        case BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED /* -144 */:
                        case BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM /* -143 */:
                        case BSError.BSDIFF_PATCH_FILE_NOT_EXISTS /* -142 */:
                        case BSError.BSDIFF_PATCH_OPEN_DIR_FAILED /* -141 */:
                        case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC /* -140 */:
                        case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB /* -139 */:
                        case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA /* -138 */:
                        case BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED /* -136 */:
                        case BSError.BSDIFF_NEW_FILE_CLOSE_FAILED /* -122 */:
                        case BSError.BSDIFF_NEW_FILE_WRITE_FAILED /* -121 */:
                        case -119:
                        case -118:
                        case -117:
                        case BSError.BSDIFF_OLD_FILE_DEC_FAILED /* -116 */:
                        case BSError.BSDIFF_OLD_FILE_MD5_MISMATCH /* -115 */:
                        case BSError.BSDIFF_OOM /* -109 */:
                        case -108:
                        case -101:
                            return true;
                        default:
                            switch (i) {
                                case -280:
                                case -279:
                                case -278:
                                case -277:
                                    return true;
                                default:
                                    switch (i) {
                                        case -272:
                                        case -271:
                                        case -270:
                                            return true;
                                        default:
                                            switch (i) {
                                                case -262:
                                                case -261:
                                                case -260:
                                                    return true;
                                                default:
                                                    switch (i) {
                                                        case -162:
                                                        case -161:
                                                        case -160:
                                                            return true;
                                                        default:
                                                            switch (i) {
                                                                case -153:
                                                                case -152:
                                                                case -151:
                                                                case -150:
                                                                case -149:
                                                                case -148:
                                                                    return true;
                                                                default:
                                                                    switch (i) {
                                                                        case BSError.BSDIFF_PATCH_FILE_INVALID /* -130 */:
                                                                        case BSError.BSDIFF_PATCH_FAILED /* -129 */:
                                                                        case C3734a.f5361g /* -128 */:
                                                                        case -127:
                                                                        case -126:
                                                                        case BSError.BSDIFF_NEW_FILE_SIZE_MISMATC /* -125 */:
                                                                        case BSError.BSDIFF_NEW_FILE_INVALID_SIZE /* -124 */:
                                                                            return true;
                                                                        default:
                                                                            return false;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }

        static {
            f74429a = C23765d.m81793a("debug.uc.patch.id", 0) == 1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:136:0x021e  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00a9  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static String m81903a(int i) {
            String strConcat;
            if (i == -10000) {
                strConcat = "IDLE";
            } else if (i == -9999) {
                strConcat = "Disable";
            } else if (i == 0) {
                strConcat = "加载组件库成功";
            } else if (i == -1) {
                strConcat = "加载默认库成功";
            } else if (i == -5) {
                strConcat = "发生错误";
            } else if (i == -6) {
                strConcat = "无效参数";
            } else if (i == -7) {
                strConcat = "停止更新任务";
            } else if (i == -8) {
                strConcat = "停止更新";
            } else if (i == -251) {
                strConcat = "File Ver 和 Url Ver 不匹配";
            } else if (i != -250) {
                strConcat = "找到";
                switch (i) {
                    case -455:
                        strConcat = "更新回调";
                        break;
                    case -454:
                        break;
                    case -453:
                        strConcat = "获取";
                        break;
                    case -452:
                        strConcat = "查找";
                        break;
                    case -451:
                        strConcat = "更新超时";
                        break;
                    case -450:
                        strConcat = "更新";
                        break;
                    default:
                        switch (i) {
                            case -408:
                                strConcat = "URL 无效";
                                break;
                            case -407:
                                strConcat = "URL 为空";
                                break;
                            case -406:
                            case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDA /* -111 */:
                                strConcat = "下载失败";
                                break;
                            case -405:
                                strConcat = "Pars 下载器错误";
                                break;
                            case -404:
                                strConcat = "Pars 下载错误";
                                break;
                            case -403:
                                strConcat = "Pars 类未找到";
                                break;
                            case -402:
                                strConcat = "IParsObserver 未找到";
                                break;
                            case -401:
                                strConcat = "找到资源但文件不存在";
                                break;
                            case -153:
                                strConcat = "启动获取任务异常";
                                break;
                            case -152:
                                strConcat = "启动更新任务异常";
                                break;
                            case -151:
                                strConcat = "启动下载任务异常";
                                break;
                            case -150:
                                strConcat = "启动任务异常";
                                break;
                            case -149:
                                strConcat = "因下载失败导致 Patch 失败";
                                break;
                            case -148:
                                strConcat = "超时(未找到必备文件)";
                                break;
                            case -147:
                                strConcat = "只找到 Patch";
                                break;
                            case BSError.BSDIFF_PATCH_UNZIP_FAILED /* -146 */:
                                strConcat = "生成 BaseCache 失败";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_DEC_FAILED /* -145 */:
                                strConcat = "生成 BaseCache 成功";
                                break;
                            case BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED /* -144 */:
                                strConcat = "Patch 失败";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM /* -143 */:
                                strConcat = "Patch 成功";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_NOT_EXISTS /* -142 */:
                                strConcat = "兼容性检查";
                                break;
                            case BSError.BSDIFF_PATCH_OPEN_DIR_FAILED /* -141 */:
                                strConcat = "开始 Patch";
                                break;
                            case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC /* -140 */:
                                strConcat = "完成(已升级)";
                                break;
                            case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB /* -139 */:
                                strConcat = "都下载了";
                                break;
                            case BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA /* -138 */:
                                strConcat = "都找到了";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_INVALID_DIFF_SIZE /* -137 */:
                                strConcat = "查询";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED /* -136 */:
                                strConcat = "本地都有";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_INVALID_FMT /* -134 */:
                                strConcat = "重新下载失败";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_INVALID_VER /* -133 */:
                                strConcat = "更新 Base（CD）";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_INVALID_MAGIC /* -132 */:
                                strConcat = "重新下载成功";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_LOAD_FAILED /* -131 */:
                                strConcat = "重新下载";
                                break;
                            case BSError.BSDIFF_PATCH_FILE_INVALID /* -130 */:
                                strConcat = "升级";
                                break;
                            case BSError.BSDIFF_PATCH_FAILED /* -129 */:
                                strConcat = "2 次下载成功";
                                break;
                            case C3734a.f5361g /* -128 */:
                                strConcat = "2 次下载";
                                break;
                            case -127:
                                strConcat = "已下载(BaseCache)";
                                break;
                            case -126:
                                strConcat = "已下载";
                                break;
                            case BSError.BSDIFF_NEW_FILE_SIZE_MISMATC /* -125 */:
                                strConcat = "完成(本地有无需下载)";
                                break;
                            case BSError.BSDIFF_NEW_FILE_INVALID_SIZE /* -124 */:
                                strConcat = "完成(下载成功本地有无需解压)";
                                break;
                            case BSError.BSDIFF_NEW_FILE_CLOSE_FAILED /* -122 */:
                                strConcat = "完成(没找到包)";
                                break;
                            case BSError.BSDIFF_NEW_FILE_WRITE_FAILED /* -121 */:
                                strConcat = "完成";
                                break;
                            case -119:
                                strConcat = "下载超时";
                                break;
                            case -118:
                                strConcat = "校验成功";
                                break;
                            case -117:
                                strConcat = "校验开始";
                                break;
                            case BSError.BSDIFF_OLD_FILE_DEC_FAILED /* -116 */:
                                strConcat = "解压异常";
                                break;
                            case BSError.BSDIFF_OLD_FILE_MD5_MISMATCH /* -115 */:
                                strConcat = "解压失败";
                                break;
                            case BSError.BSDIFF_OLD_FILE_SIZE_MISMATCB /* -114 */:
                                strConcat = "不执行解压(已存在)";
                                break;
                            case BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA /* -113 */:
                                strConcat = "解压成功";
                                break;
                            case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDB /* -112 */:
                                strConcat = "解压开始";
                                break;
                            case BSError.BSDIFF_OLD_FILE_INVALID /* -110 */:
                                strConcat = "下载失败(没有下载器)";
                                break;
                            case BSError.BSDIFF_OOM /* -109 */:
                                strConcat = "下载成功";
                                break;
                            case -108:
                                strConcat = "下载";
                                break;
                            case -107:
                                strConcat = "被 App 禁用";
                                break;
                            case -106:
                                strConcat = "URL 已更改";
                                break;
                            case Result.ERROR_CANCEL /* -105 */:
                                strConcat = "收到 URL";
                                break;
                            case -103:
                                strConcat = "等待 URL";
                                break;
                            case -101:
                                strConcat = "开始";
                                break;
                            case -100:
                                strConcat = "触发";
                                break;
                            case -28:
                                strConcat = "文件不存在(删除也失败)";
                                break;
                            case -27:
                                strConcat = "32 位使用 64 位(删除也失败)";
                                break;
                            case -26:
                                strConcat = "64 位使用 32 位(删除也失败)";
                                break;
                            case -23:
                                strConcat = "文件不存在";
                                break;
                            case -22:
                                strConcat = "32 位使用 64 位";
                                break;
                            case -21:
                                strConcat = "64 位使用 32 位";
                                break;
                            case -16:
                                strConcat = "dlopen 失败(删除也失败)";
                                break;
                            case -15:
                                strConcat = "不支持";
                                break;
                            case -14:
                                strConcat = "连续发生崩溃";
                                break;
                            case -13:
                                strConcat = "dlopen 失败";
                                break;
                            case -12:
                                strConcat = "库无效(关键函数不存在)";
                                break;
                            case -11:
                                strConcat = "加载默认库失败";
                                break;
                            case -10:
                                strConcat = AMapException.AMAP_CLIENT_UNKNOWN_ERROR;
                                break;
                            case -9:
                                strConcat = C5750cb.f21390k;
                                break;
                            case 0:
                                break;
                            default:
                                switch (i) {
                                    case -303:
                                        strConcat = "终止(超时)";
                                        break;
                                    case -302:
                                        strConcat = "完成(本地都有)";
                                        break;
                                    case -301:
                                        break;
                                    case -300:
                                        strConcat = "进入下载流程";
                                        break;
                                    default:
                                        switch (i) {
                                            case -280:
                                                strConcat = "有修改";
                                                break;
                                            case -279:
                                                break;
                                            case -278:
                                                strConcat = "BaseCache 被修改";
                                                break;
                                            case -277:
                                                strConcat = "BaseCache 被删除";
                                                break;
                                            default:
                                                switch (i) {
                                                    case -272:
                                                        strConcat = "Patch 失败(兼容性检查失败)";
                                                        break;
                                                    case -271:
                                                        strConcat = "Patch 失败(旧文件不匹配)";
                                                        break;
                                                    case -270:
                                                        strConcat = "Patch 失败(新文件 MD5 错误)";
                                                        break;
                                                    case -269:
                                                        strConcat = "更新任务未就绪";
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case -265:
                                                                strConcat = "小核不存在";
                                                                break;
                                                            case -264:
                                                                strConcat = "Base not found";
                                                                break;
                                                            case -263:
                                                                strConcat = "Patch not found";
                                                                break;
                                                            case -262:
                                                                strConcat = "在黑名单";
                                                                break;
                                                            case -261:
                                                                strConcat = "New SEQ 不匹配";
                                                                break;
                                                            case -260:
                                                                strConcat = "Old SEQ 不匹配";
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case ZipError.MZ_ZIP_UNDEFINED_ERROR /* -201 */:
                                                                        strConcat = "关键文件不存在";
                                                                        break;
                                                                    case -200:
                                                                        strConcat = "目录为空";
                                                                        break;
                                                                    case -199:
                                                                        strConcat = "更新 SD 卡状态";
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case -162:
                                                                                strConcat = "完成(正运行)";
                                                                                break;
                                                                            case -161:
                                                                                strConcat = "需要下载2";
                                                                                break;
                                                                            case -160:
                                                                                strConcat = "需要下载";
                                                                                break;
                                                                            default:
                                                                                strConcat = "Unknown ".concat(String.valueOf(i));
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                strConcat = "MD5 不匹配";
            }
            if (!b.m81906a(i)) {
                return strConcat;
            }
            if (f74429a) {
                return strConcat + DinamicTokenizer.TokenLPR + i + DinamicTokenizer.TokenRPR;
            }
            return strConcat + AtomString.ATOM__star_;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.e$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final HashSet<Integer> f74430a;

        static {
            HashSet<Integer> hashSet = new HashSet<>();
            f74430a = hashSet;
            hashSet.add(0);
            hashSet.add(-1);
            hashSet.add(-7);
            hashSet.add(-8);
            hashSet.add(-11);
            hashSet.add(-12);
            hashSet.add(-13);
            hashSet.add(-14);
            hashSet.add(-16);
            hashSet.add(-21);
            hashSet.add(-22);
            hashSet.add(-23);
            hashSet.add(-26);
            hashSet.add(-27);
            hashSet.add(-28);
            hashSet.add(-101);
            hashSet.add(-103);
            hashSet.add(Integer.valueOf(Result.ERROR_CANCEL));
            hashSet.add(-106);
            hashSet.add(-107);
            hashSet.add(-108);
            hashSet.add(Integer.valueOf(BSError.BSDIFF_OOM));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_OLD_FILE_MD5_MISMATCH));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_OLD_FILE_DEC_FAILED));
            hashSet.add(-119);
            hashSet.add(Integer.valueOf(BSError.BSDIFF_NEW_FILE_WRITE_FAILED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_NEW_FILE_CLOSE_FAILED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_NEW_FILE_INVALID_SIZE));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_NEW_FILE_SIZE_MISMATC));
            hashSet.add(-126);
            hashSet.add(-127);
            hashSet.add(Integer.valueOf(C3734a.f5361g));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FAILED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_INVALID));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_LOAD_FAILED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_INVALID_MAGIC));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_INVALID_VER));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_INVALID_FMT));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_LZMA_DECODE_FAILED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_INVALID_DIFF_SIZE));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLA));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLB));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_DATA_INVALID_CTRLC));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_FILE_DEC_FAILED));
            hashSet.add(Integer.valueOf(BSError.BSDIFF_PATCH_UNZIP_FAILED));
            hashSet.add(-147);
            hashSet.add(-148);
            hashSet.add(-149);
            hashSet.add(-150);
            hashSet.add(-151);
            hashSet.add(-152);
            hashSet.add(-153);
            hashSet.add(-160);
            hashSet.add(-161);
            hashSet.add(-162);
            hashSet.add(-199);
            hashSet.add(-200);
            hashSet.add(Integer.valueOf(ZipError.MZ_ZIP_UNDEFINED_ERROR));
            hashSet.add(-250);
            hashSet.add(-251);
            hashSet.add(-260);
            hashSet.add(-261);
            hashSet.add(-262);
            hashSet.add(-263);
            hashSet.add(-264);
            hashSet.add(-265);
            hashSet.add(-269);
            hashSet.add(-270);
            hashSet.add(-271);
            hashSet.add(-272);
            hashSet.add(-277);
            hashSet.add(-278);
            hashSet.add(-279);
            hashSet.add(-280);
            hashSet.add(-300);
            hashSet.add(-301);
            hashSet.add(-302);
            hashSet.add(-303);
            hashSet.add(-401);
            hashSet.add(-404);
            hashSet.add(-405);
            hashSet.add(-406);
            hashSet.add(-407);
            hashSet.add(-408);
            hashSet.add(-450);
            hashSet.add(-451);
            hashSet.add(-452);
            hashSet.add(-454);
            hashSet.add(-455);
            hashSet.add(-9999);
        }

        /* JADX INFO: renamed from: a */
        public static boolean m81906a(int i) {
            return f74430a.contains(Integer.valueOf(i));
        }
    }
}
