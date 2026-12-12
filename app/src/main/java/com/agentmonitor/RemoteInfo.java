package com.agentmonitor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Remote.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/agentmonitor/RemoteInfo;", "", "rdp", "", "moonlight", "tailscaleIp", "", "os", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "getRdp", "()Z", "getMoonlight", "getTailscaleIp", "()Ljava/lang/String;", "getOs", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RemoteInfo {
    public static final int $stable = 0;
    private final boolean moonlight;
    private final String os;
    private final boolean rdp;
    private final String tailscaleIp;

    public static /* synthetic */ RemoteInfo copy$default(RemoteInfo remoteInfo, boolean z, boolean z2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = remoteInfo.rdp;
        }
        if ((i & 2) != 0) {
            z2 = remoteInfo.moonlight;
        }
        if ((i & 4) != 0) {
            str = remoteInfo.tailscaleIp;
        }
        if ((i & 8) != 0) {
            str2 = remoteInfo.os;
        }
        return remoteInfo.copy(z, z2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRdp() {
        return this.rdp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getMoonlight() {
        return this.moonlight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTailscaleIp() {
        return this.tailscaleIp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    public final RemoteInfo copy(boolean rdp, boolean moonlight, String tailscaleIp, String os) {
        Intrinsics.checkNotNullParameter(os, "os");
        return new RemoteInfo(rdp, moonlight, tailscaleIp, os);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteInfo)) {
            return false;
        }
        RemoteInfo remoteInfo = (RemoteInfo) other;
        return this.rdp == remoteInfo.rdp && this.moonlight == remoteInfo.moonlight && Intrinsics.areEqual(this.tailscaleIp, remoteInfo.tailscaleIp) && Intrinsics.areEqual(this.os, remoteInfo.os);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.rdp) * 31) + Boolean.hashCode(this.moonlight)) * 31) + (this.tailscaleIp == null ? 0 : this.tailscaleIp.hashCode())) * 31) + this.os.hashCode();
    }

    public String toString() {
        return "RemoteInfo(rdp=" + this.rdp + ", moonlight=" + this.moonlight + ", tailscaleIp=" + this.tailscaleIp + ", os=" + this.os + ")";
    }

    public RemoteInfo(boolean rdp, boolean moonlight, String tailscaleIp, String os) {
        Intrinsics.checkNotNullParameter(os, "os");
        this.rdp = rdp;
        this.moonlight = moonlight;
        this.tailscaleIp = tailscaleIp;
        this.os = os;
    }

    public final boolean getMoonlight() {
        return this.moonlight;
    }

    public final String getOs() {
        return this.os;
    }

    public final boolean getRdp() {
        return this.rdp;
    }

    public final String getTailscaleIp() {
        return this.tailscaleIp;
    }
}
