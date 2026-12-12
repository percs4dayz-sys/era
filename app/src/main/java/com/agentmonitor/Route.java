package com.agentmonitor;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/agentmonitor/Route;", "", "Home", "Hubs", "Agent", "Lcom/agentmonitor/Route$Agent;", "Lcom/agentmonitor/Route$Home;", "Lcom/agentmonitor/Route$Hubs;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Route {

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/agentmonitor/Route$Home;", "Lcom/agentmonitor/Route;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Home implements Route {
        public static final int $stable = 0;
        public static final Home INSTANCE = new Home();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Home)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2054972144;
        }

        public String toString() {
            return "Home";
        }

        private Home() {
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/agentmonitor/Route$Hubs;", "Lcom/agentmonitor/Route;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Hubs implements Route {
        public static final int $stable = 0;
        public static final Hubs INSTANCE = new Hubs();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hubs)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2054966705;
        }

        public String toString() {
            return "Hubs";
        }

        private Hubs() {
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/agentmonitor/Route$Agent;", "Lcom/agentmonitor/Route;", "hub", "Lcom/agentmonitor/Hub;", "agentId", "", HintConstants.AUTOFILL_HINT_NAME, "<init>", "(Lcom/agentmonitor/Hub;Ljava/lang/String;Ljava/lang/String;)V", "getHub", "()Lcom/agentmonitor/Hub;", "getAgentId", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Agent implements Route {
        public static final int $stable = 0;
        private final String agentId;
        private final Hub hub;
        private final String name;

        public static /* synthetic */ Agent copy$default(Agent agent, Hub hub, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                hub = agent.hub;
            }
            if ((i & 2) != 0) {
                str = agent.agentId;
            }
            if ((i & 4) != 0) {
                str2 = agent.name;
            }
            return agent.copy(hub, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Hub getHub() {
            return this.hub;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAgentId() {
            return this.agentId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final Agent copy(Hub hub, String agentId, String name) {
            Intrinsics.checkNotNullParameter(hub, "hub");
            Intrinsics.checkNotNullParameter(agentId, "agentId");
            Intrinsics.checkNotNullParameter(name, "name");
            return new Agent(hub, agentId, name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Agent)) {
                return false;
            }
            Agent agent = (Agent) other;
            return Intrinsics.areEqual(this.hub, agent.hub) && Intrinsics.areEqual(this.agentId, agent.agentId) && Intrinsics.areEqual(this.name, agent.name);
        }

        public int hashCode() {
            return (((this.hub.hashCode() * 31) + this.agentId.hashCode()) * 31) + this.name.hashCode();
        }

        public String toString() {
            return "Agent(hub=" + this.hub + ", agentId=" + this.agentId + ", name=" + this.name + ")";
        }

        public Agent(Hub hub, String agentId, String name) {
            Intrinsics.checkNotNullParameter(hub, "hub");
            Intrinsics.checkNotNullParameter(agentId, "agentId");
            Intrinsics.checkNotNullParameter(name, "name");
            this.hub = hub;
            this.agentId = agentId;
            this.name = name;
        }

        public final String getAgentId() {
            return this.agentId;
        }

        public final Hub getHub() {
            return this.hub;
        }

        public final String getName() {
            return this.name;
        }
    }
}
