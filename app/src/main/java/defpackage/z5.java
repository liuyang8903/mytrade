package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class z5 extends Exception {
    protected final Status m;

    public z5(Status status) {
        super(status.d0() + ": " + (status.g0() != null ? status.g0() : ""));
        this.m = status;
    }

    public Status a() {
        return this.m;
    }

    public int b() {
        return this.m.d0();
    }
}
