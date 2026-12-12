package com.agentmonitor;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Robots.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a1\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003\u001a\u0013\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0002\u0010\u001a\u001aN\u0010\u001b\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u001a\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0%H\u0007¢\u0006\u0002\u0010&\u001a1\u0010'\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+\"\u0010\u0010\u0016\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017\"\u0010\u0010\u0018\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006,²\u0006\n\u0010-\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"squadOf", "Lcom/agentmonitor/Squad;", "profile", "", HintConstants.AUTOFILL_HINT_NAME, "drawEmblem", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "squad", "c", "Landroidx/compose/ui/geometry/Offset;", "r", "", "color", "Landroidx/compose/ui/graphics/Color;", "drawEmblem-iUh5c1k", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Lcom/agentmonitor/Squad;JFJ)V", "robotLook", "Lcom/agentmonitor/RobotLook;", "modeFor", "Lcom/agentmonitor/BotMode;", NotificationCompat.CATEGORY_STATUS, "EYE", "J", "FACE", "statusColor", "(Ljava/lang/String;)J", "drawRobot", "x", "feet", "s", "look", "mode", "t", "faceRight", "", "rememberSeconds", "Landroidx/compose/runtime/State;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "RobotAvatar", "size", "Landroidx/compose/ui/unit/Dp;", "RobotAvatar--jt2gSs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "app_debug", "time"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RobotsKt {
    private static final long EYE = ColorKt.Color(4286379263L);
    private static final long FACE = ColorKt.Color(4279968560L);

    /* JADX INFO: compiled from: Robots.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Squad.values().length];
            try {
                iArr[Squad.CLAUDE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Squad.GROK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Squad.DEEPSEEK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Squad.GPT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Squad.LOCAL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Squad.FREE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BotMode.values().length];
            try {
                iArr2[BotMode.Walk.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[BotMode.Work.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[BotMode.Sleep.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RobotAvatar__jt2gSs$lambda$10(String str, String str2, String str3, float f, int i, int i2, Composer composer, int i3) {
        m6668RobotAvatarjt2gSs(str, str2, str3, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Squad squadOf(String profile, String name) {
        boolean z;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(name, "name");
        String s = (profile + " " + name).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
        boolean z2 = false;
        if (StringsKt.contains$default((CharSequence) s, (CharSequence) "claude", false, 2, (Object) null)) {
            return Squad.CLAUDE;
        }
        if (StringsKt.contains$default((CharSequence) s, (CharSequence) "deepseek", false, 2, (Object) null)) {
            return Squad.DEEPSEEK;
        }
        if (StringsKt.contains$default((CharSequence) s, (CharSequence) "grok", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) s, (CharSequence) "xai", false, 2, (Object) null)) {
            return Squad.GROK;
        }
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"gpt", "codex", "openai"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) s, (CharSequence) it2, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            return Squad.GPT;
        }
        Iterable $this$any$iv2 = CollectionsKt.listOf((Object[]) new String[]{"ollama", "llama", "local", "lmstudio", "qwen", "mistral", "gemma", "phi"});
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            for (Object element$iv2 : $this$any$iv2) {
                String it3 = (String) element$iv2;
                if (StringsKt.contains$default((CharSequence) s, (CharSequence) it3, false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
            }
        }
        return z2 ? Squad.LOCAL : Squad.FREE;
    }

    /* JADX INFO: renamed from: drawEmblem-iUh5c1k, reason: not valid java name */
    public static final void m6669drawEmblemiUh5c1k(DrawScope drawEmblem, Squad squad, long c, float r, long color) {
        long j = c;
        float f = r;
        Intrinsics.checkNotNullParameter(drawEmblem, "$this$drawEmblem");
        Intrinsics.checkNotNullParameter(squad, "squad");
        switch (WhenMappings.$EnumSwitchMapping$0[squad.ordinal()]) {
            case 1:
                int k = 0;
                while (k < 8) {
                    float a = (k * 3.1415927f) / 4;
                    DrawScope.m4382drawLineNGM6Ib0$default(drawEmblem, color, c, Offset.m3604plusMKHz9U(j, OffsetKt.Offset(((float) Math.cos(a)) * f, ((float) Math.sin(a)) * f)), f * 0.32f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    k++;
                    j = c;
                    f = r;
                }
                return;
            case 2:
                DrawScope.m4377drawCircleVaOC9Bg$default(drawEmblem, color, f * 0.8f, c, 0.0f, new Stroke(f * 0.26f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                DrawScope.m4382drawLineNGM6Ib0$default(drawEmblem, color, Offset.m3604plusMKHz9U(j, OffsetKt.Offset((-f) * 0.9f, f * 0.9f)), Offset.m3604plusMKHz9U(j, OffsetKt.Offset(f * 0.9f, (-f) * 0.9f)), f * 0.28f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                return;
            case 3:
                DrawScope.m4377drawCircleVaOC9Bg$default(drawEmblem, color, f * 0.85f, c, 0.0f, new Stroke(f * 0.3f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                DrawScope.m4377drawCircleVaOC9Bg$default(drawEmblem, color, f * 0.3f, c, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                return;
            case 4:
                Path $this$drawEmblem_iUh5c1k_u24lambda_u242 = AndroidPath_androidKt.Path();
                for (int k2 = 0; k2 < 6; k2++) {
                    float a2 = ((k2 * 3.1415927f) / 3) + 0.5235988f;
                    long p = Offset.m3604plusMKHz9U(j, OffsetKt.Offset(((float) Math.cos(a2)) * f, ((float) Math.sin(a2)) * f));
                    float fM3599getXimpl = Offset.m3599getXimpl(p);
                    float fM3600getYimpl = Offset.m3600getYimpl(p);
                    if (k2 == 0) {
                        $this$drawEmblem_iUh5c1k_u24lambda_u242.moveTo(fM3599getXimpl, fM3600getYimpl);
                    } else {
                        $this$drawEmblem_iUh5c1k_u24lambda_u242.lineTo(fM3599getXimpl, fM3600getYimpl);
                    }
                }
                $this$drawEmblem_iUh5c1k_u24lambda_u242.close();
                DrawScope.m4386drawPathLG529CI$default(drawEmblem, $this$drawEmblem_iUh5c1k_u24lambda_u242, color, 0.0f, new Stroke(f * 0.3f, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
                return;
            case 5:
                DrawScope.m4390drawRectnJ9OG0$default(drawEmblem, color, OffsetKt.Offset(Offset.m3599getXimpl(c) - (f * 0.55f), Offset.m3600getYimpl(c) - (0.55f * f)), SizeKt.Size(f * 1.1f, 1.1f * f), 0.0f, new Stroke(f * 0.28f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                for (int k3 = -1; k3 < 2; k3++) {
                    DrawScope.m4382drawLineNGM6Ib0$default(drawEmblem, color, OffsetKt.Offset(Offset.m3599getXimpl(c) + (k3 * f * 0.4f), Offset.m3600getYimpl(c) - f), OffsetKt.Offset(Offset.m3599getXimpl(c) + (k3 * f * 0.4f), Offset.m3600getYimpl(c) - (f * 0.6f)), f * 0.18f, 0, null, 0.0f, null, 0, 496, null);
                    DrawScope.m4382drawLineNGM6Ib0$default(drawEmblem, color, OffsetKt.Offset(Offset.m3599getXimpl(c) + (k3 * f * 0.4f), Offset.m3600getYimpl(c) + f), OffsetKt.Offset(Offset.m3599getXimpl(c) + (k3 * f * 0.4f), Offset.m3600getYimpl(c) + (f * 0.6f)), f * 0.18f, 0, null, 0.0f, null, 0, 496, null);
                }
                return;
            case 6:
                DrawScope.m4377drawCircleVaOC9Bg$default(drawEmblem, color, f * 0.6f, c, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final RobotLook robotLook(String name, String profile) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profile, "profile");
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int x = lowerCase.hashCode();
        int x2 = (x ^ (x >>> 16)) * 73244475;
        int x3 = (x2 ^ (x2 >>> 16)) * 73244475;
        int h = Integer.MAX_VALUE & (x3 ^ (x3 >>> 16));
        Squad squad = squadOf(profile, name);
        float shade = ((h % 5) - 2) * 0.08f;
        long body = shade >= 0.0f ? ColorKt.m3891lerpjxsXWHM(squad.getColor(), Color.INSTANCE.m3877getWhite0d7_KjU(), shade) : ColorKt.m3891lerpjxsXWHM(squad.getColor(), Color.INSTANCE.m3866getBlack0d7_KjU(), -shade);
        return new RobotLook(squad, body, squad.getDark(), squad.getLight(), (h / 8) % 2 == 0, (h / 16) % 3, (h / 48) % 2 == 0, (h % 1000) / 100.0f, null);
    }

    public static final BotMode modeFor(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual(status, "working")) {
            return BotMode.Work;
        }
        return Intrinsics.areEqual(status, "idle") ? BotMode.Sleep : BotMode.Off;
    }

    public static final long statusColor(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual(status, "working")) {
            return ColorKt.Color(4282244228L);
        }
        return Intrinsics.areEqual(status, "idle") ? ColorKt.Color(4294951175L) : ColorKt.Color(4288585374L);
    }

    public static /* synthetic */ void drawRobot$default(DrawScope drawScope, float f, float f2, float f3, RobotLook robotLook, BotMode botMode, float f4, boolean z, String str, int i, Object obj) {
        boolean z2;
        String str2;
        if ((i & 64) == 0) {
            z2 = z;
        } else {
            z2 = true;
        }
        if ((i & 128) == 0) {
            str2 = str;
        } else {
            str2 = "working";
        }
        drawRobot(drawScope, f, f2, f3, robotLook, botMode, f4, z2, str2);
    }

    public static final void drawRobot(DrawScope $this$drawRobot, final float x, final float feet, final float s, final RobotLook look, final BotMode mode, final float t, boolean faceRight, final String status) {
        Intrinsics.checkNotNullParameter($this$drawRobot, "<this>");
        Intrinsics.checkNotNullParameter(look, "look");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(status, "status");
        Function1 draw = new Function1() { // from class: com.agentmonitor.RobotsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RobotsKt.drawRobot$lambda$3(mode, t, s, look, x, feet, status, (DrawScope) obj);
            }
        };
        if (faceRight) {
            draw.invoke($this$drawRobot);
            return;
        }
        long pivot$iv = OffsetKt.Offset(x, feet);
        DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$drawRobot.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.mo4317getSizeNHjbRc();
        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
        try {
            DrawTransform $this$scale_Fgt4K4Q_u24lambda_u242$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
            $this$scale_Fgt4K4Q_u24lambda_u242$iv.mo4324scale0AR0LA0(-1.0f, 1.0f, pivot$iv);
            draw.invoke($this$drawRobot);
        } finally {
            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawRobot$lambda$3(BotMode $mode, float $t, float $s, RobotLook $look, float $x, float $feet, String $status, DrawScope drawScope) {
        float bob;
        Pair pair;
        float bob2;
        long rEnd;
        float top;
        Object obj;
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[$mode.ordinal()]) {
            case 1:
                bob = (-Math.abs((float) Math.sin($t * 9.0f))) * 1.6f * $s;
                break;
            case 2:
                bob = (-Math.abs((float) Math.sin($t * 4.0f))) * 0.6f * $s;
                break;
            case 3:
                bob = ((float) Math.sin($t * 1.5f)) * 0.5f * $s;
                break;
            default:
                bob = 0.0f;
                break;
        }
        float swing = $mode == BotMode.Walk ? ((float) Math.sin(9.0f * $t)) * 2.8f * $s : 0.0f;
        long body = $mode == BotMode.Off ? ColorKt.m3891lerpjxsXWHM($look.m6665getBody0d7_KjU(), Color.INSTANCE.m3870getGray0d7_KjU(), 0.6f) : $look.m6665getBody0d7_KjU();
        float f = 3;
        float f2 = 7;
        DrawScope.m4382drawLineNGM6Ib0$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset($x - (f * $s), ($feet - (f2 * $s)) + bob), OffsetKt.Offset(($x - (f * $s)) + swing, $feet), $s * 3.2f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        DrawScope.m4382drawLineNGM6Ib0$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset($x + (f * $s), ($feet - (f2 * $s)) + bob), OffsetKt.Offset(($x + (f * $s)) - swing, $feet), $s * 3.2f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        float f3 = 18;
        float sy = ($feet - (f3 * $s)) + bob;
        float f4 = 1;
        float f5 = 2;
        float hammer = (((float) Math.sin(8.0f * $t)) + f4) / f5;
        switch (WhenMappings.$EnumSwitchMapping$1[$mode.ordinal()]) {
            case 1:
                float f6 = 12;
                float f7 = 10;
                pair = TuplesKt.to(Offset.m3588boximpl(OffsetKt.Offset(($x - (f6 * $s)) - (swing * 0.6f), ($feet - (f7 * $s)) + bob)), Offset.m3588boximpl(OffsetKt.Offset((f6 * $s) + $x + (swing * 0.6f), ($feet - (f7 * $s)) + bob)));
                break;
            case 2:
                pair = TuplesKt.to(Offset.m3588boximpl(OffsetKt.Offset($x - (12 * $s), ($feet - (11 * $s)) + bob)), Offset.m3588boximpl(OffsetKt.Offset((13 * $s) + $x, (($feet - (14 * $s)) - ((9 * hammer) * $s)) + bob)));
                break;
            default:
                float f8 = 12;
                float f9 = 10;
                pair = TuplesKt.to(Offset.m3588boximpl(OffsetKt.Offset($x - (f8 * $s), ($feet - (f9 * $s)) + bob)), Offset.m3588boximpl(OffsetKt.Offset((f8 * $s) + $x, ($feet - (f9 * $s)) + bob)));
                break;
        }
        long lEnd = ((Offset) pair.component1()).getPackedValue();
        long rEnd2 = ((Offset) pair.component2()).getPackedValue();
        float f10 = 8;
        DrawScope.m4382drawLineNGM6Ib0$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset($x - (f10 * $s), sy), lEnd, $s * 2.6f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        DrawScope.m4382drawLineNGM6Ib0$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset((f10 * $s) + $x, sy), rEnd2, $s * 2.6f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, $look.m6666getDark0d7_KjU(), $s * 1.9f, lEnd, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, $look.m6666getDark0d7_KjU(), $s * 1.9f, rEnd2, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        if ($mode != BotMode.Work) {
            bob2 = bob;
            rEnd = rEnd2;
        } else {
            DrawScope.m4382drawLineNGM6Ib0$default(drawScope, ColorKt.Color(4287458915L), rEnd2, Offset.m3604plusMKHz9U(rEnd2, OffsetKt.Offset(f * $s, (-3) * $s)), $s * 1.4f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
            bob2 = bob;
            rEnd = rEnd2;
            DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, ColorKt.Color(4287669422L), Offset.m3604plusMKHz9U(rEnd2, OffsetKt.Offset(f4 * $s, (-6.5f) * $s)), SizeKt.Size(5 * $s, f * $s), CornerRadiusKt.CornerRadius$default(0.8f * $s, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
            if (hammer < 0.15f) {
                for (int k = 0; k < 4; k++) {
                    float a = (k * 1.3f) + $t;
                    float f11 = 4;
                    DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, ColorKt.Color(4294959234L), $s * 0.8f, Offset.m3604plusMKHz9U(rEnd, OffsetKt.Offset((f11 * $s) + (((float) Math.cos(a)) * f11 * $s), ((-5) * $s) + (((float) Math.sin(a)) * f * $s))), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                }
            }
        }
        float f12 = 9;
        float f13 = 14;
        float f14 = 4;
        DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, body, OffsetKt.Offset($x - (f12 * $s), ($feet - (21 * $s)) + bob2), SizeKt.Size(f3 * $s, f13 * $s), CornerRadiusKt.CornerRadius$default(f14 * $s, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, $look.m6667getLight0d7_KjU(), $s * 4.2f, OffsetKt.Offset($x, ($feet - (14.5f * $s)) + bob2), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        m6669drawEmblemiUh5c1k(drawScope, $look.getSquad(), OffsetKt.Offset($x, ($feet - (14.5f * $s)) + bob2), f * $s, $look.m6666getDark0d7_KjU());
        float pulse = $mode == BotMode.Work ? (((float) Math.sin(6.0f * $t)) * 0.4f) + 0.6f : 1.0f;
        long jStatusColor = statusColor($status);
        float f15 = 6;
        DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, Color.m3838copywmQWz5c(jStatusColor, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jStatusColor) : pulse, (14 & 2) != 0 ? Color.m3846getRedimpl(jStatusColor) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jStatusColor) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jStatusColor) : 0.0f), $s * 1.1f, OffsetKt.Offset((f15 * $s) + $x, ($feet - (19 * $s)) + bob2), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        float top2 = ($feet - (35 * $s)) + bob2;
        if ($look.getRoundHead()) {
            top = top2;
            DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, body, $s * 8.5f, OffsetKt.Offset($x, (f2 * $s) + top2), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            obj = null;
        } else {
            top = top2;
            obj = null;
            DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, body, OffsetKt.Offset($x - (f12 * $s), top), SizeKt.Size(f3 * $s, f13 * $s), CornerRadiusKt.CornerRadius$default(f14 * $s, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        }
        DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, FACE, OffsetKt.Offset($x - (6.5f * $s), top + (f * $s)), SizeKt.Size(13 * $s, f10 * $s), CornerRadiusKt.CornerRadius$default(f * $s, 0.0f, 2, obj), null, 0.0f, null, 0, 240, null);
        float eyeY = top + (f2 * $s);
        float look2 = $mode == BotMode.Work ? $s * 1.2f : 0.0f;
        boolean blink = ((0.7f * $t) + $look.getSeed()) % 4.0f < 0.12f;
        long eyeColor = $mode == BotMode.Off ? ColorKt.Color(4283785326L) : EYE;
        if ($mode == BotMode.Sleep || blink) {
            DrawScope.m4382drawLineNGM6Ib0$default(drawScope, eyeColor, OffsetKt.Offset($x - (4.5f * $s), eyeY), OffsetKt.Offset($x - ($s * 1.5f), eyeY), $s * 1.2f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
            DrawScope.m4382drawLineNGM6Ib0$default(drawScope, eyeColor, OffsetKt.Offset(($s * 1.5f) + $x, eyeY), OffsetKt.Offset((4.5f * $s) + $x, eyeY), $s * 1.2f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        } else if ($look.getVisor()) {
            DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, eyeColor, OffsetKt.Offset(($x - (5 * $s)) + look2, eyeY - ($s * 1.3f)), SizeKt.Size((10 * $s) - look2, $s * 2.6f), CornerRadiusKt.CornerRadius$default($s * 1.3f, 0.0f, 2, obj), null, 0.0f, null, 0, 240, null);
        } else {
            DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, eyeColor, $s * 1.7f, OffsetKt.Offset(($x - (f * $s)) + look2, eyeY), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, eyeColor, $s * 1.7f, OffsetKt.Offset($x + (f * $s) + look2, eyeY), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        }
        float glow = $mode == BotMode.Work ? (Math.abs((float) Math.sin(5.0f * $t)) * 0.5f) + 0.5f : 0.6f;
        switch ($look.getAntenna()) {
            case 0:
                DrawScope.m4382drawLineNGM6Ib0$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset($x, top), OffsetKt.Offset($x, top - (5 * $s)), $s * 1.4f, 0, null, 0.0f, null, 0, 496, null);
                long color = $look.getSquad().getColor();
                DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, Color.m3838copywmQWz5c(color, (14 & 1) != 0 ? Color.m3842getAlphaimpl(color) : glow, (14 & 2) != 0 ? Color.m3846getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(color) : 0.0f), $s * 2.6f, OffsetKt.Offset($x, top - (5.5f * $s)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, $look.m6667getLight0d7_KjU(), $s * 1.1f, OffsetKt.Offset($x, top - (5.5f * $s)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Unit unit = Unit.INSTANCE;
                break;
            case 1:
                DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset($x - (11.5f * $s), top + (f14 * $s)), SizeKt.Size(f * $s, f15 * $s), CornerRadiusKt.CornerRadius$default($s * 1.2f, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
                DrawScope.m4392drawRoundRectuAw5IA$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset((8.5f * $s) + $x, top + (f14 * $s)), SizeKt.Size(f * $s, f15 * $s), CornerRadiusKt.CornerRadius$default($s * 1.2f, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
                long jM6667getLight0d7_KjU = $look.m6667getLight0d7_KjU();
                DrawScope.m4377drawCircleVaOC9Bg$default(drawScope, Color.m3838copywmQWz5c(jM6667getLight0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM6667getLight0d7_KjU) : glow, (14 & 2) != 0 ? Color.m3846getRedimpl(jM6667getLight0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM6667getLight0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM6667getLight0d7_KjU) : 0.0f), $s * 1.2f, OffsetKt.Offset((10 * $s) + $x, top + (f2 * $s)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Unit unit2 = Unit.INSTANCE;
                break;
            default:
                DrawScope.m4382drawLineNGM6Ib0$default(drawScope, $look.m6666getDark0d7_KjU(), OffsetKt.Offset($x + (f * $s), top + ($s * 0.5f)), OffsetKt.Offset($x + (f15 * $s), top - (f14 * $s)), $s * 1.4f, 0, null, 0.0f, null, 0, 496, null);
                DrawScope.m4375drawArcyD3GUKo$default(drawScope, $look.m6667getLight0d7_KjU(), 200.0f, 180.0f, false, OffsetKt.Offset($x + (f5 * $s), top - (f12 * $s)), SizeKt.Size(f12 * $s, f2 * $s), 0.0f, null, null, 0, 960, null);
                Unit unit3 = Unit.INSTANCE;
                break;
        }
        return Unit.INSTANCE;
    }

    public static final State<Float> rememberSeconds(Composer $composer, int $changed) {
        Object value$iv;
        $composer.startReplaceGroup(-478142778);
        ComposerKt.sourceInformation($composer, "C(rememberSeconds)241@11497L115,241@11480L132:Robots.kt#yo47b6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-478142778, $changed, -1, "com.agentmonitor.rememberSeconds (Robots.kt:241)");
        }
        Float fValueOf = Float.valueOf(0.0f);
        $composer.startReplaceGroup(-1961341095);
        ComposerKt.sourceInformation($composer, "CC(remember):Robots.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new RobotsKt$rememberSeconds$1$1(null);
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        State<Float> stateProduceState = SnapshotStateKt.produceState(fValueOf, (Function2) value$iv, $composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return stateProduceState;
    }

    /* JADX INFO: renamed from: RobotAvatar--jt2gSs, reason: not valid java name */
    public static final void m6668RobotAvatarjt2gSs(final String name, final String profile, final String status, float size, Composer $composer, final int $changed, final int i) {
        float f;
        Object value$iv;
        Object value$iv2;
        float size2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(status, "status");
        Composer $composer2 = $composer.startRestartGroup(-561652685);
        ComposerKt.sourceInformation($composer2, "C(RobotAvatar)P(!2,3,2:c#ui.unit.Dp)249@11790L52,250@11859L17,251@11909L174,251@11881L202:Robots.kt#yo47b6");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(profile) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(status) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            f = size;
        } else if (($changed & 3072) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 2048 : 1024;
        } else {
            f = size;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            size2 = f;
        } else {
            float size3 = i2 != 0 ? Dp.m6300constructorimpl(36) : f;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-561652685, $dirty2, -1, "com.agentmonitor.RobotAvatar (Robots.kt:248)");
            }
            $composer2.startReplaceGroup(741733003);
            ComposerKt.sourceInformation($composer2, "CC(remember):Robots.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = robotLook(name, profile);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final RobotLook look = (RobotLook) value$iv;
            $composer2.endReplaceGroup();
            final State<Float> stateRememberSeconds = rememberSeconds($composer2, 0);
            Modifier modifierM726size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(Modifier.INSTANCE, size3);
            $composer2.startReplaceGroup(741736933);
            ComposerKt.sourceInformation($composer2, "CC(remember):Robots.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(look) | (($dirty2 & 896) == 256) | $composer2.changed(stateRememberSeconds);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.agentmonitor.RobotsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RobotsKt.RobotAvatar__jt2gSs$lambda$9$lambda$8(look, status, stateRememberSeconds, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM726size3ABfNKs, (Function1) value$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            size2 = size3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final float f2 = size2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.RobotsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RobotsKt.RobotAvatar__jt2gSs$lambda$10(name, profile, status, f2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float RobotAvatar__jt2gSs$lambda$7(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RobotAvatar__jt2gSs$lambda$9$lambda$8(RobotLook $look, String $status, State $time$delegate, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float s = Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) / 46.0f;
        drawRobot$default(Canvas, (Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) / 2) - (s * 1.5f), Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) - (1.5f * s), s, $look, modeFor($status), RobotAvatar__jt2gSs$lambda$7($time$delegate), false, $status, 64, null);
        return Unit.INSTANCE;
    }
}
