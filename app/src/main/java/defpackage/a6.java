package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a6 extends Exception {
    protected final Status m;

    public a6(Status status) {
        super(status.n0() + ": " + (status.o0() != null ? status.o0() : ""));
        this.m = status;
    }

    public Status a() {
        return this.m;
    }

    public int b() {
        return this.m.n0();
    }
}
