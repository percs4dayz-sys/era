package com.agentmonitor;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012&\b\u0002\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J'\u0010\u0015\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u00070\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J[\u0010\u0018\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032&\b\u0002\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u00070\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR/\u0010\u0006\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/agentmonitor/HubStats;", "", "work", "", "", "", "activity", "", "Lkotlin/Pair;", "", "lastWork", "resumedAfterGap", "<init>", "(Ljava/util/Map;Ljava/util/Map;DD)V", "getWork", "()Ljava/util/Map;", "getActivity", "getLastWork", "()D", "getResumedAfterGap", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HubStats {
    public static final int $stable = 8;
    private final Map<String, List<Pair<Integer, Integer>>> activity;
    private final double lastWork;
    private final double resumedAfterGap;
    private final Map<String, Double> work;

    public HubStats() {
        this(null, null, 0.0d, 0.0d, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HubStats copy$default(HubStats hubStats, Map map, Map map2, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = hubStats.work;
        }
        if ((i & 2) != 0) {
            map2 = hubStats.activity;
        }
        Map map3 = map2;
        if ((i & 4) != 0) {
            d = hubStats.lastWork;
        }
        double d3 = d;
        if ((i & 8) != 0) {
            d2 = hubStats.resumedAfterGap;
        }
        return hubStats.copy(map, map3, d3, d2);
    }

    public final Map<String, Double> component1() {
        return this.work;
    }

    public final Map<String, List<Pair<Integer, Integer>>> component2() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLastWork() {
        return this.lastWork;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getResumedAfterGap() {
        return this.resumedAfterGap;
    }

    public final HubStats copy(Map<String, Double> work, Map<String, ? extends List<Pair<Integer, Integer>>> activity, double lastWork, double resumedAfterGap) {
        Intrinsics.checkNotNullParameter(work, "work");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new HubStats(work, activity, lastWork, resumedAfterGap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubStats)) {
            return false;
        }
        HubStats hubStats = (HubStats) other;
        return Intrinsics.areEqual(this.work, hubStats.work) && Intrinsics.areEqual(this.activity, hubStats.activity) && Double.compare(this.lastWork, hubStats.lastWork) == 0 && Double.compare(this.resumedAfterGap, hubStats.resumedAfterGap) == 0;
    }

    public int hashCode() {
        return (((((this.work.hashCode() * 31) + this.activity.hashCode()) * 31) + Double.hashCode(this.lastWork)) * 31) + Double.hashCode(this.resumedAfterGap);
    }

    public String toString() {
        return "HubStats(work=" + this.work + ", activity=" + this.activity + ", lastWork=" + this.lastWork + ", resumedAfterGap=" + this.resumedAfterGap + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HubStats(Map<String, Double> work, Map<String, ? extends List<Pair<Integer, Integer>>> activity, double lastWork, double resumedAfterGap) {
        Intrinsics.checkNotNullParameter(work, "work");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.work = work;
        this.activity = activity;
        this.lastWork = lastWork;
        this.resumedAfterGap = resumedAfterGap;
    }

    public /* synthetic */ HubStats(Map map, Map map2, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? MapsKt.emptyMap() : map2, (i & 4) != 0 ? 0.0d : d, (i & 8) == 0 ? d2 : 0.0d);
    }

    public final Map<String, Double> getWork() {
        return this.work;
    }

    public final Map<String, List<Pair<Integer, Integer>>> getActivity() {
        return this.activity;
    }

    public final double getLastWork() {
        return this.lastWork;
    }

    public final double getResumedAfterGap() {
        return this.resumedAfterGap;
    }
}
