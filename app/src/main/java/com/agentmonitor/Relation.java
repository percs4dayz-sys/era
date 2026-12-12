package com.agentmonitor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: World.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/agentmonitor/Relation;", "", "a", "Lcom/agentmonitor/Squad;", "b", "bond", "Lcom/agentmonitor/Bond;", "together", "", "leader", "<init>", "(Lcom/agentmonitor/Squad;Lcom/agentmonitor/Squad;Lcom/agentmonitor/Bond;FLcom/agentmonitor/Squad;)V", "getA", "()Lcom/agentmonitor/Squad;", "getB", "getBond", "()Lcom/agentmonitor/Bond;", "getTogether", "()F", "getLeader", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Relation {
    public static final int $stable = 0;
    private final Squad a;
    private final Squad b;
    private final Bond bond;
    private final Squad leader;
    private final float together;

    public static /* synthetic */ Relation copy$default(Relation relation, Squad squad, Squad squad2, Bond bond, float f, Squad squad3, int i, Object obj) {
        if ((i & 1) != 0) {
            squad = relation.a;
        }
        if ((i & 2) != 0) {
            squad2 = relation.b;
        }
        Squad squad4 = squad2;
        if ((i & 4) != 0) {
            bond = relation.bond;
        }
        Bond bond2 = bond;
        if ((i & 8) != 0) {
            f = relation.together;
        }
        float f2 = f;
        if ((i & 16) != 0) {
            squad3 = relation.leader;
        }
        return relation.copy(squad, squad4, bond2, f2, squad3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Squad getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Squad getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bond getBond() {
        return this.bond;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTogether() {
        return this.together;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Squad getLeader() {
        return this.leader;
    }

    public final Relation copy(Squad a, Squad b, Bond bond, float together, Squad leader) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(bond, "bond");
        Intrinsics.checkNotNullParameter(leader, "leader");
        return new Relation(a, b, bond, together, leader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Relation)) {
            return false;
        }
        Relation relation = (Relation) other;
        return this.a == relation.a && this.b == relation.b && this.bond == relation.bond && Float.compare(this.together, relation.together) == 0 && this.leader == relation.leader;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.bond.hashCode()) * 31) + Float.hashCode(this.together)) * 31) + this.leader.hashCode();
    }

    public String toString() {
        return "Relation(a=" + this.a + ", b=" + this.b + ", bond=" + this.bond + ", together=" + this.together + ", leader=" + this.leader + ")";
    }

    public Relation(Squad a, Squad b, Bond bond, float together, Squad leader) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(bond, "bond");
        Intrinsics.checkNotNullParameter(leader, "leader");
        this.a = a;
        this.b = b;
        this.bond = bond;
        this.together = together;
        this.leader = leader;
    }

    public final Squad getA() {
        return this.a;
    }

    public final Squad getB() {
        return this.b;
    }

    public final Bond getBond() {
        return this.bond;
    }

    public final Squad getLeader() {
        return this.leader;
    }

    public final float getTogether() {
        return this.together;
    }
}
