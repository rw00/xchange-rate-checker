package com.rw.apps.xchange.ratechecker.db;

import java.time.Instant;

public class ProviderState {
    private double referenceSpread;
    private double lastObservedSpread;
    private Instant lastNotificationTime;

    public ProviderState(double initialSpread) {
        this.referenceSpread = initialSpread;
        this.lastObservedSpread = initialSpread;
    }

    public double getReferenceSpread() {
        return referenceSpread;
    }

    public void setReferenceSpread(double referenceSpread) {
        this.referenceSpread = referenceSpread;
    }

    public double getLastObservedSpread() {
        return lastObservedSpread;
    }

    public void setLastObservedSpread(double lastObservedSpread) {
        this.lastObservedSpread = lastObservedSpread;
    }

    public Instant getLastNotificationTime() {
        return lastNotificationTime;
    }

    public void setLastNotificationTime(Instant lastNotificationTime) {
        this.lastNotificationTime = lastNotificationTime;
    }
}
