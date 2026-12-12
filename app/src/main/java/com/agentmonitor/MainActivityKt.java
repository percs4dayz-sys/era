package com.agentmonitor;

import android.content.Context;
import android.content.res.Configuration;
import androidx.activity.compose.BackHandlerKt;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.WebSocket;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001aE\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u000e\u001a)\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u001a\u001a\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0005\u001a7\u0010\u001c\u001a\u00020\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\"\u001a7\u0010#\u001a\u00020\u00012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e2\u0006\u0010%\u001a\u00020\u00152\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010'\u001a#\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010,\u001a?\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010/¨\u00060²\u0006\n\u0010\u0003\u001a\u000201X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u000206X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\u0010\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eX\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u000206X\u008a\u008e\u0002²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u000206X\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u000206X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010C\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010D\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010GX\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u000203X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u000206X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u000206X\u008a\u008e\u0002"}, d2 = {"App", "", "(Landroidx/compose/runtime/Composer;I)V", "route", "Lcom/agentmonitor/Route$Agent;", "Lcom/agentmonitor/AgentSummary;", "HomeScreen", "model", "Lcom/agentmonitor/WorldModel;", "onOpen", "Lkotlin/Function1;", "onHubs", "Lkotlin/Function0;", "onRefresh", "(Lcom/agentmonitor/WorldModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProjectsList", "(Lcom/agentmonitor/WorldModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PartnersScreen", "(Lcom/agentmonitor/WorldModel;Landroidx/compose/runtime/Composer;I)V", "StatusDot", NotificationCompat.CATEGORY_STATUS, "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "AgentCard", "a", "onClick", "(Lcom/agentmonitor/AgentSummary;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "statusLabel", "NewAgentDialog", "hubs", "", "Lcom/agentmonitor/Hub;", "onDismiss", "onStarted", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ChipRow", "options", "selected", "onSelect", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "HubsScreen", "store", "Lcom/agentmonitor/HubStore;", "onBack", "(Lcom/agentmonitor/HubStore;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AgentScreen", "r", "(Lcom/agentmonitor/Route$Agent;Lcom/agentmonitor/WorldModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_debug", "Lcom/agentmonitor/Route;", "tick", "", "tab", "showNew", "", "hub", "profiles", "profile", HintConstants.AUTOFILL_HINT_NAME, "cwd", "error", "busy", "url", "token", "tsUp", "expanded", "text", "summary", "conn", "input", "ws", "Lokhttp3/WebSocket;", "reconnect", "menu", "showHistory"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MainActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentCard$lambda$40(AgentSummary agentSummary, Function0 function0, int i, Composer composer, int i2) {
        AgentCard(agentSummary, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentScreen$lambda$126(Route.Agent agent, WorldModel worldModel, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        AgentScreen(agent, worldModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit App$lambda$8(int i, Composer composer, int i2) {
        App(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChipRow$lambda$68(List list, String str, Function1 function1, int i, Composer composer, int i2) {
        ChipRow(list, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$20(WorldModel worldModel, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        HomeScreen(worldModel, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HubsScreen$lambda$90(HubStore hubStore, Function0 function0, int i, Composer composer, int i2) {
        HubsScreen(hubStore, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NewAgentDialog$lambda$63(List list, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        NewAgentDialog(list, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartnersScreen$lambda$38(WorldModel worldModel, int i, Composer composer, int i2) {
        PartnersScreen(worldModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsList$lambda$29(WorldModel worldModel, Function1 function1, int i, Composer composer, int i2) {
        ProjectsList(worldModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusDot$lambda$39(String str, int i, Composer composer, int i2) {
        StatusDot(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void App(Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Composer $composer2 = $composer.startRestartGroup(1060234419);
        ComposerKt.sourceInformation($composer2, "C(App)67@2675L7,68@2699L28,69@2745L88,70@2850L33,71@2909L108,71@2888L129,77@3054L581,77@3022L613:MainActivity.kt#yo47b6");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1060234419, $changed, -1, "com.agentmonitor.App (MainActivity.kt:66)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(506107985);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new WorldModel(ctx);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            WorldModel model = (WorldModel) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(506109517);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(model.getHubs().isEmpty() ? Route.Hubs.INSTANCE : Route.Home.INSTANCE, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState route$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(506112822);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableIntState tick$delegate = (MutableIntState) value$iv3;
            $composer2.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(App$lambda$5(tick$delegate));
            $composer2.startReplaceGroup(506114785);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(model);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new MainActivityKt$App$1$1(model, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv4, $composer2, 0);
            SurfaceKt.m2223SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(175989902, true, new AnonymousClass2(model, route$delegate, tick$delegate), $composer2, 54), $composer2, 12582918, WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.App$lambda$8($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route App$lambda$2(MutableState<Route> mutableState) {
        MutableState<Route> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$3(MutableState<Route> mutableState, Route route) {
        mutableState.setValue(route);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int App$lambda$5(MutableIntState $tick$delegate) {
        MutableIntState $this$getValue$iv = $tick$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void App$lambda$6(MutableIntState $tick$delegate, int i) {
        $tick$delegate.setIntValue(i);
    }

    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$App$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ WorldModel $model;
        final /* synthetic */ MutableState<Route> $route$delegate;
        final /* synthetic */ MutableIntState $tick$delegate;

        AnonymousClass2(WorldModel worldModel, MutableState<Route> mutableState, MutableIntState mutableIntState) {
            this.$model = worldModel;
            this.$route$delegate = mutableState;
            this.$tick$delegate = mutableIntState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            Object value$iv4;
            Object value$iv5;
            Object value$iv6;
            Object value$iv7;
            Object value$iv8;
            ComposerKt.sourceInformation($composer, "C:MainActivity.kt#yo47b6");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(175989902, $changed, -1, "com.agentmonitor.App.<anonymous> (MainActivity.kt:78)");
            }
            Route r = MainActivityKt.App$lambda$2(this.$route$delegate);
            if (Intrinsics.areEqual(r, Route.Home.INSTANCE)) {
                $composer.startReplaceGroup(-715163945);
                ComposerKt.sourceInformation($composer, "79@3140L14,79@3165L22,79@3201L10,79@3113L99");
                WorldModel worldModel = this.$model;
                $composer.startReplaceGroup(-715163166);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                final MutableState<Route> mutableState = this.$route$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function1() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, (Route.Agent) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv;
                }
                Function1 function1 = (Function1) value$iv6;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-715162358);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                final MutableState<Route> mutableState2 = this.$route$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv7 = new Function0() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv7);
                } else {
                    value$iv7 = it$iv2;
                }
                Function0 function0 = (Function0) value$iv7;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-715161218);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                final MutableIntState mutableIntState = this.$tick$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$5$lambda$4(mutableIntState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv3;
                }
                $composer.endReplaceGroup();
                MainActivityKt.HomeScreen(worldModel, function1, function0, (Function0) value$iv8, $composer, WorldModel.$stable | 3504);
                $composer.endReplaceGroup();
            } else if (Intrinsics.areEqual(r, Route.Hubs.INSTANCE)) {
                $composer.startReplaceGroup(-695118093);
                ComposerKt.sourceInformation($composer, "81@3268L50,82@3347L10,82@3335L22,83@3374L38");
                $composer.startReplaceGroup(-715159034);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$model);
                final WorldModel worldModel2 = this.$model;
                final MutableIntState mutableIntState2 = this.$tick$delegate;
                final MutableState<Route> mutableState3 = this.$route$delegate;
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$7$lambda$6(worldModel2, mutableIntState2, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                final Function0 back = (Function0) value$iv4;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-715156546);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(back);
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function0() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$9$lambda$8(back);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv5;
                }
                $composer.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) value$iv5, $composer, 0, 1);
                MainActivityKt.HubsScreen(this.$model.getStore(), back, $composer, HubStore.$stable);
                $composer.endReplaceGroup();
            } else {
                if (!(r instanceof Route.Agent)) {
                    $composer.startReplaceGroup(-715165047);
                    $composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer.startReplaceGroup(-694902612);
                ComposerKt.sourceInformation($composer, "86@3487L22,86@3475L34,87@3557L22,87@3590L14,87@3526L79");
                $composer.startReplaceGroup(-715152054);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                final MutableState<Route> mutableState4 = this.$route$delegate;
                Object it$iv6 = $composer.rememberedValue();
                if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$11$lambda$10(mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv6;
                }
                $composer.endReplaceGroup();
                BackHandlerKt.BackHandler(false, (Function0) value$iv, $composer, 48, 1);
                Route.Agent agent = (Route.Agent) r;
                WorldModel worldModel3 = this.$model;
                $composer.startReplaceGroup(-715149814);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                final MutableState<Route> mutableState5 = this.$route$delegate;
                Object it$iv7 = $composer.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$13$lambda$12(mutableState5);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv7;
                }
                Function0 function2 = (Function0) value$iv2;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-715148766);
                ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                final MutableState<Route> mutableState6 = this.$route$delegate;
                Object it$iv8 = $composer.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function1() { // from class: com.agentmonitor.MainActivityKt$App$2$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.AnonymousClass2.invoke$lambda$15$lambda$14(mutableState6, (Route.Agent) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv8;
                }
                $composer.endReplaceGroup();
                MainActivityKt.AgentScreen(agent, worldModel3, function2, (Function1) value$iv3, $composer, (WorldModel.$stable << 3) | 3456);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $route$delegate, Route.Agent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.App$lambda$3($route$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $route$delegate) {
            MainActivityKt.App$lambda$3($route$delegate, Route.Hubs.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableIntState $tick$delegate) {
            MainActivityKt.App$lambda$6($tick$delegate, MainActivityKt.App$lambda$5($tick$delegate) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(WorldModel $model, MutableIntState $tick$delegate, MutableState $route$delegate) {
            $model.reloadHubs();
            MainActivityKt.App$lambda$6($tick$delegate, MainActivityKt.App$lambda$5($tick$delegate) + 1);
            MainActivityKt.App$lambda$3($route$delegate, Route.Home.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(Function0 $back) {
            $back.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(MutableState $route$delegate) {
            MainActivityKt.App$lambda$3($route$delegate, Route.Home.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$12(MutableState $route$delegate) {
            MainActivityKt.App$lambda$3($route$delegate, Route.Home.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$14(MutableState $route$delegate, Route.Agent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.App$lambda$3($route$delegate, it);
            return Unit.INSTANCE;
        }
    }

    public static final Route.Agent route(AgentSummary $this$route) {
        Intrinsics.checkNotNullParameter($this$route, "<this>");
        return new Route.Agent($this$route.getHub(), $this$route.getId(), $this$route.getName());
    }

    public static final void HomeScreen(final WorldModel model, final Function1<? super Route.Agent, Unit> onOpen, final Function0<Unit> onHubs, final Function0<Unit> onRefresh, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Composer $composer2;
        final MutableState showNew$delegate;
        Object value$iv3;
        Object value$iv4;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Intrinsics.checkNotNullParameter(onHubs, "onHubs");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Composer $composer3 = $composer.startRestartGroup(212872221);
        ComposerKt.sourceInformation($composer3, "C(HomeScreen)P(!1,2)100@3989L24,100@3972L41,101@4033L34,105@4126L315,111@4463L425,118@4921L150,121@5079L1771,104@4099L2751,151@6902L19,151@6935L32,151@6869L99:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(model) : $composer3.changedInstance(model) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onOpen) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onHubs) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onRefresh) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(212872221, $dirty2, -1, "com.agentmonitor.HomeScreen (MainActivity.kt:99)");
            }
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(-2134620497);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.HomeScreen$lambda$10$lambda$9();
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer3.endReplaceGroup();
            final MutableIntState tab$delegate = (MutableIntState) RememberSaveableKt.m3426rememberSaveable(objArr, (Saver) null, (String) null, (Function0) value$iv, $composer3, 3072, 6);
            $composer3.startReplaceGroup(-2134619079);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState showNew$delegate2 = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            List<Hub> hubs = model.getHubs();
            ScaffoldKt.m2088ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(267788761, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.HomeScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C106@4172L50,106@4234L196,106@4154L277:MainActivity.kt#yo47b6");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(267788761, $changed2, -1, "com.agentmonitor.HomeScreen.<anonymous> (MainActivity.kt:106)");
                        }
                        if (MainActivityKt.HomeScreen$lambda$11(tab$delegate) != 0) {
                            final MutableIntState mutableIntState = tab$delegate;
                            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-840903838, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.HomeScreen.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer5, int $changed3) {
                                    ComposerKt.sourceInformation($composer5, "C106@4174L46:MainActivity.kt#yo47b6");
                                    if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                        $composer5.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-840903838, $changed3, -1, "com.agentmonitor.HomeScreen.<anonymous>.<anonymous> (MainActivity.kt:106)");
                                    }
                                    TextKt.m2373Text4IGK_g(MainActivityKt.HomeScreen$lambda$11(mutableIntState) == 1 ? "Projects" : "Partners", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer4, 54);
                            final Function0<Unit> function0 = onRefresh;
                            final Function0<Unit> function1 = onHubs;
                            AppBarKt.m1452TopAppBarGHTll3U(composableLambdaRememberComposableLambda, null, null, ComposableLambdaKt.rememberComposableLambda(221419853, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.HomeScreen.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope TopAppBar, Composer $composer5, int $changed3) {
                                    Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
                                    ComposerKt.sourceInformation($composer5, "C107@4252L74,108@4343L73:MainActivity.kt#yo47b6");
                                    if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(221419853, $changed3, -1, "com.agentmonitor.HomeScreen.<anonymous>.<anonymous> (MainActivity.kt:107)");
                                        }
                                        IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6622getLambda3$app_debug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                        IconButtonKt.IconButton(function1, null, false, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6630getLambda4$app_debug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), 0.0f, null, null, null, $composer4, 3078, 246);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1494034552, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.HomeScreen.2

                /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$HomeScreen$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: MainActivity.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableIntState $tab$delegate;

                    AnonymousClass1(MutableIntState mutableIntState) {
                        this.$tab$delegate = mutableIntState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableIntState $tab$delegate) {
                        MainActivityKt.HomeScreen$lambda$12($tab$delegate, 0);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope NavigationBar, Composer $composer, int $changed) {
                        Object value$iv;
                        Object value$iv2;
                        Object value$iv3;
                        Intrinsics.checkNotNullParameter(NavigationBar, "$this$NavigationBar");
                        ComposerKt.sourceInformation($composer, "C113@4537L11,113@4509L105,114@4659L11,114@4631L108,115@4784L11,115@4756L108:MainActivity.kt#yo47b6");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed(NavigationBar) ? 4 : 2;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(719068401, $dirty2, -1, "com.agentmonitor.HomeScreen.<anonymous>.<anonymous> (MainActivity.kt:113)");
                        }
                        boolean z = MainActivityKt.HomeScreen$lambda$11(this.$tab$delegate) == 0;
                        $composer.startReplaceGroup(500323232);
                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(this.$tab$delegate);
                        final MutableIntState mutableIntState = this.$tab$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$HomeScreen$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt.C05792.AnonymousClass1.invoke$lambda$1$lambda$0(mutableIntState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer.endReplaceGroup();
                        NavigationBarKt.NavigationBarItem(NavigationBar, z, (Function0) value$iv, ComposableSingletons$MainActivityKt.INSTANCE.m6631getLambda5$app_debug(), null, false, ComposableSingletons$MainActivityKt.INSTANCE.m6632getLambda6$app_debug(), false, null, null, $composer, ($dirty2 & 14) | 1575936, 472);
                        boolean z2 = MainActivityKt.HomeScreen$lambda$11(this.$tab$delegate) == 1;
                        $composer.startReplaceGroup(500327136);
                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changed(this.$tab$delegate);
                        final MutableIntState mutableIntState2 = this.$tab$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function0() { // from class: com.agentmonitor.MainActivityKt$HomeScreen$2$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt.C05792.AnonymousClass1.invoke$lambda$3$lambda$2(mutableIntState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        NavigationBarKt.NavigationBarItem(NavigationBar, z2, (Function0) value$iv2, ComposableSingletons$MainActivityKt.INSTANCE.m6633getLambda7$app_debug(), null, false, ComposableSingletons$MainActivityKt.INSTANCE.m6634getLambda8$app_debug(), false, null, null, $composer, ($dirty2 & 14) | 1575936, 472);
                        boolean z3 = MainActivityKt.HomeScreen$lambda$11(this.$tab$delegate) == 2;
                        $composer.startReplaceGroup(500331136);
                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                        boolean invalid$iv3 = $composer.changed(this.$tab$delegate);
                        final MutableIntState mutableIntState3 = this.$tab$delegate;
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.agentmonitor.MainActivityKt$HomeScreen$2$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt.C05792.AnonymousClass1.invoke$lambda$5$lambda$4(mutableIntState3);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer.endReplaceGroup();
                        NavigationBarKt.NavigationBarItem(NavigationBar, z3, (Function0) value$iv3, ComposableSingletons$MainActivityKt.INSTANCE.m6635getLambda9$app_debug(), null, false, ComposableSingletons$MainActivityKt.INSTANCE.m6601getLambda10$app_debug(), false, null, null, $composer, ($dirty2 & 14) | 1575936, 472);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableIntState $tab$delegate) {
                        MainActivityKt.HomeScreen$lambda$12($tab$delegate, 1);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(MutableIntState $tab$delegate) {
                        MainActivityKt.HomeScreen$lambda$12($tab$delegate, 2);
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C112@4491L387,112@4477L401:MainActivity.kt#yo47b6");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1494034552, $changed2, -1, "com.agentmonitor.HomeScreen.<anonymous> (MainActivity.kt:112)");
                        }
                        NavigationBarKt.m1953NavigationBarHsRjFd4(null, 0L, 0L, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(719068401, true, new AnonymousClass1(tab$delegate), $composer4, 54), $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-348441162, true, new C05803(hubs, tab$delegate, showNew$delegate2), $composer3, 54), 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1322557970, true, new C05814(model, onOpen, onHubs, hubs, tab$delegate), $composer3, 54), $composer3, 805331376, 489);
            if (HomeScreen$lambda$14(showNew$delegate2)) {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-2134527286);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    showNew$delegate = showNew$delegate2;
                    value$iv3 = new Function0() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.HomeScreen$lambda$17$lambda$16(showNew$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                } else {
                    showNew$delegate = showNew$delegate2;
                    value$iv3 = it$iv3;
                }
                Function0 function0 = (Function0) value$iv3;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-2134526217);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 7168) == 2048;
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.HomeScreen$lambda$19$lambda$18(onRefresh, showNew$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                $composer2.endReplaceGroup();
                NewAgentDialog(hubs, function0, (Function0) value$iv4, $composer2, 48);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.HomeScreen$lambda$20(model, onOpen, onHubs, onRefresh, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState HomeScreen$lambda$10$lambda$9() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HomeScreen$lambda$11(MutableIntState $tab$delegate) {
        MutableIntState $this$getValue$iv = $tab$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$12(MutableIntState $tab$delegate, int i) {
        $tab$delegate.setIntValue(i);
    }

    private static final boolean HomeScreen$lambda$14(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$HomeScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C05803 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<Hub> $hubs;
        final /* synthetic */ MutableState<Boolean> $showNew$delegate;
        final /* synthetic */ MutableIntState $tab$delegate;

        C05803(List<Hub> list, MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
            this.$hubs = list;
            this.$tab$delegate = mutableIntState;
            this.$showNew$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showNew$delegate) {
            MainActivityKt.HomeScreen$lambda$15($showNew$delegate, true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C119@5001L18,119@4970L91:MainActivity.kt#yo47b6");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-348441162, $changed, -1, "com.agentmonitor.HomeScreen.<anonymous> (MainActivity.kt:119)");
                }
                if (!this.$hubs.isEmpty() && MainActivityKt.HomeScreen$lambda$11(this.$tab$delegate) != 2) {
                    $composer.startReplaceGroup(1865731240);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$showNew$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$HomeScreen$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.C05803.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    FloatingActionButtonKt.m1805FloatingActionButtonXz6DiA((Function0) value$iv, null, null, 0L, 0L, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6602getLambda11$app_debug(), $composer, 12582918, WebSocketProtocol.PAYLOAD_SHORT);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    }

    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$HomeScreen$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C05814 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ List<Hub> $hubs;
        final /* synthetic */ WorldModel $model;
        final /* synthetic */ Function0<Unit> $onHubs;
        final /* synthetic */ Function1<Route.Agent, Unit> $onOpen;
        final /* synthetic */ MutableIntState $tab$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C05814(WorldModel worldModel, Function1<? super Route.Agent, Unit> function1, Function0<Unit> function0, List<Hub> list, MutableIntState mutableIntState) {
            this.$model = worldModel;
            this.$onOpen = function1;
            this.$onHubs = function0;
            this.$hubs = list;
            this.$tab$delegate = mutableIntState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues pad, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Composer $composer2;
            Function0<ComposeUiNode> function1;
            Object value$iv2;
            Intrinsics.checkNotNullParameter(pad, "pad");
            ComposerKt.sourceInformation($composer, "C122@5096L1748:MainActivity.kt#yo47b6");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(pad) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1322557970, $dirty, -1, "com.agentmonitor.HomeScreen.<anonymous> (MainActivity.kt:122)");
                }
                Modifier modifier$iv = SizeKt.fillMaxSize$default(PaddingKt.padding(Modifier.INSTANCE, pad), 0.0f, 1, null);
                WorldModel worldModel = this.$model;
                final Function1<Route.Agent, Unit> function2 = this.$onOpen;
                Function0<Unit> function3 = this.$onHubs;
                List<Hub> list = this.$hubs;
                MutableIntState mutableIntState = this.$tab$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer);
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u246 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1669188069, "C:MainActivity.kt#yo47b6");
                switch (MainActivityKt.HomeScreen$lambda$11(mutableIntState)) {
                    case 0:
                        $composer.startReplaceGroup(-1669158775);
                        ComposerKt.sourceInformation($composer, "125@5233L22,125@5207L84,126@5312L182,135@6051L7,136@6135L572");
                        $composer.startReplaceGroup(500345515);
                        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(function2);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$HomeScreen$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MainActivityKt.C05814.invoke$lambda$6$lambda$1$lambda$0(function2, (AgentSummary) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer.endReplaceGroup();
                        WorldKt.WorldView(worldModel, (Function1) value$iv, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, $composer, WorldModel.$stable | 384, 24);
                        IconButtonKt.IconButton(function3, $this$invoke_u24lambda_u246.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), false, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6603getLambda12$app_debug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                        $composer2 = $composer;
                        $composer2.startReplaceGroup(500354703);
                        ComposerKt.sourceInformation($composer2, "129@5535L166");
                        if (list.isEmpty()) {
                            TextKt.m2373Text4IGK_g("Add a machine first (computer icon, top right).", PaddingKt.m681padding3ABfNKs($this$invoke_u24lambda_u246.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), Dp.m6300constructorimpl(16)), Color.INSTANCE.m3877getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 390, 0, 131064);
                        }
                        $composer2.endReplaceGroup();
                        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(worldModel.getErrors().entrySet());
                        $composer2.startReplaceGroup(500362542);
                        ComposerKt.sourceInformation($composer2, "*132@5872L10,132@5803L182");
                        if (entry != null) {
                            String name = (String) entry.getKey();
                            String msg = (String) entry.getValue();
                            TextKt.m2373Text4IGK_g(name + ": " + msg, PaddingKt.m681padding3ABfNKs($this$invoke_u24lambda_u246.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m6300constructorimpl(8)), ColorKt.Color(4294937216L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 384, 0, 65528);
                            Unit unit = Unit.INSTANCE;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        $composer2.endReplaceGroup();
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer2.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        final Context ctx = (Context) objConsume;
                        if (!worldModel.getErrors().isEmpty() && !Remote.INSTANCE.tailscaleUp()) {
                            Modifier modifier$iv2 = PaddingKt.m682paddingVpY3zN4(BackgroundKt.m235backgroundbw27NRU(PaddingKt.m685paddingqDBjuR0$default($this$invoke_u24lambda_u246.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, Dp.m6300constructorimpl(28), 7, null), ColorKt.Color(3860867123L), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m6300constructorimpl(12), Dp.m6300constructorimpl(2));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv2 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function1 = constructor2;
                                $composer2.createNode(function1);
                            } else {
                                function1 = constructor2;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer2);
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            }
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i4 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1472485538, "C141@6568L10,141@6476L113,142@6635L29,142@6614L71:MainActivity.kt#yo47b6");
                            TextKt.m2373Text4IGK_g("Can't reach a machine. Tailscale is off.", (Modifier) null, Color.INSTANCE.m3877getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 390, 0, 65530);
                            $composer2.startReplaceGroup(-1571515279);
                            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                            boolean invalid$iv2 = $composer2.changedInstance(ctx);
                            Object it$iv2 = $composer2.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function0() { // from class: com.agentmonitor.MainActivityKt$HomeScreen$4$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.C05814.invoke$lambda$6$lambda$5$lambda$4$lambda$3(ctx);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv2;
                            }
                            $composer2.endReplaceGroup();
                            ButtonKt.TextButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6604getLambda13$app_debug(), $composer2, 805306368, 510);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                        }
                        $composer2.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    case 1:
                        $composer.startReplaceGroup(500393968);
                        ComposerKt.sourceInformation($composer, "145@6747L27");
                        MainActivityKt.ProjectsList(worldModel, function2, $composer, WorldModel.$stable);
                        $composer.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        $composer2 = $composer;
                        break;
                    default:
                        $composer2 = $composer;
                        $composer2.startReplaceGroup(500395626);
                        ComposerKt.sourceInformation($composer2, "146@6799L21");
                        MainActivityKt.PartnersScreen(worldModel, $composer2, WorldModel.$stable);
                        $composer2.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        break;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(Function1 $onOpen, AgentSummary it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $onOpen.invoke(MainActivityKt.route(it));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(Context $ctx) {
            Remote.INSTANCE.openTailscale($ctx);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$17$lambda$16(MutableState $showNew$delegate) {
        HomeScreen$lambda$15($showNew$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeScreen$lambda$19$lambda$18(Function0 $onRefresh, MutableState $showNew$delegate) {
        HomeScreen$lambda$15($showNew$delegate, false);
        $onRefresh.invoke();
        return Unit.INSTANCE;
    }

    public static final void ProjectsList(final WorldModel model, final Function1<? super Route.Agent, Unit> onOpen, Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer $composer3 = $composer.startRestartGroup(-850353726);
        ComposerKt.sourceInformation($composer3, "C(ProjectsList)158@7237L822,158@7113L946:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(model) : $composer3.changedInstance(model) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onOpen) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-850353726, $dirty2, -1, "com.agentmonitor.ProjectsList (MainActivity.kt:155)");
            }
            final List<Hub> hubs = model.getHubs();
            final List<AgentSummary> agents = model.getAgents();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM674PaddingValues0680j_4 = PaddingKt.m674PaddingValues0680j_4(Dp.m6300constructorimpl(12));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(8));
            $composer3.startReplaceGroup(-493039718);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(hubs) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(model))) | $composer3.changedInstance(agents) | (($dirty2 & 112) == 32);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.ProjectsList$lambda$28$lambda$27(hubs, model, agents, onOpen, (LazyListScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM674PaddingValues0680j_4, false, horizontalOrVerticalM561spacedBy0680j_4, null, null, false, (Function1) value$iv, $composer3, 24966, 234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.ProjectsList$lambda$29(model, onOpen, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsList$lambda$28$lambda$27(List $hubs, WorldModel $model, List $agents, final Function1 $onOpen, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if ($hubs.isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6605getLambda14$app_debug(), 3, null);
        }
        for (Map.Entry<String, String> entry : $model.getErrors().entrySet()) {
            final String name = entry.getKey();
            final String msg = entry.getValue();
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(872504755, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$1$1$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C161@7439L11,161@7480L10,161@7397L104:MainActivity.kt#yo47b6");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(872504755, $changed, -1, "com.agentmonitor.ProjectsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:161)");
                    }
                    TextKt.m2373Text4IGK_g(name + ": " + msg, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
        }
        List $this$forEach$iv = $hubs;
        for (Object element$iv : $this$forEach$iv) {
            final Hub hub = (Hub) element$iv;
            List $this$filter$iv = $agents;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                AgentSummary it = (AgentSummary) element$iv$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                if (Intrinsics.areEqual(it.getHub().getId(), hub.getId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$forEach$iv = $this$forEach$iv2;
            }
            Iterable $this$forEach$iv3 = $this$forEach$iv;
            final List mine = (List) destination$iv$iv;
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(316475833, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$1$1$2$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                    invoke(lazyItemScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    ComposerKt.sourceInformation($composer, "C165@7661L10,165@7624L100:MainActivity.kt#yo47b6");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(316475833, $changed, -1, "com.agentmonitor.ProjectsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:165)");
                    }
                    TextKt.m2373Text4IGK_g(hub.getName(), PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6300constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 48, 0, 65532);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), 3, null);
            if (mine.isEmpty() && !$model.getErrors().containsKey(hub.getName())) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6606getLambda15$app_debug(), 3, null);
            }
            final Function1 key$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivityKt.ProjectsList$lambda$28$lambda$27$lambda$26$lambda$23((AgentSummary) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$lambda$28$lambda$27$lambda$26$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((AgentSummary) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(AgentSummary agentSummary) {
                    return null;
                }
            };
            LazyColumn.items(mine.size(), new Function1<Integer, Object>() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$lambda$28$lambda$27$lambda$26$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke(mine.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$lambda$28$lambda$27$lambda$26$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke(mine.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$lambda$28$lambda$27$lambda$26$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it2, Composer $composer, int $changed) {
                    Object value$iv;
                    ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it2) ? 32 : 16;
                    }
                    if (($dirty & 147) == 146 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    int $changed2 = $dirty & 14;
                    final AgentSummary a = (AgentSummary) mine.get(it2);
                    $composer.startReplaceGroup(234996353);
                    ComposerKt.sourceInformation($composer, "C*169@8020L21,169@8007L34:MainActivity.kt#yo47b6");
                    $composer.startReplaceGroup(-1516439723);
                    ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                    boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(a)) || ($changed2 & 48) == 32) | $composer.changed($onOpen);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final Function1 function1 = $onOpen;
                        value$iv = (Function0) new Function0<Unit>() { // from class: com.agentmonitor.MainActivityKt$ProjectsList$1$1$2$3$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function1.invoke(MainActivityKt.route(a));
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    MainActivityKt.AgentCard(a, (Function0) value$iv, $composer, ($changed2 >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            $this$forEach$iv = $this$forEach$iv3;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ProjectsList$lambda$28$lambda$27$lambda$26$lambda$23(AgentSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHub().getId() + it.getId();
    }

    public static final void PartnersScreen(final WorldModel model, Composer $composer, final int $changed) {
        Object value$iv;
        Object answer$iv$iv$iv;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer $composer2 = $composer.startRestartGroup(732007214);
        ComposerKt.sourceInformation($composer2, "C(PartnersScreen)179@8452L2776,179@8328L2900:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        int i = 2;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(model) : $composer2.changedInstance(model) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(732007214, $dirty2, -1, "com.agentmonitor.PartnersScreen (MainActivity.kt:175)");
            }
            final Map<Squad, Float> mapShares = model.shares();
            Iterable $this$groupBy$iv = model.getWork().entrySet();
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupBy$iv) {
                String k = (String) ((Map.Entry) element$iv$iv).getKey();
                Iterable $this$groupBy$iv2 = $this$groupBy$iv;
                Squad squadSquadOf = RobotsKt.squadOf(StringsKt.substringBefore$default(k, '|', (String) null, i, (Object) null), StringsKt.substringAfter$default(k, '|', (String) null, i, (Object) null));
                Object value$iv$iv$iv = destination$iv$iv.get(squadSquadOf);
                if (value$iv$iv$iv == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv.put(squadSquadOf, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv;
                }
                List list$iv$iv = (List) answer$iv$iv$iv;
                list$iv$iv.add(element$iv$iv);
                $this$groupBy$iv = $this$groupBy$iv2;
                i = 2;
            }
            final Map destination$iv$iv2 = new LinkedHashMap(MapsKt.mapCapacity(destination$iv$iv.size()));
            Iterable $this$associateByTo$iv$iv$iv = destination$iv$iv.entrySet();
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                Object key = it$iv$iv.getKey();
                List<Map.Entry> v = (List) ((Map.Entry) element$iv$iv$iv).getValue();
                double dDoubleValue = 0.0d;
                for (Map.Entry it : v) {
                    dDoubleValue += ((Number) it.getValue()).doubleValue();
                }
                destination$iv$iv2.put(key, Double.valueOf(dDoubleValue / 3600.0d));
            }
            boolean z = true;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM674PaddingValues0680j_4 = PaddingKt.m674PaddingValues0680j_4(Dp.m6300constructorimpl(12));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM561spacedBy0680j_4 = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(8));
            $composer2.startReplaceGroup(-1100966629);
            ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
            if (($dirty2 & 14) != 4 && (($dirty2 & 8) == 0 || !$composer2.changedInstance(model))) {
                z = false;
            }
            boolean invalid$iv = $composer2.changedInstance(destination$iv$iv2) | z | $composer2.changedInstance(mapShares);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.PartnersScreen$lambda$37$lambda$36(model, destination$iv$iv2, mapShares, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM674PaddingValues0680j_4, false, horizontalOrVerticalM561spacedBy0680j_4, null, null, false, (Function1) value$iv, $composer2, 24966, 234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.PartnersScreen$lambda$38(model, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartnersScreen$lambda$37$lambda$36(final WorldModel $model, final Map $bySquad, final Map $shares, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1451860506, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$1$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                String str;
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C183@8703L10,181@8481L244,184@8811L10,184@8738L94:MainActivity.kt#yo47b6");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1451860506, $changed, -1, "com.agentmonitor.PartnersScreen.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:181)");
                    }
                    if ($model.getFallen()) {
                        str = "This world has fallen. Rebuild it from the World tab.";
                    } else {
                        String title = $model.getEra().getTitle();
                        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf($model.getCycleHours())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        str = "Era: " + title + " · " + str2 + "h of work this world";
                    }
                    TextKt.m2373Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 0, 0, 65534);
                    TextKt.m2373Text4IGK_g("Worlds rebuilt so far: " + $model.getPastWorlds(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(868072195, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$1$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                ComposerKt.sourceInformation($composer, "C187@8920L10,187@8870L113,191@9273L10,188@9027L267:MainActivity.kt#yo47b6");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(868072195, $changed, -1, "com.agentmonitor.PartnersScreen.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:187)");
                    }
                    TextKt.m2373Text4IGK_g("Friends and enemies", PaddingKt.m685paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6300constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 54, 0, 65532);
                    if ($model.getRelations().isEmpty()) {
                        TextKt.m2373Text4IGK_g("No alliances or rivalries yet. Squads that often work at the same time become allies; busy squads that never overlap become rivals (judged on the past week).", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65534);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 3, null);
        final List<Relation> relations = $model.getRelations();
        final Function1 contentType$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$lambda$37$lambda$36$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((Relation) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Relation relation) {
                return null;
            }
        };
        LazyColumn.items(relations.size(), null, new Function1<Integer, Object>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$lambda$37$lambda$36$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(relations.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$lambda$37$lambda$36$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                final Relation r = (Relation) relations.get(it);
                $composer.startReplaceGroup(398150576);
                ComposerKt.sourceInformation($composer, "C*194@9393L621,194@9355L659:MainActivity.kt#yo47b6");
                CardKt.ElevatedCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(-227939513, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$1$1$3$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope ElevatedCard, Composer $composer2, int $changed2) {
                        Function0<ComposeUiNode> function0;
                        String str;
                        Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
                        ComposerKt.sourceInformation($composer2, "C195@9411L589:MainActivity.kt#yo47b6");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-227939513, $changed2, -1, "com.agentmonitor.PartnersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:195)");
                            }
                            Modifier modifier$iv = PaddingKt.m681padding3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(12));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            Relation relation = r;
                            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function0 = constructor;
                                $composer2.createNode(function0);
                            } else {
                                function0 = constructor;
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer2);
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i3 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, -636420115, "C196@9510L64,197@9595L54,198@9670L96,200@9961L10,199@9787L195:MainActivity.kt#yo47b6");
                            TextKt.m2373Text4IGK_g(relation.getA().getLabel(), (Modifier) null, relation.getA().getColor(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131034);
                            TextKt.m2373Text4IGK_g(relation.getBond() == Bond.ALLIES ? "  🤝  " : "  ⚔  ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            TextKt.m2373Text4IGK_g(relation.getB().getLabel(), RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), relation.getB().getColor(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131032);
                            if (relation.getBond() == Bond.ALLIES) {
                                str = "allies · " + ((int) (relation.getTogether() * 100)) + "% side by side";
                            } else {
                                str = "rivals · " + relation.getLeader().getLabel() + " leads";
                            }
                            TextKt.m2373Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 24582, 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        final List items$iv = CollectionsKt.toList(Squad.getEntries());
        final Function1 contentType$iv2 = new Function1() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$lambda$37$lambda$36$$inlined$items$default$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((Squad) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Squad squad) {
                return null;
            }
        };
        LazyColumn.items(items$iv.size(), null, new Function1<Integer, Object>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$lambda$37$lambda$36$$inlined$items$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv2.invoke(items$iv.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$lambda$37$lambda$36$$inlined$items$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                final Squad squad = (Squad) items$iv.get(it);
                $composer.startReplaceGroup(398890205);
                ComposerKt.sourceInformation($composer, "C*207@10288L924,207@10250L962:MainActivity.kt#yo47b6");
                Iterable $this$filter$iv = $model.getAgents();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    AgentSummary it2 = (AgentSummary) element$iv$iv;
                    if (RobotsKt.squadOf(it2.getProfile(), it2.getName()) == squad) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                final List mine = (List) destination$iv$iv;
                if (mine.isEmpty()) {
                    Double d = (Double) $bySquad.get(squad);
                    if ((d != null ? d.doubleValue() : 0.0d) <= 0.0d) {
                        $composer.endReplaceGroup();
                    } else {
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        final Map map = $bySquad;
                        final Map map2 = $shares;
                        CardKt.ElevatedCard(modifierFillMaxWidth$default, null, null, null, ComposableLambdaKt.rememberComposableLambda(-781825964, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$1$1$4$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope ElevatedCard, Composer $composer2, int $changed2) {
                                Function0<ComposeUiNode> function0;
                                String label;
                                String lowerCase;
                                String status;
                                Function0<ComposeUiNode> function1;
                                int count$iv;
                                Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
                                ComposerKt.sourceInformation($composer2, "C208@10306L892:MainActivity.kt#yo47b6");
                                if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-781825964, $changed2, -1, "com.agentmonitor.PartnersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:208)");
                                    }
                                    Modifier modifier$iv = PaddingKt.m681padding3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(12));
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                    List<AgentSummary> list = mine;
                                    Squad squad2 = squad;
                                    Map<Squad, Double> map3 = map;
                                    Map<Squad, Float> map4 = map2;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv = (390 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function0 = constructor;
                                        $composer2.createNode(function0);
                                    } else {
                                        function0 = constructor;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer2);
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                    }
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    int i3 = ((390 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -635522882, "C209@10405L177,211@10603L29,212@10653L527:MainActivity.kt#yo47b6");
                                    AgentSummary agentSummary = (AgentSummary) CollectionsKt.firstOrNull((List) list);
                                    if (agentSummary == null || (label = agentSummary.getName()) == null) {
                                        label = squad2.getLabel();
                                    }
                                    String str = label;
                                    AgentSummary agentSummary2 = (AgentSummary) CollectionsKt.firstOrNull((List) list);
                                    if (agentSummary2 == null || (lowerCase = agentSummary2.getProfile()) == null) {
                                        lowerCase = squad2.getLabel().toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    }
                                    String str2 = lowerCase;
                                    AgentSummary agentSummary3 = (AgentSummary) CollectionsKt.firstOrNull((List) list);
                                    if (agentSummary3 == null || (status = agentSummary3.getStatus()) == null) {
                                        status = "idle";
                                    }
                                    RobotsKt.m6668RobotAvatarjt2gSs(str, str2, status, Dp.m6300constructorimpl(44), $composer2, 3072, 0);
                                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(12)), $composer2, 6);
                                    Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                    ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer2.startReusableNode();
                                    if ($composer2.getInserting()) {
                                        function1 = constructor2;
                                        $composer2.createNode(function1);
                                    } else {
                                        function1 = constructor2;
                                        $composer2.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer2);
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                    }
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i5 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer2, 239527587, "C213@10707L68,215@10929L10,214@10800L150,217@11137L10,216@10975L183:MainActivity.kt#yo47b6");
                                    TextKt.m2373Text4IGK_g(squad2.getLabel(), (Modifier) null, squad2.getColor(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131034);
                                    int size = list.size();
                                    List<AgentSummary> $this$count$iv = list;
                                    int $i$f$count = 0;
                                    if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                                        count$iv = 0;
                                    } else {
                                        count$iv = 0;
                                        for (Object element$iv : $this$count$iv) {
                                            AgentSummary it3 = (AgentSummary) element$iv;
                                            $this$count$iv = $this$count$iv;
                                            $i$f$count = $i$f$count;
                                            if (Intrinsics.areEqual(it3.getStatus(), "working")) {
                                                count$iv++;
                                                if (count$iv < 0) {
                                                    CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                    }
                                    TextKt.m2373Text4IGK_g(size + " robots · " + count$iv + " working", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                                    Double d2 = map3.get(squad2);
                                    String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                    Float f = map4.get(squad2);
                                    TextKt.m2373Text4IGK_g(str3 + "h built · " + ((int) ((f != null ? f.floatValue() : 0.0f) * 100)) + "% of the world", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    $composer2.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    ComposerKt.sourceInformationMarkerEnd($composer2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer2.skipToGroupEnd();
                            }
                        }, $composer, 54), $composer, 24582, 14);
                        $composer.endReplaceGroup();
                    }
                } else {
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    final Map<Squad, Double> map3 = $bySquad;
                    final Map<Squad, Float> map4 = $shares;
                    CardKt.ElevatedCard(modifierFillMaxWidth$default2, null, null, null, ComposableLambdaKt.rememberComposableLambda(-781825964, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$PartnersScreen$1$1$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope ElevatedCard, Composer $composer2, int $changed2) {
                            Function0<ComposeUiNode> function0;
                            String label;
                            String lowerCase;
                            String status;
                            Function0<ComposeUiNode> function1;
                            int count$iv;
                            Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
                            ComposerKt.sourceInformation($composer2, "C208@10306L892:MainActivity.kt#yo47b6");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-781825964, $changed2, -1, "com.agentmonitor.PartnersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:208)");
                                }
                                Modifier modifier$iv = PaddingKt.m681padding3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(12));
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                List<AgentSummary> list = mine;
                                Squad squad2 = squad;
                                Map<Squad, Double> map5 = map3;
                                Map<Squad, Float> map6 = map4;
                                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv = (390 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function0 = constructor;
                                    $composer2.createNode(function0);
                                } else {
                                    function0 = constructor;
                                    $composer2.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer2);
                                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                }
                                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                int i3 = ((390 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer2, -635522882, "C209@10405L177,211@10603L29,212@10653L527:MainActivity.kt#yo47b6");
                                AgentSummary agentSummary = (AgentSummary) CollectionsKt.firstOrNull((List) list);
                                if (agentSummary == null || (label = agentSummary.getName()) == null) {
                                    label = squad2.getLabel();
                                }
                                String str = label;
                                AgentSummary agentSummary2 = (AgentSummary) CollectionsKt.firstOrNull((List) list);
                                if (agentSummary2 == null || (lowerCase = agentSummary2.getProfile()) == null) {
                                    lowerCase = squad2.getLabel().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                }
                                String str2 = lowerCase;
                                AgentSummary agentSummary3 = (AgentSummary) CollectionsKt.firstOrNull((List) list);
                                if (agentSummary3 == null || (status = agentSummary3.getStatus()) == null) {
                                    status = "idle";
                                }
                                RobotsKt.m6668RobotAvatarjt2gSs(str, str2, status, Dp.m6300constructorimpl(44), $composer2, 3072, 0);
                                SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(12)), $composer2, 6);
                                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv2 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!($composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer2.startReusableNode();
                                if ($composer2.getInserting()) {
                                    function1 = constructor2;
                                    $composer2.createNode(function1);
                                } else {
                                    function1 = constructor2;
                                    $composer2.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer2);
                                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                }
                                Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i5 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 239527587, "C213@10707L68,215@10929L10,214@10800L150,217@11137L10,216@10975L183:MainActivity.kt#yo47b6");
                                TextKt.m2373Text4IGK_g(squad2.getLabel(), (Modifier) null, squad2.getColor(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131034);
                                int size = list.size();
                                List<AgentSummary> $this$count$iv = list;
                                int $i$f$count = 0;
                                if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                                    count$iv = 0;
                                } else {
                                    count$iv = 0;
                                    for (Object element$iv : $this$count$iv) {
                                        AgentSummary it3 = (AgentSummary) element$iv;
                                        $this$count$iv = $this$count$iv;
                                        $i$f$count = $i$f$count;
                                        if (Intrinsics.areEqual(it3.getStatus(), "working")) {
                                            count$iv++;
                                            if (count$iv < 0) {
                                                CollectionsKt.throwCountOverflow();
                                            }
                                        }
                                    }
                                }
                                TextKt.m2373Text4IGK_g(size + " robots · " + count$iv + " working", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                                Double d2 = map5.get(squad2);
                                String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                Float f = map6.get(squad2);
                                TextKt.m2373Text4IGK_g(str3 + "h built · " + ((int) ((f != null ? f.floatValue() : 0.0f) * 100)) + "% of the world", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 24582, 14);
                    $composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final void StatusDot(final String status, Composer $composer, final int $changed) {
        long color;
        Intrinsics.checkNotNullParameter(status, "status");
        Composer $composer2 = $composer.startRestartGroup(-1293167624);
        ComposerKt.sourceInformation($composer2, "C(StatusDot)232@11427L56:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(status) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1293167624, $dirty, -1, "com.agentmonitor.StatusDot (MainActivity.kt:226)");
            }
            if (Intrinsics.areEqual(status, "working")) {
                color = ColorKt.Color(4281245275L);
            } else {
                color = Intrinsics.areEqual(status, "idle") ? ColorKt.Color(4292911360L) : ColorKt.Color(4288585374L);
            }
            BoxKt.Box(BackgroundKt.m235backgroundbw27NRU(SizeKt.m726size3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(10)), color, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.StatusDot$lambda$39(status, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void AgentCard(final AgentSummary a, final Function0<Unit> onClick, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer3 = $composer.startRestartGroup(1061988250);
        ComposerKt.sourceInformation($composer3, "C(AgentCard)237@11624L926,237@11557L993:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(a) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onClick) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1061988250, $dirty2, -1, "com.agentmonitor.AgentCard (MainActivity.kt:236)");
            }
            $composer2 = $composer3;
            CardKt.ElevatedCard(ClickableKt.m269clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, onClick, 7, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(2102679061, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope ElevatedCard, Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    Intrinsics.checkNotNullParameter(ElevatedCard, "$this$ElevatedCard");
                    ComposerKt.sourceInformation($composer4, "C238@11634L910:MainActivity.kt#yo47b6");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2102679061, $changed2, -1, "com.agentmonitor.AgentCard.<anonymous> (MainActivity.kt:238)");
                        }
                        Modifier modifier$iv = PaddingKt.m681padding3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(12));
                        AgentSummary agentSummary = a;
                        ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function0 = constructor;
                            $composer4.createNode(function0);
                        } else {
                            function0 = constructor;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer4);
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2067735910, "C239@11680L434,247@12161L10,247@12206L11,247@12127L172:MainActivity.kt#yo47b6");
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function1 = constructor2;
                            $composer4.createNode(function1);
                        } else {
                            function1 = constructor2;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer4);
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i4 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u241_u24lambda_u240 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1114716161, "C240@11750L47,241@11814L28,242@11859L19,243@11895L28,244@11940L78,245@12078L10,245@12035L65:MainActivity.kt#yo47b6");
                        RobotsKt.m6668RobotAvatarjt2gSs(agentSummary.getName(), agentSummary.getProfile(), agentSummary.getStatus(), Dp.m6300constructorimpl(36), $composer4, 3072, 0);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer4, 6);
                        MainActivityKt.StatusDot(agentSummary.getStatus(), $composer4, 0);
                        SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer4, 6);
                        TextKt.m2373Text4IGK_g(agentSummary.getName(), RowScope.weight$default($this$invoke_u24lambda_u241_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131036);
                        TextKt.m2373Text4IGK_g(MainActivityKt.statusLabel(agentSummary), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, 0, 0, 65534);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        TextKt.m2373Text4IGK_g(agentSummary.getCwd(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6239getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, 0, 3120, 55290);
                        $composer4.startReplaceGroup(-1318752571);
                        ComposerKt.sourceInformation($composer4, "250@12358L29,251@12404L116");
                        if (!StringsKt.isBlank(agentSummary.getPreview())) {
                            SpacerKt.Spacer(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(6)), $composer4, 6);
                            TextKt.m2373Text4IGK_g(agentSummary.getPreview(), (Modifier) null, 0L, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6239getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3120, 120758);
                        }
                        $composer4.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.AgentCard$lambda$40(a, onClick, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String statusLabel(AgentSummary a) {
        String t;
        Intrinsics.checkNotNullParameter(a, "a");
        long ago = RangesKt.coerceAtLeast((long) ((System.currentTimeMillis() / 1000.0d) - a.getLastOutput()), 0L);
        if (ago < 60) {
            t = ago + "s";
        } else if (ago < 3600) {
            t = (ago / ((long) 60)) + "m";
        } else {
            t = (ago / ((long) 3600)) + "h";
        }
        String status = a.getStatus();
        if (Intrinsics.areEqual(status, "working")) {
            return "working";
        }
        if (Intrinsics.areEqual(status, "idle")) {
            return "waiting · " + t;
        }
        String exitInfo = a.getExitInfo();
        return exitInfo == null ? "exited" : exitInfo;
    }

    public static final void NewAgentDialog(final List<Hub> hubs, final Function0<Unit> onDismiss, Function0<Unit> onStarted, Composer $composer, int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv$iv;
        Object value$iv8;
        Composer $composer2;
        final int i;
        final Function0<Unit> function0;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(hubs, "hubs");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        Composer $composer3 = $composer.startRestartGroup(-2133708411);
        ComposerKt.sourceInformation($composer3, "C(NewAgentDialog)274@13109L41,275@13171L45,276@13236L37,277@13290L31,278@13337L31,279@13386L42,280@13445L34,281@13496L24,283@13546L309,283@13526L329,304@14628L391,314@15045L54,294@13968L634,291@13861L1245:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(hubs) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onStarted) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2133708411, $dirty2, -1, "com.agentmonitor.NewAgentDialog (MainActivity.kt:273)");
            }
            $composer3.startReplaceGroup(-540869374);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.first((List) hubs), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState hub$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-540867386);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.listOf("claude"), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState profiles$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-540865314);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("claude", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState profile$delegate = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-540863592);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            MutableState name$delegate = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-540862088);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            MutableState cwd$delegate = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-540860509);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            MutableState error$delegate = (MutableState) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-540858629);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv7;
            }
            MutableState busy$delegate = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Hub hubNewAgentDialog$lambda$42 = NewAgentDialog$lambda$42(hub$delegate);
            $composer3.startReplaceGroup(-540855122);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new MainActivityKt$NewAgentDialog$1$1(hub$delegate, profiles$delegate, profile$delegate, error$delegate, null);
                $composer3.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv8;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(hubNewAgentDialog$lambda$42, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv8, $composer3, 0);
            $composer2 = $composer3;
            i = $changed;
            function0 = onStarted;
            function1 = onDismiss;
            AndroidAlertDialog_androidKt.m1440AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(-2125278259, true, new C05842(scope, onStarted, busy$delegate, profile$delegate, hub$delegate, name$delegate, cwd$delegate, error$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(1131104463, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.NewAgentDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C314@15047L50:MainActivity.kt#yo47b6");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1131104463, $changed2, -1, "com.agentmonitor.NewAgentDialog.<anonymous> (MainActivity.kt:314)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6608getLambda17$app_debug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, ComposableSingletons$MainActivityKt.INSTANCE.m6609getLambda18$app_debug(), ComposableLambdaKt.rememberComposableLambda(-426772398, true, new C05864(hubs, hub$delegate, profiles$delegate, profile$delegate, name$delegate, cwd$delegate, error$delegate), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 3) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            function1 = onDismiss;
            i = $changed;
            function0 = onStarted;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.NewAgentDialog$lambda$63(hubs, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Hub NewAgentDialog$lambda$42(MutableState<Hub> mutableState) {
        MutableState<Hub> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NewAgentDialog$lambda$43(MutableState<Hub> mutableState, Hub hub) {
        mutableState.setValue(hub);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> NewAgentDialog$lambda$45(MutableState<List<String>> mutableState) {
        MutableState<List<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NewAgentDialog$lambda$48(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NewAgentDialog$lambda$49(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NewAgentDialog$lambda$51(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NewAgentDialog$lambda$52(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NewAgentDialog$lambda$54(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NewAgentDialog$lambda$55(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NewAgentDialog$lambda$57(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean NewAgentDialog$lambda$60(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NewAgentDialog$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$NewAgentDialog$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C05864 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $cwd$delegate;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ MutableState<Hub> $hub$delegate;
        final /* synthetic */ List<Hub> $hubs;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<String> $profile$delegate;
        final /* synthetic */ MutableState<List<String>> $profiles$delegate;

        C05864(List<Hub> list, MutableState<Hub> mutableState, MutableState<List<String>> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) {
            this.$hubs = list;
            this.$hub$delegate = mutableState;
            this.$profiles$delegate = mutableState2;
            this.$profile$delegate = mutableState3;
            this.$name$delegate = mutableState4;
            this.$cwd$delegate = mutableState5;
            this.$error$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            Object value$iv4;
            ComposerKt.sourceInformation($composer, "C295@13982L610:MainActivity.kt#yo47b6");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-426772398, $changed, -1, "com.agentmonitor.NewAgentDialog.<anonymous> (MainActivity.kt:295)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(8));
            final List<Hub> list = this.$hubs;
            final MutableState<Hub> mutableState = this.$hub$delegate;
            MutableState<List<String>> mutableState2 = this.$profiles$delegate;
            final MutableState<String> mutableState3 = this.$profile$delegate;
            final MutableState<String> mutableState4 = this.$name$delegate;
            final MutableState<String> mutableState5 = this.$cwd$delegate;
            MutableState<String> mutableState6 = this.$error$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1396448221, "C296@14097L42,296@14057L82,297@14183L16,297@14156L43,298@14240L13,298@14216L94,299@14350L12,299@14327L170:MainActivity.kt#yo47b6");
            List<Hub> $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((Hub) item$iv$iv).getName());
                $this$map$iv = $this$map$iv;
            }
            ArrayList arrayList = (List) destination$iv$iv;
            String name = MainActivityKt.NewAgentDialog$lambda$42(mutableState).getName();
            $composer.startReplaceGroup(924785409);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(list);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$NewAgentDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05864.invoke$lambda$11$lambda$3$lambda$2(list, mutableState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            MainActivityKt.ChipRow(arrayList, name, (Function1) value$iv, $composer, 0);
            List listNewAgentDialog$lambda$45 = MainActivityKt.NewAgentDialog$lambda$45(mutableState2);
            String strNewAgentDialog$lambda$48 = MainActivityKt.NewAgentDialog$lambda$48(mutableState3);
            $composer.startReplaceGroup(924788135);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.agentmonitor.MainActivityKt$NewAgentDialog$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05864.invoke$lambda$11$lambda$5$lambda$4(mutableState3, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer.endReplaceGroup();
            MainActivityKt.ChipRow(listNewAgentDialog$lambda$45, strNewAgentDialog$lambda$48, (Function1) value$iv2, $composer, 384);
            String strNewAgentDialog$lambda$51 = MainActivityKt.NewAgentDialog$lambda$51(mutableState4);
            $composer.startReplaceGroup(924789956);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.agentmonitor.MainActivityKt$NewAgentDialog$4$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05864.invoke$lambda$11$lambda$7$lambda$6(mutableState4, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strNewAgentDialog$lambda$51, (Function1<? super String, Unit>) value$iv3, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MainActivityKt.INSTANCE.m6610getLambda19$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 8257468);
            String strNewAgentDialog$lambda$54 = MainActivityKt.NewAgentDialog$lambda$54(mutableState5);
            $composer.startReplaceGroup(924793475);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new Function1() { // from class: com.agentmonitor.MainActivityKt$NewAgentDialog$4$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05864.invoke$lambda$11$lambda$9$lambda$8(mutableState5, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strNewAgentDialog$lambda$54, (Function1<? super String, Unit>) value$iv4, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MainActivityKt.INSTANCE.m6612getLambda20$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MainActivityKt.INSTANCE.m6613getLambda21$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 14155824, 12582912, 0, 8257340);
            String it = MainActivityKt.NewAgentDialog$lambda$57(mutableState6);
            $composer.startReplaceGroup(924798992);
            ComposerKt.sourceInformation($composer, "*301@14558L11,301@14527L49");
            if (it != null) {
                TextKt.m2373Text4IGK_g(it, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 0, 0, 131066);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$3$lambda$2(List $hubs, MutableState $hub$delegate, String n) {
            Intrinsics.checkNotNullParameter(n, "n");
            List $this$first$iv = $hubs;
            for (Object element$iv : $this$first$iv) {
                Hub it = (Hub) element$iv;
                if (Intrinsics.areEqual(it.getName(), n)) {
                    MainActivityKt.NewAgentDialog$lambda$43($hub$delegate, (Hub) element$iv);
                    return Unit.INSTANCE;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$5$lambda$4(MutableState $profile$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.NewAgentDialog$lambda$49($profile$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$7$lambda$6(MutableState $name$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.NewAgentDialog$lambda$52($name$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$9$lambda$8(MutableState $cwd$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.NewAgentDialog$lambda$55($cwd$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$NewAgentDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C05842 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<String> $cwd$delegate;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ MutableState<Hub> $hub$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function0<Unit> $onStarted;
        final /* synthetic */ MutableState<String> $profile$delegate;
        final /* synthetic */ CoroutineScope $scope;

        C05842(CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Hub> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) {
            this.$scope = coroutineScope;
            this.$onStarted = function0;
            this.$busy$delegate = mutableState;
            this.$profile$delegate = mutableState2;
            this.$hub$delegate = mutableState3;
            this.$name$delegate = mutableState4;
            this.$cwd$delegate = mutableState5;
            this.$error$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0049  */
        public final void invoke(Composer $composer, int $changed) {
            boolean z;
            ComposerKt.sourceInformation($composer, "C305@14704L286,305@14642L367:MainActivity.kt#yo47b6");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2125278259, $changed, -1, "com.agentmonitor.NewAgentDialog.<anonymous> (MainActivity.kt:305)");
            }
            if (!MainActivityKt.NewAgentDialog$lambda$60(this.$busy$delegate)) {
                z = MainActivityKt.NewAgentDialog$lambda$48(this.$profile$delegate).length() > 0;
            }
            $composer.startReplaceGroup(1822980566);
            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changed(this.$onStarted);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$busy$delegate;
            final MutableState<Hub> mutableState2 = this.$hub$delegate;
            final MutableState<String> mutableState3 = this.$name$delegate;
            final MutableState<String> mutableState4 = this.$profile$delegate;
            final MutableState<String> mutableState5 = this.$cwd$delegate;
            final Function0<Unit> function0 = this.$onStarted;
            final MutableState<String> mutableState6 = this.$error$delegate;
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$NewAgentDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.C05842.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, function0, mutableState6);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) value$iv, null, z, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6607getLambda16$app_debug(), $composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $busy$delegate, MutableState $hub$delegate, MutableState $name$delegate, MutableState $profile$delegate, MutableState $cwd$delegate, Function0 $onStarted, MutableState $error$delegate) {
            MainActivityKt.NewAgentDialog$lambda$61($busy$delegate, true);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$NewAgentDialog$2$1$1$1($hub$delegate, $name$delegate, $profile$delegate, $cwd$delegate, $onStarted, $error$delegate, $busy$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    public static final void ChipRow(final List<String> options, final String selected, final Function1<? super String, Unit> onSelect, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-113469532);
        ComposerKt.sourceInformation($composer2, "C(ChipRow)P(1,2)320@15239L21,320@15209L229:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(options) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onSelect) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-113469532, $dirty, -1, "com.agentmonitor.ChipRow (MainActivity.kt:319)");
            }
            Modifier modifier$iv = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer2);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159387881, "C:MainActivity.kt#yo47b6");
            $composer2.startReplaceGroup(1209526628);
            ComposerKt.sourceInformation($composer2, "*321@15391L16,321@15417L12,321@15343L87");
            List<String> $this$forEach$iv = options;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final String it = (String) element$iv;
                boolean zAreEqual = Intrinsics.areEqual(it, selected);
                int $i$f$forEach2 = $i$f$forEach;
                $composer2.startReplaceGroup(-1134253872);
                ComposerKt.sourceInformation($composer2, "CC(remember):MainActivity.kt#9igjgp");
                int $dirty2 = $dirty;
                boolean invalid$iv = (($dirty & 896) == 256) | $composer2.changed(it);
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.ChipRow$lambda$67$lambda$66$lambda$65$lambda$64(onSelect, it);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                ChipKt.FilterChip(zAreEqual, (Function0) value$iv, ComposableLambdaKt.rememberComposableLambda(-15935581, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$ChipRow$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C321@15419L8:MainActivity.kt#yo47b6");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-15935581, $changed2, -1, "com.agentmonitor.ChipRow.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:321)");
                        }
                        TextKt.m2373Text4IGK_g(it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, false, null, null, null, null, null, null, null, $composer2, 384, 0, 4088);
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                $dirty = $dirty2;
                $changed$iv$iv$iv = $changed$iv$iv$iv;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.ChipRow$lambda$68(options, selected, onSelect, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChipRow$lambda$67$lambda$66$lambda$65$lambda$64(Function1 $onSelect, String $it) {
        $onSelect.invoke($it);
        return Unit.INSTANCE;
    }

    public static final void HubsScreen(final HubStore store, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv$iv;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-1815374400);
        ComposerKt.sourceInformation($composer3, "C(HubsScreen)P(1)330@15642L41,331@15700L31,332@15747L31,333@15796L31,334@15846L42,335@15905L24,336@15957L7,337@15981L49,338@16049L53,339@16119L48,340@16193L424,340@16172L445,354@16641L180,358@16823L4498,354@16623L4698:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(store) : $composer3.changedInstance(store) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1815374400, $dirty2, -1, "com.agentmonitor.HubsScreen (MainActivity.kt:329)");
            }
            $composer3.startReplaceGroup(-1698931297);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(store.load(), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState hubs$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1698929451);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState name$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1698927947);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState url$delegate = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1698926379);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            MutableState token$delegate = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1698924768);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            MutableState status$delegate = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(-1698920441);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Remote.INSTANCE.tailscaleUp()), null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            MutableState tsUp$delegate = (MutableState) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1698918261);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt.mutableStateMapOf();
                $composer3.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv7;
            }
            SnapshotStateMap remotes = (SnapshotStateMap) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1698916026);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt.mutableStateMapOf();
                $composer3.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv8;
            }
            SnapshotStateMap reach = (SnapshotStateMap) value$iv8;
            $composer3.endReplaceGroup();
            List<Hub> listHubsScreen$lambda$70 = HubsScreen$lambda$70(hubs$delegate);
            $composer3.startReplaceGroup(-1698913282);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(scope);
            Object it$iv9 = $composer3.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new MainActivityKt$HubsScreen$1$1(tsUp$delegate, hubs$delegate, scope, remotes, reach, null);
                $composer3.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv9;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listHubsScreen$lambda$70, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 0);
            $composer2 = $composer3;
            ScaffoldKt.m2088ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-1349484420, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.HubsScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C355@16708L106,355@16651L164:MainActivity.kt#yo47b6");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1349484420, $changed2, -1, "com.agentmonitor.HubsScreen.<anonymous> (MainActivity.kt:355)");
                        }
                        Function2<Composer, Integer, Unit> function2M6614getLambda22$app_debug = ComposableSingletons$MainActivityKt.INSTANCE.m6614getLambda22$app_debug();
                        final Function0<Unit> function0 = onBack;
                        AppBarKt.m1452TopAppBarGHTll3U(function2M6614getLambda22$app_debug, null, ComposableLambdaKt.rememberComposableLambda(718899394, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.HubsScreen.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C356@16722L82:MainActivity.kt#yo47b6");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(718899394, $changed3, -1, "com.agentmonitor.HubsScreen.<anonymous>.<anonymous> (MainActivity.kt:356)");
                                }
                                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6615getLambda23$app_debug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), null, 0.0f, null, null, null, $composer4, 390, 250);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(2060581457, true, new C05833(store, scope, ctx, tsUp$delegate, hubs$delegate, remotes, reach, name$delegate, url$delegate, token$delegate, status$delegate), $composer3, 54), $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.HubsScreen$lambda$90(store, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Hub> HubsScreen$lambda$70(MutableState<List<Hub>> mutableState) {
        MutableState<List<Hub>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HubsScreen$lambda$71(MutableState<List<Hub>> mutableState, List<Hub> list) {
        mutableState.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String HubsScreen$lambda$73(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HubsScreen$lambda$74(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String HubsScreen$lambda$76(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HubsScreen$lambda$77(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String HubsScreen$lambda$79(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HubsScreen$lambda$80(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String HubsScreen$lambda$82(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HubsScreen$lambda$83(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HubsScreen$lambda$85(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HubsScreen$lambda$86(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$HubsScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C05833 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ MutableState<List<Hub>> $hubs$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ SnapshotStateMap<String, String> $reach;
        final /* synthetic */ SnapshotStateMap<String, RemoteInfo> $remotes;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $status$delegate;
        final /* synthetic */ HubStore $store;
        final /* synthetic */ MutableState<String> $token$delegate;
        final /* synthetic */ MutableState<Boolean> $tsUp$delegate;
        final /* synthetic */ MutableState<String> $url$delegate;

        C05833(HubStore hubStore, CoroutineScope coroutineScope, Context context, MutableState<Boolean> mutableState, MutableState<List<Hub>> mutableState2, SnapshotStateMap<String, RemoteInfo> snapshotStateMap, SnapshotStateMap<String, String> snapshotStateMap2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6) {
            this.$store = hubStore;
            this.$scope = coroutineScope;
            this.$ctx = context;
            this.$tsUp$delegate = mutableState;
            this.$hubs$delegate = mutableState2;
            this.$remotes = snapshotStateMap;
            this.$reach = snapshotStateMap2;
            this.$name$delegate = mutableState3;
            this.$url$delegate = mutableState4;
            this.$token$delegate = mutableState5;
            this.$status$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues pad, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            final MutableState<String> mutableState;
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            Intrinsics.checkNotNullParameter(pad, "pad");
            ComposerKt.sourceInformation($composer, "C359@16899L21,359@16840L4475:MainActivity.kt#yo47b6");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(pad) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2060581457, $dirty, -1, "com.agentmonitor.HubsScreen.<anonymous> (MainActivity.kt:359)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(PaddingKt.m681padding3ABfNKs(PaddingKt.padding(Modifier.INSTANCE, pad), Dp.m6300constructorimpl(16)), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m561spacedBy0680j_4(Dp.m6300constructorimpl(8));
            final HubStore hubStore = this.$store;
            CoroutineScope coroutineScope = this.$scope;
            Context context = this.$ctx;
            MutableState<Boolean> mutableState2 = this.$tsUp$delegate;
            MutableState<List<Hub>> mutableState3 = this.$hubs$delegate;
            SnapshotStateMap<String, RemoteInfo> snapshotStateMap = this.$remotes;
            SnapshotStateMap<String, String> snapshotStateMap2 = this.$reach;
            MutableState<String> mutableState4 = this.$name$delegate;
            final MutableState<String> mutableState5 = this.$url$delegate;
            final MutableState<String> mutableState6 = this.$token$delegate;
            final MutableState<String> mutableState7 = this.$status$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer);
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            Composer $composer2 = $composer;
            ComposerKt.sourceInformationMarkerStart($composer2, 1126067281, "C360@17025L790,360@16987L828,403@20109L19,404@20183L10,404@20141L64,405@20242L13,405@20218L133,406@20387L12,406@20364L147,407@20549L14,407@20524L142,408@20767L484,408@20679L589:MainActivity.kt#yo47b6");
            Composer $composer3 = null;
            CardKt.ElevatedCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(-977115966, true, new MainActivityKt$HubsScreen$3$1$1(context, mutableState2), $composer2, 54), $composer2, 24582, 14);
            $composer2.startReplaceGroup(-933481557);
            ComposerKt.sourceInformation($composer2, "*374@17945L2137,374@17907L2175");
            Iterable $this$forEach$iv = MainActivityKt.HubsScreen$lambda$70(mutableState3);
            for (Object element$iv : $this$forEach$iv) {
                Hub h = (Hub) element$iv;
                RemoteInfo remote = snapshotStateMap.get(h.getId());
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, $composer3);
                Composer $composer4 = $composer2;
                MutableState<List<Hub>> mutableState8 = mutableState3;
                Context context2 = context;
                CardKt.ElevatedCard(modifierFillMaxWidth$default, null, null, null, ComposableLambdaKt.rememberComposableLambda(220317536, true, new MainActivityKt$HubsScreen$3$1$2$1(remote, h, hubStore, snapshotStateMap2, mutableState8, context2), $composer4, 54), $composer4, 24582, 14);
                $this$forEach$iv = $this$forEach$iv;
                snapshotStateMap = snapshotStateMap;
                context = context2;
                function0 = function0;
                mutableState3 = mutableState8;
                coroutineScope = coroutineScope;
                $composer2 = $composer4;
                $composer3 = null;
            }
            Composer $composer5 = $composer2;
            final MutableState<List<Hub>> mutableState9 = mutableState3;
            final CoroutineScope coroutineScope2 = coroutineScope;
            $composer5.endReplaceGroup();
            DividerKt.m1752HorizontalDivider9IZ8Weo(null, 0.0f, 0L, $composer5, 0, 7);
            TextKt.m2373Text4IGK_g("Add machine", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getTitleSmall(), $composer5, 6, 0, 65534);
            String strHubsScreen$lambda$73 = MainActivityKt.HubsScreen$lambda$73(mutableState4);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer5.startReplaceGroup(-933406719);
            ComposerKt.sourceInformation($composer5, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv = $composer5.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState4;
                value$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$HubsScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05833.invoke$lambda$10$lambda$2$lambda$1(mutableState, (String) obj);
                    }
                };
                $composer5.updateRememberedValue(value$iv);
            } else {
                mutableState = mutableState4;
                value$iv = it$iv;
            }
            $composer5.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strHubsScreen$lambda$73, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MainActivityKt.INSTANCE.m6620getLambda28$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer5, 1573296, 12582912, 0, 8257464);
            String strHubsScreen$lambda$76 = MainActivityKt.HubsScreen$lambda$76(mutableState5);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer5.startReplaceGroup(-933402080);
            ComposerKt.sourceInformation($composer5, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer5.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.agentmonitor.MainActivityKt$HubsScreen$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05833.invoke$lambda$10$lambda$4$lambda$3(mutableState5, (String) obj);
                    }
                };
                $composer5.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer5.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strHubsScreen$lambda$76, (Function1<? super String, Unit>) value$iv2, modifierFillMaxWidth$default3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MainActivityKt.INSTANCE.m6621getLambda29$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer5, 1573296, 12582912, 0, 8257464);
            String strHubsScreen$lambda$79 = MainActivityKt.HubsScreen$lambda$79(mutableState6);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer5.startReplaceGroup(-933396894);
            ComposerKt.sourceInformation($composer5, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer5.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.agentmonitor.MainActivityKt$HubsScreen$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.C05833.invoke$lambda$10$lambda$6$lambda$5(mutableState6, (String) obj);
                    }
                };
                $composer5.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer5.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(strHubsScreen$lambda$79, (Function1<? super String, Unit>) value$iv3, modifierFillMaxWidth$default4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$MainActivityKt.INSTANCE.m6623getLambda30$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer5, 1573296, 12582912, 0, 8257464);
            boolean z = (StringsKt.isBlank(MainActivityKt.HubsScreen$lambda$73(mutableState)) || StringsKt.isBlank(MainActivityKt.HubsScreen$lambda$76(mutableState5)) || StringsKt.isBlank(MainActivityKt.HubsScreen$lambda$79(mutableState6))) ? false : true;
            $composer5.startReplaceGroup(-933389448);
            ComposerKt.sourceInformation($composer5, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = $composer5.changedInstance(hubStore) | $composer5.changedInstance(coroutineScope2);
            Object value$iv4 = $composer5.rememberedValue();
            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                final MutableState<String> mutableState10 = mutableState;
                value$iv4 = new Function0() { // from class: com.agentmonitor.MainActivityKt$HubsScreen$3$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.C05833.invoke$lambda$10$lambda$8$lambda$7(hubStore, coroutineScope2, mutableState10, mutableState5, mutableState6, mutableState9, mutableState7);
                    }
                };
                $composer5.updateRememberedValue(value$iv4);
            }
            $composer5.endReplaceGroup();
            ButtonKt.Button((Function0) value$iv4, null, z, null, null, null, null, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6624getLambda31$app_debug(), $composer5, 805306368, 506);
            String it = MainActivityKt.HubsScreen$lambda$82(mutableState7);
            $composer5.startReplaceGroup(-933373212);
            ComposerKt.sourceInformation($composer5, "*419@21295L8");
            if (it != null) {
                TextKt.m2373Text4IGK_g(it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$2$lambda$1(MutableState $name$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.HubsScreen$lambda$74($name$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$4$lambda$3(MutableState $url$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.HubsScreen$lambda$77($url$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$6$lambda$5(MutableState $token$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            MainActivityKt.HubsScreen$lambda$80($token$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$8$lambda$7(HubStore $store, CoroutineScope $scope, MutableState $name$delegate, MutableState $url$delegate, MutableState $token$delegate, MutableState $hubs$delegate, MutableState $status$delegate) throws JSONException {
            $store.add(StringsKt.trim((CharSequence) MainActivityKt.HubsScreen$lambda$73($name$delegate)).toString(), MainActivityKt.HubsScreen$lambda$76($url$delegate), MainActivityKt.HubsScreen$lambda$79($token$delegate));
            Hub added = (Hub) CollectionsKt.last((List) $store.load());
            MainActivityKt.HubsScreen$lambda$71($hubs$delegate, $store.load());
            MainActivityKt.HubsScreen$lambda$83($status$delegate, "Testing " + added.getUrl() + "…");
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$HubsScreen$3$1$6$1$1(added, $status$delegate, null), 3, null);
            MainActivityKt.HubsScreen$lambda$74($name$delegate, "");
            MainActivityKt.HubsScreen$lambda$77($url$delegate, "");
            MainActivityKt.HubsScreen$lambda$80($token$delegate, "");
            return Unit.INSTANCE;
        }
    }

    public static final void AgentScreen(final Route.Agent r, final WorldModel model, final Function0<Unit> onBack, final Function1<? super Route.Agent, Unit> onOpen, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        Object value$iv$iv;
        String str;
        int i;
        MutableState showHistory$delegate;
        Object value$iv10;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer $composer3 = $composer.startRestartGroup(-69564692);
        ComposerKt.sourceInformation($composer3, "C(AgentScreen)P(3)429@21599L7,430@21685L7,431@21730L25,431@21713L42,432@21772L31,433@21823L48,434@21888L42,435@21948L31,436@21994L45,437@22061L33,438@22111L34,439@22169L34,440@22220L24,441@22263L21,443@22318L486,443@22290L514,457@22831L56,457@22810L77,461@22970L1949,497@24921L3742,461@22952L5711:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(r) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer3.changed(model) : $composer3.changedInstance(model) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onOpen) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-69564692, $dirty2, -1, "com.agentmonitor.AgentScreen (MainActivity.kt:428)");
            }
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean landscape = ((Configuration) objConsume).orientation == 2;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume2;
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(1598972126);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.AgentScreen$lambda$92$lambda$91();
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer3.endReplaceGroup();
            final MutableState expanded$delegate = (MutableState) RememberSaveableKt.m3426rememberSaveable(objArr, (Saver) null, (String) null, (Function0) value$iv, $composer3, 3072, 6);
            $composer3.startReplaceGroup(1598973476);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableState text$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598975125);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            final MutableState summary$delegate = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598977199);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("connecting…", null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            final MutableState conn$delegate = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598979108);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            final MutableState input$delegate = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598980594);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            final MutableState ws$delegate = (MutableState) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598982726);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv7;
            }
            final MutableIntState reconnect$delegate = (MutableIntState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598984327);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv8;
            }
            final MutableState menu$delegate = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1598986183);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv9;
            }
            final MutableState showHistory$delegate2 = (MutableState) value$iv9;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            Integer numValueOf = Integer.valueOf(AgentScreen$lambda$111(reconnect$delegate));
            $composer3.startReplaceGroup(1598991403);
            ComposerKt.sourceInformation($composer3, "CC(remember):MainActivity.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer3.changedInstance(scope);
            Object value$iv11 = $composer3.rememberedValue();
            if (invalid$iv || value$iv11 == Composer.INSTANCE.getEmpty()) {
                str = "CC(remember):MainActivity.kt#9igjgp";
                i = 0;
                value$iv11 = new Function1() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.AgentScreen$lambda$123$lambda$122(r, scope, conn$delegate, summary$delegate, showHistory$delegate2, text$delegate, reconnect$delegate, ws$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv11);
            } else {
                str = "CC(remember):MainActivity.kt#9igjgp";
                i = 0;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(numValueOf, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv11, $composer3, i);
            String strAgentScreen$lambda$96 = AgentScreen$lambda$96(text$delegate);
            $composer3.startReplaceGroup(1599007389);
            ComposerKt.sourceInformation($composer3, str);
            boolean invalid$iv2 = $composer3.changed(scrollStateRememberScrollState);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                showHistory$delegate = showHistory$delegate2;
                value$iv10 = new MainActivityKt$AgentScreen$2$1(scrollStateRememberScrollState, showHistory$delegate, null);
                $composer3.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv10;
                showHistory$delegate = showHistory$delegate2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strAgentScreen$lambda$96, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv10, $composer3, i);
            final MutableState mutableState = showHistory$delegate;
            $composer2 = $composer3;
            final boolean landscape2 = landscape;
            ScaffoldKt.m2088ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(711117488, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C463@23011L444,473@23486L86,474@23596L1316,462@22980L1933:MainActivity.kt#yo47b6");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(711117488, $changed2, -1, "com.agentmonitor.AgentScreen.<anonymous> (MainActivity.kt:462)");
                        }
                        final Route.Agent agent = r;
                        final MutableState<AgentSummary> mutableState2 = summary$delegate;
                        final MutableState<String> mutableState3 = conn$delegate;
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-666506900, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentScreen.3.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                Function0<ComposeUiNode> function0;
                                String profile;
                                String status;
                                Function0<ComposeUiNode> function1;
                                String strAgentScreen$lambda$102;
                                ComposerKt.sourceInformation($composer5, "C464@23029L412:MainActivity.kt#yo47b6");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-666506900, $changed3, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous> (MainActivity.kt:464)");
                                    }
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                    Route.Agent agent2 = agent;
                                    MutableState<AgentSummary> mutableState4 = mutableState2;
                                    MutableState<String> mutableState5 = mutableState3;
                                    ComposerKt.sourceInformationMarkerStart($composer5, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                    Modifier modifier$iv = Modifier.INSTANCE;
                                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                                    int $changed$iv$iv = (384 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                    CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer5.startReusableNode();
                                    if ($composer5.getInserting()) {
                                        function0 = constructor;
                                        $composer5.createNode(function0);
                                    } else {
                                        function0 = constructor;
                                        $composer5.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer5);
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                    }
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    int i3 = ((384 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1750154339, "C465@23099L77,466@23193L28,467@23238L185:MainActivity.kt#yo47b6");
                                    String name = agent2.getName();
                                    AgentSummary agentSummaryAgentScreen$lambda$99 = MainActivityKt.AgentScreen$lambda$99(mutableState4);
                                    if (agentSummaryAgentScreen$lambda$99 == null || (profile = agentSummaryAgentScreen$lambda$99.getProfile()) == null) {
                                        profile = "";
                                    }
                                    String str2 = profile;
                                    AgentSummary agentSummaryAgentScreen$lambda$910 = MainActivityKt.AgentScreen$lambda$99(mutableState4);
                                    if (agentSummaryAgentScreen$lambda$910 == null || (status = agentSummaryAgentScreen$lambda$910.getStatus()) == null) {
                                        status = "idle";
                                    }
                                    RobotsKt.m6668RobotAvatarjt2gSs(name, str2, status, Dp.m6300constructorimpl(34), $composer5, 3072, 0);
                                    SpacerKt.Spacer(SizeKt.m731width3ABfNKs(Modifier.INSTANCE, Dp.m6300constructorimpl(8)), $composer5, 6);
                                    ComposerKt.sourceInformationMarkerStart($composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                    Modifier modifier$iv2 = Modifier.INSTANCE;
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv2 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                    CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv2);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer5.startReusableNode();
                                    if ($composer5.getInserting()) {
                                        function1 = constructor2;
                                        $composer5.createNode(function1);
                                    } else {
                                        function1 = constructor2;
                                        $composer5.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer5);
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                    }
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i5 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, 1735690488, "C468@23267L26,469@23383L10,469@23314L91:MainActivity.kt#yo47b6");
                                    TextKt.m2373Text4IGK_g(agent2.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 3072, 122878);
                                    AgentSummary it = MainActivityKt.AgentScreen$lambda$99(mutableState4);
                                    if (it == null || (strAgentScreen$lambda$102 = MainActivityKt.statusLabel(it)) == null) {
                                        strAgentScreen$lambda$102 = MainActivityKt.AgentScreen$lambda$102(mutableState5);
                                    }
                                    TextKt.m2373Text4IGK_g(strAgentScreen$lambda$102, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getLabelSmall(), $composer5, 0, 0, 65534);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    $composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    $composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54);
                        final Function0<Unit> function0 = onBack;
                        AppBarKt.m1452TopAppBarGHTll3U(composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(1433231530, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentScreen.3.2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C473@23488L82:MainActivity.kt#yo47b6");
                                if (($changed3 & 3) == 2 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1433231530, $changed3, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous> (MainActivity.kt:473)");
                                }
                                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6625getLambda32$app_debug(), $composer5, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), ComposableLambdaKt.rememberComposableLambda(420602273, true, new C01243(summary$delegate, menu$delegate, scope, r, ctx, onBack, mutableState, text$delegate), $composer4, 54), 0.0f, null, null, null, $composer4, 3462, 242);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$AgentScreen$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: MainActivity.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C01243 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $ctx;
                    final /* synthetic */ MutableState<Boolean> $menu$delegate;
                    final /* synthetic */ Function0<Unit> $onBack;
                    final /* synthetic */ Route.Agent $r;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
                    final /* synthetic */ MutableState<AgentSummary> $summary$delegate;
                    final /* synthetic */ MutableState<String> $text$delegate;

                    C01243(MutableState<AgentSummary> mutableState, MutableState<Boolean> mutableState2, CoroutineScope coroutineScope, Route.Agent agent, Context context, Function0<Unit> function0, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
                        this.$summary$delegate = mutableState;
                        this.$menu$delegate = mutableState2;
                        this.$scope = coroutineScope;
                        this.$r = agent;
                        this.$ctx = context;
                        this.$onBack = function0;
                        this.$showHistory$delegate = mutableState3;
                        this.$text$delegate = mutableState4;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopAppBar, Composer $composer, int $changed) {
                        Object value$iv;
                        Object value$iv2;
                        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
                        ComposerKt.sourceInformation($composer, "C476@23689L15,476@23668L78,477@23782L16,477@23800L1098,477@23763L1135:MainActivity.kt#yo47b6");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(420602273, $changed, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous> (MainActivity.kt:475)");
                            }
                            AgentSummary it = MainActivityKt.AgentScreen$lambda$99(this.$summary$delegate);
                            $composer.startReplaceGroup(1037552639);
                            ComposerKt.sourceInformation($composer, "*475@23629L20");
                            if (it != null) {
                                MainActivityKt.StatusDot(it.getStatus(), $composer, 0);
                                Unit unit = Unit.INSTANCE;
                            }
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(1037554738);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$menu$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$3$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.AnonymousClass3.C01243.invoke$lambda$2$lambda$1(mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            IconButtonKt.IconButton((Function0) value$iv, null, false, null, null, ComposableSingletons$MainActivityKt.INSTANCE.m6626getLambda33$app_debug(), $composer, 196614, 30);
                            boolean zAgentScreen$lambda$114 = MainActivityKt.AgentScreen$lambda$114(this.$menu$delegate);
                            $composer.startReplaceGroup(1037557715);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            final MutableState<Boolean> mutableState2 = this.$menu$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function0() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$3$3$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.AnonymousClass3.C01243.invoke$lambda$4$lambda$3(mutableState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv2;
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.m1443DropdownMenuIlH_yew(zAgentScreen$lambda$114, (Function0) value$iv2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1484603334, true, new AnonymousClass4(this.$scope, this.$r, this.$ctx, this.$onBack, this.$showHistory$delegate, this.$menu$delegate, this.$text$delegate), $composer, 54), $composer, 48, 48, 2044);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer.skipToGroupEnd();
                    }

                    /* JADX INFO: renamed from: com.agentmonitor.MainActivityKt$AgentScreen$3$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: MainActivity.kt */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $ctx;
                        final /* synthetic */ MutableState<Boolean> $menu$delegate;
                        final /* synthetic */ Function0<Unit> $onBack;
                        final /* synthetic */ Route.Agent $r;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
                        final /* synthetic */ MutableState<String> $text$delegate;

                        AnonymousClass4(CoroutineScope coroutineScope, Route.Agent agent, Context context, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
                            this.$scope = coroutineScope;
                            this.$r = agent;
                            this.$ctx = context;
                            this.$onBack = function0;
                            this.$showHistory$delegate = mutableState;
                            this.$menu$delegate = mutableState2;
                            this.$text$delegate = mutableState3;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope DropdownMenu, Composer $composer, int $changed) {
                            Object value$iv;
                            Object value$iv2;
                            Object value$iv3;
                            Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
                            ComposerKt.sourceInformation($composer, "C478@23846L61,478@23919L249,478@23822L347,483@24214L43,483@24269L116,483@24190L196,487@24465L160,487@24407L219,491@24710L169,491@24647L233:MainActivity.kt#yo47b6");
                            if (($changed & 17) == 16 && $composer.getSkipping()) {
                                $composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1484603334, $changed, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:478)");
                            }
                            final MutableState<Boolean> mutableState = this.$showHistory$delegate;
                            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2121166326, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentScreen.3.3.4.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed2) {
                                    ComposerKt.sourceInformation($composer2, "C478@23848L57:MainActivity.kt#yo47b6");
                                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2121166326, $changed2, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:478)");
                                    }
                                    TextKt.m2373Text4IGK_g(MainActivityKt.AgentScreen$lambda$117(mutableState) ? "Live view" : "Show scrollback", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54);
                            $composer.startReplaceGroup(1744684891);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changed(this.$r);
                            final CoroutineScope coroutineScope = this.$scope;
                            final MutableState<Boolean> mutableState2 = this.$menu$delegate;
                            final MutableState<Boolean> mutableState3 = this.$showHistory$delegate;
                            final Route.Agent agent = this.$r;
                            final MutableState<String> mutableState4 = this.$text$delegate;
                            Object value$iv4 = $composer.rememberedValue();
                            if (invalid$iv || value$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv4 = new Function0() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$3$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.AnonymousClass3.C01243.AnonymousClass4.invoke$lambda$1$lambda$0(coroutineScope, mutableState2, mutableState3, agent, mutableState4);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) value$iv4, null, null, null, false, null, null, null, $composer, 6, 508);
                            final Route.Agent agent2 = this.$r;
                            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1990799905, true, new Function2<Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentScreen.3.3.4.3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer2, int $changed2) {
                                    ComposerKt.sourceInformation($composer2, "C483@24216L39:MainActivity.kt#yo47b6");
                                    if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                        $composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1990799905, $changed2, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:483)");
                                    }
                                    TextKt.m2373Text4IGK_g("Remote desktop to " + agent2.getHub().getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer, 54);
                            $composer.startReplaceGroup(1744695958);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(this.$ctx) | $composer.changed(this.$r);
                            final Context context = this.$ctx;
                            final Route.Agent agent3 = this.$r;
                            final MutableState<Boolean> mutableState5 = this.$menu$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$3$3$4$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.AnonymousClass3.C01243.AnonymousClass4.invoke$lambda$3$lambda$2(context, agent3, mutableState5);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda2, (Function0) value$iv, null, null, null, false, null, null, null, $composer, 6, 508);
                            Function2<Composer, Integer, Unit> function2M6627getLambda34$app_debug = ComposableSingletons$MainActivityKt.INSTANCE.m6627getLambda34$app_debug();
                            $composer.startReplaceGroup(1744702274);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            boolean invalid$iv3 = $composer.changedInstance(this.$scope) | $composer.changed(this.$r);
                            final CoroutineScope coroutineScope2 = this.$scope;
                            final MutableState<Boolean> mutableState6 = this.$menu$delegate;
                            final Route.Agent agent4 = this.$r;
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function0() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$3$3$4$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.AnonymousClass3.C01243.AnonymousClass4.invoke$lambda$5$lambda$4(coroutineScope2, mutableState6, agent4);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv2;
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2M6627getLambda34$app_debug, (Function0) value$iv2, null, null, null, false, null, null, null, $composer, 6, 508);
                            Function2<Composer, Integer, Unit> function2M6628getLambda35$app_debug = ComposableSingletons$MainActivityKt.INSTANCE.m6628getLambda35$app_debug();
                            $composer.startReplaceGroup(1744710123);
                            ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
                            boolean invalid$iv4 = $composer.changedInstance(this.$scope) | $composer.changed(this.$r) | $composer.changed(this.$onBack);
                            final CoroutineScope coroutineScope3 = this.$scope;
                            final MutableState<Boolean> mutableState7 = this.$menu$delegate;
                            final Function0<Unit> function0 = this.$onBack;
                            final Route.Agent agent5 = this.$r;
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                value$iv3 = new Function0() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$3$3$4$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivityKt.AnonymousClass3.C01243.AnonymousClass4.invoke$lambda$7$lambda$6(coroutineScope3, mutableState7, function0, agent5);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                            } else {
                                value$iv3 = it$iv3;
                            }
                            $composer.endReplaceGroup();
                            AndroidMenu_androidKt.DropdownMenuItem(function2M6628getLambda35$app_debug, (Function0) value$iv3, null, null, null, false, null, null, null, $composer, 6, 508);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, MutableState $menu$delegate, MutableState $showHistory$delegate, Route.Agent $r, MutableState $text$delegate) {
                            MainActivityKt.AgentScreen$lambda$115($menu$delegate, false);
                            MainActivityKt.AgentScreen$lambda$118($showHistory$delegate, !MainActivityKt.AgentScreen$lambda$117($showHistory$delegate));
                            if (MainActivityKt.AgentScreen$lambda$117($showHistory$delegate)) {
                                BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$AgentScreen$3$3$4$2$1$1($r, $text$delegate, null), 3, null);
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(Context $ctx, Route.Agent $r, MutableState $menu$delegate) {
                            MainActivityKt.AgentScreen$lambda$115($menu$delegate, false);
                            Remote.openRdp$default(Remote.INSTANCE, $ctx, RemoteKt.getHost($r.getHub()), 0, 4, null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(CoroutineScope $scope, MutableState $menu$delegate, Route.Agent $r) {
                            MainActivityKt.AgentScreen$lambda$115($menu$delegate, false);
                            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$AgentScreen$3$3$4$5$1$1($r, null), 3, null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(CoroutineScope $scope, MutableState $menu$delegate, Function0 $onBack, Route.Agent $r) {
                            MainActivityKt.AgentScreen$lambda$115($menu$delegate, false);
                            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$AgentScreen$3$3$4$6$1$1($onBack, $r, null), 3, null);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(MutableState $menu$delegate) {
                        MainActivityKt.AgentScreen$lambda$115($menu$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3(MutableState $menu$delegate) {
                        MainActivityKt.AgentScreen$lambda$115($menu$delegate, false);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer3, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(628887227, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt.AgentScreen.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
                    invoke(paddingValues, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PaddingValues pad, Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    Intrinsics.checkNotNullParameter(pad, "pad");
                    ComposerKt.sourceInformation($composer4, "C498@24982L154,501@25201L544,514@25800L1793:MainActivity.kt#yo47b6");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer4.changed(pad) ? 4 : 2;
                    }
                    if (($dirty3 & 19) != 18 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(628887227, $dirty3, -1, "com.agentmonitor.AgentScreen.<anonymous> (MainActivity.kt:498)");
                        }
                        Function3 world = ComposableLambdaKt.rememberComposableLambda(-945336808, true, new MainActivityKt$AgentScreen$4$world$1(model, r, onOpen), $composer4, 54);
                        final ScrollState scrollState = scrollStateRememberScrollState;
                        final MutableState<String> mutableState2 = text$delegate;
                        Function4 terminal = ComposableLambdaKt.rememberComposableLambda(1957663890, true, new Function4<Modifier, Boolean, Composer, Integer, Unit>() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$4$terminal$1
                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Boolean bool, Composer composer, Integer num) {
                                invoke(modifier, bool.booleanValue(), composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Modifier m, boolean overlay, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter(m, "m");
                                ComposerKt.sourceInformation($composer5, "C502@25229L506:MainActivity.kt#yo47b6");
                                int $dirty4 = $changed3;
                                if (($changed3 & 6) == 0) {
                                    $dirty4 |= $composer5.changed(m) ? 4 : 2;
                                }
                                if (($changed3 & 48) == 0) {
                                    $dirty4 |= $composer5.changed(overlay) ? 32 : 16;
                                }
                                if (($dirty4 & 147) != 146 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1957663890, $dirty4, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous> (MainActivity.kt:502)");
                                    }
                                    Modifier modifier$iv = PaddingKt.m681padding3ABfNKs(BackgroundKt.m236backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(m, 0.0f, 1, null), ColorKt.Color(overlay ? 3859878936L : 4279309336L), null, 2, null), Dp.m6300constructorimpl(6));
                                    ScrollState scrollState2 = scrollState;
                                    MutableState<String> mutableState3 = mutableState2;
                                    ComposerKt.sourceInformationMarkerStart($composer5, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                                    CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                    if (!($composer5.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer5.startReusableNode();
                                    if ($composer5.getInserting()) {
                                        $composer5.createNode(constructor);
                                    } else {
                                        $composer5.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer5);
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                    }
                                    Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    int i3 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer5, -1747920851, "C510@25680L21,503@25349L372:MainActivity.kt#yo47b6");
                                    TextKt.m2373Text4IGK_g(MainActivityKt.AgentScreen$lambda$96(mutableState3), ScrollKt.horizontalScroll$default(ScrollKt.verticalScroll$default(Modifier.INSTANCE, scrollState2, false, null, false, 14, null), ScrollKt.rememberScrollState(0, $composer5, 0, 1), false, null, false, 14, null), ColorKt.Color(4292731882L), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3456, 390, 125872);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    $composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54);
                        Function3 controls = ComposableLambdaKt.rememberComposableLambda(1871353945, true, new MainActivityKt$AgentScreen$4$controls$1(expanded$delegate, ws$delegate, input$delegate), $composer4, 54);
                        if (landscape2) {
                            $composer4.startReplaceGroup(1159056591);
                            ComposerKt.sourceInformation($composer4, "539@27736L463");
                            Modifier modifier$iv = WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxSize$default(PaddingKt.padding(Modifier.INSTANCE, pad), 0.0f, 1, null));
                            MutableState<String> mutableState3 = conn$delegate;
                            MutableState<Boolean> mutableState4 = expanded$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                function1 = constructor;
                                $composer4.createNode(function1);
                            } else {
                                function1 = constructor;
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3333constructorimpl($composer4);
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                            }
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            int i3 = ((0 >> 6) & 112) | 6;
                            BoxScope $this$invoke_u24lambda_u241 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer4, 2103523079, "C540@27808L29,541@27854L331:MainActivity.kt#yo47b6");
                            world.invoke(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer4, 54);
                            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default($this$invoke_u24lambda_u241.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                function2 = constructor2;
                                $composer4.createNode(function2);
                            } else {
                                function2 = constructor2;
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3333constructorimpl($composer4);
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                            }
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i5 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1745356996, "C543@28068L64,544@28153L14:MainActivity.kt#yo47b6");
                            $composer4.startReplaceGroup(1744813359);
                            ComposerKt.sourceInformation($composer4, "542@27961L86");
                            if (MainActivityKt.AgentScreen$lambda$102(mutableState3).length() > 0) {
                                TextKt.m2373Text4IGK_g(MainActivityKt.AgentScreen$lambda$102(mutableState3), PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6300constructorimpl(12), 0.0f, 2, null), ColorKt.Color(4294937216L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 432, 0, 131064);
                            }
                            $composer4.endReplaceGroup();
                            terminal.invoke(SizeKt.m712height3ABfNKs(Modifier.INSTANCE, MainActivityKt.AgentScreen$lambda$93(mutableState4) ? Dp.m6300constructorimpl(220) : Dp.m6300constructorimpl(72)), true, $composer4, 432);
                            controls.invoke(true, $composer4, 54);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(1159644196);
                            ComposerKt.sourceInformation($composer4, "549@28292L355");
                            Modifier modifier$iv3 = WindowInsetsPadding_androidKt.imePadding(SizeKt.fillMaxSize$default(PaddingKt.padding(Modifier.INSTANCE, pad), 0.0f, 1, null));
                            MutableState<String> mutableState5 = conn$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                function0 = constructor3;
                                $composer4.createNode(function0);
                            } else {
                                function0 = constructor3;
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3333constructorimpl($composer4);
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                            }
                            Updater.m3340setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            int i7 = ((0 >> 6) & 112) | 6;
                            ColumnScope $this$invoke_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer4, 2104074166, "C550@28367L41,552@28565L36,553@28618L15:MainActivity.kt#yo47b6");
                            world.invoke(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), $composer4, 48);
                            $composer4.startReplaceGroup(1037706398);
                            ComposerKt.sourceInformation($composer4, "551@28481L11,551@28448L100");
                            int $changed$iv = MainActivityKt.AgentScreen$lambda$102(mutableState5).length() <= 0 ? 0 : 1;
                            if ($changed$iv != 0) {
                                TextKt.m2373Text4IGK_g(MainActivityKt.AgentScreen$lambda$102(mutableState5), PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6300constructorimpl(12), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 48, 0, 131064);
                            }
                            $composer4.endReplaceGroup();
                            terminal.invoke(ColumnScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), false, $composer4, 432);
                            controls.invoke(false, $composer4, 54);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.AgentScreen$lambda$126(r, model, onBack, onOpen, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState AgentScreen$lambda$92$lambda$91() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentScreen$lambda$93(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentScreen$lambda$94(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AgentScreen$lambda$96(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentSummary AgentScreen$lambda$99(MutableState<AgentSummary> mutableState) {
        MutableState<AgentSummary> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AgentScreen$lambda$102(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AgentScreen$lambda$105(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebSocket AgentScreen$lambda$108(MutableState<WebSocket> mutableState) {
        MutableState<WebSocket> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AgentScreen$lambda$111(MutableIntState $reconnect$delegate) {
        MutableIntState $this$getValue$iv = $reconnect$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentScreen$lambda$114(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentScreen$lambda$115(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentScreen$lambda$117(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentScreen$lambda$118(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult AgentScreen$lambda$123$lambda$122(final Route.Agent $r, final CoroutineScope $scope, final MutableState $conn$delegate, final MutableState $summary$delegate, final MutableState $showHistory$delegate, final MutableState $text$delegate, final MutableIntState $reconnect$delegate, MutableState $ws$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final WebSocket socket = Api.INSTANCE.connect($r.getHub(), $r.getAgentId(), new Function1() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivityKt.AgentScreen$lambda$123$lambda$122$lambda$119($scope, $r, $conn$delegate, $summary$delegate, $showHistory$delegate, $text$delegate, (JSONObject) obj);
            }
        }, new Function1() { // from class: com.agentmonitor.MainActivityKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MainActivityKt.AgentScreen$lambda$123$lambda$122$lambda$120($scope, $conn$delegate, $reconnect$delegate, (String) obj);
            }
        });
        $ws$delegate.setValue(socket);
        return new DisposableEffectResult() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$lambda$123$lambda$122$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                socket.close(1000, null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentScreen$lambda$123$lambda$122$lambda$119(CoroutineScope $scope, Route.Agent $r, MutableState $conn$delegate, MutableState $summary$delegate, MutableState $showHistory$delegate, MutableState $text$delegate, JSONObject o) {
        Intrinsics.checkNotNullParameter(o, "o");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$AgentScreen$1$1$socket$1$1($r, o, $conn$delegate, $summary$delegate, $showHistory$delegate, $text$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentScreen$lambda$123$lambda$122$lambda$120(CoroutineScope $scope, MutableState $conn$delegate, MutableIntState $reconnect$delegate, String why) {
        Intrinsics.checkNotNullParameter(why, "why");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new MainActivityKt$AgentScreen$1$1$socket$2$1(why, $conn$delegate, $reconnect$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentScreen$key(MutableState<WebSocket> mutableState, String k) {
        WebSocket it = AgentScreen$lambda$108(mutableState);
        if (it != null) {
            Api.INSTANCE.sendKey(it, k);
        }
    }
}
