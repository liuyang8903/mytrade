package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zt1 extends gc {
    private final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(s60 s60Var) {
        super(s60Var);
        k61.e(s60Var, "tracker");
        this.b = 7;
    }

    @Override // defpackage.p60
    public boolean c(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        yt1 f = aj3Var.j.f();
        if (f != yt1.o) {
            return Build.VERSION.SDK_INT >= 30 && f == yt1.r;
        }
        return true;
    }

    @Override // defpackage.gc
    protected int e() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.gc
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(ut1 ut1Var) {
        k61.e(ut1Var, "value");
        return !ut1Var.a() || ut1Var.b();
    }
}
