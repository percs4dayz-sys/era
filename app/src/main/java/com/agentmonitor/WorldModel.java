package com.agentmonitor;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.DoubleState;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableDoubleState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotDoubleStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020Y0\u001dJ\u0006\u0010Z\u001a\u00020[J\u000e\u0010\\\u001a\u00020[H\u0086@¢\u0006\u0002\u0010]J\b\u0010^\u001a\u00020[H\u0002J\u0006\u0010_\u001a\u00020[J\b\u0010`\u001a\u00020[H\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR7\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015RC\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#RC\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020%0\u001d2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020%0\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0017\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R+\u0010*\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R7\u00102\u001a\b\u0012\u0004\u0012\u0002010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u0017\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u0010\u0015R+\u00107\u001a\u0002062\u0006\u0010\u000e\u001a\u0002068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u0017\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R+\u0010=\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020%8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u00100\u001a\u0004\b>\u0010,\"\u0004\b?\u0010.R+\u0010B\u001a\u00020A2\u0006\u0010\u000e\u001a\u00020A8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR+\u0010I\u001a\u0002062\u0006\u0010\u000e\u001a\u0002068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010\u0017\u001a\u0004\bJ\u00109\"\u0004\bK\u0010;R\u000e\u0010M\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010O\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\bP\u0010,R\u0011\u0010Q\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\bR\u0010,R\u0011\u0010S\u001a\u00020T8F¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006a"}, d2 = {"Lcom/agentmonitor/WorldModel;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "store", "Lcom/agentmonitor/HubStore;", "getStore", "()Lcom/agentmonitor/HubStore;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "<set-?>", "", "Lcom/agentmonitor/Hub;", "hubs", "getHubs", "()Ljava/util/List;", "setHubs", "(Ljava/util/List;)V", "hubs$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/agentmonitor/AgentSummary;", "agents", "getAgents", "setAgents", "agents$delegate", "", "", "errors", "getErrors", "()Ljava/util/Map;", "setErrors", "(Ljava/util/Map;)V", "errors$delegate", "", "work", "getWork", "setWork", "work$delegate", "lastWork", "getLastWork", "()D", "setLastWork", "(D)V", "lastWork$delegate", "Landroidx/compose/runtime/MutableDoubleState;", "Lcom/agentmonitor/Relation;", "relations", "getRelations", "setRelations", "relations$delegate", "", "loaded", "getLoaded", "()Z", "setLoaded", "(Z)V", "loaded$delegate", "cycleStart", "getCycleStart", "setCycleStart", "cycleStart$delegate", "", "pastWorlds", "getPastWorlds", "()I", "setPastWorlds", "(I)V", "pastWorlds$delegate", "Landroidx/compose/runtime/MutableIntState;", "fallen", "getFallen", "setFallen", "fallen$delegate", "seenLastWork", "rebuiltAt", "totalWork", "getTotalWork", "cycleHours", "getCycleHours", "era", "Lcom/agentmonitor/Era;", "getEra", "()Lcom/agentmonitor/Era;", "shares", "Lcom/agentmonitor/Squad;", "", "reloadHubs", "", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFall", "rebuild", "save", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WorldModel {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: agents$delegate, reason: from kotlin metadata */
    private final MutableState agents;

    /* JADX INFO: renamed from: cycleStart$delegate, reason: from kotlin metadata */
    private final MutableDoubleState cycleStart;

    /* JADX INFO: renamed from: errors$delegate, reason: from kotlin metadata */
    private final MutableState errors;

    /* JADX INFO: renamed from: fallen$delegate, reason: from kotlin metadata */
    private final MutableState fallen;

    /* JADX INFO: renamed from: hubs$delegate, reason: from kotlin metadata */
    private final MutableState hubs;

    /* JADX INFO: renamed from: lastWork$delegate, reason: from kotlin metadata */
    private final MutableDoubleState lastWork;

    /* JADX INFO: renamed from: loaded$delegate, reason: from kotlin metadata */
    private final MutableState loaded;

    /* JADX INFO: renamed from: pastWorlds$delegate, reason: from kotlin metadata */
    private final MutableIntState pastWorlds;
    private final SharedPreferences prefs;
    private double rebuiltAt;

    /* JADX INFO: renamed from: relations$delegate, reason: from kotlin metadata */
    private final MutableState relations;
    private double seenLastWork;
    private final HubStore store;

    /* JADX INFO: renamed from: work$delegate, reason: from kotlin metadata */
    private final MutableState work;

    public WorldModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.store = new HubStore(context);
        this.prefs = context.getSharedPreferences("world", 0);
        this.hubs = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(this.store.load(), null, 2, null);
        this.agents = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.errors = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
        this.work = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
        this.lastWork = SnapshotDoubleStateKt.mutableDoubleStateOf(0.0d);
        this.relations = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.loaded = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        String string = this.prefs.getString("cycleStart", "0");
        Intrinsics.checkNotNull(string);
        this.cycleStart = SnapshotDoubleStateKt.mutableDoubleStateOf(Double.parseDouble(string));
        this.pastWorlds = SnapshotIntStateKt.mutableIntStateOf(this.prefs.getInt("pastWorlds", 0));
        this.fallen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(this.prefs.getBoolean("fallen", false)), null, 2, null);
        String string2 = this.prefs.getString("seenLastWork", "0");
        Intrinsics.checkNotNull(string2);
        this.seenLastWork = Double.parseDouble(string2);
        String string3 = this.prefs.getString("rebuiltAt", "0");
        Intrinsics.checkNotNull(string3);
        this.rebuiltAt = Double.parseDouble(string3);
    }

    public final HubStore getStore() {
        return this.store;
    }

    public final List<Hub> getHubs() {
        State $this$getValue$iv = this.hubs;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setHubs(List<Hub> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.hubs;
        $this$setValue$iv.setValue(list);
    }

    public final List<AgentSummary> getAgents() {
        State $this$getValue$iv = this.agents;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setAgents(List<AgentSummary> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.agents;
        $this$setValue$iv.setValue(list);
    }

    public final Map<String, String> getErrors() {
        State $this$getValue$iv = this.errors;
        return (Map) $this$getValue$iv.getValue();
    }

    public final void setErrors(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        MutableState $this$setValue$iv = this.errors;
        $this$setValue$iv.setValue(map);
    }

    public final Map<String, Double> getWork() {
        State $this$getValue$iv = this.work;
        return (Map) $this$getValue$iv.getValue();
    }

    public final void setWork(Map<String, Double> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        MutableState $this$setValue$iv = this.work;
        $this$setValue$iv.setValue(map);
    }

    public final double getLastWork() {
        DoubleState $this$getValue$iv = this.lastWork;
        return $this$getValue$iv.getDoubleValue();
    }

    public final void setLastWork(double d) {
        MutableDoubleState $this$setValue$iv = this.lastWork;
        $this$setValue$iv.setDoubleValue(d);
    }

    public final List<Relation> getRelations() {
        State $this$getValue$iv = this.relations;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setRelations(List<Relation> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        MutableState $this$setValue$iv = this.relations;
        $this$setValue$iv.setValue(list);
    }

    public final boolean getLoaded() {
        State $this$getValue$iv = this.loaded;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setLoaded(boolean z) {
        MutableState $this$setValue$iv = this.loaded;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final double getCycleStart() {
        DoubleState $this$getValue$iv = this.cycleStart;
        return $this$getValue$iv.getDoubleValue();
    }

    public final void setCycleStart(double d) {
        MutableDoubleState $this$setValue$iv = this.cycleStart;
        $this$setValue$iv.setDoubleValue(d);
    }

    public final int getPastWorlds() {
        IntState $this$getValue$iv = this.pastWorlds;
        return $this$getValue$iv.getIntValue();
    }

    public final void setPastWorlds(int i) {
        MutableIntState $this$setValue$iv = this.pastWorlds;
        $this$setValue$iv.setIntValue(i);
    }

    public final boolean getFallen() {
        State $this$getValue$iv = this.fallen;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setFallen(boolean z) {
        MutableState $this$setValue$iv = this.fallen;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final double getTotalWork() {
        return CollectionsKt.sumOfDouble(getWork().values());
    }

    public final double getCycleHours() {
        return RangesKt.coerceAtLeast(getTotalWork() - getCycleStart(), 0.0d) / 3600.0d;
    }

    public final Era getEra() {
        return WorldKt.eraFor(getCycleHours());
    }

    public final Map<Squad, Float> shares() {
        Object answer$iv$iv$iv;
        double total = getTotalWork();
        if (total <= 0.0d) {
            return MapsKt.emptyMap();
        }
        Iterable $this$groupBy$iv = getWork().entrySet();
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
            Object key = it$iv$iv.getKey();
            List<Map.Entry> v = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            double dDoubleValue = 0.0d;
            for (Map.Entry it : v) {
                dDoubleValue += ((Number) it.getValue()).doubleValue();
            }
            destination$iv$iv2.put(key, Float.valueOf((float) (dDoubleValue / total)));
        }
        return destination$iv$iv2;
    }

    public final void reloadHubs() {
        setHubs(this.store.load());
    }

    /* JADX INFO: renamed from: com.agentmonitor.WorldModel$refresh$2, reason: invalid class name */
    /* JADX INFO: compiled from: World.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.agentmonitor.WorldModel$refresh$2", f = "World.kt", i = {0, 0, 1}, l = {167, 168}, m = "invokeSuspend", n = {"$this$coroutineScope", "hs", "res"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = WorldModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00b9 A[LOOP:7: B:17:0x00b3->B:19:0x00b9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:22:0x00f2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:27:0x010e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0129  */
        /* JADX WARN: Code duplicated, block: B:34:0x0154  */
        /* JADX WARN: Code duplicated, block: B:36:0x0173  */
        /* JADX WARN: Code duplicated, block: B:38:0x017f  */
        /* JADX WARN: Code duplicated, block: B:39:0x0184  */
        /* JADX WARN: Code duplicated, block: B:41:0x018b  */
        /* JADX WARN: Code duplicated, block: B:43:0x018e  */
        /* JADX WARN: Code duplicated, block: B:48:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:51:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:53:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:54:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:59:0x0221  */
        /* JADX WARN: Code duplicated, block: B:60:0x0223  */
        /* JADX WARN: Code duplicated, block: B:63:0x0234 A[LOOP:6: B:61:0x022e->B:63:0x0234, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:66:0x024a  */
        /* JADX WARN: Code duplicated, block: B:67:0x024f  */
        /* JADX WARN: Code duplicated, block: B:71:0x0266  */
        /* JADX WARN: Code duplicated, block: B:74:0x0280  */
        /* JADX WARN: Code duplicated, block: B:76:0x029d  */
        /* JADX WARN: Code duplicated, block: B:84:0x012b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x0192 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x02ac A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objAwaitAll;
            CoroutineScope $this$coroutineScope;
            Iterable hs;
            List res;
            Collection destination$iv$iv;
            Object objAwaitAll2;
            Object $result2;
            Collection destination$iv$iv2;
            Collection destination$iv$iv3;
            Map $this$invokeSuspend_u24lambda_u247;
            Iterator it;
            double lastWork;
            Double dBoxDouble;
            double dDoubleValue;
            Map activity;
            String k;
            Map $this$getOrPut$iv;
            Object answer$iv;
            Double d;
            double dDoubleValue2;
            Hub h;
            Throwable it2;
            Pair pair;
            String message;
            String str;
            Object value;
            List listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope2 = (CoroutineScope) this.L$0;
                    Iterable hubs = WorldModel.this.getHubs();
                    Iterable $this$map$iv = hubs;
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        Hub hub = (Hub) item$iv$iv;
                        destination$iv$iv4.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope2, null, null, new WorldModel$refresh$2$res$1$1(hub, null), 3, null));
                    }
                    this.L$0 = $this$coroutineScope2;
                    this.L$1 = hubs;
                    this.label = 1;
                    objAwaitAll = AwaitKt.awaitAll((List) destination$iv$iv4, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$coroutineScope = $this$coroutineScope2;
                    hs = hubs;
                    res = (List) objAwaitAll;
                    Iterable $this$map$iv2 = hs;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        Hub hub2 = (Hub) item$iv$iv2;
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new WorldModel$refresh$2$stats$1$1(hub2, null), 3, null));
                    }
                    this.L$0 = res;
                    this.L$1 = null;
                    this.label = 2;
                    objAwaitAll2 = AwaitKt.awaitAll((List) destination$iv$iv, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objAwaitAll2;
                    Iterable stats = (List) $result2;
                    WorldModel worldModel = WorldModel.this;
                    List $this$flatMapTo$iv$iv = res;
                    destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                        Pair it3 = (Pair) element$iv$iv;
                        value = ((Result) it3.getSecond()).getValue();
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.m6693isFailureimpl(value)) {
                            value = listEmptyList;
                        }
                        Iterable list$iv$iv = (Iterable) value;
                        CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
                    }
                    worldModel.setAgents((List) destination$iv$iv2);
                    WorldModel worldModel2 = WorldModel.this;
                    List $this$forEach$iv$iv$iv = res;
                    destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv2 : $this$forEach$iv$iv$iv) {
                        Pair pair2 = (Pair) element$iv$iv2;
                        h = (Hub) pair2.component1();
                        Object r = ((Result) pair2.component2()).getValue();
                        it2 = Result.m6690exceptionOrNullimpl(r);
                        if (it2 != null) {
                            String name = h.getName();
                            message = it2.getMessage();
                            if (message == null) {
                                str = "error";
                            } else {
                                str = message;
                            }
                            pair = TuplesKt.to(name, str);
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv3.add(pair);
                        }
                    }
                    worldModel2.setErrors(MapsKt.toMap((List) destination$iv$iv3));
                    WorldModel worldModel3 = WorldModel.this;
                    $this$invokeSuspend_u24lambda_u247 = MapsKt.createMapBuilder();
                    Iterable $this$forEach$iv = stats;
                    for (Object element$iv : $this$forEach$iv) {
                        HubStats s = (HubStats) element$iv;
                        for (Map.Entry<String, Double> entry : s.getWork().entrySet()) {
                            String k2 = entry.getKey();
                            double v = entry.getValue().doubleValue();
                            d = (Double) $this$invokeSuspend_u24lambda_u247.get(k2);
                            if (d != null) {
                                dDoubleValue2 = d.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            $this$invokeSuspend_u24lambda_u247.put(k2, Boxing.boxDouble(dDoubleValue2 + v));
                        }
                    }
                    worldModel3.setWork(MapsKt.build($this$invokeSuspend_u24lambda_u247));
                    WorldModel worldModel4 = WorldModel.this;
                    it = stats.iterator();
                    if (it.hasNext()) {
                        HubStats it4 = (HubStats) it.next();
                        lastWork = it4.getLastWork();
                        while (it.hasNext()) {
                            HubStats it5 = (HubStats) it.next();
                            lastWork = Math.max(lastWork, it5.getLastWork());
                        }
                        dBoxDouble = Boxing.boxDouble(lastWork);
                    } else {
                        dBoxDouble = null;
                    }
                    if (dBoxDouble != null) {
                        dDoubleValue = dBoxDouble.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    worldModel4.setLastWork(dDoubleValue);
                    activity = new HashMap();
                    Iterable $this$forEach$iv2 = stats;
                    for (Object element$iv2 : $this$forEach$iv2) {
                        HubStats s2 = (HubStats) element$iv2;
                        for (Map.Entry<String, List<Pair<Integer, Integer>>> entry2 : s2.getActivity().entrySet()) {
                            k = entry2.getKey();
                            List<Pair<Integer, Integer>> value2 = entry2.getValue();
                            $this$getOrPut$iv = activity;
                            answer$iv = $this$getOrPut$iv.get(k);
                            if (answer$iv == null) {
                                answer$iv = new ArrayList();
                                $this$getOrPut$iv.put(k, answer$iv);
                            }
                            CollectionsKt.addAll((Collection) answer$iv, value2);
                        }
                    }
                    WorldModel.this.setRelations(WorldKt.relationsFrom(activity, WorldModel.this.getWork()));
                    WorldModel.this.setLoaded(true);
                    WorldModel.this.checkFall();
                    return Unit.INSTANCE;
                case 1:
                    hs = (List) this.L$1;
                    CoroutineScope $this$coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    $this$coroutineScope = $this$coroutineScope3;
                    objAwaitAll = $result;
                    res = (List) objAwaitAll;
                    Iterable $this$map$iv3 = hs;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    while (r17.hasNext()) {
                        Hub hub3 = (Hub) item$iv$iv2;
                        destination$iv$iv.add(BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new WorldModel$refresh$2$stats$1$1(hub3, null), 3, null));
                    }
                    this.L$0 = res;
                    this.L$1 = null;
                    this.label = 2;
                    objAwaitAll2 = AwaitKt.awaitAll((List) destination$iv$iv, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objAwaitAll2;
                    Iterable stats2 = (List) $result2;
                    WorldModel worldModel5 = WorldModel.this;
                    List $this$flatMapTo$iv$iv2 = res;
                    destination$iv$iv2 = new ArrayList();
                    while (r11.hasNext()) {
                        Pair it6 = (Pair) element$iv$iv;
                        value = ((Result) it6.getSecond()).getValue();
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.m6693isFailureimpl(value)) {
                            value = listEmptyList;
                        }
                        Iterable list$iv$iv2 = (Iterable) value;
                        CollectionsKt.addAll(destination$iv$iv2, list$iv$iv2);
                    }
                    worldModel5.setAgents((List) destination$iv$iv2);
                    WorldModel worldModel6 = WorldModel.this;
                    List $this$forEach$iv$iv$iv2 = res;
                    destination$iv$iv3 = new ArrayList();
                    while (r11.hasNext()) {
                        Pair pair3 = (Pair) element$iv$iv2;
                        h = (Hub) pair3.component1();
                        Object r2 = ((Result) pair3.component2()).getValue();
                        it2 = Result.m6690exceptionOrNullimpl(r2);
                        if (it2 != null) {
                            String name2 = h.getName();
                            message = it2.getMessage();
                            if (message == null) {
                                str = "error";
                            } else {
                                str = message;
                            }
                            pair = TuplesKt.to(name2, str);
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv3.add(pair);
                        }
                    }
                    worldModel6.setErrors(MapsKt.toMap((List) destination$iv$iv3));
                    WorldModel worldModel7 = WorldModel.this;
                    $this$invokeSuspend_u24lambda_u247 = MapsKt.createMapBuilder();
                    Iterable $this$forEach$iv3 = stats2;
                    while (r10.hasNext()) {
                        HubStats s3 = (HubStats) element$iv;
                        while (r8.hasNext()) {
                            String k3 = entry.getKey();
                            double v2 = entry.getValue().doubleValue();
                            d = (Double) $this$invokeSuspend_u24lambda_u247.get(k3);
                            if (d != null) {
                                dDoubleValue2 = d.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            $this$invokeSuspend_u24lambda_u247.put(k3, Boxing.boxDouble(dDoubleValue2 + v2));
                        }
                    }
                    worldModel7.setWork(MapsKt.build($this$invokeSuspend_u24lambda_u247));
                    WorldModel worldModel8 = WorldModel.this;
                    it = stats2.iterator();
                    if (it.hasNext()) {
                        dBoxDouble = null;
                    } else {
                        HubStats it7 = (HubStats) it.next();
                        lastWork = it7.getLastWork();
                        while (it.hasNext()) {
                            HubStats it8 = (HubStats) it.next();
                            lastWork = Math.max(lastWork, it8.getLastWork());
                        }
                        dBoxDouble = Boxing.boxDouble(lastWork);
                    }
                    if (dBoxDouble != null) {
                        dDoubleValue = dBoxDouble.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    worldModel8.setLastWork(dDoubleValue);
                    activity = new HashMap();
                    Iterable $this$forEach$iv4 = stats2;
                    while (r6.hasNext()) {
                        HubStats s4 = (HubStats) element$iv2;
                        while (r1.hasNext()) {
                            k = entry2.getKey();
                            List<Pair<Integer, Integer>> value3 = entry2.getValue();
                            $this$getOrPut$iv = activity;
                            answer$iv = $this$getOrPut$iv.get(k);
                            if (answer$iv == null) {
                                answer$iv = new ArrayList();
                                $this$getOrPut$iv.put(k, answer$iv);
                            }
                            CollectionsKt.addAll((Collection) answer$iv, value3);
                        }
                    }
                    WorldModel.this.setRelations(WorldKt.relationsFrom(activity, WorldModel.this.getWork()));
                    WorldModel.this.setLoaded(true);
                    WorldModel.this.checkFall();
                    return Unit.INSTANCE;
                case 2:
                    $result2 = $result;
                    List res2 = (List) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    res = res2;
                    Iterable stats3 = (List) $result2;
                    WorldModel worldModel9 = WorldModel.this;
                    List $this$flatMapTo$iv$iv3 = res;
                    destination$iv$iv2 = new ArrayList();
                    while (r11.hasNext()) {
                        Pair it9 = (Pair) element$iv$iv;
                        value = ((Result) it9.getSecond()).getValue();
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.m6693isFailureimpl(value)) {
                            value = listEmptyList;
                        }
                        Iterable list$iv$iv3 = (Iterable) value;
                        CollectionsKt.addAll(destination$iv$iv2, list$iv$iv3);
                    }
                    worldModel9.setAgents((List) destination$iv$iv2);
                    WorldModel worldModel10 = WorldModel.this;
                    List $this$forEach$iv$iv$iv3 = res;
                    destination$iv$iv3 = new ArrayList();
                    while (r11.hasNext()) {
                        Pair pair4 = (Pair) element$iv$iv2;
                        h = (Hub) pair4.component1();
                        Object r3 = ((Result) pair4.component2()).getValue();
                        it2 = Result.m6690exceptionOrNullimpl(r3);
                        if (it2 != null) {
                            String name3 = h.getName();
                            message = it2.getMessage();
                            if (message == null) {
                                str = "error";
                            } else {
                                str = message;
                            }
                            pair = TuplesKt.to(name3, str);
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            destination$iv$iv3.add(pair);
                        }
                    }
                    worldModel10.setErrors(MapsKt.toMap((List) destination$iv$iv3));
                    WorldModel worldModel11 = WorldModel.this;
                    $this$invokeSuspend_u24lambda_u247 = MapsKt.createMapBuilder();
                    Iterable $this$forEach$iv5 = stats3;
                    while (r10.hasNext()) {
                        HubStats s5 = (HubStats) element$iv;
                        while (r8.hasNext()) {
                            String k4 = entry.getKey();
                            double v3 = entry.getValue().doubleValue();
                            d = (Double) $this$invokeSuspend_u24lambda_u247.get(k4);
                            if (d != null) {
                                dDoubleValue2 = d.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            $this$invokeSuspend_u24lambda_u247.put(k4, Boxing.boxDouble(dDoubleValue2 + v3));
                        }
                    }
                    worldModel11.setWork(MapsKt.build($this$invokeSuspend_u24lambda_u247));
                    WorldModel worldModel12 = WorldModel.this;
                    it = stats3.iterator();
                    if (it.hasNext()) {
                        dBoxDouble = null;
                    } else {
                        HubStats it10 = (HubStats) it.next();
                        lastWork = it10.getLastWork();
                        while (it.hasNext()) {
                            HubStats it11 = (HubStats) it.next();
                            lastWork = Math.max(lastWork, it11.getLastWork());
                        }
                        dBoxDouble = Boxing.boxDouble(lastWork);
                    }
                    if (dBoxDouble != null) {
                        dDoubleValue = dBoxDouble.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    worldModel12.setLastWork(dDoubleValue);
                    activity = new HashMap();
                    Iterable $this$forEach$iv6 = stats3;
                    while (r6.hasNext()) {
                        HubStats s6 = (HubStats) element$iv2;
                        while (r1.hasNext()) {
                            k = entry2.getKey();
                            List<Pair<Integer, Integer>> value4 = entry2.getValue();
                            $this$getOrPut$iv = activity;
                            answer$iv = $this$getOrPut$iv.get(k);
                            if (answer$iv == null) {
                                answer$iv = new ArrayList();
                                $this$getOrPut$iv.put(k, answer$iv);
                            }
                            CollectionsKt.addAll((Collection) answer$iv, value4);
                        }
                    }
                    WorldModel.this.setRelations(WorldKt.relationsFrom(activity, WorldModel.this.getWork()));
                    WorldModel.this.setLoaded(true);
                    WorldModel.this.checkFall();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object refresh(Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkFall() {
        double now = System.currentTimeMillis() / 1000.0d;
        double ref = Math.max(Math.max(getLastWork(), this.rebuiltAt), this.seenLastWork);
        if (ref > 0.0d && now - ref > 86400.0d) {
            setFallen(true);
        }
        if (this.seenLastWork > 0.0d && getLastWork() - Math.max(this.seenLastWork, this.rebuiltAt) > 86400.0d) {
            setFallen(true);
        }
        if (getLastWork() > this.seenLastWork) {
            this.seenLastWork = getLastWork();
        }
        save();
    }

    public final void rebuild() {
        setFallen(false);
        setPastWorlds(getPastWorlds() + 1);
        setCycleStart(getTotalWork());
        this.rebuiltAt = System.currentTimeMillis() / 1000.0d;
        this.seenLastWork = Math.max(this.seenLastWork, this.rebuiltAt);
        save();
    }

    private final void save() {
        this.prefs.edit().putString("cycleStart", String.valueOf(getCycleStart())).putInt("pastWorlds", getPastWorlds()).putBoolean("fallen", getFallen()).putString("seenLastWork", String.valueOf(this.seenLastWork)).putString("rebuiltAt", String.valueOf(this.rebuiltAt)).apply();
    }
}
