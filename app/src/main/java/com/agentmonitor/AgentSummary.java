package com.agentmonitor;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003Je\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006,"}, d2 = {"Lcom/agentmonitor/AgentSummary;", "", "hub", "Lcom/agentmonitor/Hub;", "id", "", HintConstants.AUTOFILL_HINT_NAME, "profile", "cwd", NotificationCompat.CATEGORY_STATUS, "exitInfo", "lastOutput", "", "preview", "<init>", "(Lcom/agentmonitor/Hub;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getHub", "()Lcom/agentmonitor/Hub;", "getId", "()Ljava/lang/String;", "getName", "getProfile", "getCwd", "getStatus", "getExitInfo", "getLastOutput", "()D", "getPreview", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AgentSummary {
    public static final int $stable = 0;
    private final String cwd;
    private final String exitInfo;
    private final Hub hub;
    private final String id;
    private final double lastOutput;
    private final String name;
    private final String preview;
    private final String profile;
    private final String status;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Hub getHub() {
        return this.hub;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCwd() {
        return this.cwd;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExitInfo() {
        return this.exitInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getLastOutput() {
        return this.lastOutput;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    public final AgentSummary copy(Hub hub, String id, String name, String profile, String cwd, String status, String exitInfo, double lastOutput, String preview) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new AgentSummary(hub, id, name, profile, cwd, status, exitInfo, lastOutput, preview);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgentSummary)) {
            return false;
        }
        AgentSummary agentSummary = (AgentSummary) other;
        return Intrinsics.areEqual(this.hub, agentSummary.hub) && Intrinsics.areEqual(this.id, agentSummary.id) && Intrinsics.areEqual(this.name, agentSummary.name) && Intrinsics.areEqual(this.profile, agentSummary.profile) && Intrinsics.areEqual(this.cwd, agentSummary.cwd) && Intrinsics.areEqual(this.status, agentSummary.status) && Intrinsics.areEqual(this.exitInfo, agentSummary.exitInfo) && Double.compare(this.lastOutput, agentSummary.lastOutput) == 0 && Intrinsics.areEqual(this.preview, agentSummary.preview);
    }

    public int hashCode() {
        return (((((((((((((((this.hub.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.profile.hashCode()) * 31) + this.cwd.hashCode()) * 31) + this.status.hashCode()) * 31) + (this.exitInfo == null ? 0 : this.exitInfo.hashCode())) * 31) + Double.hashCode(this.lastOutput)) * 31) + this.preview.hashCode();
    }

    public String toString() {
        return "AgentSummary(hub=" + this.hub + ", id=" + this.id + ", name=" + this.name + ", profile=" + this.profile + ", cwd=" + this.cwd + ", status=" + this.status + ", exitInfo=" + this.exitInfo + ", lastOutput=" + this.lastOutput + ", preview=" + this.preview + ")";
    }

    public AgentSummary(Hub hub, String id, String name, String profile, String cwd, String status, String exitInfo, double lastOutput, String preview) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(cwd, "cwd");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.hub = hub;
        this.id = id;
        this.name = name;
        this.profile = profile;
        this.cwd = cwd;
        this.status = status;
        this.exitInfo = exitInfo;
        this.lastOutput = lastOutput;
        this.preview = preview;
    }

    public final Hub getHub() {
        return this.hub;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfile() {
        return this.profile;
    }

    public final String getCwd() {
        return this.cwd;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getExitInfo() {
        return this.exitInfo;
    }

    public final double getLastOutput() {
        return this.lastOutput;
    }

    public final String getPreview() {
        return this.preview;
    }
}
