package defpackage;

import com.google.android.gms.common.Feature;
import defpackage.v5;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hz2 {
    private final Feature[] a;
    private final boolean b;
    private final int c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        private td2 a;
        private Feature[] c;
        private boolean b = true;
        private int d = 0;

        /* synthetic */ a(mn3 mn3Var) {
        }

        public hz2 a() {
            x42.b(this.a != null, "execute parameter required");
            return new ln3(this, this.c, this.b, this.d);
        }

        public a b(td2 td2Var) {
            this.a = td2Var;
            return this;
        }

        public a c(boolean z) {
            this.b = z;
            return this;
        }

        public a d(Feature... featureArr) {
            this.c = featureArr;
            return this;
        }
    }

    protected hz2(Feature[] featureArr, boolean z, int i) {
        this.a = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(v5.b bVar, iz2 iz2Var);

    public boolean c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final Feature[] e() {
        return this.a;
    }
}
