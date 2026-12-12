package com.agentmonitor;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationConstants;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextPainterKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.PointerIconCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001aF\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2$\u0010\n\u001a \u0012\u0004\u0012\u00020\f\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\b0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b\u001a\u0015\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u001e\u001a7\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'\u001aI\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020)0-2\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\f2\b\b\u0002\u00102\u001a\u000203H\u0007¢\u0006\u0002\u00104\u001aE\u00105\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u000203H\u0002¢\u0006\u0004\b?\u0010@\u001aK\u0010A\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00052\u0006\u0010B\u001a\u00020=2\u0006\u0010C\u001a\u00020=2\u0006\u0010D\u001a\u00020=H\u0002¢\u0006\u0004\bE\u0010F\u001a\u001c\u0010G\u001a\u00020)*\u0002062\u0006\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u000203H\u0002\u001a\u0014\u0010J\u001a\u00020)*\u0002062\u0006\u0010H\u001a\u00020\u0005H\u0002\u001a®\u0001\u0010K\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010$\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u00012\u0006\u0010I\u001a\u0002032\u0006\u0010M\u001a\u00020\u00052\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020.0\b2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\b2\b\u00101\u001a\u0004\u0018\u00010\f2\u0018\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020.0\r0S2\u0006\u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u00052\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002\u001a3\u0010X\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010Y\u001a\u00020\f2\u0006\u0010Z\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b[\u0010\\\u001a;\u0010]\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010!\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00052\u0006\u0010M\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005H\u0002¢\u0006\u0004\b^\u0010_\u001aC\u0010`\u001a\u00020)*\u0002062\u0006\u0010!\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u000203H\u0002¢\u0006\u0004\bb\u0010c\u001aK\u0010d\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010!\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u0002032\u0006\u0010M\u001a\u00020\u0005H\u0002¢\u0006\u0004\be\u0010f\u001aB\u0010g\u001a\u00020)*\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010h\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u00052\f\u0010O\u001a\b\u0012\u0004\u0012\u00020.0\bH\u0002\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006i²\u0006\n\u0010j\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\u0005X\u008a\u0084\u0002"}, d2 = {"eraFor", "Lcom/agentmonitor/Era;", "hours", "", "eraProgress", "", "DAY", "relationsFrom", "", "Lcom/agentmonitor/Relation;", "activity", "", "", "Lkotlin/Pair;", "", "work", "PLAZA", "Landroidx/compose/ui/geometry/Offset;", "J", "REGION", "Lcom/agentmonitor/Squad;", "BUILD_SLOTS", "ISLET_SLOTS", "BOT_SLOTS", "regionOf", "s", "(Lcom/agentmonitor/Squad;)J", "siteOf", "squad", "built", "(Lcom/agentmonitor/Squad;I)J", "islandPath", "Landroidx/compose/ui/graphics/Path;", "c", "rx", "ry", "k", "scale", "islandPath-ULxng0E", "(JFFFF)Landroidx/compose/ui/graphics/Path;", "WorldView", "", "model", "Lcom/agentmonitor/WorldModel;", "onOpen", "Lkotlin/Function1;", "Lcom/agentmonitor/AgentSummary;", "modifier", "Landroidx/compose/ui/Modifier;", "selected", "compact", "", "(Lcom/agentmonitor/WorldModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "label", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "tm", "Landroidx/compose/ui/text/TextMeasurer;", "text", "center", "sizePx", "color", "Landroidx/compose/ui/graphics/Color;", "bold", "label-wu1nEvY", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;JFJZ)V", "pill", "bg", "fg", "border", "pill-ZZpsiFg", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;JFJJJ)V", "drawOcean", "t", "fallen", "drawMeteors", "drawIsland", "era", "growth", "shares", "agents", "looks", "Lcom/agentmonitor/RobotLook;", "hits", "", "Landroidx/compose/ui/geometry/Rect;", "ox", "oy", "relations", "bubble", "raw", "tail", "bubble-Fgt4K4Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;JF)V", "drawConstruction", "drawConstruction-1hIXUjU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;JFFF)V", "drawBuilding", "e", "drawBuilding-60JtlcE", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFILcom/agentmonitor/Squad;FZ)V", "drawPlaza", "drawPlaza-Su4bsnU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;JFIFZF)V", "drawRelation", "r", "app_debug", "time"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WorldKt {
    private static final double DAY = 86400.0d;
    private static final long PLAZA = OffsetKt.Offset(200.0f, 188.0f);
    private static final Map<Squad, Offset> REGION = MapsKt.mapOf(TuplesKt.to(Squad.GPT, Offset.m3588boximpl(OffsetKt.Offset(100.0f, 112.0f))), TuplesKt.to(Squad.CLAUDE, Offset.m3588boximpl(OffsetKt.Offset(300.0f, 112.0f))), TuplesKt.to(Squad.GROK, Offset.m3588boximpl(OffsetKt.Offset(100.0f, 266.0f))), TuplesKt.to(Squad.LOCAL, Offset.m3588boximpl(OffsetKt.Offset(300.0f, 266.0f))), TuplesKt.to(Squad.DEEPSEEK, Offset.m3588boximpl(OffsetKt.Offset(345.0f, 372.0f))), TuplesKt.to(Squad.FREE, Offset.m3588boximpl(OffsetKt.Offset(200.0f, 236.0f))));
    private static final List<Offset> BUILD_SLOTS = CollectionsKt.listOf((Object[]) new Offset[]{Offset.m3588boximpl(OffsetKt.Offset(-36.0f, -16.0f)), Offset.m3588boximpl(OffsetKt.Offset(30.0f, -26.0f)), Offset.m3588boximpl(OffsetKt.Offset(-26.0f, 28.0f)), Offset.m3588boximpl(OffsetKt.Offset(40.0f, 20.0f))});
    private static final List<Offset> ISLET_SLOTS = CollectionsKt.listOf((Object[]) new Offset[]{Offset.m3588boximpl(OffsetKt.Offset(-8.0f, -6.0f)), Offset.m3588boximpl(OffsetKt.Offset(12.0f, 8.0f))});
    private static final List<Offset> BOT_SLOTS = CollectionsKt.listOf((Object[]) new Offset[]{Offset.m3588boximpl(OffsetKt.Offset(-2.0f, 8.0f)), Offset.m3588boximpl(OffsetKt.Offset(-48.0f, 12.0f)), Offset.m3588boximpl(OffsetKt.Offset(52.0f, -4.0f)), Offset.m3588boximpl(OffsetKt.Offset(4.0f, 42.0f)), Offset.m3588boximpl(OffsetKt.Offset(-40.0f, -38.0f)), Offset.m3588boximpl(OffsetKt.Offset(30.0f, 46.0f))});

    /* JADX INFO: compiled from: World.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bond.values().length];
            try {
                iArr[Bond.ALLIES.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Bond.RIVALS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorldView$lambda$31(WorldModel worldModel, Function1 function1, Modifier modifier, String str, boolean z, int i, int i2, Composer composer, int i3) {
        WorldView(worldModel, function1, modifier, str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Era eraFor(double hours) {
        List $this$last$iv = Era.getEntries();
        ListIterator<Era> listIterator = $this$last$iv.listIterator($this$last$iv.size());
        while (listIterator.hasPrevious()) {
            Object element$iv = listIterator.previous();
            Era it = (Era) element$iv;
            if (hours >= it.getHours()) {
                return (Era) element$iv;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public static final float eraProgress(double hours) {
        Era e = eraFor(hours);
        Era next = (Era) CollectionsKt.getOrNull(Era.getEntries(), e.ordinal() + 1);
        if (next == null) {
            return 1.0f;
        }
        return RangesKt.coerceIn((float) ((hours - e.getHours()) / (next.getHours() - e.getHours())), 0.0f, 1.0f);
    }

    public static final List<Relation> relationsFrom(Map<String, ? extends List<Pair<Integer, Integer>>> activity, Map<String, Double> work) {
        int count$iv;
        Map minutes;
        Object answer$iv$iv$iv;
        Object answer$iv;
        int $i$f$forEach;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(work, "work");
        Map minutes2 = new HashMap();
        Map<String, ? extends List<Pair<Integer, Integer>>> map = activity;
        int $i$f$forEach2 = 0;
        for (Map.Entry<String, ? extends List<Pair<Integer, Integer>>> entry : map.entrySet()) {
            String key = entry.getKey();
            Iterable iterable = (List) entry.getValue();
            Squad squad = RobotsKt.squadOf(StringsKt.substringBefore$default(key, '|', (String) null, 2, (Object) null), StringsKt.substringAfter$default(key, '|', (String) null, 2, (Object) null));
            if (squad != Squad.FREE) {
                Map $this$getOrPut$iv = minutes2;
                Object value$iv = $this$getOrPut$iv.get(squad);
                if (value$iv == null) {
                    answer$iv = new HashSet();
                    $this$getOrPut$iv.put(squad, answer$iv);
                } else {
                    answer$iv = value$iv;
                }
                HashSet set = (HashSet) answer$iv;
                Iterable $this$forEach$iv = iterable;
                for (Object element$iv : $this$forEach$iv) {
                    Pair pair = (Pair) element$iv;
                    int m = ((Number) pair.component1()).intValue();
                    int e = ((Number) pair.component2()).intValue();
                    Map<String, ? extends List<Pair<Integer, Integer>>> map2 = map;
                    int iMin = Math.min(e, m + 10080);
                    if (m <= iMin) {
                        while (true) {
                            int e2 = e;
                            $i$f$forEach = $i$f$forEach2;
                            set.add(Integer.valueOf(m));
                            if (m != iMin) {
                                m++;
                                e = e2;
                                $i$f$forEach2 = $i$f$forEach;
                            }
                        }
                    } else {
                        $i$f$forEach = $i$f$forEach2;
                    }
                    map = map2;
                    $i$f$forEach2 = $i$f$forEach;
                }
            }
            map = map;
            $i$f$forEach2 = $i$f$forEach2;
        }
        Iterable $this$groupBy$iv = work.entrySet();
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            String k = (String) ((Map.Entry) element$iv$iv).getKey();
            Squad squadSquadOf = RobotsKt.squadOf(StringsKt.substringBefore$default(k, '|', (String) null, 2, (Object) null), StringsKt.substringAfter$default(k, '|', (String) null, 2, (Object) null));
            Object value$iv$iv$iv = destination$iv$iv.get(squadSquadOf);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(squadSquadOf, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(element$iv$iv);
        }
        Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(destination$iv$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = destination$iv$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key2 = it$iv$iv.getKey();
            List<Map.Entry> v = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            double dDoubleValue = 0.0d;
            for (Map.Entry it : v) {
                dDoubleValue += ((Number) it.getValue()).doubleValue();
            }
            destination$iv$iv2.put(key2, Double.valueOf(dDoubleValue));
        }
        Map $this$filterValues$iv = minutes2;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterValues$iv.entrySet()) {
            HashSet it2 = (HashSet) entry$iv.getValue();
            if (it2.size() >= 30) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv2 = result$iv;
        Iterable $this$sortedBy$iv = $this$filterValues$iv2.keySet();
        List squads = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.agentmonitor.WorldKt$relationsFrom$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Squad it3 = (Squad) t;
                Squad it4 = (Squad) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(it3.ordinal()), Integer.valueOf(it4.ordinal()));
            }
        });
        List out = new ArrayList();
        int size = squads.size();
        for (int i = 0; i < size; i++) {
            int j = i + 1;
            int size2 = squads.size();
            while (j < size2) {
                Squad a = (Squad) squads.get(i);
                Squad b = (Squad) squads.get(j);
                HashSet sa = (HashSet) MapsKt.getValue(minutes2, a);
                HashSet sb = (HashSet) MapsKt.getValue(minutes2, b);
                Pair pair2 = sa.size() <= sb.size() ? TuplesKt.to(sa, sb) : TuplesKt.to(sb, sa);
                HashSet small = (HashSet) pair2.component1();
                HashSet big = (HashSet) pair2.component2();
                HashSet $this$count$iv = small;
                if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                    minutes = minutes2;
                    count$iv = 0;
                } else {
                    count$iv = 0;
                    for (Object element$iv2 : $this$count$iv) {
                        int it3 = ((Number) element$iv2).intValue();
                        minutes2 = minutes2;
                        if (big.contains(Integer.valueOf(it3))) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    minutes = minutes2;
                }
                float together = count$iv / small.size();
                Double d = (Double) destination$iv$iv2.get(a);
                double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
                Double d2 = (Double) destination$iv$iv2.get(b);
                Squad leader = dDoubleValue2 >= (d2 != null ? d2.doubleValue() : 0.0d) ? a : b;
                if (together >= 0.35f) {
                    out.add(new Relation(a, b, Bond.ALLIES, together, leader));
                } else if (together < 0.1f) {
                    out.add(new Relation(a, b, Bond.RIVALS, together, leader));
                }
                j++;
                minutes2 = minutes;
            }
        }
        return out;
    }

    private static final long regionOf(Squad s) {
        return ((Offset) MapsKt.getValue(REGION, s)).getPackedValue();
    }

    private static final long siteOf(Squad squad, int built) {
        List<Offset> list = squad == Squad.DEEPSEEK ? ISLET_SLOTS : BUILD_SLOTS;
        return Offset.m3604plusMKHz9U(Offset.m3604plusMKHz9U(regionOf(squad), list.get(Math.min(built, CollectionsKt.getLastIndex(list))).getPackedValue()), OffsetKt.Offset(0.0f, 14.0f));
    }

    /* JADX INFO: renamed from: islandPath-ULxng0E, reason: not valid java name */
    private static final Path m6678islandPathULxng0E(long c, float rx, float ry, float k, float scale) {
        Path $this$islandPath_ULxng0E_u24lambda_u2410 = AndroidPath_androidKt.Path();
        int i = 0;
        while (true) {
            float a = ((i * 2) * 3.1415927f) / 72;
            float wob = 1 + (((float) Math.sin(5 * a)) * 0.05f) + (((float) Math.sin((9 * a) + 1.0f)) * 0.03f);
            float x = Offset.m3599getXimpl(c) + (rx * scale * ((float) Math.cos(a)) * wob);
            float y = Offset.m3600getYimpl(c) + (ry * scale * ((float) Math.sin(a)) * wob);
            float f = x * k;
            float f2 = y * k;
            if (i == 0) {
                $this$islandPath_ULxng0E_u24lambda_u2410.moveTo(f, f2);
            } else {
                $this$islandPath_ULxng0E_u24lambda_u2410.lineTo(f, f2);
            }
            if (i == 72) {
                $this$islandPath_ULxng0E_u24lambda_u2410.close();
                return $this$islandPath_ULxng0E_u24lambda_u2410;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:134:0x040e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0410  */
    /* JADX WARN: Code duplicated, block: B:138:0x0446  */
    /* JADX WARN: Code duplicated, block: B:139:0x0448  */
    /* JADX WARN: Code duplicated, block: B:142:0x045e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0469  */
    /* JADX WARN: Code duplicated, block: B:146:0x049a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0580  */
    /* JADX WARN: Code duplicated, block: B:153:0x058c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0590  */
    /* JADX WARN: Code duplicated, block: B:157:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:161:0x05d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:168:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:169:0x06da  */
    /* JADX WARN: Code duplicated, block: B:172:0x070d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0723 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0777  */
    /* JADX WARN: Code duplicated, block: B:181:0x077e  */
    /* JADX WARN: Code duplicated, block: B:184:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:185:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:188:0x0807  */
    /* JADX WARN: Code duplicated, block: B:189:0x0811  */
    /* JADX WARN: Code duplicated, block: B:192:0x0849  */
    /* JADX WARN: Code duplicated, block: B:195:0x0854  */
    /* JADX WARN: Code duplicated, block: B:198:0x085f  */
    /* JADX WARN: Code duplicated, block: B:202:0x087d  */
    /* JADX WARN: Code duplicated, block: B:208:0x08e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x0975  */
    /* JADX WARN: Code duplicated, block: B:213:0x09a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x0b64  */
    /* JADX WARN: Code duplicated, block: B:233:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:239:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:246:0x0c7f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x0d70  */
    /* JADX WARN: Code duplicated, block: B:254:0x0d7f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:257:0x0ded  */
    /* JADX WARN: Code duplicated, block: B:260:0x0e11  */
    /* JADX WARN: Code duplicated, block: B:270:0x0885 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0879 A[SYNTHETIC] */
    public static final void WorldView(final WorldModel model, final Function1<? super AgentSummary, Unit> onOpen, Modifier modifier, String selected, boolean compact, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        String str;
        boolean z;
        Modifier modifier3;
        String selected2;
        boolean compact2;
        Object value$iv;
        int $i$f$count;
        Function0<ComposeUiNode> function0;
        BoxScope $this$WorldView_u24lambda_u2430;
        boolean z2;
        boolean invalid$iv;
        WorldKt$WorldView$1$1$1 value$iv2;
        boolean z3;
        boolean z4;
        boolean invalid$iv2;
        Object value$iv3;
        Composer $this$cache$iv;
        final Era era;
        final List agents;
        int i2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String str2;
        int i3;
        long jM3870getGray0d7_KjU;
        Iterable $this$count$iv;
        int $i$f$count2;
        int count$iv;
        AgentSummary it;
        final double hours;
        String str3;
        Composer $composer2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean invalid$iv3;
        Object value$iv4;
        String str4;
        Object value$iv5;
        Object value$iv6;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer $composer3 = $composer.startRestartGroup(-1222093147);
        ComposerKt.sourceInformation($composer3, "C(WorldView)P(1,3,2,4)251@11374L17,252@11405L22,253@11443L54,260@11804L70,263@11938L3861:World.kt#yo47b6");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(model) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onOpen) ? 32 : 16;
        }
        int i4 = i & 4;
        if (i4 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i5 = i & 8;
        if (i5 != 0) {
            $dirty |= 3072;
            str = selected;
        } else if (($changed & 3072) == 0) {
            str = selected;
            $dirty |= $composer3.changed(str) ? 2048 : 1024;
        } else {
            str = selected;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty |= 24576;
            z = compact;
        } else if (($changed & 24576) == 0) {
            z = compact;
            $dirty |= $composer3.changed(z) ? 16384 : 8192;
        } else {
            z = compact;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            selected2 = str;
            compact2 = z;
            $composer2 = $composer3;
        } else {
            modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            selected2 = i5 != 0 ? null : str;
            compact2 = i6 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1222093147, $dirty2, -1, "com.agentmonitor.WorldView (World.kt:250)");
            }
            final State<Float> stateRememberSeconds = RobotsKt.rememberSeconds($composer3, 0);
            final TextMeasurer tm = TextMeasurerHelperKt.rememberTextMeasurer(0, $composer3, 0, 1);
            $composer3.startReplaceGroup(683579425);
            ComposerKt.sourceInformation($composer3, "CC(remember):World.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new ArrayList();
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final List hits = (List) value$iv;
            $composer3.endReplaceGroup();
            Iterable $this$sortedBy$iv = model.getAgents();
            List listSortedWith = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.agentmonitor.WorldKt$WorldView$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    AgentSummary it2 = (AgentSummary) t;
                    AgentSummary it3 = (AgentSummary) t2;
                    return ComparisonsKt.compareValues(it2.getHub().getName() + it2.getName() + it2.getId(), it3.getHub().getName() + it3.getName() + it3.getId());
                }
            });
            $composer3.startReplaceGroup(683584275);
            ComposerKt.sourceInformation($composer3, "*255@11600L64");
            List $this$map$iv = listSortedWith;
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                AgentSummary it2 = (AgentSummary) item$iv$iv;
                String name = it2.getName();
                String profile = it2.getProfile();
                Iterable $this$map$iv2 = $this$map$iv;
                $composer3.startReplaceGroup(1163064650);
                ComposerKt.sourceInformation($composer3, "CC(remember):World.kt#9igjgp");
                boolean invalid$iv4 = $composer3.changed(profile) | $composer3.changed(name);
                int $i$f$map2 = $i$f$map;
                Object it$iv2 = $composer3.rememberedValue();
                if (invalid$iv4 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = RobotsKt.robotLook(it2.getName(), it2.getProfile());
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv2;
                }
                $composer3.endReplaceGroup();
                destination$iv$iv.add((RobotLook) value$iv6);
                $this$map$iv = $this$map$iv2;
                $i$f$map = $i$f$map2;
            }
            final List looks = (List) destination$iv$iv;
            $composer3.endReplaceGroup();
            final Map<Squad, Float> mapShares = model.shares();
            double hours2 = model.getCycleHours();
            Era era2 = model.getEra();
            final boolean fallen = model.getFallen();
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(eraProgress(hours2), AnimationSpecKt.tween$default(2000, 0, null, 6, null), 0.0f, "growth", null, $composer3, 3120, 20);
            List $this$count$iv2 = listSortedWith;
            if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
                $i$f$count = 0;
            } else {
                int count$iv2 = 0;
                for (Object element$iv : $this$count$iv2) {
                    AgentSummary it3 = (AgentSummary) element$iv;
                    $this$count$iv2 = $this$count$iv2;
                    if (Intrinsics.areEqual(it3.getStatus(), "working")) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                $i$f$count = count$iv2;
            }
            int working = $i$f$count;
            Modifier modifier$iv = BackgroundKt.m236backgroundbw27NRU$default(modifier3, ColorKt.Color(4279052858L), null, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor4);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3333constructorimpl($composer3);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                function0 = constructor4;
            } else {
                function0 = constructor4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i8 = ((0 >> 6) & 112) | 6;
                $this$WorldView_u24lambda_u2430 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1695770496, "C265@12054L131,268@12196L553,264@11992L757,283@12777L2144:World.kt#yo47b6");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Unit unit = Unit.INSTANCE;
                $composer3.startReplaceGroup(1163079245);
                ComposerKt.sourceInformation($composer3, "CC(remember):World.kt#9igjgp");
                boolean zChangedInstance = $composer3.changedInstance(hits);
                if (($dirty2 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChangedInstance | z2;
                Object it$iv3 = $composer3.rememberedValue();
                if (!invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new WorldKt$WorldView$1$1$1(hits, onOpen, null);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv3;
                }
                $composer3.endReplaceGroup();
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxSize$default, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2);
                $composer3.startReplaceGroup(1163084211);
                ComposerKt.sourceInformation($composer3, "CC(remember):World.kt#9igjgp");
                boolean zChanged = $composer3.changed(stateRememberSeconds) | $composer3.changedInstance(hits);
                if ((57344 & $dirty2) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged2 = zChanged | z3 | $composer3.changed(fallen) | $composer3.changed(tm) | $composer3.changed(era2) | $composer3.changed(stateAnimateFloatAsState) | $composer3.changedInstance(mapShares) | $composer3.changedInstance(listSortedWith) | $composer3.changedInstance(looks);
                if (($dirty2 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z4 | zChanged2 | $composer3.changedInstance(model);
                value$iv3 = $composer3.rememberedValue();
                if (invalid$iv2) {
                    $this$cache$iv = $composer3;
                } else {
                    $this$cache$iv = $composer3;
                    if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                        era = era2;
                        agents = listSortedWith;
                        i2 = 10;
                    }
                    r2.endReplaceGroup();
                    CanvasKt.Canvas(modifierPointerInput, (Function1) value$iv3, $composer3, 0);
                    Modifier modifier$iv2 = PaddingKt.m685paddingqDBjuR0$default(r49.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, Dp.m6300constructorimpl(6), 0.0f, 0.0f, 13, null);
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer3);
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    }
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i10 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1533950874, "C284@12907L1136:World.kt#yo47b6");
                    Modifier modifier$iv3 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(3423871019L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(12), Dp.m6300constructorimpl(4));
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor2;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer3);
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i12 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -100352677, "C288@13133L200,290@13350L28,291@13395L100,292@13512L28,293@13557L95:World.kt#yo47b6");
                    if (r6 != 0) {
                        str2 = "PARTNER WORLDS · fallen";
                    } else {
                        str2 = "PARTNER WORLDS · " + era.getTitle();
                    }
                    long jColor = ColorKt.Color(4294960808L);
                    FontWeight black = FontWeight.INSTANCE.getBlack();
                    if (compact2) {
                        i3 = 11;
                    } else {
                        i3 = 13;
                    }
                    TextKt.m2373Text4IGK_g(str2, (Modifier) null, jColor, TextUnitKt.getSp(i3), (FontStyle) null, black, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196992, 0, 131026);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer3, 6);
                    Modifier modifierM726size3ABfNKs = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(7));
                    if (working > 0) {
                        jM3870getGray0d7_KjU = ColorKt.Color(4282244228L);
                    } else {
                        jM3870getGray0d7_KjU = Color.INSTANCE.m3870getGray0d7_KjU();
                    }
                    BoxKt.Box(BackgroundKt.m235backgroundbw27NRU(modifierM726size3ABfNKs, jM3870getGray0d7_KjU, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(4)), $composer3, 6);
                    $this$count$iv = agents;
                    $i$f$count2 = 0;
                    if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                        count$iv = 0;
                        for (Object element$iv2 : $this$count$iv) {
                            it = (AgentSummary) element$iv2;
                            $this$count$iv = $this$count$iv;
                            $i$f$count2 = $i$f$count2;
                            if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                                count$iv++;
                                if (count$iv < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                    } else {
                        count$iv = 0;
                    }
                    TextKt.m2373Text4IGK_g(count$iv + " online", (Modifier) null, Color.INSTANCE.m3877getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 0, 131058);
                    $composer3.startReplaceGroup(-834504560);
                    ComposerKt.sourceInformation($composer3, "295@13720L28,296@13769L242");
                    if (working < 2 && !fallen) {
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(6)), $composer3, 6);
                        TextKt.m2373Text4IGK_g("SWARM ×" + working, PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(4294961979L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(6), Dp.m6300constructorimpl(1)), ColorKt.Color(4279966491L), TextUnitKt.getSp(i2), (FontStyle) null, FontWeight.INSTANCE.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 0, 131024);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-742183328);
                    ComposerKt.sourceInformation($composer3, "301@14099L29,303@14211L407,308@14709L22,307@14653L244");
                    if (r6 == 0 || compact2) {
                        hours = hours2;
                        str3 = r4;
                    } else {
                        SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(4)), $composer3, 6);
                        Era next = (Era) CollectionsKt.getOrNull(Era.getEntries(), era.ordinal() + 1);
                        if (next != null) {
                            String blurb = era.getBlurb();
                            String str5 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(hours2)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                            str4 = blurb + " · " + str5 + "h of work, " + next.getTitle() + " at " + ((int) next.getHours()) + "h";
                        } else {
                            String blurb2 = era.getBlurb();
                            String str6 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(hours2)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                            str4 = blurb2 + " · " + str6 + "h of work";
                        }
                        long jM3877getWhite0d7_KjU = Color.INSTANCE.m3877getWhite0d7_KjU();
                        TextKt.m2373Text4IGK_g(str4, PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(2283020331L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(8), Dp.m6300constructorimpl(2)), Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU) : 0.85f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU) : 0.0f), TextUnitKt.getSp(i2), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 0, 131056);
                        if (next != null) {
                            long jColor2 = ColorKt.Color(4294953047L);
                            long jColor3 = ColorKt.Color(1442840575);
                            Modifier modifierM712height3ABfNKs = SizeKt.m712height3ABfNKs(SizeKt.m731width3ABfNKs(PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6300constructorimpl(3), 0.0f, 0.0f, 13, null), Dp.m6300constructorimpl(140)), Dp.m6300constructorimpl(4));
                            $composer3.startReplaceGroup(-742163265);
                            str3 = "CC(remember):World.kt#9igjgp";
                            ComposerKt.sourceInformation($composer3, str3);
                            hours = hours2;
                            boolean invalid$iv5 = $composer3.changed(hours);
                            Object it$iv4 = $composer3.rememberedValue();
                            if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv5 = new Function0() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(WorldKt.eraProgress(hours));
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv5);
                            } else {
                                value$iv5 = it$iv4;
                            }
                            $composer3.endReplaceGroup();
                            ProgressIndicatorKt.m2051LinearProgressIndicatorGJbTh5U((Function0) value$iv5, modifierM712height3ABfNKs, jColor2, jColor3, 0, 0.0f, null, $composer3, 3504, 112);
                        } else {
                            hours = hours2;
                            str3 = r4;
                        }
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(1163172040);
                    ComposerKt.sourceInformation($composer3, "315@14957L826");
                    if (r6 != 0) {
                        Modifier modifierM681padding3ABfNKs = PaddingKt.m681padding3ABfNKs(BackgroundKt.m235backgroundbw27NRU($this$WorldView_u24lambda_u2430.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ColorKt.Color(3759804454L), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6300constructorimpl(16))), Dp.m6300constructorimpl(16));
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(6));
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_4, centerHorizontally, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv4 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifierM681padding3ABfNKs);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor3);
                        } else {
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3333constructorimpl($composer3);
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                        }
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i13 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i14 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1531685146, "C319@15237L105,320@15359L93,321@15486L19,321@15531L48,321@15469L300:World.kt#yo47b6");
                        TextKt.m2373Text4IGK_g("⌛ 24h without activity", (Modifier) null, ColorKt.Color(4294960808L), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200070, 0, 131026);
                        long jM3877getWhite0d7_KjU2 = Color.INSTANCE.m3877getWhite0d7_KjU();
                        TextKt.m2373Text4IGK_g("The world can begin again.", (Modifier) null, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU2) : 0.85f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU2) : 0.0f), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3462, 0, 131058);
                        $composer3.startReplaceGroup(-742138404);
                        ComposerKt.sourceInformation($composer3, str3);
                        $composer2 = $composer3;
                        invalid$iv3 = $composer2.changedInstance(model);
                        Object it$iv5 = $composer3.rememberedValue();
                        if (!invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return WorldKt.WorldView$lambda$30$lambda$29$lambda$28$lambda$27(model);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv5;
                        }
                        $composer3.endReplaceGroup();
                        ButtonKt.Button((Function0) value$iv4, null, false, null, ButtonDefaults.INSTANCE.m1488buttonColorsro_MJ88(ColorKt.Color(4292911932L), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$WorldKt.INSTANCE.m6636getLambda1$app_debug(), $composer3, 805306368, 494);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        $composer2 = $composer3;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                era = era2;
                final boolean z5 = compact2;
                agents = listSortedWith;
                i2 = 10;
                final String str7 = selected2;
                value$iv3 = new Function1() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorldKt.WorldView$lambda$30$lambda$21$lambda$20(hits, z5, fallen, stateRememberSeconds, tm, era, mapShares, agents, looks, str7, model, stateAnimateFloatAsState, (DrawScope) obj);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv3);
                r2.endReplaceGroup();
                CanvasKt.Canvas(modifierPointerInput, (Function1) value$iv3, $composer3, 0);
                Modifier modifier$iv4 = PaddingKt.m685paddingqDBjuR0$default(r49.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, Dp.m6300constructorimpl(6), 0.0f, 0.0f, 13, null);
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv5 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer3);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i16 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1533950874, "C284@12907L1136:World.kt#yo47b6");
                Modifier modifier$iv5 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(3423871019L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(12), Dp.m6300constructorimpl(4));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer3);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i18 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -100352677, "C288@13133L200,290@13350L28,291@13395L100,292@13512L28,293@13557L95:World.kt#yo47b6");
                if (r6 != 0) {
                    str2 = "PARTNER WORLDS · fallen";
                } else {
                    str2 = "PARTNER WORLDS · " + era.getTitle();
                }
                long jColor4 = ColorKt.Color(4294960808L);
                FontWeight black2 = FontWeight.INSTANCE.getBlack();
                if (compact2) {
                    i3 = 11;
                } else {
                    i3 = 13;
                }
                TextKt.m2373Text4IGK_g(str2, (Modifier) null, jColor4, TextUnitKt.getSp(i3), (FontStyle) null, black2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196992, 0, 131026);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer3, 6);
                Modifier modifierM726size3ABfNKs2 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(7));
                if (working > 0) {
                    jM3870getGray0d7_KjU = ColorKt.Color(4282244228L);
                } else {
                    jM3870getGray0d7_KjU = Color.INSTANCE.m3870getGray0d7_KjU();
                }
                BoxKt.Box(BackgroundKt.m235backgroundbw27NRU(modifierM726size3ABfNKs2, jM3870getGray0d7_KjU, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(4)), $composer3, 6);
                $this$count$iv = agents;
                $i$f$count2 = 0;
                if ($this$count$iv instanceof Collection) {
                    count$iv = 0;
                    while (r12.hasNext()) {
                        it = (AgentSummary) element$iv2;
                        $this$count$iv = $this$count$iv;
                        $i$f$count2 = $i$f$count2;
                        if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                } else {
                    count$iv = 0;
                    while (r12.hasNext()) {
                        it = (AgentSummary) element$iv2;
                        $this$count$iv = $this$count$iv;
                        $i$f$count2 = $i$f$count2;
                        if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                TextKt.m2373Text4IGK_g(count$iv + " online", (Modifier) null, Color.INSTANCE.m3877getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 0, 131058);
                $composer3.startReplaceGroup(-834504560);
                ComposerKt.sourceInformation($composer3, "295@13720L28,296@13769L242");
                if (working < 2) {
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-742183328);
                ComposerKt.sourceInformation($composer3, "301@14099L29,303@14211L407,308@14709L22,307@14653L244");
                if (r6 == 0) {
                    hours = hours2;
                    str3 = r4;
                } else {
                    hours = hours2;
                    str3 = r4;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(1163172040);
                ComposerKt.sourceInformation($composer3, "315@14957L826");
                if (r6 != 0) {
                    Modifier modifierM681padding3ABfNKs2 = PaddingKt.m681padding3ABfNKs(BackgroundKt.m235backgroundbw27NRU($this$WorldView_u24lambda_u2430.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ColorKt.Color(3759804454L), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6300constructorimpl(16))), Dp.m6300constructorimpl(16));
                    Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_5 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_5, centerHorizontally2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv7 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifierM681padding3ABfNKs2);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3333constructorimpl($composer3);
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i110 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1531685146, "C319@15237L105,320@15359L93,321@15486L19,321@15531L48,321@15469L300:World.kt#yo47b6");
                    TextKt.m2373Text4IGK_g("⌛ 24h without activity", (Modifier) null, ColorKt.Color(4294960808L), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200070, 0, 131026);
                    long jM3877getWhite0d7_KjU3 = Color.INSTANCE.m3877getWhite0d7_KjU();
                    TextKt.m2373Text4IGK_g("The world can begin again.", (Modifier) null, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU3) : 0.85f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU3) : 0.0f), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3462, 0, 131058);
                    $composer3.startReplaceGroup(-742138404);
                    ComposerKt.sourceInformation($composer3, str3);
                    $composer2 = $composer3;
                    invalid$iv3 = $composer2.changedInstance(model);
                    Object it$iv6 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv4 = new Function0() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorldKt.WorldView$lambda$30$lambda$29$lambda$28$lambda$27(model);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    $composer3.endReplaceGroup();
                    ButtonKt.Button((Function0) value$iv4, null, false, null, ButtonDefaults.INSTANCE.m1488buttonColorsro_MJ88(ColorKt.Color(4292911932L), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$WorldKt.INSTANCE.m6636getLambda1$app_debug(), $composer3, 805306368, 494);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    $composer2 = $composer3;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i21 = ((0 >> 6) & 112) | 6;
            $this$WorldView_u24lambda_u2430 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1695770496, "C265@12054L131,268@12196L553,264@11992L757,283@12777L2144:World.kt#yo47b6");
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Unit unit2 = Unit.INSTANCE;
            $composer3.startReplaceGroup(1163079245);
            ComposerKt.sourceInformation($composer3, "CC(remember):World.kt#9igjgp");
            boolean zChangedInstance2 = $composer3.changedInstance(hits);
            if (($dirty2 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = zChangedInstance2 | z2;
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv) {
            }
            value$iv2 = new WorldKt$WorldView$1$1$1(hits, onOpen, null);
            $composer3.updateRememberedValue(value$iv2);
            $composer3.endReplaceGroup();
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierFillMaxSize$default2, unit2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2);
            $composer3.startReplaceGroup(1163084211);
            ComposerKt.sourceInformation($composer3, "CC(remember):World.kt#9igjgp");
            boolean zChanged3 = $composer3.changed(stateRememberSeconds) | $composer3.changedInstance(hits);
            if ((57344 & $dirty2) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChanged4 = zChanged3 | z3 | $composer3.changed(fallen) | $composer3.changed(tm) | $composer3.changed(era2) | $composer3.changed(stateAnimateFloatAsState) | $composer3.changedInstance(mapShares) | $composer3.changedInstance(listSortedWith) | $composer3.changedInstance(looks);
            if (($dirty2 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = z4 | zChanged4 | $composer3.changedInstance(model);
            value$iv3 = $composer3.rememberedValue();
            if (invalid$iv2) {
                $this$cache$iv = $composer3;
                if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                    era = era2;
                    agents = listSortedWith;
                    i2 = 10;
                }
                r2.endReplaceGroup();
                CanvasKt.Canvas(modifierPointerInput2, (Function1) value$iv3, $composer3, 0);
                Modifier modifier$iv6 = PaddingKt.m685paddingqDBjuR0$default(r49.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, Dp.m6300constructorimpl(6), 0.0f, 0.0f, 13, null);
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv8 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer3);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash8);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i111 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i112 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1533950874, "C284@12907L1136:World.kt#yo47b6");
                Modifier modifier$iv7 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(3423871019L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(12), Dp.m6300constructorimpl(4));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv9 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer3);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i113 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i114 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -100352677, "C288@13133L200,290@13350L28,291@13395L100,292@13512L28,293@13557L95:World.kt#yo47b6");
                if (r6 != 0) {
                    str2 = "PARTNER WORLDS · fallen";
                } else {
                    str2 = "PARTNER WORLDS · " + era.getTitle();
                }
                long jColor5 = ColorKt.Color(4294960808L);
                FontWeight black3 = FontWeight.INSTANCE.getBlack();
                if (compact2) {
                    i3 = 11;
                } else {
                    i3 = 13;
                }
                TextKt.m2373Text4IGK_g(str2, (Modifier) null, jColor5, TextUnitKt.getSp(i3), (FontStyle) null, black3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196992, 0, 131026);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer3, 6);
                Modifier modifierM726size3ABfNKs3 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(7));
                if (working > 0) {
                    jM3870getGray0d7_KjU = ColorKt.Color(4282244228L);
                } else {
                    jM3870getGray0d7_KjU = Color.INSTANCE.m3870getGray0d7_KjU();
                }
                BoxKt.Box(BackgroundKt.m235backgroundbw27NRU(modifierM726size3ABfNKs3, jM3870getGray0d7_KjU, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(4)), $composer3, 6);
                $this$count$iv = agents;
                $i$f$count2 = 0;
                if ($this$count$iv instanceof Collection) {
                    count$iv = 0;
                    while (r12.hasNext()) {
                        it = (AgentSummary) element$iv2;
                        $this$count$iv = $this$count$iv;
                        $i$f$count2 = $i$f$count2;
                        if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                } else {
                    count$iv = 0;
                    while (r12.hasNext()) {
                        it = (AgentSummary) element$iv2;
                        $this$count$iv = $this$count$iv;
                        $i$f$count2 = $i$f$count2;
                        if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                TextKt.m2373Text4IGK_g(count$iv + " online", (Modifier) null, Color.INSTANCE.m3877getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 0, 131058);
                $composer3.startReplaceGroup(-834504560);
                ComposerKt.sourceInformation($composer3, "295@13720L28,296@13769L242");
                if (working < 2) {
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-742183328);
                ComposerKt.sourceInformation($composer3, "301@14099L29,303@14211L407,308@14709L22,307@14653L244");
                if (r6 == 0) {
                    hours = hours2;
                    str3 = r4;
                } else {
                    hours = hours2;
                    str3 = r4;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(1163172040);
                ComposerKt.sourceInformation($composer3, "315@14957L826");
                if (r6 != 0) {
                    Modifier modifierM681padding3ABfNKs3 = PaddingKt.m681padding3ABfNKs(BackgroundKt.m235backgroundbw27NRU($this$WorldView_u24lambda_u2430.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ColorKt.Color(3759804454L), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6300constructorimpl(16))), Dp.m6300constructorimpl(16));
                    Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_6 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_6, centerHorizontally3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv10 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifierM681padding3ABfNKs3);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor3);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3333constructorimpl($composer3);
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash10);
                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                    int i116 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1531685146, "C319@15237L105,320@15359L93,321@15486L19,321@15531L48,321@15469L300:World.kt#yo47b6");
                    TextKt.m2373Text4IGK_g("⌛ 24h without activity", (Modifier) null, ColorKt.Color(4294960808L), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200070, 0, 131026);
                    long jM3877getWhite0d7_KjU4 = Color.INSTANCE.m3877getWhite0d7_KjU();
                    TextKt.m2373Text4IGK_g("The world can begin again.", (Modifier) null, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU4, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU4) : 0.85f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU4) : 0.0f), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3462, 0, 131058);
                    $composer3.startReplaceGroup(-742138404);
                    ComposerKt.sourceInformation($composer3, str3);
                    $composer2 = $composer3;
                    invalid$iv3 = $composer2.changedInstance(model);
                    Object it$iv8 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv4 = new Function0() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorldKt.WorldView$lambda$30$lambda$29$lambda$28$lambda$27(model);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    $composer3.endReplaceGroup();
                    ButtonKt.Button((Function0) value$iv4, null, false, null, ButtonDefaults.INSTANCE.m1488buttonColorsro_MJ88(ColorKt.Color(4292911932L), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$WorldKt.INSTANCE.m6636getLambda1$app_debug(), $composer3, 805306368, 494);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    $composer2 = $composer3;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $this$cache$iv = $composer3;
            }
            era = era2;
            final boolean z6 = compact2;
            agents = listSortedWith;
            i2 = 10;
            final String str8 = selected2;
            value$iv3 = new Function1() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorldKt.WorldView$lambda$30$lambda$21$lambda$20(hits, z6, fallen, stateRememberSeconds, tm, era, mapShares, agents, looks, str8, model, stateAnimateFloatAsState, (DrawScope) obj);
                }
            };
            $this$cache$iv.updateRememberedValue(value$iv3);
            r2.endReplaceGroup();
            CanvasKt.Canvas(modifierPointerInput2, (Function1) value$iv3, $composer3, 0);
            Modifier modifier$iv8 = PaddingKt.m685paddingqDBjuR0$default(r49.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, Dp.m6300constructorimpl(6), 0.0f, 0.0f, 13, null);
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv11 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer3);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash11);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
            int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            int i118 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1533950874, "C284@12907L1136:World.kt#yo47b6");
            Modifier modifier$iv9 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(Modifier.INSTANCE, ColorKt.Color(3423871019L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(12), Dp.m6300constructorimpl(4));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv12 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer3);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash12);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
            int i119 = ($changed$iv$iv$iv12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i1110 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -100352677, "C288@13133L200,290@13350L28,291@13395L100,292@13512L28,293@13557L95:World.kt#yo47b6");
            if (r6 != 0) {
                str2 = "PARTNER WORLDS · fallen";
            } else {
                str2 = "PARTNER WORLDS · " + era.getTitle();
            }
            long jColor6 = ColorKt.Color(4294960808L);
            FontWeight black4 = FontWeight.INSTANCE.getBlack();
            if (compact2) {
                i3 = 11;
            } else {
                i3 = 13;
            }
            TextKt.m2373Text4IGK_g(str2, (Modifier) null, jColor6, TextUnitKt.getSp(i3), (FontStyle) null, black4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196992, 0, 131026);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer3, 6);
            Modifier modifierM726size3ABfNKs4 = SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(7));
            if (working > 0) {
                jM3870getGray0d7_KjU = ColorKt.Color(4282244228L);
            } else {
                jM3870getGray0d7_KjU = Color.INSTANCE.m3870getGray0d7_KjU();
            }
            BoxKt.Box(BackgroundKt.m235backgroundbw27NRU(modifierM726size3ABfNKs4, jM3870getGray0d7_KjU, RoundedCornerShapeKt.getCircleShape()), $composer3, 0);
            SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(4)), $composer3, 6);
            $this$count$iv = agents;
            $i$f$count2 = 0;
            if ($this$count$iv instanceof Collection) {
                count$iv = 0;
                while (r12.hasNext()) {
                    it = (AgentSummary) element$iv2;
                    $this$count$iv = $this$count$iv;
                    $i$f$count2 = $i$f$count2;
                    if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                count$iv = 0;
                while (r12.hasNext()) {
                    it = (AgentSummary) element$iv2;
                    $this$count$iv = $this$count$iv;
                    $i$f$count2 = $i$f$count2;
                    if (!Intrinsics.areEqual(it.getStatus(), "exited")) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            TextKt.m2373Text4IGK_g(count$iv + " online", (Modifier) null, Color.INSTANCE.m3877getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 0, 131058);
            $composer3.startReplaceGroup(-834504560);
            ComposerKt.sourceInformation($composer3, "295@13720L28,296@13769L242");
            if (working < 2) {
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-742183328);
            ComposerKt.sourceInformation($composer3, "301@14099L29,303@14211L407,308@14709L22,307@14653L244");
            if (r6 == 0) {
                hours = hours2;
                str3 = r4;
            } else {
                hours = hours2;
                str3 = r4;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1163172040);
            ComposerKt.sourceInformation($composer3, "315@14957L826");
            if (r6 != 0) {
                Modifier modifierM681padding3ABfNKs4 = PaddingKt.m681padding3ABfNKs(BackgroundKt.m235backgroundbw27NRU($this$WorldView_u24lambda_u2430.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ColorKt.Color(3759804454L), RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(Dp.m6300constructorimpl(16))), Dp.m6300constructorimpl(16));
                Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_7 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM561spacedBy0680j_7, centerHorizontally4, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv13 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifierM681padding3ABfNKs4);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor3);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3333constructorimpl($composer3);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash13);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                int i1112 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1531685146, "C319@15237L105,320@15359L93,321@15486L19,321@15531L48,321@15469L300:World.kt#yo47b6");
                TextKt.m2373Text4IGK_g("⌛ 24h without activity", (Modifier) null, ColorKt.Color(4294960808L), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200070, 0, 131026);
                long jM3877getWhite0d7_KjU5 = Color.INSTANCE.m3877getWhite0d7_KjU();
                TextKt.m2373Text4IGK_g("The world can begin again.", (Modifier) null, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU5, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU5) : 0.85f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU5) : 0.0f), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3462, 0, 131058);
                $composer3.startReplaceGroup(-742138404);
                ComposerKt.sourceInformation($composer3, str3);
                $composer2 = $composer3;
                invalid$iv3 = $composer2.changedInstance(model);
                Object it$iv9 = $composer3.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv4 = new Function0() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorldKt.WorldView$lambda$30$lambda$29$lambda$28$lambda$27(model);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                $composer3.endReplaceGroup();
                ButtonKt.Button((Function0) value$iv4, null, false, null, ButtonDefaults.INSTANCE.m1488buttonColorsro_MJ88(ColorKt.Color(4292911932L), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$WorldKt.INSTANCE.m6636getLambda1$app_debug(), $composer3, 805306368, 494);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                $composer2 = $composer3;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final String str9 = selected2;
            final boolean z7 = compact2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.WorldKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorldKt.WorldView$lambda$31(model, onOpen, modifier4, str9, z7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float WorldView$lambda$11(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    private static final float WorldView$lambda$16(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorldView$lambda$30$lambda$21$lambda$20(List $hits, boolean $compact, boolean $fallen, State $time$delegate, TextMeasurer $tm, Era $era, Map $shares, List $agents, List $looks, String $selected, WorldModel $model, State $growth$delegate, DrawScope Canvas) throws Throwable {
        float oy;
        float ox;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float t = WorldView$lambda$11($time$delegate);
        $hits.clear();
        int $this$dp$iv = $compact ? 26 : 50;
        float top = Canvas.mo373toPx0680j_4(Dp.m6300constructorimpl($this$dp$iv));
        float k = Math.min(Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()), Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) - top) / 400.0f;
        float f = 400;
        float f2 = 2;
        float ox2 = (Size.m3668getWidthimpl(Canvas.mo4396getSizeNHjbRc()) - (f * k)) / f2;
        float oy2 = top + (((Size.m3665getHeightimpl(Canvas.mo4396getSizeNHjbRc()) - top) - (f * k)) / f2);
        drawOcean(Canvas, t, $fallen);
        Canvas.getDrawContext().getTransform().translate(ox2, oy2);
        try {
            try {
                drawIsland(Canvas, $tm, k, t, $era, $fallen, WorldView$lambda$16($growth$delegate), $shares, $agents, $looks, $selected, $hits, ox2, oy2, $model.getRelations());
                Canvas.getDrawContext().getTransform().translate(-ox2, -oy2);
                if ($fallen) {
                    drawMeteors(Canvas, t);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                oy = oy2;
                ox = ox2;
                Canvas.getDrawContext().getTransform().translate(-ox, -oy);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            oy = oy2;
            ox = ox2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorldView$lambda$30$lambda$29$lambda$28$lambda$27(WorldModel $model) {
        $model.rebuild();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: label-wu1nEvY$default, reason: not valid java name */
    static /* synthetic */ void m6680labelwu1nEvY$default(DrawScope drawScope, TextMeasurer textMeasurer, String str, long j, float f, long j2, boolean z, int i, Object obj) throws Throwable {
        boolean z2;
        if ((i & 32) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        m6679labelwu1nEvY(drawScope, textMeasurer, str, j, f, j2, z2);
    }

    /* JADX INFO: renamed from: label-wu1nEvY, reason: not valid java name */
    private static final void m6679labelwu1nEvY(DrawScope $this$label_u2dwu1nEvY, TextMeasurer tm, String text, long center, float sizePx, long color, boolean bold) throws Throwable {
        if (text.length() == 0) {
            return;
        }
        long j = $this$label_u2dwu1nEvY.mo376toSpkPz2Gy4(sizePx);
        FontWeight.Companion companion = FontWeight.INSTANCE;
        TextLayoutResult r = tm.m5762measurewNUYSr0(text, (PointerIconCompat.TYPE_WAIT & 2) != 0 ? TextStyle.INSTANCE.getDefault() : new TextStyle(color, j, bold ? companion.getBold() : companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (PointerIconCompat.TYPE_WAIT & 4) != 0 ? TextOverflow.INSTANCE.m6238getClipgIe3tQ8() : 0, (PointerIconCompat.TYPE_WAIT & 8) != 0, (PointerIconCompat.TYPE_WAIT & 16) != 0 ? Integer.MAX_VALUE : 1, (PointerIconCompat.TYPE_WAIT & 32) != 0 ? ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null) : 0L, (PointerIconCompat.TYPE_WAIT & 64) != 0 ? tm.defaultLayoutDirection : null, (PointerIconCompat.TYPE_WAIT & 128) != 0 ? tm.defaultDensity : null, (PointerIconCompat.TYPE_WAIT & 256) != 0 ? tm.defaultFontFamilyResolver : null, (PointerIconCompat.TYPE_WAIT & 512) != 0 ? false : false);
        TextPainterKt.m5770drawTextd8rzKo($this$label_u2dwu1nEvY, r, (250 & 2) != 0 ? Color.INSTANCE.m3876getUnspecified0d7_KjU() : 0L, (250 & 4) != 0 ? Offset.INSTANCE.m3615getZeroF1C5BW0() : OffsetKt.Offset(Offset.m3599getXimpl(center) - (IntSize.m6470getWidthimpl(r.getSize()) / 2), Offset.m3600getYimpl(center) - (IntSize.m6469getHeightimpl(r.getSize()) / 2)), (250 & 8) != 0 ? Float.NaN : 0.0f, (250 & 16) != 0 ? null : null, (250 & 32) != 0 ? null : null, (250 & 64) == 0 ? null : null, (250 & 128) != 0 ? DrawScope.INSTANCE.m4398getDefaultBlendMode0nO6VwU() : 0);
    }

    /* JADX INFO: renamed from: pill-ZZpsiFg, reason: not valid java name */
    private static final void m6681pillZZpsiFg(DrawScope $this$pill_u2dZZpsiFg, TextMeasurer tm, String text, long center, float sizePx, long bg, long fg, long border) throws Throwable {
        TextLayoutResult r = tm.m5762measurewNUYSr0(text, (PointerIconCompat.TYPE_WAIT & 2) != 0 ? TextStyle.INSTANCE.getDefault() : new TextStyle(fg, $this$pill_u2dZZpsiFg.mo376toSpkPz2Gy4(sizePx), FontWeight.INSTANCE.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), (PointerIconCompat.TYPE_WAIT & 4) != 0 ? TextOverflow.INSTANCE.m6238getClipgIe3tQ8() : 0, (PointerIconCompat.TYPE_WAIT & 8) != 0, (PointerIconCompat.TYPE_WAIT & 16) != 0 ? Integer.MAX_VALUE : 1, (PointerIconCompat.TYPE_WAIT & 32) != 0 ? ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null) : 0L, (PointerIconCompat.TYPE_WAIT & 64) != 0 ? tm.defaultLayoutDirection : null, (PointerIconCompat.TYPE_WAIT & 128) != 0 ? tm.defaultDensity : null, (PointerIconCompat.TYPE_WAIT & 256) != 0 ? tm.defaultFontFamilyResolver : null, (PointerIconCompat.TYPE_WAIT & 512) != 0 ? false : false);
        float w = IntSize.m6470getWidthimpl(r.getSize()) + (1.4f * sizePx);
        float h = IntSize.m6469getHeightimpl(r.getSize()) + (0.4f * sizePx);
        float f = 2;
        long tl = OffsetKt.Offset(Offset.m3599getXimpl(center) - (w / f), Offset.m3600getYimpl(center) - (h / f));
        float f2 = 3;
        DrawScope.m4392drawRoundRectuAw5IA$default($this$pill_u2dZZpsiFg, border, Offset.m3603minusMKHz9U(tl, OffsetKt.Offset(1.5f, 1.5f)), androidx.compose.ui.geometry.SizeKt.Size(w + f2, f2 + h), CornerRadiusKt.CornerRadius$default(h, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        DrawScope.m4392drawRoundRectuAw5IA$default($this$pill_u2dZZpsiFg, bg, tl, androidx.compose.ui.geometry.SizeKt.Size(w, h), CornerRadiusKt.CornerRadius$default(h, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        TextPainterKt.m5770drawTextd8rzKo($this$pill_u2dZZpsiFg, r, (250 & 2) != 0 ? Color.INSTANCE.m3876getUnspecified0d7_KjU() : 0L, (250 & 4) != 0 ? Offset.INSTANCE.m3615getZeroF1C5BW0() : OffsetKt.Offset(Offset.m3599getXimpl(center) - (IntSize.m6470getWidthimpl(r.getSize()) / 2), Offset.m3600getYimpl(center) - (IntSize.m6469getHeightimpl(r.getSize()) / 2)), (250 & 8) != 0 ? Float.NaN : 0.0f, (250 & 16) != 0 ? null : null, (250 & 32) != 0 ? null : null, (250 & 64) == 0 ? null : null, (250 & 128) != 0 ? DrawScope.INSTANCE.m4398getDefaultBlendMode0nO6VwU() : 0);
    }

    private static final void drawOcean(DrawScope $this$drawOcean, float t, boolean fallen) {
        List listListOf;
        Color[] colorArr = new Color[2];
        if (fallen) {
            colorArr[0] = Color.m3830boximpl(ColorKt.Color(4280948280L));
            colorArr[1] = Color.m3830boximpl(ColorKt.Color(4279372318L));
            listListOf = CollectionsKt.listOf((Object[]) colorArr);
        } else {
            colorArr[0] = Color.m3830boximpl(ColorKt.Color(4280053388L));
            colorArr[1] = Color.m3830boximpl(ColorKt.Color(4279056978L));
            listListOf = CollectionsKt.listOf((Object[]) colorArr);
        }
        List c = listListOf;
        DrawScope.m4389drawRectAsUm42w$default($this$drawOcean, Brush.Companion.m3797verticalGradient8A3gB4$default(Brush.INSTANCE, c, 0.0f, 0.0f, 0, 14, (Object) null), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        float u = Math.min(Size.m3668getWidthimpl($this$drawOcean.mo4396getSizeNHjbRc()), Size.m3665getHeightimpl($this$drawOcean.mo4396getSizeNHjbRc())) / 400.0f;
        long jM3877getWhite0d7_KjU = Color.INSTANCE.m3877getWhite0d7_KjU();
        long wave = Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU) : fallen ? 0.05f : 0.12f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU) : 0.0f);
        for (int j = 0; j < 40; j++) {
            float f = 6;
            float x = ((((j * 89) + (t * f)) % ((Size.m3668getWidthimpl($this$drawOcean.mo4396getSizeNHjbRc()) / u) + 40)) * u) - (20 * u);
            float y = ((j * 53) % RangesKt.coerceAtLeast((int) (Size.m3665getHeightimpl($this$drawOcean.mo4396getSizeNHjbRc()) / u), 1)) * u;
            DrawScope.m4375drawArcyD3GUKo$default($this$drawOcean, wave, 200.0f, 140.0f, false, OffsetKt.Offset(x, y), androidx.compose.ui.geometry.SizeKt.Size(14 * u, f * u), 0.0f, new Stroke(u * 1.2f, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        }
    }

    private static final void drawMeteors(DrawScope $this$drawMeteors, float t) {
        float u = Math.min(Size.m3668getWidthimpl($this$drawMeteors.mo4396getSizeNHjbRc()), Size.m3665getHeightimpl($this$drawMeteors.mo4396getSizeNHjbRc())) / 400.0f;
        DrawScope.m4390drawRectnJ9OG0$default($this$drawMeteors, ColorKt.Color(859834944), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
        for (int m = 0; m < 5; m++) {
            float ph = ((0.25f * t) + (m * 0.21f)) % 1.0f;
            long start = OffsetKt.Offset(Size.m3668getWidthimpl($this$drawMeteors.mo4396getSizeNHjbRc()) * ((m * 0.14f) + 0.5f), (-20) * u);
            long head = Offset.m3604plusMKHz9U(start, OffsetKt.Offset((-Size.m3668getWidthimpl($this$drawMeteors.mo4396getSizeNHjbRc())) * 0.5f * ph, Size.m3665getHeightimpl($this$drawMeteors.mo4396getSizeNHjbRc()) * 0.7f * ph));
            float f = 60;
            float f2 = -84;
            DrawScope.m4381drawLine1RTmtNc$default($this$drawMeteors, Brush.INSTANCE.m3801linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(Color.INSTANCE.m3875getTransparent0d7_KjU()), Color.m3830boximpl(ColorKt.Color(4294942784L))}), (8 & 2) != 0 ? Offset.INSTANCE.m3615getZeroF1C5BW0() : Offset.m3604plusMKHz9U(head, OffsetKt.Offset(f * u, f2 * u)), (8 & 4) != 0 ? Offset.INSTANCE.m3613getInfiniteF1C5BW0() : head, (8 & 8) != 0 ? TileMode.INSTANCE.m4213getClamp3opZhB0() : 0), Offset.m3604plusMKHz9U(head, OffsetKt.Offset(f * u, f2 * u)), head, 3 * u, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
            DrawScope.m4377drawCircleVaOC9Bg$default($this$drawMeteors, ColorKt.Color(4294959264L), u * 3.2f, head, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            long jColor = ColorKt.Color(4294933040L);
            DrawScope.m4377drawCircleVaOC9Bg$default($this$drawMeteors, Color.m3838copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor) : 0.5f, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor) : 0.0f), 6 * u, head, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        }
    }

    private static final long drawIsland$p(float $k, long o) {
        return OffsetKt.Offset(Offset.m3599getXimpl(o) * $k, Offset.m3600getYimpl(o) * $k);
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0e96  */
    /* JADX WARN: Code duplicated, block: B:222:0x0e9a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0ea5  */
    /* JADX WARN: Code duplicated, block: B:226:0x0ecc  */
    /* JADX WARN: Code duplicated, block: B:227:0x0ed6  */
    private static final void drawIsland(DrawScope $this$drawIsland, TextMeasurer tm, float k, float t, Era era, boolean fallen, float growth, Map<Squad, Float> map, List<AgentSummary> list, List<RobotLook> list2, String selected, List<Pair<Rect, AgentSummary>> list3, float ox, float oy, List<Relation> list4) throws Throwable {
        String str;
        boolean z;
        Squad squad;
        long pos;
        int side;
        BotMode mode;
        boolean faceRight;
        int rest;
        float s;
        Object element$iv;
        String it;
        Object answer$iv$iv$iv;
        long jOffset;
        long color;
        long light;
        int i;
        Object obj;
        float f;
        int e = era.ordinal();
        long center = OffsetKt.Offset(200.0f, 186.0f);
        long islet = regionOf(Squad.DEEPSEEK);
        float f2 = 34;
        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(4285422152L), f2 * k, drawIsland$p(k, Offset.m3604plusMKHz9U(islet, OffsetKt.Offset(0.0f, 5.0f))), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(fallen ? 4287396464L : 4293317539L), 33 * k, drawIsland$p(k, islet), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(fallen ? 4284175712L : 4286169186L), 29 * k, drawIsland$p(k, islet), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        DrawScope.m4386drawPathLG529CI$default($this$drawIsland, m6678islandPathULxng0E(Offset.m3604plusMKHz9U(center, OffsetKt.Offset(0.0f, 8.0f)), 186.0f, 166.0f, k, 1.0f), ColorKt.Color(4285422152L), 0.0f, null, null, 0, 60, null);
        DrawScope.m4386drawPathLG529CI$default($this$drawIsland, m6678islandPathULxng0E(center, 186.0f, 166.0f, k, 1.0f), ColorKt.Color(fallen ? 4287396464L : 4293317539L), 0.0f, null, null, 0, 60, null);
        List grass = fallen ? CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(ColorKt.Color(4284373096L)), Color.m3830boximpl(ColorKt.Color(4282333768L))}) : e == 4 ? CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(ColorKt.Color(4288405630L)), Color.m3830boximpl(ColorKt.Color(4283807850L))}) : CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(ColorKt.Color(4287351646L)), Color.m3830boximpl(ColorKt.Color(4283341381L))});
        DrawScope.m4385drawPathGBMwjPU$default($this$drawIsland, m6678islandPathULxng0E(center, 186.0f, 166.0f, k, 0.94f), Brush.INSTANCE.m3803radialGradientP_VxKs((List<Color>) grass, (8 & 2) != 0 ? Offset.INSTANCE.m3614getUnspecifiedF1C5BW0() : drawIsland$p(k, center), (8 & 4) != 0 ? Float.POSITIVE_INFINITY : 190 * k, (8 & 8) != 0 ? TileMode.INSTANCE.m4213getClamp3opZhB0() : 0), 0.0f, null, null, 0, 60, null);
        Map<Squad, Offset> map2 = REGION;
        int $i$f$forEach = 0;
        for (Map.Entry<Squad, Offset> entry : map2.entrySet()) {
            Squad squad2 = entry.getKey();
            long islet2 = islet;
            long c = entry.getValue().getPackedValue();
            if (squad2 != Squad.FREE) {
                if (fallen) {
                    light = Color.INSTANCE.m3870getGray0d7_KjU();
                    i = 14;
                    obj = null;
                    f = 0.25f;
                } else {
                    light = squad2.getLight();
                    i = 14;
                    obj = null;
                    f = 0.45f;
                }
                long tint = Color.m3838copywmQWz5c(light, (14 & 1) != 0 ? Color.m3842getAlphaimpl(light) : f, (14 & 2) != 0 ? Color.m3846getRedimpl(light) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(light) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(light) : 0.0f);
                long r = squad2 == Squad.DEEPSEEK ? androidx.compose.ui.geometry.SizeKt.Size(52.0f, 44.0f) : androidx.compose.ui.geometry.SizeKt.Size(150.0f, 118.0f);
                float f3 = 2;
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawIsland, tint, drawIsland$p(k, Offset.m3603minusMKHz9U(c, OffsetKt.Offset(Size.m3668getWidthimpl(r) / f3, Size.m3665getHeightimpl(r) / f3))), androidx.compose.ui.geometry.SizeKt.Size(Size.m3668getWidthimpl(r) * k, Size.m3665getHeightimpl(r) * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            } else {
                map2 = map2;
            }
            $i$f$forEach = $i$f$forEach;
            islet = islet2;
            map2 = map2;
        }
        long islet3 = islet;
        Iterable<Triple> $this$forEach$iv = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Float.valueOf(200.0f), Float.valueOf(70.0f), Float.valueOf(34.0f)), new Triple(Float.valueOf(170.0f), Float.valueOf(78.0f), Float.valueOf(22.0f)), new Triple(Float.valueOf(232.0f), Float.valueOf(80.0f), Float.valueOf(24.0f)), new Triple(Float.valueOf(30.0f), Float.valueOf(190.0f), Float.valueOf(18.0f)), new Triple(Float.valueOf(372.0f), Float.valueOf(190.0f), Float.valueOf(18.0f))});
        for (Triple triple : $this$forEach$iv) {
            float x = ((Number) triple.component1()).floatValue();
            float y = ((Number) triple.component2()).floatValue();
            float h = ((Number) triple.component3()).floatValue();
            Path $this$drawIsland_u24lambda_u2435_u24lambda_u2433 = AndroidPath_androidKt.Path();
            $this$drawIsland_u24lambda_u2435_u24lambda_u2433.moveTo((x - h) * k, y * k);
            $this$drawIsland_u24lambda_u2435_u24lambda_u2433.lineTo(x * k, (y - (1.3f * h)) * k);
            $this$drawIsland_u24lambda_u2435_u24lambda_u2433.lineTo((x + h) * k, y * k);
            $this$drawIsland_u24lambda_u2435_u24lambda_u2433.close();
            DrawScope.m4386drawPathLG529CI$default($this$drawIsland, $this$drawIsland_u24lambda_u2435_u24lambda_u2433, ColorKt.Color(fallen ? 4283254354L : 4287531654L), 0.0f, null, null, 0, 60, null);
            Path $this$drawIsland_u24lambda_u2435_u24lambda_u2434 = AndroidPath_androidKt.Path();
            $this$drawIsland_u24lambda_u2435_u24lambda_u2434.moveTo((x - (0.3f * h)) * k, (y - (0.9f * h)) * k);
            $this$drawIsland_u24lambda_u2435_u24lambda_u2434.lineTo(x * k, (y - (1.3f * h)) * k);
            $this$drawIsland_u24lambda_u2435_u24lambda_u2434.lineTo((x + (0.3f * h)) * k, (y - (0.9f * h)) * k);
            $this$drawIsland_u24lambda_u2435_u24lambda_u2434.close();
            DrawScope.m4386drawPathLG529CI$default($this$drawIsland, $this$drawIsland_u24lambda_u2435_u24lambda_u2434, fallen ? ColorKt.Color(4285161584L) : Color.INSTANCE.m3877getWhite0d7_KjU(), 0.0f, null, null, 0, 60, null);
        }
        long road = ColorKt.Color(fallen ? 4285161584L : e >= 2 ? 4291806900L : 4291340148L);
        Iterable<Squad> $this$forEach$iv2 = CollectionsKt.listOf((Object[]) new Squad[]{Squad.GPT, Squad.CLAUDE, Squad.GROK, Squad.LOCAL});
        for (Squad s2 : $this$forEach$iv2) {
            DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, road, drawIsland$p(k, PLAZA), drawIsland$p(k, regionOf(s2)), (e >= 3 ? 7.0f : 5.0f) * k, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        }
        long water = ColorKt.Color(fallen ? 4283056224L : 4283413480L);
        DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, water, drawIsland$p(k, Offset.m3604plusMKHz9U(PLAZA, OffsetKt.Offset(0.0f, 20.0f))), drawIsland$p(k, OffsetKt.Offset(200.0f, 344.0f)), 9 * k, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        for (int j = 0; j < 6; j++) {
            float f4 = ((0.3f * t) + (j / 6.0f)) % 1.0f;
            long jM3877getWhite0d7_KjU = Color.INSTANCE.m3877getWhite0d7_KjU();
            DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU) : 0.0f), drawIsland$p(k, OffsetKt.Offset(200.0f, (130.0f * f4) + 210.0f)), drawIsland$p(k, OffsetKt.Offset(200.0f, (130.0f * f4) + 216.0f)), 2 * k, 0, null, 0.0f, null, 0, 496, null);
        }
        Brush.Companion companion = Brush.INSTANCE;
        long jM3877getWhite0d7_KjU2 = Color.INSTANCE.m3877getWhite0d7_KjU();
        float f5 = 10;
        float f6 = 28;
        DrawScope.m4389drawRectAsUm42w$default($this$drawIsland, Brush.Companion.m3797verticalGradient8A3gB4$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(water), Color.m3830boximpl(Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU2) : 0.7f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU2) : 0.0f))}), Offset.m3600getYimpl(drawIsland$p(k, OffsetKt.Offset(0.0f, 344.0f))), Offset.m3600getYimpl(drawIsland$p(k, OffsetKt.Offset(0.0f, 372.0f))), 0, 8, (Object) null), drawIsland$p(k, OffsetKt.Offset(195.0f, 344.0f)), androidx.compose.ui.geometry.SizeKt.Size(f5 * k, f6 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        if (!fallen) {
            for (int j2 = 0; j2 < 4; j2++) {
                long jM3877getWhite0d7_KjU3 = Color.INSTANCE.m3877getWhite0d7_KjU();
                float f7 = 2;
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU3) : 0.6f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU3) : 0.0f), (f7 + (Math.abs((float) Math.sin((t * 3) + j2)) * f7)) * k, drawIsland$p(k, OffsetKt.Offset((j2 * 4.0f) + 194.0f, 372.0f)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
        }
        float f8 = 4;
        DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, ColorKt.Color(fallen ? 4284238400L : 4287458915L), drawIsland$p(k, OffsetKt.Offset(312.0f, 318.0f)), drawIsland$p(k, Offset.m3604plusMKHz9U(islet3, OffsetKt.Offset(-18.0f, -16.0f))), f8 * k, 0, null, 0.0f, null, 0, 496, null);
        Iterable trees = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(40, 150), TuplesKt.to(60, 90), TuplesKt.to(150, 60), TuplesKt.to(250, 58), TuplesKt.to(340, 88), TuplesKt.to(360, 150), TuplesKt.to(50, Integer.valueOf(AnimationConstants.DefaultDurationMillis)), TuplesKt.to(140, 330), TuplesKt.to(260, 330), TuplesKt.to(350, Integer.valueOf(AnimationConstants.DefaultDurationMillis)), TuplesKt.to(160, 130), TuplesKt.to(240, 130), TuplesKt.to(155, 250), TuplesKt.to(248, 250), TuplesKt.to(30, 230), TuplesKt.to(370, 232), TuplesKt.to(Integer.valueOf(MenuKt.InTransitionDuration), 190), TuplesKt.to(280, 192)});
        Iterable $this$forEachIndexed$iv = trees;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) item$iv;
            long c2 = drawIsland$p(k, OffsetKt.Offset(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue()));
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            long center2 = center;
            float f9 = 2;
            DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, ColorKt.Color(4285353025L), c2, Offset.m3604plusMKHz9U(c2, OffsetKt.Offset(0.0f, 6 * k)), f9 * k, 0, null, 0.0f, null, 0, 496, null);
            if (fallen) {
                float f10 = -4;
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, ColorKt.Color(4285353025L), c2, Offset.m3604plusMKHz9U(c2, OffsetKt.Offset(f10 * k, (-5) * k)), k * 1.2f, 0, null, 0.0f, null, 0, 496, null);
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, ColorKt.Color(4285353025L), c2, Offset.m3604plusMKHz9U(c2, OffsetKt.Offset(f8 * k, f10 * k)), k * 1.2f, 0, null, 0.0f, null, 0, 496, null);
            } else {
                long leaf = ColorKt.Color((e == 4 && index$iv % 3 == 0) ? 4294223560L : index$iv % 2 == 0 ? 4281302330L : 4282160198L);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, leaf, 7 * k, Offset.m3603minusMKHz9U(c2, OffsetKt.Offset(0.0f, f9 * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.m3891lerpjxsXWHM(leaf, Color.INSTANCE.m3877getWhite0d7_KjU(), 0.2f), k * 3.5f, Offset.m3603minusMKHz9U(c2, OffsetKt.Offset(f9 * k, f8 * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
            index$iv = index$iv2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            center = center2;
        }
        int $i$f$forEachIndexed = 1077936128;
        if ((1 <= e && e < 4) && !fallen) {
            Iterable $this$forEachIndexed$iv3 = CollectionsKt.listOf((Object[]) new Offset[]{Offset.m3588boximpl(OffsetKt.Offset(40.0f, 120.0f)), Offset.m3588boximpl(OffsetKt.Offset(318.0f, 300.0f))});
            int $i$f$forEachIndexed2 = 0;
            int i2 = 0;
            for (Object item$iv2 : $this$forEachIndexed$iv3) {
                int index$iv3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                long f11 = ((Offset) item$iv2).getPackedValue();
                DrawScope.m4390drawRectnJ9OG0$default($this$drawIsland, ColorKt.Color(4287458876L), drawIsland$p(k, f11), androidx.compose.ui.geometry.SizeKt.Size(26 * k, 18 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                int r2 = 0;
                while (r2 < 4) {
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, ColorKt.Color(4288466021L), drawIsland$p(k, Offset.m3604plusMKHz9U(f11, OffsetKt.Offset(2.0f, (r2 * 4.0f) + $i$f$forEachIndexed))), drawIsland$p(k, Offset.m3604plusMKHz9U(f11, OffsetKt.Offset(24.0f, (r2 * 4.0f) + 3.0f))), k * 1.6f, 0, null, 0.0f, null, 0, 496, null);
                    r2++;
                    $i$f$forEachIndexed = 1077936128;
                }
                int sh = 0;
                while (sh < 2) {
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, Color.INSTANCE.m3877getWhite0d7_KjU(), k * 2.4f, drawIsland$p(k, Offset.m3604plusMKHz9U(f11, OffsetKt.Offset((sh * 6.0f) + 32.0f, (((float) Math.sin((2 * t) + sh + i2)) * 1.5f) + 6.0f))), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    sh++;
                    $i$f$forEachIndexed2 = $i$f$forEachIndexed2;
                    $this$forEachIndexed$iv3 = $this$forEachIndexed$iv3;
                    i2 = i2;
                }
                i2 = index$iv3;
                $i$f$forEachIndexed = 1077936128;
            }
        }
        if (e >= 3 && !fallen) {
            long rail = ColorKt.Color(e == 3 ? 4284301367L : 4293457151L);
            DrawScope.m4384drawOvalnJ9OG0$default($this$drawIsland, rail, drawIsland$p(k, Offset.m3603minusMKHz9U(PLAZA, OffsetKt.Offset(52.0f, 34.0f))), androidx.compose.ui.geometry.SizeKt.Size(LocationRequestCompat.QUALITY_LOW_POWER * k, 68 * k), 0.0f, new Stroke(k * 2.4f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
            int car = 0;
            while (car < 3) {
                float a = (0.5f * t) - (car * 0.22f);
                long c3 = drawIsland$p(k, Offset.m3604plusMKHz9U(PLAZA, OffsetKt.Offset(52 * ((float) Math.cos(a)), ((float) Math.sin(a)) * f2)));
                DrawScope.m4392drawRoundRectuAw5IA$default($this$drawIsland, ColorKt.Color(e == 3 ? car == 0 ? 4280693304L : 4287445803L : 4294967295L), Offset.m3603minusMKHz9U(c3, OffsetKt.Offset(f8 * k, 2.5f * k)), androidx.compose.ui.geometry.SizeKt.Size(8 * k, 5 * k), CornerRadiusKt.CornerRadius$default(k * 1.5f, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
                car++;
            }
            if (e == 3) {
                float x2 = ((t * 8) % 460) - 30;
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawIsland, ColorKt.Color(4291404395L), drawIsland$p(k, OffsetKt.Offset(x2, 30.0f)), androidx.compose.ui.geometry.SizeKt.Size(36 * k, 12 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4390drawRectnJ9OG0$default($this$drawIsland, ColorKt.Color(4284301367L), drawIsland$p(k, OffsetKt.Offset(13 + x2, 41.0f)), androidx.compose.ui.geometry.SizeKt.Size(f5 * k, f8 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
        }
        if (e == 4 && !fallen) {
            int $i$f$forEachIndexed3 = 0;
            int index$iv4 = 0;
            for (Iterator it2 = CollectionsKt.listOf((Object[]) new Offset[]{Offset.m3588boximpl(OffsetKt.Offset(40.0f, 40.0f)), Offset.m3588boximpl(OffsetKt.Offset(360.0f, 44.0f))}).iterator(); it2.hasNext(); it2 = it2) {
                Object item$iv3 = it2.next();
                int index$iv5 = index$iv4 + 1;
                if (index$iv4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                long f12 = ((Offset) item$iv3).getPackedValue();
                long c4 = drawIsland$p(k, Offset.m3604plusMKHz9U(f12, OffsetKt.Offset(0.0f, ((float) Math.sin(t + index$iv4)) * 3)));
                float f13 = 14;
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawIsland, ColorKt.Color(4285422152L), Offset.m3603minusMKHz9U(c4, OffsetKt.Offset(f13 * k, 2 * k)), androidx.compose.ui.geometry.SizeKt.Size(f6 * k, 12 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                float f14 = 5;
                float f15 = 8;
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawIsland, ColorKt.Color(4288405630L), Offset.m3603minusMKHz9U(c4, OffsetKt.Offset(f13 * k, f14 * k)), androidx.compose.ui.geometry.SizeKt.Size(f6 * k, f15 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(4294223560L), f14 * k, Offset.m3603minusMKHz9U(c4, OffsetKt.Offset(f8 * k, f15 * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                long jColor = ColorKt.Color(4286571519L);
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, Color.m3838copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor) : 0.6f, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor) : 0.0f), Offset.m3604plusMKHz9U(c4, OffsetKt.Offset(0.0f, f5 * k)), Offset.m3604plusMKHz9U(c4, OffsetKt.Offset(0.0f, 22 * k)), k * 1.5f, 0, null, 0.0f, null, 0, 496, null);
                index$iv4 = index$iv5;
                $i$f$forEachIndexed3 = $i$f$forEachIndexed3;
            }
        }
        List<AgentSummary> list5 = list;
        List<AgentSummary> $this$map$iv = list5;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AgentSummary it3 = (AgentSummary) item$iv$iv;
            destination$iv$iv.add(RobotsKt.squadOf(it3.getProfile(), it3.getName()));
        }
        Set present = CollectionsKt.toSet((List) destination$iv$iv);
        HashMap builtBy = new HashMap();
        Iterable $this$filter$iv = REGION.keySet();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Squad it4 = (Squad) element$iv$iv;
            Iterable $this$filter$iv2 = $this$filter$iv;
            if (it4 != Squad.FREE) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        int $i$f$forEach2 = 0;
        Iterator it5 = ((List) destination$iv$iv2).iterator();
        while (it5.hasNext()) {
            Squad squad3 = (Squad) it5.next();
            Map<Squad, Float> map3 = map;
            Float f16 = map3.get(squad3);
            float share = f16 != null ? f16.floatValue() : 0.0f;
            List<Offset> list6 = squad3 == Squad.DEEPSEEK ? ISLET_SLOTS : BUILD_SLOTS;
            Squad squad4 = null;
            int count = (share > 0.0f || present.contains(squad3)) ? RangesKt.coerceIn(MathKt.roundToInt((list6.size() - 1) * share * 1.6f) + 1, 1, list6.size() - 1) : 0;
            builtBy.put(squad3, Integer.valueOf(count));
            int j3 = 0;
            while (j3 < count) {
                int count2 = count;
                float f17 = f8;
                float f18 = f5;
                List<Offset> list7 = list6;
                long at = Offset.m3604plusMKHz9U(regionOf(squad3), list6.get(j3).getPackedValue());
                m6675drawBuilding60JtlcE($this$drawIsland, drawIsland$p(k, at), k * (squad3 == Squad.DEEPSEEK ? 0.8f : 1.0f), e, squad3, t + j3, fallen);
                j3++;
                map3 = map3;
                list6 = list7;
                squad3 = squad3;
                f8 = f17;
                count = count2;
                $i$f$forEach2 = $i$f$forEach2;
                f5 = f18;
                squad4 = squad4;
                it5 = it5;
            }
            $i$f$forEach2 = $i$f$forEach2;
            it5 = it5;
        }
        float f19 = f8;
        float f20 = f5;
        float f21 = 0.0f;
        if (!fallen) {
            List<Relation> $this$forEach$iv3 = list4;
            for (Relation it6 : $this$forEach$iv3) {
                drawRelation($this$drawIsland, tm, it6, k, e, t, list);
            }
        }
        m6677drawPlazaSu4bsnU($this$drawIsland, tm, drawIsland$p(k, PLAZA), k, e, t, fallen, growth);
        Map<Squad, Offset> map4 = REGION;
        int $i$f$forEach3 = 0;
        for (Map.Entry<Squad, Offset> entry2 : map4.entrySet()) {
            Squad squad5 = entry2.getKey();
            long c5 = entry2.getValue().getPackedValue();
            if (squad5 == Squad.FREE) {
                map4 = map4;
                $i$f$forEach3 = $i$f$forEach3;
            } else if (squad5 != Squad.DEEPSEEK || present.contains(squad5)) {
                if (squad5 == Squad.DEEPSEEK) {
                    jOffset = OffsetKt.Offset(f21, -30.0f);
                } else {
                    jOffset = OffsetKt.Offset(f21, -50.0f);
                }
                long at2 = Offset.m3604plusMKHz9U(c5, jOffset);
                String upperCase = squad5.getLabel().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                long jDrawIsland$p = drawIsland$p(k, at2);
                float f22 = k * 8.5f;
                if (fallen) {
                    color = ColorKt.Color(4284109410L);
                } else {
                    color = squad5.getColor();
                }
                m6681pillZZpsiFg($this$drawIsland, tm, upperCase, jDrawIsland$p, f22, color, Color.INSTANCE.m3877getWhite0d7_KjU(), ColorKt.Color(4280032284L));
            } else {
                Float f23 = map.get(squad5);
                if ((f23 != null ? f23.floatValue() : f21) > f21) {
                    if (squad5 == Squad.DEEPSEEK) {
                        jOffset = OffsetKt.Offset(f21, -30.0f);
                    } else {
                        jOffset = OffsetKt.Offset(f21, -50.0f);
                    }
                    long at3 = Offset.m3604plusMKHz9U(c5, jOffset);
                    String upperCase2 = squad5.getLabel().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    long jDrawIsland$p2 = drawIsland$p(k, at3);
                    float f24 = k * 8.5f;
                    if (fallen) {
                        color = ColorKt.Color(4284109410L);
                    } else {
                        color = squad5.getColor();
                    }
                    m6681pillZZpsiFg($this$drawIsland, tm, upperCase2, jDrawIsland$p2, f24, color, Color.INSTANCE.m3877getWhite0d7_KjU(), ColorKt.Color(4280032284L));
                } else {
                    map4 = map4;
                    $i$f$forEach3 = $i$f$forEach3;
                }
            }
            map4 = map4;
            $i$f$forEach3 = $i$f$forEach3;
            f21 = 0.0f;
        }
        if (!fallen) {
            int folk = (e * 5) + 6;
            List squads = CollectionsKt.listOf((Object[]) new Squad[]{Squad.GPT, Squad.CLAUDE, Squad.GROK, Squad.LOCAL});
            int v = 0;
            while (v < folk) {
                Squad s3 = (Squad) squads.get(v % 4);
                float f25 = (((float) Math.sin(((((v % 5) * 0.03f) + 0.15f) * t) + (v * 1.7f))) * 0.42f) + 0.5f;
                int folk2 = folk;
                long pos2 = drawIsland$p(k, Offset.m3604plusMKHz9U(Offset.m3604plusMKHz9U(PLAZA, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(regionOf(s3), PLAZA), f25)), OffsetKt.Offset(((v * 7) % 9) - 4.0f, ((v * 5) % 7) - 3.0f)));
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, s3.getColor(), k * 1.8f, pos2, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(4294035360L), k * 1.2f, Offset.m3603minusMKHz9U(pos2, OffsetKt.Offset(0.0f, 2.4f * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                v++;
                folk = folk2;
                squads = squads;
            }
        }
        Iterable $this$groupBy$iv = CollectionsKt.getIndices(list5);
        Map destination$iv$iv3 = new LinkedHashMap();
        for (Integer num : $this$groupBy$iv) {
            int it7 = num.intValue();
            Squad squad6 = list2.get(it7).getSquad();
            Object value$iv$iv$iv = destination$iv$iv3.get(squad6);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv3.put(squad6, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            list$iv$iv.add(num);
            $this$groupBy$iv = $this$groupBy$iv;
        }
        Map bySquad = destination$iv$iv3;
        float s4 = k * 0.5f;
        List workingSpots = new ArrayList();
        Pair pair2 = null;
        Iterable $this$filter$iv3 = CollectionsKt.getIndices(list5);
        Collection destination$iv$iv4 = new ArrayList();
        Iterator<Integer> it8 = $this$filter$iv3.iterator();
        while (true) {
            Set present2 = present;
            str = "working";
            if (!it8.hasNext()) {
                break;
            }
            Pair pair3 = pair2;
            Integer next = it8.next();
            Iterable $this$filter$iv4 = $this$filter$iv3;
            int it9 = next.intValue();
            if (Intrinsics.areEqual(list5.get(it9).getStatus(), "working")) {
                destination$iv$iv4.add(next);
            }
            pair2 = pair3;
            present = present2;
            $this$filter$iv3 = $this$filter$iv4;
        }
        Pair pair4 = pair2;
        List w = (List) destination$iv$iv4;
        int speakIdx = w.isEmpty() ? -1 : ((Number) w.get(((int) (t / 3.5f)) % w.size())).intValue();
        for (Map.Entry element$iv2 : bySquad.entrySet()) {
            Squad squad7 = (Squad) element$iv2.getKey();
            Iterable idxs = (List) element$iv2.getValue();
            Integer num2 = (Integer) builtBy.get(squad7);
            long site = siteOf(squad7, num2 != null ? num2.intValue() : 0);
            Iterable $this$any$iv = idxs;
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it10 = $this$any$iv.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        z = false;
                        break;
                    }
                    Iterable $this$any$iv2 = $this$any$iv;
                    int it11 = ((Number) it10.next()).intValue();
                    if (Intrinsics.areEqual(list5.get(it11).getStatus(), str)) {
                        z = true;
                        break;
                    }
                    $this$any$iv = $this$any$iv2;
                }
            }
            boolean anyWorking = z;
            if (anyWorking && !fallen) {
                m6676drawConstruction1hIXUjU($this$drawIsland, tm, drawIsland$p(k, site), k, growth, t);
            }
            int w2 = 0;
            int rest2 = 0;
            Iterable $this$forEach$iv4 = idxs;
            int $i$f$forEach4 = 0;
            Iterator it12 = $this$forEach$iv4.iterator();
            while (it12.hasNext()) {
                int i3 = ((Number) it12.next()).intValue();
                Iterable $this$forEach$iv5 = $this$forEach$iv4;
                AgentSummary a2 = list5.get(i3);
                int $i$f$forEach5 = $i$f$forEach4;
                if (Intrinsics.areEqual(a2.getStatus(), str)) {
                    int side2 = w2 % 2 == 0 ? -1 : 1;
                    pos = Offset.m3604plusMKHz9U(site, OffsetKt.Offset(side2 * (((w2 / 2) * 10.0f) + 16.0f), ((w2 / 2) * 6.0f) + 4.0f));
                    boolean faceRight2 = side2 < 0;
                    BotMode mode2 = BotMode.Work;
                    side = rest2;
                    mode = mode2;
                    faceRight = faceRight2;
                    rest = w2 + 1;
                    squad = squad7;
                } else {
                    long slot = BOT_SLOTS.get(rest2 % BOT_SLOTS.size()).getPackedValue();
                    long site2 = regionOf(squad7);
                    int w3 = w2;
                    squad = squad7;
                    if (squad == Squad.DEEPSEEK) {
                        slot = Offset.m3606timestuRUvjQ(slot, 0.35f);
                    }
                    pos = Offset.m3604plusMKHz9U(Offset.m3604plusMKHz9U(site2, slot), OffsetKt.Offset(0.0f, 16.0f));
                    BotMode mode3 = Intrinsics.areEqual(a2.getStatus(), "idle") ? BotMode.Sleep : BotMode.Off;
                    side = rest2 + 1;
                    mode = mode3;
                    faceRight = true;
                    rest = w3;
                }
                squad7 = squad;
                int i4 = rest;
                long px = drawIsland$p(k, pos);
                int rest3 = side;
                if (Intrinsics.areEqual(a2.getId(), selected)) {
                    float pr = (t * 1.5f) % 1.0f;
                    long jColor2 = ColorKt.Color(4294961979L);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, Color.m3838copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor2) : 1 - pr, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor2) : 0.0f), (6 + (pr * f20)) * k, px, 0.0f, new Stroke(k * 1.5f, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                    Path $this$drawIsland_u24lambda_u2452_u24lambda_u2451_u24lambda_u2449 = AndroidPath_androidKt.Path();
                    float y2 = Offset.m3600getYimpl(px) - ((26 + (Math.abs((float) Math.sin(t * f19)) * 3)) * k);
                    $this$drawIsland_u24lambda_u2452_u24lambda_u2451_u24lambda_u2449.moveTo(Offset.m3599getXimpl(px) - (f19 * k), y2);
                    $this$drawIsland_u24lambda_u2452_u24lambda_u2451_u24lambda_u2449.lineTo(Offset.m3599getXimpl(px) + (f19 * k), y2);
                    $this$drawIsland_u24lambda_u2452_u24lambda_u2451_u24lambda_u2449.lineTo(Offset.m3599getXimpl(px), (5 * k) + y2);
                    $this$drawIsland_u24lambda_u2452_u24lambda_u2451_u24lambda_u2449.close();
                    DrawScope.m4386drawPathLG529CI$default($this$drawIsland, $this$drawIsland_u24lambda_u2452_u24lambda_u2451_u24lambda_u2449, ColorKt.Color(4294961979L), 0.0f, null, null, 0, 60, null);
                }
                long jM3866getBlack0d7_KjU = Color.INSTANCE.m3866getBlack0d7_KjU();
                float f26 = 3;
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawIsland, Color.m3838copywmQWz5c(jM3866getBlack0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3866getBlack0d7_KjU) : 0.2f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3866getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3866getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3866getBlack0d7_KjU) : 0.0f), Offset.m3603minusMKHz9U(px, OffsetKt.Offset(7 * k, k * 1.5f)), androidx.compose.ui.geometry.SizeKt.Size(14 * k, f26 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                RobotsKt.drawRobot($this$drawIsland, Offset.m3599getXimpl(px), Offset.m3600getYimpl(px), s4, list2.get(i3), mode, t + (i3 * 0.37f), faceRight, a2.getStatus());
                if (!Intrinsics.areEqual(a2.getStatus(), "idle") || fallen) {
                    s = s4;
                } else {
                    float by = Offset.m3600getYimpl(px) - ((25 + (Math.abs((float) Math.sin(t * 3.0f)) * 2)) * k);
                    float f27 = 6;
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(4294951175L), k * 4.5f, OffsetKt.Offset(Offset.m3599getXimpl(px) + (f27 * k), by), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    m6679labelwu1nEvY($this$drawIsland, tm, "!", OffsetKt.Offset(Offset.m3599getXimpl(px) + (f27 * k), by), k * 6.5f, ColorKt.Color(4282263331L), true);
                    int z2 = 0;
                    while (z2 < 2) {
                        float ph = ((0.4f * t) + (z2 / 2.0f)) % 1.0f;
                        float s5 = s4;
                        float s6 = 12;
                        long jM3877getWhite0d7_KjU4 = Color.INSTANCE.m3877getWhite0d7_KjU();
                        m6679labelwu1nEvY($this$drawIsland, tm, "z", OffsetKt.Offset((Offset.m3599getXimpl(px) - (f27 * k)) - ((ph * f27) * k), Offset.m3600getYimpl(px) - ((18 + (s6 * ph)) * k)), (f19 + (ph * f26)) * k, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU4, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU4) : 1 - ph, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU4) : 0.0f), true);
                        z2++;
                        by = by;
                        s4 = s5;
                    }
                    s = s4;
                }
                m6679labelwu1nEvY($this$drawIsland, tm, a2.getName().length() > 11 ? StringsKt.take(a2.getName(), 10) + "…" : a2.getName(), Offset.m3604plusMKHz9U(px, OffsetKt.Offset(0.0f, 5 * k)), k * 5.5f, Color.INSTANCE.m3877getWhite0d7_KjU(), true);
                String str2 = str;
                if (Intrinsics.areEqual(a2.getStatus(), str2)) {
                    workingSpots.add(Offset.m3588boximpl(px));
                }
                if (i3 == speakIdx) {
                    Offset offsetM3588boximpl = Offset.m3588boximpl(px);
                    List<String> listLines = StringsKt.lines(a2.getPreview());
                    ListIterator<String> listIterator = listLines.listIterator(listLines.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            element$iv = null;
                            break;
                        } else {
                            element$iv = listIterator.previous();
                            it = (String) element$iv;
                        }
                    } while (StringsKt.isBlank(it));
                    String str3 = (String) element$iv;
                    String string = str3 != null ? StringsKt.trim((CharSequence) str3).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    pair4 = TuplesKt.to(offsetM3588boximpl, string);
                }
                float f28 = 12;
                list3.add(TuplesKt.to(new Rect((Offset.m3599getXimpl(px) - (f28 * k)) + ox, (Offset.m3600getYimpl(px) - (24 * k)) + oy, Offset.m3599getXimpl(px) + (f28 * k) + ox, Offset.m3600getYimpl(px) + (8 * k) + oy), a2));
                list2 = list2;
                str = str2;
                s4 = s;
                $this$forEach$iv4 = $this$forEach$iv5;
                $i$f$forEach4 = $i$f$forEach5;
                it12 = it12;
                site = site;
                w2 = i4;
                rest2 = rest3;
                list5 = list;
            }
            speakIdx = speakIdx;
            e = e;
            builtBy = builtBy;
            bySquad = bySquad;
            list5 = list;
        }
        if (workingSpots.size() >= 2 && !fallen) {
            long top = drawIsland$p(k, Offset.m3603minusMKHz9U(PLAZA, OffsetKt.Offset(0.0f, 30.0f)));
            List $this$forEachIndexed$iv4 = workingSpots;
            int $i$f$forEachIndexed4 = 0;
            int index$iv6 = 0;
            Iterator it13 = $this$forEachIndexed$iv4.iterator();
            while (it13.hasNext()) {
                Object item$iv4 = it13.next();
                int index$iv7 = index$iv6 + 1;
                if (index$iv6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv5 = $this$forEachIndexed$iv4;
                long tip = Offset.m3603minusMKHz9U(((Offset) item$iv4).getPackedValue(), OffsetKt.Offset(0.0f, 20 * k));
                long jColor3 = ColorKt.Color(4294964637L);
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawIsland, Color.m3838copywmQWz5c(jColor3, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor3) : (((float) Math.sin((3 * t) + index$iv6)) * 0.2f) + 0.25f, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor3) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor3) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor3) : 0.0f), tip, top, k * 1.2f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                float f29 = ((0.6f * t) + (index$iv6 * 0.29f)) % 1.0f;
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawIsland, ColorKt.Color(4294964637L), k * 1.6f, Offset.m3604plusMKHz9U(tip, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(top, tip), f29)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                index$iv6 = index$iv7;
                it13 = it13;
                $this$forEachIndexed$iv4 = $this$forEachIndexed$iv5;
                $i$f$forEachIndexed4 = $i$f$forEachIndexed4;
            }
        }
        if (pair4 != null) {
            long pt = ((Offset) pair4.component1()).getPackedValue();
            String text = (String) pair4.component2();
            if (!StringsKt.isBlank(text) && !fallen) {
                m6674bubbleFgt4K4Q($this$drawIsland, tm, text, Offset.m3603minusMKHz9U(pt, OffsetKt.Offset(0.0f, 22 * k)), k);
            }
            Unit unit = Unit.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: bubble-Fgt4K4Q, reason: not valid java name */
    private static final void m6674bubbleFgt4K4Q(DrawScope $this$bubble_u2dFgt4K4Q, TextMeasurer tm, String raw, long tail, float k) throws Throwable {
        String text;
        if (raw.length() > 26) {
            text = StringsKt.take(raw, 25) + "…";
        } else {
            text = raw;
        }
        TextLayoutResult r = tm.m5762measurewNUYSr0(text, (PointerIconCompat.TYPE_WAIT & 2) != 0 ? TextStyle.INSTANCE.getDefault() : new TextStyle(ColorKt.Color(4280693304L), $this$bubble_u2dFgt4K4Q.mo376toSpkPz2Gy4(6.5f * k), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null), (PointerIconCompat.TYPE_WAIT & 4) != 0 ? TextOverflow.INSTANCE.m6238getClipgIe3tQ8() : 0, (PointerIconCompat.TYPE_WAIT & 8) != 0, (PointerIconCompat.TYPE_WAIT & 16) != 0 ? Integer.MAX_VALUE : 1, (PointerIconCompat.TYPE_WAIT & 32) != 0 ? ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null) : 0L, (PointerIconCompat.TYPE_WAIT & 64) != 0 ? tm.defaultLayoutDirection : null, (PointerIconCompat.TYPE_WAIT & 128) != 0 ? tm.defaultDensity : null, (PointerIconCompat.TYPE_WAIT & 256) != 0 ? tm.defaultFontFamilyResolver : null, (PointerIconCompat.TYPE_WAIT & 512) != 0 ? false : false);
        float w = IntSize.m6470getWidthimpl(r.getSize()) + (8 * k);
        float f = 4;
        float h = IntSize.m6469getHeightimpl(r.getSize()) + (f * k);
        float f2 = 2;
        float left = RangesKt.coerceIn(Offset.m3599getXimpl(tail) - (w / f2), f2 * k, (398 * k) - w);
        float f3 = 3;
        float top = (Offset.m3600getYimpl(tail) - h) - (f3 * k);
        Path $this$bubble_Fgt4K4Q_u24lambda_u2455 = AndroidPath_androidKt.Path();
        float f4 = 1;
        $this$bubble_Fgt4K4Q_u24lambda_u2455.moveTo(Offset.m3599getXimpl(tail) - (f3 * k), (top + h) - f4);
        $this$bubble_Fgt4K4Q_u24lambda_u2455.lineTo(Offset.m3599getXimpl(tail), Offset.m3600getYimpl(tail));
        $this$bubble_Fgt4K4Q_u24lambda_u2455.lineTo(Offset.m3599getXimpl(tail) + (f3 * k), (top + h) - f4);
        $this$bubble_Fgt4K4Q_u24lambda_u2455.close();
        DrawScope.m4386drawPathLG529CI$default($this$bubble_u2dFgt4K4Q, $this$bubble_Fgt4K4Q_u24lambda_u2455, Color.INSTANCE.m3877getWhite0d7_KjU(), 0.0f, null, null, 0, 60, null);
        DrawScope.m4392drawRoundRectuAw5IA$default($this$bubble_u2dFgt4K4Q, Color.INSTANCE.m3877getWhite0d7_KjU(), OffsetKt.Offset(left, top), androidx.compose.ui.geometry.SizeKt.Size(w, h), CornerRadiusKt.CornerRadius$default(5 * k, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
        TextPainterKt.m5770drawTextd8rzKo($this$bubble_u2dFgt4K4Q, r, (250 & 2) != 0 ? Color.INSTANCE.m3876getUnspecified0d7_KjU() : 0L, (250 & 4) != 0 ? Offset.INSTANCE.m3615getZeroF1C5BW0() : OffsetKt.Offset(left + (f * k), top + (f2 * k)), (250 & 8) != 0 ? Float.NaN : 0.0f, (250 & 16) != 0 ? null : null, (250 & 32) != 0 ? null : null, (250 & 64) == 0 ? null : null, (250 & 128) != 0 ? DrawScope.INSTANCE.m4398getDefaultBlendMode0nO6VwU() : 0);
    }

    /* JADX INFO: renamed from: drawConstruction-1hIXUjU, reason: not valid java name */
    private static final void m6676drawConstruction1hIXUjU(DrawScope $this$drawConstruction_u2d1hIXUjU, TextMeasurer tm, long c, float k, float growth, float t) throws Throwable {
        long wood = ColorKt.Color(4287458915L);
        float f = 10;
        float h = ((22 * growth) + f) * k;
        float f2 = 20;
        DrawScope.m4390drawRectnJ9OG0$default($this$drawConstruction_u2d1hIXUjU, ColorKt.Color(4290623402L), Offset.m3603minusMKHz9U(c, OffsetKt.Offset(f * k, h * 0.6f)), androidx.compose.ui.geometry.SizeKt.Size(f2 * k, h * 0.6f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(-12.0f), Float.valueOf(12.0f)});
        for (Object element$iv : $this$forEach$iv) {
            float x = ((Number) element$iv).floatValue();
            DrawScope.m4382drawLineNGM6Ib0$default($this$drawConstruction_u2d1hIXUjU, wood, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(x * k, 0.0f)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(x * k, -h)), k * 1.4f, 0, null, 0.0f, null, 0, 496, null);
            f2 = f2;
            h = h;
        }
        float f3 = f2;
        float h2 = h;
        float f4 = 6;
        float y = f4 * k;
        while (true) {
            float h3 = h2;
            if (y < h3) {
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawConstruction_u2d1hIXUjU, wood, Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-14) * k, -y)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(14 * k, -y)), k * 1.2f, 0, null, 0.0f, null, 0, 496, null);
                y += 8 * k;
                f4 = f4;
                h2 = h3;
            } else {
                float f5 = f4;
                float f6 = -14;
                long top = Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f6 * k, (-h3) - (f5 * k)));
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawConstruction_u2d1hIXUjU, ColorKt.Color(4294095411L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f6 * k, 0.0f)), top, k * 1.6f, 0, null, 0.0f, null, 0, 496, null);
                float sw = ((float) Math.sin(1.2f * t)) * f5 * k;
                long end = Offset.m3604plusMKHz9U(top, OffsetKt.Offset((f3 * k) + sw, 0.0f));
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawConstruction_u2d1hIXUjU, ColorKt.Color(4294095411L), top, end, k * 1.4f, 0, null, 0.0f, null, 0, 496, null);
                float f7 = 8;
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawConstruction_u2d1hIXUjU, ColorKt.Color(4281812815L), end, Offset.m3604plusMKHz9U(end, OffsetKt.Offset(0.0f, f7 * k)), k * 0.6f, 0, null, 0.0f, null, 0, 496, null);
                DrawScope.m4390drawRectnJ9OG0$default($this$drawConstruction_u2d1hIXUjU, ColorKt.Color(4290623402L), Offset.m3604plusMKHz9U(end, OffsetKt.Offset((-2.5f) * k, f7 * k)), androidx.compose.ui.geometry.SizeKt.Size(5 * k, 4 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                m6681pillZZpsiFg($this$drawConstruction_u2d1hIXUjU, tm, "⚒ Building", Offset.m3603minusMKHz9U(c, OffsetKt.Offset(0.0f, (14 * k) + h3)), k * 5.5f, Color.INSTANCE.m3877getWhite0d7_KjU(), ColorKt.Color(4280693304L), ColorKt.Color(4280693304L));
                return;
            }
        }
    }

    /* JADX INFO: renamed from: drawBuilding-60JtlcE, reason: not valid java name */
    private static final void m6675drawBuilding60JtlcE(DrawScope $this$drawBuilding_u2d60JtlcE, long c, float k, int e, Squad squad, float t, boolean fallen) throws Throwable {
        if (fallen) {
            long stone = ColorKt.Color(4286214784L);
            float f = -11;
            float f2 = 5;
            DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, stone, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f * k, (-14) * k)), androidx.compose.ui.geometry.SizeKt.Size(f2 * k, 14 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, stone, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f2 * k, (-9) * k)), androidx.compose.ui.geometry.SizeKt.Size(f2 * k, 9 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            DrawScope.m4375drawArcyD3GUKo$default($this$drawBuilding_u2d60JtlcE, stone, 180.0f, 110.0f, false, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f * k, (-24) * k)), androidx.compose.ui.geometry.SizeKt.Size(22 * k, 20 * k), 0.0f, new Stroke(3 * k, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
            Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(-14.0f), Float.valueOf(-2.0f), Float.valueOf(12.0f)});
            for (Object element$iv : $this$forEach$iv) {
                float x = ((Number) element$iv).floatValue();
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4284570216L), k * 2.2f, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(x * k, 1 * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
            return;
        }
        long jM3866getBlack0d7_KjU = Color.INSTANCE.m3866getBlack0d7_KjU();
        float f3 = 15;
        float f4 = 2;
        float f5 = 30;
        float f6 = 5;
        DrawScope.m4384drawOvalnJ9OG0$default($this$drawBuilding_u2d60JtlcE, Color.m3838copywmQWz5c(jM3866getBlack0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3866getBlack0d7_KjU) : 0.18f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3866getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3866getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3866getBlack0d7_KjU) : 0.0f), Offset.m3603minusMKHz9U(c, OffsetKt.Offset(f3 * k, f4 * k)), androidx.compose.ui.geometry.SizeKt.Size(f5 * k, f6 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        switch (e) {
            case 0:
                Path $this$drawBuilding_60JtlcE_u24lambda_u2458 = AndroidPath_androidKt.Path();
                float f7 = 13;
                $this$drawBuilding_60JtlcE_u24lambda_u2458.moveTo(Offset.m3599getXimpl(c) - (f7 * k), Offset.m3600getYimpl(c));
                float f8 = 20;
                $this$drawBuilding_60JtlcE_u24lambda_u2458.lineTo(Offset.m3599getXimpl(c), Offset.m3600getYimpl(c) - (f8 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2458.lineTo(Offset.m3599getXimpl(c) + (f7 * k), Offset.m3600getYimpl(c));
                $this$drawBuilding_60JtlcE_u24lambda_u2458.close();
                DrawScope.m4386drawPathLG529CI$default($this$drawBuilding_u2d60JtlcE, $this$drawBuilding_60JtlcE_u24lambda_u2458, ColorKt.Color(4292458366L), 0.0f, null, null, 0, 60, null);
                Path $this$drawBuilding_60JtlcE_u24lambda_u2459 = AndroidPath_androidKt.Path();
                float f9 = 7;
                float f10 = 8;
                $this$drawBuilding_60JtlcE_u24lambda_u2459.moveTo(Offset.m3599getXimpl(c) - (f9 * k), Offset.m3600getYimpl(c) - (f10 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2459.lineTo(Offset.m3599getXimpl(c), Offset.m3600getYimpl(c) - (f8 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2459.lineTo(Offset.m3599getXimpl(c) + (f9 * k), Offset.m3600getYimpl(c) - (f10 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2459.close();
                DrawScope.m4386drawPathLG529CI$default($this$drawBuilding_u2d60JtlcE, $this$drawBuilding_60JtlcE_u24lambda_u2459, squad.getColor(), 0.0f, null, null, 0, 60, null);
                Path $this$drawBuilding_60JtlcE_u24lambda_u2460 = AndroidPath_androidKt.Path();
                float f11 = 4;
                $this$drawBuilding_60JtlcE_u24lambda_u2460.moveTo(Offset.m3599getXimpl(c) - (f11 * k), Offset.m3600getYimpl(c));
                $this$drawBuilding_60JtlcE_u24lambda_u2460.lineTo(Offset.m3599getXimpl(c), Offset.m3600getYimpl(c) - (f10 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2460.lineTo(Offset.m3599getXimpl(c) + (f11 * k), Offset.m3600getYimpl(c));
                $this$drawBuilding_60JtlcE_u24lambda_u2460.close();
                DrawScope.m4386drawPathLG529CI$default($this$drawBuilding_u2d60JtlcE, $this$drawBuilding_60JtlcE_u24lambda_u2460, ColorKt.Color(4283315246L), 0.0f, null, null, 0, 60, null);
                float f12 = -1;
                long f13 = Offset.m3604plusMKHz9U(c, OffsetKt.Offset(16 * k, f12 * k));
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4285353025L), Offset.m3603minusMKHz9U(f13, OffsetKt.Offset(f11 * k, 0.0f)), Offset.m3604plusMKHz9U(f13, OffsetKt.Offset(f11 * k, f12 * k)), k * 1.6f, 0, null, 0.0f, null, 0, 496, null);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4294940672L), ((Math.abs((float) Math.sin(9 * t)) * 0.8f) + 2.4f) * k, Offset.m3603minusMKHz9U(f13, OffsetKt.Offset(0.0f, 2.5f * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4294961979L), k * 1.2f, Offset.m3603minusMKHz9U(f13, OffsetKt.Offset(0.0f, 2.5f * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Unit unit = Unit.INSTANCE;
                return;
            case 1:
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4290349658L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-12) * k, (-14) * k)), androidx.compose.ui.geometry.SizeKt.Size(24 * k, 14 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Path $this$drawBuilding_60JtlcE_u24lambda_u2461 = AndroidPath_androidKt.Path();
                float f14 = 13;
                $this$drawBuilding_60JtlcE_u24lambda_u2461.moveTo(Offset.m3599getXimpl(c) - (f3 * k), Offset.m3600getYimpl(c) - (f14 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2461.lineTo(Offset.m3599getXimpl(c), Offset.m3600getYimpl(c) - (26 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2461.lineTo(Offset.m3599getXimpl(c) + (f3 * k), Offset.m3600getYimpl(c) - (f14 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2461.close();
                DrawScope.m4386drawPathLG529CI$default($this$drawBuilding_u2d60JtlcE, $this$drawBuilding_60JtlcE_u24lambda_u2461, squad.getDark(), 0.0f, null, null, 0, 60, null);
                float f15 = 6;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4284301367L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-3) * k, (-8) * k)), androidx.compose.ui.geometry.SizeKt.Size(f15 * k, 8 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                float f16 = 4;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4294959242L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f6 * k, (-11) * k)), androidx.compose.ui.geometry.SizeKt.Size(f16 * k, f16 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                float f17 = 11;
                float f18 = -32;
                DrawScope.m4382drawLineNGM6Ib0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4284301367L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f17 * k, (-20) * k)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f17 * k, f18 * k)), k * 0.8f, 0, null, 0.0f, null, 0, 496, null);
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, squad.getColor(), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f17 * k, f18 * k)), androidx.compose.ui.geometry.SizeKt.Size(f15 * k, f16 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Unit unit2 = Unit.INSTANCE;
                return;
            case 2:
                long stone2 = ColorKt.Color(4290294696L);
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, stone2, Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-11) * k, (-26) * k)), androidx.compose.ui.geometry.SizeKt.Size(22 * k, 26 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                for (int j = 0; j < 3; j++) {
                    DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, stone2, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(((j * 8) - 11) * k, (-30) * k)), androidx.compose.ui.geometry.SizeKt.Size(f6 * k, 4 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                }
                Path $this$drawBuilding_60JtlcE_u24lambda_u2462 = AndroidPath_androidKt.Path();
                float f19 = 8;
                $this$drawBuilding_60JtlcE_u24lambda_u2462.moveTo(Offset.m3599getXimpl(c) - (f19 * k), Offset.m3600getYimpl(c) - (f5 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2462.lineTo(Offset.m3599getXimpl(c), Offset.m3600getYimpl(c) - (44 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2462.lineTo(Offset.m3599getXimpl(c) + (f19 * k), Offset.m3600getYimpl(c) - (f5 * k));
                $this$drawBuilding_60JtlcE_u24lambda_u2462.close();
                DrawScope.m4386drawPathLG529CI$default($this$drawBuilding_u2d60JtlcE, $this$drawBuilding_60JtlcE_u24lambda_u2462, squad.getColor(), 0.0f, null, null, 0, 60, null);
                float f20 = -4;
                DrawScope.m4375drawArcyD3GUKo$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4283315246L), 180.0f, 180.0f, true, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f20 * k, (-10) * k)), androidx.compose.ui.geometry.SizeKt.Size(f19 * k, f19 * k), 0.0f, null, null, 0, 960, null);
                long jColor = ColorKt.Color(4283315246L);
                float f21 = -6;
                long jM3604plusMKHz9U = Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f20 * k, f21 * k));
                float f22 = 6;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, jColor, jM3604plusMKHz9U, androidx.compose.ui.geometry.SizeKt.Size(f19 * k, f22 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, squad.getColor(), Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-9) * k, (-22) * k)), androidx.compose.ui.geometry.SizeKt.Size(f22 * k, 10 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                RobotsKt.m6669drawEmblemiUh5c1k($this$drawBuilding_u2d60JtlcE, squad, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f21 * k, (-17) * k)), f4 * k, Color.INSTANCE.m3877getWhite0d7_KjU());
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4282272345L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(4 * k, (-20) * k)), androidx.compose.ui.geometry.SizeKt.Size(3 * k, f6 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Unit unit3 = Unit.INSTANCE;
                return;
            case 3:
                float f23 = 6;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4286212706L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f23 * k, (-34) * k)), androidx.compose.ui.geometry.SizeKt.Size(f23 * k, 20 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                int j2 = 0;
                while (j2 < 3) {
                    float ph = ((0.4f * t) + (j2 / 3.0f)) % 1.0f;
                    long jColor2 = ColorKt.Color(4291811548L);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, Color.m3838copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor2) : (1 - ph) * 0.7f, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor2) : 0.0f), ((4 * ph) + f4) * k, Offset.m3604plusMKHz9U(c, OffsetKt.Offset((9 + (((float) Math.sin(ph * f6)) * f4)) * k, ((-36) - (18 * ph)) * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    j2++;
                    f6 = f6;
                }
                float f24 = f6;
                float f25 = 18;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4288437061L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-15) * k, (-18) * k)), androidx.compose.ui.geometry.SizeKt.Size(f5 * k, f25 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                for (int j3 = 0; j3 < 3; j3++) {
                    Path $this$drawBuilding_60JtlcE_u24lambda_u2463 = AndroidPath_androidKt.Path();
                    float x0 = Offset.m3599getXimpl(c) + (((j3 * 10) - 15) * k);
                    $this$drawBuilding_60JtlcE_u24lambda_u2463.moveTo(x0, Offset.m3600getYimpl(c) - (f25 * k));
                    float f26 = 10;
                    $this$drawBuilding_60JtlcE_u24lambda_u2463.lineTo((f26 * k) + x0, Offset.m3600getYimpl(c) - (25 * k));
                    $this$drawBuilding_60JtlcE_u24lambda_u2463.lineTo((f26 * k) + x0, Offset.m3600getYimpl(c) - (f25 * k));
                    $this$drawBuilding_60JtlcE_u24lambda_u2463.close();
                    DrawScope.m4386drawPathLG529CI$default($this$drawBuilding_u2d60JtlcE, $this$drawBuilding_60JtlcE_u24lambda_u2463, squad.getDark(), 0.0f, null, null, 0, 60, null);
                }
                long g = Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-6) * k, (-9) * k));
                float degrees$iv = t * 60.0f;
                int i = 0;
                DrawScope $this$withTransform$iv$iv = $this$drawBuilding_u2d60JtlcE;
                int $i$f$withTransform = 0;
                DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform$iv$iv.getDrawContext();
                long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.mo4317getSizeNHjbRc();
                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
                try {
                    DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
                    try {
                        $this$rotate_Rg1IO4c_u24lambda_u240$iv.mo4323rotateUv8p0NA(degrees$iv, g);
                        int n = 0;
                        while (n < 6) {
                            float degrees$iv2 = n * 60.0f;
                            try {
                                DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$withTransform$iv$iv.getDrawContext();
                                long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.mo4317getSizeNHjbRc();
                                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
                                try {
                                    DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
                                    int i2 = i;
                                    try {
                                        $this$rotate_Rg1IO4c_u24lambda_u240$iv2.mo4323rotateUv8p0NA(degrees$iv2, g);
                                        DrawScope $this$withTransform$iv$iv2 = $this$withTransform$iv$iv;
                                        try {
                                            DrawScope.m4390drawRectnJ9OG0$default($this$withTransform$iv$iv, squad.getColor(), Offset.m3604plusMKHz9U(g, OffsetKt.Offset((-1) * k, (-5) * k)), androidx.compose.ui.geometry.SizeKt.Size(f4 * k, f4 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                                            try {
                                                $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                                                int $i$f$withTransform2 = $i$f$withTransform;
                                                try {
                                                    $this$withTransform_u24lambda_u246$iv$iv2.mo4318setSizeuvyYCjk(previousSize$iv$iv2);
                                                    n++;
                                                    $i$f$withTransform = $i$f$withTransform2;
                                                    i = i2;
                                                    $this$withTransform$iv$iv = $this$withTransform$iv$iv2;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                                                    $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                                                $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r23.getCanvas().restore();
                                            $this$withTransform_u24lambda_u246$iv$iv2.mo4318setSizeuvyYCjk(previousSize$iv$iv2);
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, squad.getColor(), k * 3.6f, g, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4288437061L), k * 1.4f, g, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        DrawScope.m4390drawRectnJ9OG0$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4294959242L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(3 * k, (-12) * k)), androidx.compose.ui.geometry.SizeKt.Size(8 * k, f24 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        Unit unit4 = Unit.INSTANCE;
                        return;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
                break;
            default:
                float f27 = 44;
                float f28 = 6;
                DrawScope.m4391drawRoundRectZuiqVtQ$default($this$drawBuilding_u2d60JtlcE, Brush.Companion.m3797verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(ColorKt.Color(4293327871L)), Color.m3830boximpl(squad.getLight()), Color.m3830boximpl(squad.getColor())}), Offset.m3600getYimpl(c) - (f27 * k), Offset.m3600getYimpl(c), 0, 8, (Object) null), Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-8) * k, (-44) * k)), androidx.compose.ui.geometry.SizeKt.Size(16 * k, f27 * k), CornerRadiusKt.CornerRadius$default(f28 * k, 0.0f, 2, null), 0.0f, null, null, 0, 240, null);
                long jM3877getWhite0d7_KjU = Color.INSTANCE.m3877getWhite0d7_KjU();
                float f29 = -15;
                float f30 = -30;
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawBuilding_u2d60JtlcE, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU) : 0.9f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU) : 0.0f), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f29 * k, f30 * k)), androidx.compose.ui.geometry.SizeKt.Size(f5 * k, f28 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                long color = squad.getColor();
                DrawScope.m4384drawOvalnJ9OG0$default($this$drawBuilding_u2d60JtlcE, Color.m3838copywmQWz5c(color, (14 & 1) != 0 ? Color.m3842getAlphaimpl(color) : 0.5f, (14 & 2) != 0 ? Color.m3846getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(color) : 0.0f), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f29 * k, f30 * k)), androidx.compose.ui.geometry.SizeKt.Size(f5 * k, f28 * k), 0.0f, new Stroke(1 * k, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                for (int j4 = 0; j4 < 4; j4++) {
                    long jM3877getWhite0d7_KjU2 = Color.INSTANCE.m3877getWhite0d7_KjU();
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawBuilding_u2d60JtlcE, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU2) : 0.7f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU2) : 0.0f), Offset.m3604plusMKHz9U(c, OffsetKt.Offset((-4) * k, ((j4 * 9) - 40) * k)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(4 * k, ((j4 * 9) - 40) * k)), k * 0.8f, 0, null, 0.0f, null, 0, 496, null);
                }
                long color2 = squad.getColor();
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, Color.m3838copywmQWz5c(color2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(color2) : (Math.abs((float) Math.sin(t * f4)) * 0.5f) + 0.5f, (14 & 2) != 0 ? Color.m3846getRedimpl(color2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(color2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(color2) : 0.0f), 3 * k, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(0.0f, (-47) * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawBuilding_u2d60JtlcE, ColorKt.Color(4289918442L), f4 * k, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(12 * k, (-4) * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                Unit unit5 = Unit.INSTANCE;
                return;
        }
    }

    /* JADX INFO: renamed from: drawPlaza-Su4bsnU, reason: not valid java name */
    private static final void m6677drawPlazaSu4bsnU(DrawScope $this$drawPlaza_u2dSu4bsnU, TextMeasurer tm, long c, float k, int e, float t, boolean fallen, float growth) throws Throwable {
        long j;
        if (fallen) {
            j = 4285161584L;
        } else if (e == 0) {
            j = 4291340148L;
        } else {
            j = e == 4 ? 4293588735L : 4292201916L;
        }
        long ground = ColorKt.Color(j);
        float f = 30;
        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ground, f * k, c, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
        if (e >= 2 && !fallen) {
            long jM3877getWhite0d7_KjU = Color.INSTANCE.m3877getWhite0d7_KjU();
            DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU) : 0.0f), f * k, c, 0.0f, new Stroke(2 * k, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        }
        if (!fallen) {
            int i = 1;
            int i2 = 3;
            Iterable $this$forEachIndexed$iv = CollectionsKt.listOf((Object[]) new Squad[]{Squad.GPT, Squad.CLAUDE, Squad.GROK, Squad.LOCAL});
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Squad s = (Squad) item$iv;
                if (e != 0) {
                    long pc = Offset.m3604plusMKHz9U(c, OffsetKt.Offset((index$iv % 2 == 0 ? -24 : 24) * k, (index$iv < 2 ? -14 : 12) * k));
                    float f2 = 18;
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4284301367L), pc, Offset.m3603minusMKHz9U(pc, OffsetKt.Offset(0.0f, f2 * k)), i * k, 0, null, 0.0f, null, 0, 496, null);
                    float wave = ((float) Math.sin((i2 * t) + index$iv)) * 1.2f * k;
                    DrawScope.m4390drawRectnJ9OG0$default($this$drawPlaza_u2dSu4bsnU, s.getColor(), Offset.m3603minusMKHz9U(pc, OffsetKt.Offset(0.0f, (f2 * k) - wave)), androidx.compose.ui.geometry.SizeKt.Size(7 * k, 9 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    RobotsKt.m6669drawEmblemiUh5c1k($this$drawPlaza_u2dSu4bsnU, s, Offset.m3604plusMKHz9U(pc, OffsetKt.Offset(3.5f * k, ((-13.5f) * k) + wave)), k * 2.2f, Color.INSTANCE.m3877getWhite0d7_KjU());
                }
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                i2 = 3;
                i = 1;
            }
            float rise = (0.45f * growth) + 0.55f;
            int i3 = 8;
            switch (e) {
                case 0:
                    int j2 = 0;
                    while (j2 < 4) {
                        float degrees$iv = j2 * 45.0f;
                        DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$drawPlaza_u2dSu4bsnU.getDrawContext();
                        long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.mo4317getSizeNHjbRc();
                        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
                        try {
                            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
                            $this$rotate_Rg1IO4c_u24lambda_u240$iv.mo4323rotateUv8p0NA(degrees$iv, c);
                            float f3 = i3;
                            DrawScope.m4382drawLineNGM6Ib0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4285353025L), Offset.m3603minusMKHz9U(c, OffsetKt.Offset(f3 * k, 0.0f)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f3 * k, 0.0f)), k * 2.2f, 0, null, 0.0f, null, 0, 496, null);
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                            j2++;
                            i3 = 8;
                        } catch (Throwable th) {
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.mo4318setSizeuvyYCjk(previousSize$iv$iv);
                            throw th;
                        }
                    }
                    for (int j3 = 0; j3 < 5; j3++) {
                        float ph = ((1.3f * t) + (j3 / 5.0f)) % 1.0f;
                        long jM3891lerpjxsXWHM = ColorKt.m3891lerpjxsXWHM(ColorKt.Color(4294961979L), ColorKt.Color(4294924066L), ph);
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, Color.m3838copywmQWz5c(jM3891lerpjxsXWHM, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3891lerpjxsXWHM) : 1 - ph, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3891lerpjxsXWHM) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3891lerpjxsXWHM) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3891lerpjxsXWHM) : 0.0f), (5 - (3 * ph)) * k, Offset.m3604plusMKHz9U(c, OffsetKt.Offset(((float) Math.sin((j3 * 2.0f) + (t * 4))) * 2 * k, (-ph) * 16 * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                case 1:
                    float f4 = 7;
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4288585374L), f4 * k, c, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4282281614L), k * 4.5f, c, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    float f5 = -7;
                    float f6 = -14;
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4285353025L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f5 * k, 0.0f)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f5 * k, f6 * k)), k * 1.4f, 0, null, 0.0f, null, 0, 496, null);
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4285353025L), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f4 * k, 0.0f)), Offset.m3604plusMKHz9U(c, OffsetKt.Offset(f4 * k, f6 * k)), k * 1.4f, 0, null, 0.0f, null, 0, 496, null);
                    Path $this$drawPlaza_Su4bsnU_u24lambda_u2468 = AndroidPath_androidKt.Path();
                    float f7 = 10;
                    float f8 = 13;
                    $this$drawPlaza_Su4bsnU_u24lambda_u2468.moveTo(Offset.m3599getXimpl(c) - (f7 * k), Offset.m3600getYimpl(c) - (f8 * k));
                    $this$drawPlaza_Su4bsnU_u24lambda_u2468.lineTo(Offset.m3599getXimpl(c), Offset.m3600getYimpl(c) - (20 * k));
                    $this$drawPlaza_Su4bsnU_u24lambda_u2468.lineTo(Offset.m3599getXimpl(c) + (f7 * k), Offset.m3600getYimpl(c) - (f8 * k));
                    $this$drawPlaza_Su4bsnU_u24lambda_u2468.close();
                    DrawScope.m4386drawPathLG529CI$default($this$drawPlaza_u2dSu4bsnU, $this$drawPlaza_Su4bsnU_u24lambda_u2468, ColorKt.Color(4287453755L), 0.0f, null, null, 0, 60, null);
                    Unit unit2 = Unit.INSTANCE;
                    return;
                case 2:
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4287615989L), 10 * k, c, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    float h = 34 * rise * k;
                    Path $this$drawPlaza_Su4bsnU_u24lambda_u2469 = AndroidPath_androidKt.Path();
                    float f9 = 5;
                    $this$drawPlaza_Su4bsnU_u24lambda_u2469.moveTo(Offset.m3599getXimpl(c) - (f9 * k), Offset.m3600getYimpl(c));
                    float f10 = 3;
                    $this$drawPlaza_Su4bsnU_u24lambda_u2469.lineTo(Offset.m3599getXimpl(c) - (f10 * k), Offset.m3600getYimpl(c) - h);
                    $this$drawPlaza_Su4bsnU_u24lambda_u2469.lineTo(Offset.m3599getXimpl(c), (Offset.m3600getYimpl(c) - h) - (f9 * k));
                    $this$drawPlaza_Su4bsnU_u24lambda_u2469.lineTo(Offset.m3599getXimpl(c) + (f10 * k), Offset.m3600getYimpl(c) - h);
                    $this$drawPlaza_Su4bsnU_u24lambda_u2469.lineTo(Offset.m3599getXimpl(c) + (f9 * k), Offset.m3600getYimpl(c));
                    $this$drawPlaza_Su4bsnU_u24lambda_u2469.close();
                    DrawScope.m4386drawPathLG529CI$default($this$drawPlaza_u2dSu4bsnU, $this$drawPlaza_Su4bsnU_u24lambda_u2469, ColorKt.Color(4287531648L), 0.0f, null, null, 0, 60, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4294953047L), k * 1.8f, Offset.m3603minusMKHz9U(c, OffsetKt.Offset(0.0f, (f10 * k) + h)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    for (int j4 = 0; j4 < 4; j4++) {
                        float ph2 = ((j4 / 4.0f) + t) % 1.0f;
                        long jM3877getWhite0d7_KjU2 = Color.INSTANCE.m3877getWhite0d7_KjU();
                        float f11 = 1;
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU2) : f11 - ph2, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU2) : 0.0f), f11 * k, Offset.m3604plusMKHz9U(c, OffsetKt.Offset((j4 - 1.5f) * 4 * k * ph2, (-6) * k * ((float) Math.sin(ph2 * 3.1415927f)))), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    return;
                case 3:
                    float f12 = 18;
                    long g = Offset.m3603minusMKHz9U(c, OffsetKt.Offset(0.0f, f12 * rise * k));
                    float f13 = 4;
                    DrawScope.m4390drawRectnJ9OG0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4287462248L), Offset.m3603minusMKHz9U(c, OffsetKt.Offset(f13 * k, f12 * rise * k)), androidx.compose.ui.geometry.SizeKt.Size(8 * k, f12 * rise * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    float degrees$iv2 = 30.0f * t;
                    DrawScope $this$rotate_u2dRg1IO4c$iv = $this$drawPlaza_u2dSu4bsnU;
                    float degrees$iv3 = degrees$iv2;
                    DrawScope $this$withTransform$iv$iv = null;
                    DrawContext $this$withTransform_u24lambda_u246$iv$iv2 = $this$rotate_u2dRg1IO4c$iv.getDrawContext();
                    long previousSize$iv$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.mo4317getSizeNHjbRc();
                    $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().save();
                    try {
                        DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv2 = $this$withTransform_u24lambda_u246$iv$iv2.getTransform();
                        $this$rotate_Rg1IO4c_u24lambda_u240$iv2.mo4323rotateUv8p0NA(degrees$iv3, g);
                        int n = 0;
                        while (n < 10) {
                            float degrees$iv4 = n * 36.0f;
                            DrawContext $this$withTransform_u24lambda_u246$iv$iv3 = $this$rotate_u2dRg1IO4c$iv.getDrawContext();
                            long previousSize$iv$iv3 = $this$withTransform_u24lambda_u246$iv$iv3.mo4317getSizeNHjbRc();
                            $this$withTransform_u24lambda_u246$iv$iv3.getCanvas().save();
                            try {
                                DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv3 = $this$withTransform_u24lambda_u246$iv$iv3.getTransform();
                                DrawScope $this$rotate_u2dRg1IO4c$iv2 = $this$rotate_u2dRg1IO4c$iv;
                                try {
                                    $this$rotate_Rg1IO4c_u24lambda_u240$iv3.mo4323rotateUv8p0NA(degrees$iv4, g);
                                    float degrees$iv5 = degrees$iv3;
                                    DrawScope drawScope = $this$withTransform$iv$iv;
                                    try {
                                        DrawScope.m4390drawRectnJ9OG0$default($this$rotate_u2dRg1IO4c$iv, ColorKt.Color(4292126007L), Offset.m3604plusMKHz9U(g, OffsetKt.Offset((-2) * k, (-13) * k)), androidx.compose.ui.geometry.SizeKt.Size(f13 * k, f13 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                                        try {
                                            $this$withTransform_u24lambda_u246$iv$iv3.getCanvas().restore();
                                            $this$withTransform_u24lambda_u246$iv$iv3.mo4318setSizeuvyYCjk(previousSize$iv$iv3);
                                            n++;
                                            $this$rotate_u2dRg1IO4c$iv = $this$rotate_u2dRg1IO4c$iv2;
                                            degrees$iv3 = degrees$iv5;
                                            $this$withTransform$iv$iv = drawScope;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                                            $this$withTransform_u24lambda_u246$iv$iv2.mo4318setSizeuvyYCjk(previousSize$iv$iv2);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r30.getCanvas().restore();
                                        $this$withTransform_u24lambda_u246$iv$iv3.mo4318setSizeuvyYCjk(previousSize$iv$iv3);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                        $this$withTransform_u24lambda_u246$iv$iv2.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv2.mo4318setSizeuvyYCjk(previousSize$iv$iv2);
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4292126007L), 10 * k, g, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4294435745L), 6 * k, g, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        float degrees$iv6 = 90.0f * t;
                        DrawContext $this$withTransform_u24lambda_u246$iv$iv4 = $this$drawPlaza_u2dSu4bsnU.getDrawContext();
                        long previousSize$iv$iv4 = $this$withTransform_u24lambda_u246$iv$iv4.mo4317getSizeNHjbRc();
                        $this$withTransform_u24lambda_u246$iv$iv4.getCanvas().save();
                        try {
                            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv4 = $this$withTransform_u24lambda_u246$iv$iv4.getTransform();
                            $this$rotate_Rg1IO4c_u24lambda_u240$iv4.mo4323rotateUv8p0NA(degrees$iv6, g);
                            DrawScope.m4382drawLineNGM6Ib0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4282263331L), g, Offset.m3603minusMKHz9U(g, OffsetKt.Offset(0.0f, 5 * k)), 1 * k, 0, null, 0.0f, null, 0, 496, null);
                            $this$withTransform_u24lambda_u246$iv$iv4.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv4.mo4318setSizeuvyYCjk(previousSize$iv$iv4);
                            Unit unit4 = Unit.INSTANCE;
                            return;
                        } catch (Throwable th6) {
                            $this$withTransform_u24lambda_u246$iv$iv4.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv4.mo4318setSizeuvyYCjk(previousSize$iv$iv4);
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    break;
                default:
                    float f14 = 3;
                    float bob = ((float) Math.sin(t * 1.5f)) * f14 * k;
                    long g2 = Offset.m3604plusMKHz9U(Offset.m3603minusMKHz9U(c, OffsetKt.Offset(0.0f, 22 * rise * k)), OffsetKt.Offset(0.0f, bob));
                    long jColor = ColorKt.Color(4286571519L);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawPlaza_u2dSu4bsnU, Color.m3838copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor) : 0.25f, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor) : 0.0f), 18 * k, g2, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    float degrees$iv7 = 40.0f * t;
                    DrawContext $this$withTransform_u24lambda_u246$iv$iv5 = $this$drawPlaza_u2dSu4bsnU.getDrawContext();
                    long previousSize$iv$iv5 = $this$withTransform_u24lambda_u246$iv$iv5.mo4317getSizeNHjbRc();
                    $this$withTransform_u24lambda_u246$iv$iv5.getCanvas().save();
                    try {
                        DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv5 = $this$withTransform_u24lambda_u246$iv$iv5.getTransform();
                        $this$rotate_Rg1IO4c_u24lambda_u240$iv5.mo4323rotateUv8p0NA(degrees$iv7, g2);
                        float f15 = 1;
                        DrawScope.m4384drawOvalnJ9OG0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4286571519L), Offset.m3603minusMKHz9U(g2, OffsetKt.Offset(16 * k, 4 * k)), androidx.compose.ui.geometry.SizeKt.Size(32 * k, 8 * k), 0.0f, new Stroke(f15 * k, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                        $this$withTransform_u24lambda_u246$iv$iv5.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv5.mo4318setSizeuvyYCjk(previousSize$iv$iv5);
                        float degrees$iv8 = ((-t) * 55.0f) + 60.0f;
                        DrawContext $this$withTransform_u24lambda_u246$iv$iv6 = $this$drawPlaza_u2dSu4bsnU.getDrawContext();
                        long previousSize$iv$iv6 = $this$withTransform_u24lambda_u246$iv$iv6.mo4317getSizeNHjbRc();
                        $this$withTransform_u24lambda_u246$iv$iv6.getCanvas().save();
                        try {
                            DrawTransform $this$rotate_Rg1IO4c_u24lambda_u240$iv6 = $this$withTransform_u24lambda_u246$iv$iv6.getTransform();
                            try {
                                $this$rotate_Rg1IO4c_u24lambda_u240$iv6.mo4323rotateUv8p0NA(degrees$iv8, g2);
                                float f16 = 13;
                                float f17 = 6;
                                DrawScope.m4384drawOvalnJ9OG0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4289961435L), Offset.m3603minusMKHz9U(g2, OffsetKt.Offset(f16 * k, f14 * k)), androidx.compose.ui.geometry.SizeKt.Size(26 * k, f17 * k), 0.0f, new Stroke(f15 * k, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
                                $this$withTransform_u24lambda_u246$iv$iv6.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv6.mo4318setSizeuvyYCjk(previousSize$iv$iv6);
                                Path $this$drawPlaza_Su4bsnU_u24lambda_u2475 = AndroidPath_androidKt.Path();
                                $this$drawPlaza_Su4bsnU_u24lambda_u2475.moveTo(Offset.m3599getXimpl(g2), Offset.m3600getYimpl(g2) - (f16 * k));
                                $this$drawPlaza_Su4bsnU_u24lambda_u2475.lineTo(Offset.m3599getXimpl(g2) + (f17 * k), Offset.m3600getYimpl(g2));
                                $this$drawPlaza_Su4bsnU_u24lambda_u2475.lineTo(Offset.m3599getXimpl(g2), Offset.m3600getYimpl(g2) + (f16 * k));
                                $this$drawPlaza_Su4bsnU_u24lambda_u2475.lineTo(Offset.m3599getXimpl(g2) - (f17 * k), Offset.m3600getYimpl(g2));
                                $this$drawPlaza_Su4bsnU_u24lambda_u2475.close();
                                DrawScope.m4385drawPathGBMwjPU$default($this$drawPlaza_u2dSu4bsnU, $this$drawPlaza_Su4bsnU_u24lambda_u2475, Brush.Companion.m3797verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m3830boximpl(Color.INSTANCE.m3877getWhite0d7_KjU()), Color.m3830boximpl(ColorKt.Color(4286571519L)), Color.m3830boximpl(ColorKt.Color(4282025689L))}), Offset.m3600getYimpl(g2) - (f16 * k), Offset.m3600getYimpl(g2) + (f16 * k), 0, 8, (Object) null), 0.0f, null, null, 0, 60, null);
                                Unit unit5 = Unit.INSTANCE;
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                $this$withTransform_u24lambda_u246$iv$iv6.getCanvas().restore();
                                $this$withTransform_u24lambda_u246$iv$iv6.mo4318setSizeuvyYCjk(previousSize$iv$iv6);
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        $this$withTransform_u24lambda_u246$iv$iv5.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv5.mo4318setSizeuvyYCjk(previousSize$iv$iv5);
                        throw th10;
                    }
                    break;
            }
        } else {
            for (int j5 = 0; j5 < 7; j5++) {
                float a = ((j5 * 2) * 3.1415927f) / 7;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4287267472L), Offset.m3603minusMKHz9U(Offset.m3604plusMKHz9U(r14, OffsetKt.Offset(((float) Math.cos(a)) * 18 * k, ((float) Math.sin(a)) * 12 * k)), OffsetKt.Offset(2.5f * k, ((j5 % 3) + 4) * 2 * k)), androidx.compose.ui.geometry.SizeKt.Size(5 * k, ((j5 % 3) + 4) * 2 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            }
            float f18 = 28;
            DrawScope.m4375drawArcyD3GUKo$default($this$drawPlaza_u2dSu4bsnU, ColorKt.Color(4287267472L), 200.0f, 120.0f, false, Offset.m3603minusMKHz9U(r14, OffsetKt.Offset(14 * k, f * k)), androidx.compose.ui.geometry.SizeKt.Size(f18 * k, f18 * k), 0.0f, new Stroke(4 * k, 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        }
    }

    private static final long drawRelation$p$76(float $k, long o) {
        return OffsetKt.Offset(Offset.m3599getXimpl(o) * $k, Offset.m3600getYimpl(o) * $k);
    }

    /* JADX WARN: Code duplicated, block: B:155:0x040f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0411 A[LOOP:1: B:80:0x03da->B:91:0x0411, LOOP_END] */
    private static final void drawRelation(DrawScope $this$drawRelation, TextMeasurer tm, Relation r, float k, int e, float t, List<AgentSummary> list) throws Throwable {
        long mid;
        long a;
        long b;
        long jM3604plusMKHz9U;
        long a2;
        float half;
        boolean aBusy;
        boolean z;
        int $i$f$any;
        boolean z2;
        Offset offsetM3588boximpl;
        Offset offsetM3588boximpl2;
        float f = k;
        long a3 = regionOf(r.getA());
        long b2 = regionOf(r.getB());
        boolean diagonal = Math.abs(Offset.m3599getXimpl(a3) - Offset.m3599getXimpl(b2)) > 1.0f && Math.abs(Offset.m3600getYimpl(a3) - Offset.m3600getYimpl(b2)) > 1.0f && r.getA() != Squad.DEEPSEEK && r.getB() != Squad.DEEPSEEK;
        long mid2 = Offset.m3594divtuRUvjQ(Offset.m3604plusMKHz9U(a3, b2), 2.0f);
        if (diagonal) {
            mid2 = Offset.m3604plusMKHz9U(mid2, OffsetKt.Offset(0.0f, ((Offset.m3600getYimpl(a3) > Offset.m3600getYimpl(b2) ? 1 : (Offset.m3600getYimpl(a3) == Offset.m3600getYimpl(b2) ? 0 : -1)) < 0) == ((Offset.m3599getXimpl(a3) > Offset.m3599getXimpl(b2) ? 1 : (Offset.m3599getXimpl(a3) == Offset.m3599getXimpl(b2) ? 0 : -1)) < 0) ? -44.0f : 44.0f));
        }
        switch (WhenMappings.$EnumSwitchMapping$0[r.getBond().ordinal()]) {
            case 1:
                long a4 = a3;
                long b3 = b2;
                List path = CollectionsKt.listOf((Object[]) new Offset[]{Offset.m3588boximpl(a4), Offset.m3588boximpl(mid2), Offset.m3588boximpl(b3)});
                long road = ColorKt.Color(4294103674L);
                Iterable $this$forEach$iv = CollectionsKt.zipWithNext(path);
                for (Object element$iv : $this$forEach$iv) {
                    Pair pair = (Pair) element$iv;
                    long x = ((Offset) pair.component1()).getPackedValue();
                    long y = ((Offset) pair.component2()).getPackedValue();
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, ColorKt.Color(4287458915L), drawRelation$p$76(f, x), drawRelation$p$76(f, y), 6 * f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, road, drawRelation$p$76(f, x), drawRelation$p$76(f, y), f * 3.5f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    mid2 = mid2;
                }
                long road2 = mid2;
                int j = 1;
                while (j < 4) {
                    float f2 = j / 4.0f;
                    if (f2 < 0.5f) {
                        mid = road2;
                        a = a4;
                        jM3604plusMKHz9U = Offset.m3604plusMKHz9U(a, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(mid, a), 2 * f2));
                        b = b3;
                    } else {
                        mid = road2;
                        a = a4;
                        b = b3;
                        jM3604plusMKHz9U = Offset.m3604plusMKHz9U(mid, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(b, mid), (f2 - 0.5f) * 2));
                    }
                    long l = drawRelation$p$76(f, jM3604plusMKHz9U);
                    int j2 = j;
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, ColorKt.Color(4284301367L), l, Offset.m3603minusMKHz9U(l, OffsetKt.Offset(0.0f, 6 * f)), f * 0.8f, 0, null, 0.0f, null, 0, 496, null);
                    long jColor = ColorKt.Color(4294959242L);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, Color.m3838copywmQWz5c(jColor, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor) : (Math.abs((float) Math.sin((t * 2) + j2)) * 0.4f) + 0.6f, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor) : 0.0f), f * 1.6f, Offset.m3603minusMKHz9U(l, OffsetKt.Offset(0.0f, f * 6.5f)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    j = j2 + 1;
                    f = k;
                    a4 = a;
                    path = path;
                    b3 = b;
                    road = road;
                    road2 = mid;
                }
                List path2 = path;
                long mid3 = road2;
                long a5 = a4;
                long b4 = b3;
                int c = 0;
                while (c < 2) {
                    float f3 = (((float) Math.sin((0.35f * t) + (c * 3.1415927f))) * 0.5f) + 0.5f;
                    long pos = f3 < 0.5f ? Offset.m3604plusMKHz9U(a5, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(mid3, a5), 2 * f3)) : Offset.m3604plusMKHz9U(mid3, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(b4, mid3), (f3 - 0.5f) * 2));
                    float f4 = 3;
                    long cc = Offset.m3603minusMKHz9U(drawRelation$p$76(k, pos), OffsetKt.Offset(0.0f, f4 * k));
                    long cargo = (c == 0 ? r.getA() : r.getB()).getColor();
                    float f5 = 5;
                    long a6 = a5;
                    float f6 = 2;
                    List path3 = path2;
                    float f7 = 4;
                    long b5 = b4;
                    DrawScope.m4392drawRoundRectuAw5IA$default($this$drawRelation, ColorKt.Color(4287453755L), Offset.m3603minusMKHz9U(cc, OffsetKt.Offset(f5 * k, f6 * k)), androidx.compose.ui.geometry.SizeKt.Size(10 * k, f7 * k), CornerRadiusKt.CornerRadius$default(1 * k, 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
                    DrawScope.m4390drawRectnJ9OG0$default($this$drawRelation, cargo, Offset.m3603minusMKHz9U(cc, OffsetKt.Offset(f7 * k, f5 * k)), androidx.compose.ui.geometry.SizeKt.Size(8 * k, f4 * k), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, ColorKt.Color(4282263331L), k * 1.4f, Offset.m3604plusMKHz9U(cc, OffsetKt.Offset((-3) * k, 2.5f * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, ColorKt.Color(4282263331L), k * 1.4f, Offset.m3604plusMKHz9U(cc, OffsetKt.Offset(f4 * k, 2.5f * k)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    if (e >= 1) {
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, ColorKt.Color(4292327822L), f6 * k, Offset.m3604plusMKHz9U(cc, OffsetKt.Offset((f3 < 0.5f ? 7 : -7) * k, 0.0f)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                    }
                    c++;
                    path2 = path3;
                    a5 = a6;
                    b4 = b5;
                }
                long c2 = Offset.m3603minusMKHz9U(drawRelation$p$76(k, mid3), OffsetKt.Offset(0.0f, 12 * k));
                m6681pillZZpsiFg($this$drawRelation, tm, "  🤝  ", c2, k * 6.5f, ColorKt.Color(4294964182L), ColorKt.Color(4282263331L), ColorKt.Color(4287458915L));
                float f8 = 9;
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, r.getA().getColor(), k * 3.4f, Offset.m3603minusMKHz9U(c2, OffsetKt.Offset(f8 * k, 0.0f)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                RobotsKt.m6669drawEmblemiUh5c1k($this$drawRelation, r.getA(), Offset.m3603minusMKHz9U(c2, OffsetKt.Offset(f8 * k, 0.0f)), k * 2.2f, Color.INSTANCE.m3877getWhite0d7_KjU());
                DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, r.getB().getColor(), k * 3.4f, Offset.m3604plusMKHz9U(c2, OffsetKt.Offset(f8 * k, 0.0f)), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                RobotsKt.m6669drawEmblemiUh5c1k($this$drawRelation, r.getB(), Offset.m3604plusMKHz9U(c2, OffsetKt.Offset(f8 * k, 0.0f)), k * 2.2f, Color.INSTANCE.m3877getWhite0d7_KjU());
                Unit unit = Unit.INSTANCE;
                return;
            case 2:
                long it = Offset.m3603minusMKHz9U(b2, a3);
                long it2 = Offset.m3594divtuRUvjQ(it, Offset.m3597getDistanceimpl(it));
                long perp = OffsetKt.Offset(-Offset.m3600getYimpl(it2), Offset.m3599getXimpl(it2));
                float half2 = (r.getA() == Squad.DEEPSEEK || r.getB() == Squad.DEEPSEEK) ? 14.0f : 26.0f;
                long wallColor = ColorKt.Color(e != 0 ? e >= 4 ? 4294922834L : 4288584338L : 4287458915L);
                long w0 = drawRelation$p$76(f, Offset.m3603minusMKHz9U(mid2, Offset.m3606timestuRUvjQ(perp, half2)));
                long w1 = drawRelation$p$76(f, Offset.m3604plusMKHz9U(mid2, Offset.m3606timestuRUvjQ(perp, half2)));
                if (e >= 4) {
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, Color.m3838copywmQWz5c(wallColor, (14 & 1) != 0 ? Color.m3842getAlphaimpl(wallColor) : 0.35f, (14 & 2) != 0 ? Color.m3846getRedimpl(wallColor) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(wallColor) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(wallColor) : 0.0f), w0, w1, 6 * f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    long jM3877getWhite0d7_KjU = Color.INSTANCE.m3877getWhite0d7_KjU();
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, Color.m3838copywmQWz5c(jM3877getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3877getWhite0d7_KjU) : (Math.abs((float) Math.sin(t * 8)) * 0.5f) + 0.5f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3877getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3877getWhite0d7_KjU) : 0.0f), w0, w1, f * 1.2f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    a2 = a3;
                } else {
                    long jM3866getBlack0d7_KjU = Color.INSTANCE.m3866getBlack0d7_KjU();
                    float f9 = 2;
                    float f10 = 5;
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, Color.m3838copywmQWz5c(jM3866getBlack0d7_KjU, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jM3866getBlack0d7_KjU) : 0.25f, (14 & 2) != 0 ? Color.m3846getRedimpl(jM3866getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jM3866getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jM3866getBlack0d7_KjU) : 0.0f), Offset.m3604plusMKHz9U(w0, OffsetKt.Offset(0.0f, f9 * f)), Offset.m3604plusMKHz9U(w1, OffsetKt.Offset(0.0f, f9 * f)), f10 * f, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    DrawScope.m4382drawLineNGM6Ib0$default($this$drawRelation, wallColor, w0, w1, f * 4.5f, StrokeCap.INSTANCE.m4193getButtKaPHkGw(), null, 0.0f, null, 0, 480, null);
                    float f11 = 6;
                    int n = (int) ((half2 * f9) / f11);
                    int j3 = 0;
                    if (0 <= n) {
                        while (true) {
                            a2 = a3;
                            long w2 = w1;
                            long q = Offset.m3604plusMKHz9U(w0, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(w1, w0), j3 / n));
                            if (e != 0) {
                                half = half2;
                                if (j3 % 2 == 0) {
                                    float f12 = 3;
                                    DrawScope.m4390drawRectnJ9OG0$default($this$drawRelation, wallColor, Offset.m3603minusMKHz9U(q, OffsetKt.Offset(1.5f * f, f10 * f)), androidx.compose.ui.geometry.SizeKt.Size(f12 * f, f12 * f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                                }
                            } else {
                                Path $this$drawRelation_u24lambda_u2479 = AndroidPath_androidKt.Path();
                                half = half2;
                                $this$drawRelation_u24lambda_u2479.moveTo(Offset.m3599getXimpl(q) - (f * 1.5f), Offset.m3600getYimpl(q) - (f9 * f));
                                $this$drawRelation_u24lambda_u2479.lineTo(Offset.m3599getXimpl(q), Offset.m3600getYimpl(q) - (f11 * f));
                                $this$drawRelation_u24lambda_u2479.lineTo(Offset.m3599getXimpl(q) + (1.5f * f), Offset.m3600getYimpl(q) - (f9 * f));
                                $this$drawRelation_u24lambda_u2479.close();
                                DrawScope.m4386drawPathLG529CI$default($this$drawRelation, $this$drawRelation_u24lambda_u2479, wallColor, 0.0f, null, null, 0, 60, null);
                            }
                            if (j3 != n) {
                                j3++;
                                a3 = a2;
                                w1 = w2;
                                half2 = half;
                            }
                        }
                    } else {
                        a2 = a3;
                    }
                }
                float f13 = 14;
                long c3 = Offset.m3603minusMKHz9U(drawRelation$p$76(f, mid2), OffsetKt.Offset(0.0f, f13 * f));
                long color = r.getA().getColor();
                float f14 = 5;
                long jM3603minusMKHz9U = Offset.m3603minusMKHz9U(c3, OffsetKt.Offset(f13 * f, f14 * f));
                float f15 = 8;
                float f16 = 11;
                DrawScope.m4390drawRectnJ9OG0$default($this$drawRelation, color, jM3603minusMKHz9U, androidx.compose.ui.geometry.SizeKt.Size(f15 * f, f16 * f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                float f17 = 10;
                RobotsKt.m6669drawEmblemiUh5c1k($this$drawRelation, r.getA(), Offset.m3603minusMKHz9U(c3, OffsetKt.Offset(f17 * f, 0.0f)), f * 2.4f, Color.INSTANCE.m3877getWhite0d7_KjU());
                DrawScope.m4390drawRectnJ9OG0$default($this$drawRelation, r.getB().getColor(), Offset.m3604plusMKHz9U(c3, OffsetKt.Offset(6 * f, (-5) * f)), androidx.compose.ui.geometry.SizeKt.Size(f15 * f, f16 * f), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                RobotsKt.m6669drawEmblemiUh5c1k($this$drawRelation, r.getB(), Offset.m3604plusMKHz9U(c3, OffsetKt.Offset(f17 * f, 0.0f)), f * 2.4f, Color.INSTANCE.m3877getWhite0d7_KjU());
                m6681pillZZpsiFg($this$drawRelation, tm, "VS", c3, f * 6.5f, ColorKt.Color(4294951175L), ColorKt.Color(4282263331L), ColorKt.Color(4282263331L));
                List<AgentSummary> $this$any$iv = list;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    aBusy = false;
                } else {
                    Iterator it3 = $this$any$iv.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object element$iv2 = it3.next();
                            AgentSummary it4 = (AgentSummary) element$iv2;
                            long c4 = c3;
                            if (Intrinsics.areEqual(it4.getStatus(), "working") && RobotsKt.squadOf(it4.getProfile(), it4.getName()) == r.getA()) {
                                aBusy = true;
                            } else {
                                c3 = c4;
                            }
                        } else {
                            aBusy = false;
                        }
                    }
                }
                List<AgentSummary> $this$any$iv2 = list;
                int $i$f$any2 = 0;
                if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                    z = false;
                } else {
                    Iterator it5 = $this$any$iv2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Object element$iv3 = it5.next();
                            AgentSummary it6 = (AgentSummary) element$iv3;
                            Iterable $this$any$iv3 = $this$any$iv2;
                            if (Intrinsics.areEqual(it6.getStatus(), "working")) {
                                $i$f$any = $i$f$any2;
                                z2 = RobotsKt.squadOf(it6.getProfile(), it6.getName()) == r.getB();
                                if (z2) {
                                    z = true;
                                } else {
                                    $this$any$iv2 = $this$any$iv3;
                                    $i$f$any2 = $i$f$any;
                                }
                            } else {
                                $i$f$any = $i$f$any2;
                            }
                            if (z2) {
                                z = true;
                            } else {
                                $this$any$iv2 = $this$any$iv3;
                                $i$f$any2 = $i$f$any;
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                boolean bBusy = z;
                if (aBusy && bBusy) {
                    int j4 = 0;
                    while (j4 < 2) {
                        float f18 = ((0.45f * t) + (j4 * 0.5f)) % 1.0f;
                        if (j4 == 0) {
                            offsetM3588boximpl = Offset.m3588boximpl(a2);
                            offsetM3588boximpl2 = Offset.m3588boximpl(b2);
                        } else {
                            offsetM3588boximpl = Offset.m3588boximpl(b2);
                            offsetM3588boximpl2 = Offset.m3588boximpl(a2);
                        }
                        Pair pair2 = TuplesKt.to(offsetM3588boximpl, offsetM3588boximpl2);
                        long from = ((Offset) pair2.component1()).getPackedValue();
                        long to = ((Offset) pair2.component2()).getPackedValue();
                        boolean aBusy2 = aBusy;
                        boolean bBusy2 = bBusy;
                        long w3 = w0;
                        long start = drawRelation$p$76(f, Offset.m3604plusMKHz9U(from, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(mid2, from), 0.45f)));
                        long end = drawRelation$p$76(f, Offset.m3604plusMKHz9U(mid2, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(to, mid2), 0.55f)));
                        long pt = Offset.m3603minusMKHz9U(Offset.m3604plusMKHz9U(start, Offset.m3606timestuRUvjQ(Offset.m3603minusMKHz9U(end, start), f18)), OffsetKt.Offset(0.0f, ((float) Math.sin(f18 * 3.1415927f)) * 26 * f));
                        long ammo = ColorKt.Color(e >= 4 ? 4286571519L : e >= 3 ? 4281812815L : 4288585374L);
                        DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, ammo, f * 1.8f, pt, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        if (f18 > 0.9f) {
                            long jColor2 = ColorKt.Color(4294959234L);
                            DrawScope.m4377drawCircleVaOC9Bg$default($this$drawRelation, Color.m3838copywmQWz5c(jColor2, (14 & 1) != 0 ? Color.m3842getAlphaimpl(jColor2) : (1 - f18) * f15, (14 & 2) != 0 ? Color.m3846getRedimpl(jColor2) : 0.0f, (14 & 4) != 0 ? Color.m3845getGreenimpl(jColor2) : 0.0f, (14 & 8) != 0 ? Color.m3843getBlueimpl(jColor2) : 0.0f), f14 * f, end, 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
                        }
                        j4++;
                        aBusy = aBusy2;
                        bBusy = bBusy2;
                        w0 = w3;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
