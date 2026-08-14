package org.scilab.forge.jlatexmath;

import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
class PredefMacroInfo extends MacroInfo {

    /* JADX INFO: renamed from: id */
    private int f78648id;

    public PredefMacroInfo(int i, int i2, int i3) {
        super(i2, i3);
        this.f78648id = i;
    }

    public PredefMacroInfo(int i, int i2) {
        super(i2);
        this.f78648id = i;
    }

    @Override // org.scilab.forge.jlatexmath.MacroInfo
    public Object invoke(TeXParser teXParser, String[] strArr) throws ParseException {
        return invokeID(this.f78648id, teXParser, strArr);
    }

    private static final Object invokeID(int i, TeXParser teXParser, String[] strArr) throws ParseException {
        try {
            switch (i) {
                case 0:
                    return PredefMacros.newcommand_macro(teXParser, strArr);
                case 1:
                    return PredefMacros.renewcommand_macro(teXParser, strArr);
                case 2:
                    return PredefMacros.rule_macro(teXParser, strArr);
                case 3:
                case 4:
                    return PredefMacros.hvspace_macro(teXParser, strArr);
                case 5:
                case 6:
                case 7:
                    return PredefMacros.clrlap_macro(teXParser, strArr);
                case 8:
                case 9:
                case 10:
                    return PredefMacros.mathclrlap_macro(teXParser, strArr);
                case 11:
                    return PredefMacros.includegraphics_macro(teXParser, strArr);
                case 12:
                    return PredefMacros.cfrac_macro(teXParser, strArr);
                case 13:
                    return PredefMacros.frac_macro(teXParser, strArr);
                case 14:
                    return PredefMacros.sfrac_macro(teXParser, strArr);
                case 15:
                    return PredefMacros.genfrac_macro(teXParser, strArr);
                case 16:
                    return PredefMacros.over_macro(teXParser, strArr);
                case 17:
                    return PredefMacros.overwithdelims_macro(teXParser, strArr);
                case 18:
                    return PredefMacros.atop_macro(teXParser, strArr);
                case 19:
                    return PredefMacros.atopwithdelims_macro(teXParser, strArr);
                case 20:
                    return PredefMacros.choose_macro(teXParser, strArr);
                case 21:
                    return PredefMacros.underscore_macro(teXParser, strArr);
                case 22:
                    return PredefMacros.mbox_macro(teXParser, strArr);
                case 23:
                    return PredefMacros.text_macro(teXParser, strArr);
                case 24:
                    return PredefMacros.intertext_macro(teXParser, strArr);
                case 25:
                    return PredefMacros.binom_macro(teXParser, strArr);
                case 26:
                    return PredefMacros.mathbf_macro(teXParser, strArr);
                case 27:
                    return PredefMacros.bf_macro(teXParser, strArr);
                case 28:
                    return PredefMacros.textstyle_macros(teXParser, strArr);
                case 29:
                    return PredefMacros.textstyle_macros(teXParser, strArr);
                case 30:
                    return PredefMacros.textstyle_macros(teXParser, strArr);
                case 31:
                    return PredefMacros.mathit_macro(teXParser, strArr);
                case 32:
                    return PredefMacros.it_macro(teXParser, strArr);
                case 33:
                    return PredefMacros.mathrm_macro(teXParser, strArr);
                case 34:
                    return PredefMacros.rm_macro(teXParser, strArr);
                case 35:
                    return PredefMacros.textstyle_macros(teXParser, strArr);
                case 36:
                    return PredefMacros.mathsf_macro(teXParser, strArr);
                case 37:
                    return PredefMacros.sf_macro(teXParser, strArr);
                case 38:
                    return PredefMacros.mathtt_macro(teXParser, strArr);
                case 39:
                    return PredefMacros.tt_macro(teXParser, strArr);
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                    return PredefMacros.textstyle_macros(teXParser, strArr);
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    return PredefMacros.accentbis_macros(teXParser, strArr);
                case 58:
                    return PredefMacros.T_macro(teXParser, strArr);
                case 59:
                    return PredefMacros.accentbis_macros(teXParser, strArr);
                case 60:
                    return PredefMacros.accent_macro(teXParser, strArr);
                case 61:
                    return PredefMacros.grkaccent_macro(teXParser, strArr);
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                    return PredefMacros.accent_macros(teXParser, strArr);
                case 76:
                    return PredefMacros.nbsp_macro(teXParser, strArr);
                case 77:
                    return PredefMacros.smallmatrixATATenv_macro(teXParser, strArr);
                case 78:
                    return PredefMacros.matrixATATenv_macro(teXParser, strArr);
                case 79:
                    return PredefMacros.overrightarrow_macro(teXParser, strArr);
                case 80:
                    return PredefMacros.overleftarrow_macro(teXParser, strArr);
                case 81:
                    return PredefMacros.overleftrightarrow_macro(teXParser, strArr);
                case 82:
                    return PredefMacros.underrightarrow_macro(teXParser, strArr);
                case 83:
                    return PredefMacros.underleftarrow_macro(teXParser, strArr);
                case 84:
                    return PredefMacros.underleftrightarrow_macro(teXParser, strArr);
                case 85:
                    return PredefMacros.xleftarrow_macro(teXParser, strArr);
                case 86:
                    return PredefMacros.xrightarrow_macro(teXParser, strArr);
                case 87:
                    return PredefMacros.underbrace_macro(teXParser, strArr);
                case 88:
                    return PredefMacros.overbrace_macro(teXParser, strArr);
                case 89:
                    return PredefMacros.underbrack_macro(teXParser, strArr);
                case 90:
                    return PredefMacros.overbrack_macro(teXParser, strArr);
                case 91:
                    return PredefMacros.underparen_macro(teXParser, strArr);
                case 92:
                    return PredefMacros.overparen_macro(teXParser, strArr);
                case 93:
                case 94:
                    return PredefMacros.sqrt_macro(teXParser, strArr);
                case 95:
                    return PredefMacros.overline_macro(teXParser, strArr);
                case 96:
                    return PredefMacros.underline_macro(teXParser, strArr);
                case 97:
                    return PredefMacros.mathop_macro(teXParser, strArr);
                case 98:
                    return PredefMacros.mathpunct_macro(teXParser, strArr);
                case 99:
                    return PredefMacros.mathord_macro(teXParser, strArr);
                case 100:
                    return PredefMacros.mathrel_macro(teXParser, strArr);
                case 101:
                    return PredefMacros.mathinner_macro(teXParser, strArr);
                case 102:
                    return PredefMacros.mathbin_macro(teXParser, strArr);
                case 103:
                    return PredefMacros.mathopen_macro(teXParser, strArr);
                case 104:
                    return PredefMacros.mathclose_macro(teXParser, strArr);
                case 105:
                    return PredefMacros.joinrel_macro(teXParser, strArr);
                case 106:
                    return PredefMacros.smash_macro(teXParser, strArr);
                case 107:
                    return PredefMacros.vdots_macro(teXParser, strArr);
                case 108:
                    return PredefMacros.ddots_macro(teXParser, strArr);
                case 109:
                    return PredefMacros.iddots_macro(teXParser, strArr);
                case 110:
                    return PredefMacros.nolimits_macro(teXParser, strArr);
                case 111:
                    return PredefMacros.limits_macro(teXParser, strArr);
                case 112:
                    return PredefMacros.normal_macro(teXParser, strArr);
                case 113:
                    return PredefMacros.leftparenthesis_macro(teXParser, strArr);
                case 114:
                    return PredefMacros.leftbracket_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                    return PredefMacros.left_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                    return PredefMacros.middle_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                    return PredefMacros.cr_macro(teXParser, strArr);
                case 118:
                    return PredefMacros.multicolumn_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA /* 119 */:
                    return PredefMacros.hdotsfor_macro(teXParser, strArr);
                case 120:
                    return PredefMacros.arrayATATenv_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                    return PredefMacros.alignATATenv_macro(teXParser, strArr);
                case 122:
                    return PredefMacros.alignedATATenv_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                    return PredefMacros.flalignATATenv_macro(teXParser, strArr);
                case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                    return PredefMacros.alignatATATenv_macro(teXParser, strArr);
                case 125:
                    return PredefMacros.alignedatATATenv_macro(teXParser, strArr);
                case Opcodes.IAND /* 126 */:
                    return PredefMacros.multlineATATenv_macro(teXParser, strArr);
                case ScanResult.TX_POWER_NOT_PRESENT /* 127 */:
                    return PredefMacros.gatherATATenv_macro(teXParser, strArr);
                case 128:
                    return PredefMacros.gatheredATATenv_macro(teXParser, strArr);
                case 129:
                    return PredefMacros.shoveright_macro(teXParser, strArr);
                case 130:
                    return PredefMacros.shoveleft_macro(teXParser, strArr);
                case 131:
                    return PredefMacros.backslashcr_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
                    return PredefMacros.newenvironment_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                    return PredefMacros.renewenvironment_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                    return PredefMacros.makeatletter_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                    return PredefMacros.makeatother_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                    return PredefMacros.fbox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                    return PredefMacros.stackrel_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                    return PredefMacros.stackbin_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                    return PredefMacros.accentset_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                    return PredefMacros.underaccent_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
                    return PredefMacros.undertilde_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE /* 143 */:
                    return PredefMacros.overset_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                    return PredefMacros.Braket_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES /* 145 */:
                    return PredefMacros.Set_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                    return PredefMacros.underset_macro(teXParser, strArr);
                case 147:
                    return PredefMacros.boldsymbol_macro(teXParser, strArr);
                case 148:
                    return PredefMacros.LaTeX_macro(teXParser, strArr);
                case Opcodes.FCMPL /* 149 */:
                    return PredefMacros.GeoGebra_macro(teXParser, strArr);
                case 150:
                    return PredefMacros.big_macro(teXParser, strArr);
                case 151:
                    return PredefMacros.Big_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
                    return PredefMacros.bigg_macro(teXParser, strArr);
                case 153:
                    return PredefMacros.Bigg_macro(teXParser, strArr);
                case 154:
                    return PredefMacros.bigl_macro(teXParser, strArr);
                case 155:
                    return PredefMacros.Bigl_macro(teXParser, strArr);
                case 156:
                    return PredefMacros.biggl_macro(teXParser, strArr);
                case 157:
                    return PredefMacros.Biggl_macro(teXParser, strArr);
                case 158:
                    return PredefMacros.bigr_macro(teXParser, strArr);
                case 159:
                    return PredefMacros.Bigr_macro(teXParser, strArr);
                case 160:
                    return PredefMacros.biggr_macro(teXParser, strArr);
                case 161:
                    return PredefMacros.Biggr_macro(teXParser, strArr);
                case 162:
                    return PredefMacros.displaystyle_macro(teXParser, strArr);
                case 163:
                    return PredefMacros.textstyle_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME /* 164 */:
                    return PredefMacros.scriptstyle_macro(teXParser, strArr);
                case 165:
                    return PredefMacros.scriptscriptstyle_macro(teXParser, strArr);
                case 166:
                    return PredefMacros.sideset_macro(teXParser, strArr);
                case 167:
                    return PredefMacros.prescript_macro(teXParser, strArr);
                case 168:
                    return PredefMacros.rotatebox_macro(teXParser, strArr);
                case Opcodes.RET /* 169 */:
                    return PredefMacros.reflectbox_macro(teXParser, strArr);
                case 170:
                    return PredefMacros.scalebox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE /* 171 */:
                    return PredefMacros.resizebox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR /* 172 */:
                    return PredefMacros.raisebox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT /* 173 */:
                    return PredefMacros.shadowbox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE /* 174 */:
                    return PredefMacros.ovalbox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED /* 175 */:
                    return PredefMacros.doublebox_macro(teXParser, strArr);
                case 176:
                    return PredefMacros.phantom_macro(teXParser, strArr);
                case 177:
                    return PredefMacros.hphantom_macro(teXParser, strArr);
                case 178:
                    return PredefMacros.vphantom_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT /* 179 */:
                    return PredefMacros.spATbreve_macro(teXParser, strArr);
                case 180:
                    return PredefMacros.spAThat_macro(teXParser, strArr);
                case 181:
                    return PredefMacros.definecolor_macro(teXParser, strArr);
                case 182:
                    return PredefMacros.textcolor_macro(teXParser, strArr);
                case 183:
                    return PredefMacros.fgcolor_macro(teXParser, strArr);
                case 184:
                    return PredefMacros.bgcolor_macro(teXParser, strArr);
                case 185:
                    return PredefMacros.colorbox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
                    return PredefMacros.fcolorbox_macro(teXParser, strArr);
                case 187:
                    return PredefMacros.cedilla_macro(teXParser, strArr);
                case 188:
                    return PredefMacros.IJ_macro(teXParser, strArr);
                case 189:
                    return PredefMacros.IJ_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME /* 190 */:
                    return PredefMacros.TStroke_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED /* 191 */:
                    return PredefMacros.TStroke_macro(teXParser, strArr);
                case 192:
                    return PredefMacros.LCaron_macro(teXParser, strArr);
                case 193:
                    return PredefMacros.tcaron_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY /* 194 */:
                    return PredefMacros.LCaron_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO /* 195 */:
                    return PredefMacros.ogonek_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE /* 196 */:
                    return PredefMacros.cong_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY /* 197 */:
                    return PredefMacros.doteq_macro(teXParser, strArr);
                case 198:
                    return PredefMacros.jlmDynamic_macro(teXParser, strArr);
                case 199:
                    return PredefMacros.jlmExternalFont_macro(teXParser, strArr);
                case 200:
                    return PredefMacros.jlmText_macro(teXParser, strArr);
                case 201:
                    return PredefMacros.jlmTextit_macro(teXParser, strArr);
                case 202:
                    return PredefMacros.jlmTextbf_macro(teXParser, strArr);
                case 203:
                    return PredefMacros.jlmTextitbf_macro(teXParser, strArr);
                case 204:
                    return PredefMacros.DeclareMathSizes_macro(teXParser, strArr);
                case 205:
                    return PredefMacros.magnification_macro(teXParser, strArr);
                case 206:
                    return PredefMacros.hline_macro(teXParser, strArr);
                case 207:
                case 208:
                case 209:
                case 210:
                case 211:
                case 212:
                case 213:
                case 214:
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY /* 215 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF /* 216 */:
                    return PredefMacros.size_macros(teXParser, strArr);
                case 217:
                    return PredefMacros.jlatexmathcumsup_macro(teXParser, strArr);
                case 218:
                    return PredefMacros.jlatexmathcumsub_macro(teXParser, strArr);
                case 219:
                    return PredefMacros.hstrok_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM /* 220 */:
                    return PredefMacros.Hstrok_macro(teXParser, strArr);
                case 221:
                    return PredefMacros.dstrok_macro(teXParser, strArr);
                case 222:
                    return PredefMacros.Dstrok_macro(teXParser, strArr);
                case 223:
                    return PredefMacros.dotminus_macro(teXParser, strArr);
                case 224:
                    return PredefMacros.ratio_macro(teXParser, strArr);
                case 225:
                    return PredefMacros.smallfrowneq_macro(teXParser, strArr);
                case 226:
                    return PredefMacros.geoprop_macro(teXParser, strArr);
                case 227:
                    return PredefMacros.minuscolon_macro(teXParser, strArr);
                case 228:
                    return PredefMacros.minuscoloncolon_macro(teXParser, strArr);
                case 229:
                    return PredefMacros.simcolon_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT /* 230 */:
                    return PredefMacros.simcoloncolon_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR /* 231 */:
                    return PredefMacros.approxcolon_macro(teXParser, strArr);
                case 232:
                    return PredefMacros.approxcoloncolon_macro(teXParser, strArr);
                case 233:
                    return PredefMacros.coloncolon_macro(teXParser, strArr);
                case 234:
                    return PredefMacros.equalscolon_macro(teXParser, strArr);
                case 235:
                    return PredefMacros.equalscoloncolon_macro(teXParser, strArr);
                case 236:
                    return PredefMacros.colonminus_macro(teXParser, strArr);
                case 237:
                    return PredefMacros.coloncolonminus_macro(teXParser, strArr);
                case 238:
                    return PredefMacros.colonequals_macro(teXParser, strArr);
                case 239:
                    return PredefMacros.coloncolonequals_macro(teXParser, strArr);
                case 240:
                    return PredefMacros.colonsim_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE /* 241 */:
                    return PredefMacros.coloncolonsim_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE /* 242 */:
                    return PredefMacros.colonapprox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE /* 243 */:
                    return PredefMacros.coloncolonapprox_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE /* 244 */:
                    return PredefMacros.kern_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR /* 245 */:
                    return PredefMacros.char_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT /* 246 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT /* 247 */:
                    return PredefMacros.romannumeral_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT /* 248 */:
                    return PredefMacros.textcircled_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN /* 249 */:
                    return PredefMacros.textsc_macro(teXParser, strArr);
                case 250:
                    return PredefMacros.sc_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 251 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF /* 252 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT /* 253 */:
                case MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE /* 254 */:
                case 255:
                case 256:
                case 257:
                case 258:
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME /* 260 */:
                    return PredefMacros.muskip_macros(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE /* 261 */:
                    return PredefMacros.quad_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC /* 262 */:
                    return PredefMacros.surd_macro(teXParser, strArr);
                case 263:
                    return PredefMacros.iint_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME /* 264 */:
                    return PredefMacros.iiint_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME /* 265 */:
                    return PredefMacros.iiiint_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME /* 266 */:
                    return PredefMacros.idotsint_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME /* 267 */:
                    return PredefMacros.int_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME /* 268 */:
                    return PredefMacros.oint_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME /* 269 */:
                    return PredefMacros.lmoustache_macro(teXParser, strArr);
                case 270:
                    return PredefMacros.rmoustache_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME /* 271 */:
                    return PredefMacros.insertBreakMark_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME /* 272 */:
                    return PredefMacros.jlmXML_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_REQ_FINSIH_TIME /* 273 */:
                    return PredefMacros.above_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME /* 274 */:
                    return PredefMacros.abovewithdelims_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME /* 275 */:
                    return PredefMacros.st_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE /* 276 */:
                    return PredefMacros.fcscore_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE /* 277 */:
                    return PredefMacros.textstyle_macros(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC /* 278 */:
                    return PredefMacros.qquad_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS /* 279 */:
                    return PredefMacros.longdiv_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN /* 280 */:
                    return PredefMacros.questeq_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL /* 281 */:
                    return PredefMacros.bangle_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS /* 282 */:
                    return PredefMacros.brace_macro(teXParser, strArr);
                case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS /* 283 */:
                    return PredefMacros.brack_macro(teXParser, strArr);
                default:
                    return null;
            }
        } catch (Exception e) {
            throw new ParseException("Problem with command " + strArr[0] + " at position " + teXParser.getLine() + SymbolExpUtil.SYMBOL_COLON + teXParser.getCol() + "\n" + e.getMessage());
        }
    }
}
