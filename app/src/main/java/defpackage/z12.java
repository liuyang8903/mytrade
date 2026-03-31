package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class z12 {
    public static x12 a(xe2 xe2Var, yx0 yx0Var) {
        x42.m(xe2Var, "Result must not be null");
        x42.b(!xe2Var.c0().q0(), "Status code must not be SUCCESS");
        do3 do3Var = new do3(yx0Var, xe2Var);
        do3Var.f(xe2Var);
        return do3Var;
    }

    public static x12 b(Status status, yx0 yx0Var) {
        x42.m(status, "Result must not be null");
        xt2 xt2Var = new xt2(yx0Var);
        xt2Var.f(status);
        return xt2Var;
    }
}
