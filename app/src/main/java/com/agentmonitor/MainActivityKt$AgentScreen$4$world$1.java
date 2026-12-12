package com.agentmonitor;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class MainActivityKt$AgentScreen$4$world$1 implements Function3<Modifier, Composer, Integer, Unit> {
    final /* synthetic */ WorldModel $model;
    final /* synthetic */ Function1<Route.Agent, Unit> $onOpen;
    final /* synthetic */ Route.Agent $r;

    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$AgentScreen$4$world$1(WorldModel worldModel, Route.Agent agent, Function1<? super Route.Agent, Unit> function1) {
        this.$model = worldModel;
        this.$r = agent;
        this.$onOpen = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer, Integer num) {
        invoke(modifier, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Route.Agent $r, Function1 $onOpen, AgentSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getId(), $r.getAgentId())) {
            $onOpen.invoke(MainActivityKt.route(it));
        }
        return Unit.INSTANCE;
    }

    public final void invoke(Modifier m, Composer $composer, int $changed) {
        Object value$iv;
        Intrinsics.checkNotNullParameter(m, "m");
        ComposerKt.sourceInformation($composer, "C499@25027L46,499@25001L125:MainActivity.kt#yo47b6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(m) ? 4 : 2;
        }
        if (($dirty & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-945336808, $dirty, -1, "com.agentmonitor.AgentScreen.<anonymous>.<anonymous> (MainActivity.kt:499)");
        }
        WorldModel worldModel = this.$model;
        $composer.startReplaceGroup(1037597585);
        ComposerKt.sourceInformation($composer, "CC(remember):MainActivity.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$r) | $composer.changed(this.$onOpen);
        final Route.Agent agent = this.$r;
        final Function1<Route.Agent, Unit> function1 = this.$onOpen;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function1() { // from class: com.agentmonitor.MainActivityKt$AgentScreen$4$world$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MainActivityKt$AgentScreen$4$world$1.invoke$lambda$1$lambda$0(agent, function1, (AgentSummary) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        WorldKt.WorldView(worldModel, (Function1) value$iv, m, this.$r.getAgentId(), true, $composer, WorldModel.$stable | 24576 | (($dirty << 6) & 896), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
