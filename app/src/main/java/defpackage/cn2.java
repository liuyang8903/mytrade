package defpackage;

import com.google.android.gms.common.Feature;
import defpackage.u5;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cn2 {
    private final Feature[] a;
    private final boolean b;
    private final int c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private a42 a;
        private Feature[] c;
        private boolean b = true;
        private int d = 0;

        /* synthetic */ a(i73 i73Var) {
        }

        public cn2 a() {
            kw1.b(this.a != null, "execute parameter required");
            return new h73(this, this.c, this.b, this.d);
        }

        public a b(a42 a42Var) {
            this.a = a42Var;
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

    protected cn2(Feature[] featureArr, boolean z, int i) {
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

    protected abstract void b(u5.b bVar, dn2 dn2Var);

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
